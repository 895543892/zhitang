package com.zkcarl.zhitang.data.prediction.analysis

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.runBlocking
import com.zkcarl.zhitang.Log
import com.zkcarl.zhitang.SensorIdentity
import com.zkcarl.zhitang.data.HistoryRepository
import com.zkcarl.zhitang.data.journal.CarbEntry
import com.zkcarl.zhitang.data.journal.IobDose
import com.zkcarl.zhitang.data.journal.JournalBuiltInCurveProfile
import com.zkcarl.zhitang.data.journal.JournalEntryType
import com.zkcarl.zhitang.data.journal.JournalIobCalculator
import com.zkcarl.zhitang.data.journal.JournalRepository
import com.zkcarl.zhitang.data.journal.builtInJournalCurve
import com.zkcarl.zhitang.data.journal.tempBasalRateSegments
import com.zkcarl.zhitang.data.prediction.AdaptiveForecastModel
import com.zkcarl.zhitang.data.prediction.AdaptiveGlucoseForecast
import com.zkcarl.zhitang.data.prediction.AdaptiveHistory
import com.zkcarl.zhitang.data.prediction.AdaptiveTreatments
import com.zkcarl.zhitang.data.prediction.BasalIobMath
import com.zkcarl.zhitang.data.prediction.BasalPdCurve
import com.zkcarl.zhitang.data.prediction.BasalProfileStore
import com.zkcarl.zhitang.data.prediction.GlucosePredictionPoint
import com.zkcarl.zhitang.data.prediction.PredictionModelProfileStore
import com.zkcarl.zhitang.settings.SettingsRegistry
import com.zkcarl.zhitang.ui.GlucosePoint
import com.zkcarl.zhitang.ui.util.GlucoseFormatter
import kotlin.math.sqrt

/**
 * The phone's adaptive forecast: the fitted model, the recent history it reads, and when to
 * refresh either.
 *
 * Nothing here runs on its own schedule. Training happens on [PredictionAnalysisWork]'s thread
 * when something asks for the model and it is missing or a day old — a new reading while
 * analysis is on, or the chart while adaptive prediction is shown. With both off, nothing
 * trains and nothing is loaded.
 *
 * One model per person, not per sensor: it learns from every sensor in the last four weeks,
 * and its features never read across a sensor change (see [AdaptiveHistory]), so a new sensor
 * starts with what the old ones taught instead of two days of nothing.
 */
object AdaptivePredictionStore {
    private const val LOG_ID = "AdaptivePrediction"
    private const val MODEL_KEY = "prediction_adaptive_model"
    private const val MODEL_LANE_KEY = "prediction_adaptive_model_raw_lane"
    private const val DAY_MS = 24L * 60 * 60_000
    private const val REFIT_AFTER_MS = DAY_MS
    /** A failed or empty fit is not retried on every reading. */
    private const val RETRY_AFTER_MS = 6L * 60 * 60_000
    private const val CACHE_REFRESH_MS = 2L * 60_000
    /** Enough history for the 24 h mean and the hour of features behind the newest reading. */
    private const val CACHE_SPAN_MS = 25L * 60 * 60_000

    private class Cached(val model: AdaptiveForecastModel?, val rawLane: Boolean, val attemptedAt: Long)
    private class RecentHistory(
        val loadedAt: Long,
        val times: LongArray,
        val auto: FloatArray,
        val raw: FloatArray,
        val sensors: List<String?>,
        val treatments: AdaptiveTreatments,
    )

    @Volatile
    private var cached: Cached? = null

    @Volatile
    private var recent: RecentHistory? = null

    @Volatile
    private var refreshQueued = false

    /** The adaptive model's state, for the settings row. */
    sealed interface Status {
        data object Learning : Status
        data class Ready(
            val trainingDays: Float,
            val trainedAtMs: Long,
            val holdoutRmseMgdl: Float = Float.NaN,
            val holdoutPersistenceRmseMgdl: Float = Float.NaN,
        ) : Status
        /** Holdout lost to "no change"; the adaptive curve is still shown when adaptive is on. */
        data class NotBetter(
            val trainingDays: Float,
            val holdoutRmseMgdl: Float = Float.NaN,
            val holdoutPersistenceRmseMgdl: Float = Float.NaN,
        ) : Status
    }

    fun status(context: Context): Status {
        val model = model(context) ?: return Status.Learning
        return if (model.reliable) {
            Status.Ready(
                trainingDays = model.trainingDays,
                trainedAtMs = model.trainedAtMs,
                holdoutRmseMgdl = model.holdoutRmse,
                holdoutPersistenceRmseMgdl = model.holdoutPersistenceRmse,
            )
        } else {
            Status.NotBetter(
                trainingDays = model.trainingDays,
                holdoutRmseMgdl = model.holdoutRmse,
                holdoutPersistenceRmseMgdl = model.holdoutPersistenceRmse,
            )
        }
    }

    fun isDisplayEnabled(prefs: SharedPreferences): Boolean = SettingsRegistry.PREDICTION_ADAPTIVE.readBool(prefs)

    /**
     * The adaptive curve for the line [history] belongs to, in its display unit, or null when
     * there is no model yet, the lane does not match, or the last hour does not support the
     * features. Holdout vs “no change” does not hide the curve: adaptive on means adaptive
     * drawn. The caller then draws the fallback.
     *
     * [history] is the prediction history of one lane, as `buildDisplayHistoryForPrediction`
     * makes it: `value` is the drawn value (calibrated where calibration is on) and `rawValue`
     * the lane's own reading. The model reads the lane's own readings and its answer, a change,
     * is added to the drawn value, so a calibrated line gets a calibrated forecast.
     */
    fun forecastPoints(
        context: Context,
        history: List<GlucosePoint>,
        isMmol: Boolean,
        rawLane: Boolean,
        horizonMinutes: Int,
    ): List<GlucosePredictionPoint>? {
        requestRefresh(context)
        val model = model(context) ?: return null
        // The model learns the main line's lane; a second line drawn beside it gets the fallback.
        if (cached?.rawLane != rawLane) return null
        val baseline = history.lastOrNull { it.value.isFinite() && it.value > 0.1f } ?: return null
        val adaptiveHistory = mergedHistory(history, isMmol, rawLane) ?: return null
        val treatments = recent?.treatments ?: AdaptiveTreatments.NONE
        val deltas = AdaptiveGlucoseForecast.forecastDeltas(
            model, adaptiveHistory, baseline.timestamp, treatments = treatments
        ) ?: return null
        return pointsFrom(baseline, deltas, model.horizons, isMmol, horizonMinutes)
    }

    /**
     * Display-unit glucose [horizonMinutes] ahead from the adaptive model, or null
     * when the model cannot answer. Does not wait for a refresh: alerts fall back
     * to the linear slope until the cache is warm.
     */
    fun projectedDisplayValue(context: Context, horizonMinutes: Int, isMmol: Boolean): Float? {
        requestRefresh(context)
        val model = model(context) ?: return null
        val hist = recent ?: return null
        val rawLane = cached?.rawLane ?: return null
        val n = hist.times.size
        if (n == 0) return null
        val i = n - 1
        val mgdl = if (rawLane) hist.raw[i] else hist.auto[i]
        if (!mgdl.isFinite() || mgdl < 10f || mgdl > 700f) return null
        val origin = hist.times[i]
        val history = AdaptiveHistory.of(
            hist.times,
            if (rawLane) hist.raw else hist.auto,
            hist.sensors
        )
        val deltas = AdaptiveGlucoseForecast.forecastDeltas(
            model, history, origin, treatments = hist.treatments
        ) ?: return null
        val deltaMgdl = deltaAtMinutes(deltas, model.horizons, horizonMinutes) ?: return null
        val projectedMgdl = mgdl + deltaMgdl
        if (!projectedMgdl.isFinite()) return null
        return if (isMmol) projectedMgdl / GlucoseFormatter.MGDL_PER_MMOL else projectedMgdl
    }

    /** Training and cache refresh, when due. Never blocks the caller. */
    fun requestRefresh(context: Context) {
        if (refreshQueued) return
        val now = System.currentTimeMillis()
        val current = cached ?: run { model(context); cached }
        val modelDue = current == null ||
            (current.model == null && now - current.attemptedAt >= RETRY_AFTER_MS) ||
            (current.model != null && now - current.model.trainedAtMs >= REFIT_AFTER_MS)
        val historyDue = recent?.let { now - it.loadedAt >= CACHE_REFRESH_MS } ?: true
        if (!modelDue && !historyDue) return
        refreshQueued = true
        PredictionAnalysisWork.execute {
            try {
                refreshNow(context.applicationContext, now, refit = modelDue)
            } finally {
                refreshQueued = false
            }
        }
    }

    /** Blocking; on the worker thread only. */
    internal fun refreshNow(context: Context, now: Long = System.currentTimeMillis(), refit: Boolean) {
        val serial = SensorIdentity.resolveMainSensor()
        // The main line's lane: what the user reads, so what the model learns.
        val viewMode = runCatching { com.zkcarl.zhitang.CurrentDisplaySource.resolveViewModeForSensor(serial) }.getOrDefault(0)
        val rawLane = viewMode == 1 || viewMode == 3
        // A switch of lane makes the current model the wrong one.
        val refitNow = refit || cached?.let { it.rawLane != rawLane } == true
        val span = if (refitNow) (AdaptiveGlucoseForecast.TRAINING_WINDOW_DAYS + 1) * DAY_MS else CACHE_SPAN_MS
        val points = runCatching {
            runBlocking { HistoryRepository().getDisplayHistory(serial, now - span) }
        }.onFailure { Log.stack(LOG_ID, "history", it) }.getOrNull() ?: return
        val sorted = points.filter { it.timestamp in 1..now }.sortedBy { it.timestamp }
        val prefs = prefs(context)
        val absorption = PredictionModelProfileStore.load(prefs).blocks.first().carbAbsorptionGramsPerHour
        val journalStart = if (refitNow) {
            now - (AdaptiveGlucoseForecast.TRAINING_WINDOW_DAYS + 1) * DAY_MS
        } else {
            now - AdaptiveTreatments.LOOKBACK_MS
        }
        val treatments = loadTreatments(context, journalStart, now, absorption)
        recent = sorted.filter { it.timestamp >= now - CACHE_SPAN_MS }.let { window ->
            RecentHistory(
                loadedAt = now,
                times = LongArray(window.size) { window[it].timestamp },
                auto = FloatArray(window.size) { window[it].value },
                raw = FloatArray(window.size) { window[it].rawValue },
                sensors = window.map { it.sensorSerial },
                treatments = treatments,
            )
        }
        if (!refitNow) return
        val history = AdaptiveHistory.of(
            LongArray(sorted.size) { sorted[it].timestamp },
            FloatArray(sorted.size) { if (rawLane) sorted[it].rawValue else sorted[it].value },
            sorted.map { it.sensorSerial },
        )
        val model = runCatching { AdaptiveGlucoseForecast.fit(history, now, treatments = treatments) }
            .onFailure { Log.stack(LOG_ID, "fit", it) }.getOrNull()
        cached = Cached(model, rawLane, now)
        prefs.edit()
            .putString(MODEL_KEY, model?.encode())
            .putBoolean(MODEL_LANE_KEY, rawLane)
            .apply()
    }

    private fun loadTreatments(
        context: Context,
        startMs: Long,
        nowMs: Long,
        absorptionGramsPerHour: Float,
    ): AdaptiveTreatments {
        val entries = runCatching {
            runBlocking { JournalRepository().getEntriesBetweenSnapshot(startMs, nowMs) }
        }.onFailure { Log.stack(LOG_ID, "journal", it) }.getOrNull() ?: return AdaptiveTreatments.NONE
        val presets = runCatching {
            runBlocking { JournalRepository().getInsulinPresetsSnapshot() }
        }.getOrNull()?.associateBy { it.id } ?: emptyMap()
        val bolusDoses = JournalIobCalculator.dosesFromModels(entries, presets).map {
            IobDose(it.timestampMillis, it.amountUnits, it.curvePoints)
        }
        val storePrefs = prefs(context)
        val basalInput = JournalIobCalculator.BasalIobInput(
            profile = BasalProfileStore.load(storePrefs),
            profileConfigured = BasalProfileStore.isSaved(storePrefs),
        )
        val basalCurve = BasalPdCurve.load(storePrefs).takeIf { it.size >= 2 }
            ?: builtInJournalCurve(JournalBuiltInCurveProfile.ASPART)
        val basalDoses = BasalIobMath.microboluses(
            fromMillis = startMs,
            toMillis = nowMs,
            profile = basalInput.profile,
            profileConfigured = basalInput.profileConfigured,
            segments = tempBasalRateSegments(entries),
            curvePoints = basalCurve,
        )
        val doses = bolusDoses + basalDoses
        val carbs = entries.mapNotNull { entry ->
            if (entry.type != JournalEntryType.CARBS) return@mapNotNull null
            val grams = entry.amount?.takeIf { it.isFinite() && it > 0f } ?: return@mapNotNull null
            CarbEntry(entry.timestamp, grams, entry.durationMinutes?.toFloat())
        }
        if (doses.isEmpty() && carbs.isEmpty()) return AdaptiveTreatments.NONE
        return AdaptiveTreatments(doses, carbs, absorptionGramsPerHour)
    }

    fun model(context: Context): AdaptiveForecastModel? {
        cached?.let { return it.model }
        val prefs = prefs(context)
        val decoded = AdaptiveForecastModel.decode(prefs.getString(MODEL_KEY, null))
        cached = Cached(decoded, prefs.getBoolean(MODEL_LANE_KEY, false), decoded?.trainedAtMs ?: 0L)
        return decoded
    }

    /** Forgets the model; the next request trains a new one. Recorded forecasts are untouched. */
    fun reset(context: Context) {
        cached = null
        recent = null
        prefs(context).edit().remove(MODEL_KEY).remove(MODEL_LANE_KEY).apply()
    }

    /**
     * The cached recent history older than [history], then [history]'s own lane readings, in
     * mg/dL with sensor segments. Null until the cache has loaded once.
     */
    private fun mergedHistory(history: List<GlucosePoint>, isMmol: Boolean, rawLane: Boolean): AdaptiveHistory? {
        val cache = recent ?: return null
        val first = history.firstOrNull()?.timestamp ?: return null
        val times = ArrayList<Long>(cache.times.size + history.size)
        val values = ArrayList<Float>(cache.times.size + history.size)
        val sensors = ArrayList<String?>(cache.times.size + history.size)
        for (i in cache.times.indices) {
            if (cache.times[i] >= first) break
            times += cache.times[i]
            values += if (rawLane) cache.raw[i] else cache.auto[i]
            sensors += SensorIdentity.resolveRoomStorageSensorId(cache.sensors[i]) ?: cache.sensors[i]
        }
        for (point in history) {
            times += point.timestamp
            values += if (isMmol) point.rawValue * GlucoseFormatter.MGDL_PER_MMOL else point.rawValue
            sensors += SensorIdentity.resolveRoomStorageSensorId(point.sensorSerial) ?: point.sensorSerial
        }
        return AdaptiveHistory.of(times.toLongArray(), values.toFloatArray(), sensors)
    }

    private fun pointsFrom(
        baseline: GlucosePoint,
        deltasMgdl: FloatArray,
        horizons: IntArray,
        isMmol: Boolean,
        horizonMinutes: Int,
    ): List<GlucosePredictionPoint>? {
        val limit = horizonMinutes.coerceIn(30, horizons.last())
        val lowClamp = if (isMmol) 1.0f else 18f
        val highClamp = if (isMmol) 30f else 540f
        val points = ArrayList<GlucosePredictionPoint>(horizons.size + 1)
        points += GlucosePredictionPoint(baseline.timestamp, baseline.value, confidence = 1f)
        for ((k, minutes) in horizons.withIndex()) {
            if (minutes > limit) break
            val delta = deltasMgdl[k].takeIf { it.isFinite() } ?: continue
            val projected = baseline.value + if (isMmol) delta / GlucoseFormatter.MGDL_PER_MMOL else delta
            // The standard forecast's confidence ramp, so the chart's band reads the same.
            val confidence = (0.88f - 0.62f * sqrt(minutes.toFloat() / limit)).coerceIn(0.18f, 0.88f)
            points += GlucosePredictionPoint(
                timestamp = baseline.timestamp + minutes * 60_000L,
                value = projected.coerceIn(lowClamp, highClamp),
                confidence = confidence,
                unclampedValue = projected,
            )
        }
        return points.takeIf { it.size >= 2 }
    }

    /** Linear interpolation of the 5-minute deltas onto the alert horizon. */
    internal fun deltaAtMinutes(deltas: FloatArray, horizons: IntArray, minutes: Int): Float? {
        if (minutes <= 0) return 0f
        val n = minOf(deltas.size, horizons.size)
        if (n == 0) return null
        for (i in 0 until n) {
            val h = horizons[i]
            if (h == minutes) return deltas[i].takeIf { it.isFinite() }
            if (h > minutes) {
                val prevMin = if (i == 0) 0 else horizons[i - 1]
                val prevDelta = if (i == 0) 0f else deltas[i - 1].takeIf { it.isFinite() } ?: return null
                val next = deltas[i].takeIf { it.isFinite() } ?: return null
                val span = (h - prevMin).toFloat()
                if (span <= 0f) return next
                val t = (minutes - prevMin) / span
                return prevDelta + (next - prevDelta) * t
            }
        }
        return deltas[n - 1].takeIf { it.isFinite() }
    }

    private fun prefs(context: Context): SharedPreferences =
        context.getSharedPreferences(SettingsRegistry.FILE, Context.MODE_PRIVATE)
}
