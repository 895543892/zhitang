package com.zkcarl.zhitang

import android.content.Context
import android.os.Looper
import androidx.annotation.Keep
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.runBlocking
import com.zkcarl.zhitang.data.journal.JournalRepository
import com.zkcarl.zhitang.data.prediction.PredictiveSimulationSettings
import com.zkcarl.zhitang.data.prediction.GlucosePredictionSeriesKind
import com.zkcarl.zhitang.data.prediction.PredictionModelProfileStore
import com.zkcarl.zhitang.ui.buildPredictionSeriesForChart
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import com.zkcarl.zhitang.GlucosePoint as NativeGlucosePoint
import com.zkcarl.zhitang.ui.GlucosePoint as UiGlucosePoint

internal fun buildNotificationPredictionHistory(
    source: List<NativeGlucosePoint>,
    calibrationSensorId: String?
): List<UiGlucosePoint> {
    // This formatter belongs to one calculation; SimpleDateFormat is not thread-safe.
    val timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
    return source.map { point ->
        UiGlucosePoint(
            value = point.value,
            rawValue = point.rawValue,
            timestamp = point.timestamp,
            time = timeFormat.format(Date(point.timestamp)),
            sensorSerial = point.sensorSerial?.takeIf { it.isNotBlank() } ?: calibrationSensorId,
            sealedDisplayValue = point.sealedDisplayValue.takeIf { it.isFinite() && it > 0.1f },
            sealedDisplayViewMode = point.sealedDisplayViewMode.takeIf { it >= 0 }
        )
    }
}

@Keep
object NotificationPredictionOverlay : NotificationPredictionBridge {
    private const val PREFS_NAME = com.zkcarl.zhitang.settings.SettingsRegistry.FILE
    private const val NOTIFICATION_CHART_KEY = "dashboard_prediction_notification_chart_enabled"
    private const val JOURNAL_KEY = "dashboard_journal_enabled"
    private const val FOOD_MACROS_KEY = "dashboard_journal_food_macros_enabled"
    private const val JOURNAL_LOOKBACK_MS = 36L * 60L * 60L * 1000L

    private val journalCache = PredictionJournalCache(
        scope = CoroutineScope(SupervisorJob() + Dispatchers.IO),
        revision = { JournalSnapshotAccess.revision },
        clock = System::currentTimeMillis,
        onMissedLoadReady = JournalSnapshotAccess::noteForecastJournalReady,
        loadJournal = { start, end ->
            val repository = JournalRepository()
            PredictionJournal(
                entries = repository.getEntriesBetweenSnapshot(start, end),
                presetsById = repository.getInsulinPresetsSnapshot().associateBy { it.id }
            )
        }
    )

    @Keep
    override fun buildPredictionSeries(
        context: Context,
        data: List<NativeGlucosePoint>?,
        isMmol: Boolean,
        viewMode: Int,
        hasCalibration: Boolean,
        calibrationSensorId: String?,
        targetLow: Float,
        targetHigh: Float
    ): List<NotificationPredictionSeries> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        if (!com.zkcarl.zhitang.settings.SettingsRegistry.PREDICTION_ENABLED.readBool(prefs) ||
            !prefs.getBoolean(NOTIFICATION_CHART_KEY, true)
        ) {
            return emptyList()
        }
        val source = data?.filter { point ->
            point.timestamp > 0L && ((point.value.isFinite() && point.value > 0.1f) || (point.rawValue.isFinite() && point.rawValue > 0.1f))
        }.orEmpty()
        if (source.size < 2) return emptyList()

        val unit = if (isMmol) "mmol/L" else "mg/dL"
        val uiHistory = buildNotificationPredictionHistory(source, calibrationSensorId)
        val baselineTime = uiHistory.lastOrNull { point ->
            point.timestamp > 0L && ((point.value.isFinite() && point.value > 0.1f) ||
                (point.rawValue.isFinite() && point.rawValue > 0.1f))
        }?.timestamp ?: return emptyList()
        val horizonMinutes = com.zkcarl.zhitang.settings.SettingsRegistry.PREDICTION_HORIZON.readIntClamped(prefs)
        val journal = if (prefs.getBoolean(JOURNAL_KEY, true)) {
            loadJournal(baselineTime, horizonMinutes)
        } else {
            PredictionJournal.EMPTY
        }

        val predictionSeries = buildPredictionSeriesForChart(
            points = uiHistory,
            viewMode = viewMode,
            journalEntries = journal.entries,
            insulinPresetsById = journal.presetsById,
            unit = unit,
            targetLow = targetLow,
            targetHigh = targetHigh,
            settings = PredictiveSimulationSettings(
                enabled = true,
                trendMomentumEnabled = com.zkcarl.zhitang.settings.SettingsRegistry.PREDICTION_TREND_MOMENTUM.readBool(prefs),
                horizonMinutes = horizonMinutes,
                carbAbsorptionGramsPerHour =
                    com.zkcarl.zhitang.settings.SettingsRegistry.PREDICTION_CARB_ABSORPTION.readFloatClamped(prefs),
                foodMacrosEnabled = prefs.getBoolean(JOURNAL_KEY, true) && prefs.getBoolean(FOOD_MACROS_KEY, false),
                modelProfile = PredictionModelProfileStore.load(prefs),
                basalProfile = com.zkcarl.zhitang.data.prediction.BasalProfileStore.load(prefs),
                basalProfileConfigured = com.zkcarl.zhitang.data.prediction.BasalProfileStore.isSaved(prefs),
                basalPdCurve = com.zkcarl.zhitang.data.prediction.BasalPdCurve.load(prefs),
                adaptive = com.zkcarl.zhitang.settings.SettingsRegistry.PREDICTION_ADAPTIVE.readBool(prefs)
            )
        )
        return predictionSeries.mapNotNull { series ->
            if (series.kind == GlucosePredictionSeriesKind.CALIBRATED && !hasCalibration) {
                return@mapNotNull null
            }
            val kind = when (series.kind) {
                GlucosePredictionSeriesKind.RAW -> NotificationPredictionSeries.KIND_RAW
                GlucosePredictionSeriesKind.AUTO -> NotificationPredictionSeries.KIND_AUTO
                GlucosePredictionSeriesKind.CALIBRATED -> NotificationPredictionSeries.KIND_CALIBRATED
            }
            val points = series.points.map { point ->
                NotificationPredictionPoint(
                    point.timestamp,
                    point.value,
                    point.confidence
                )
            }
            points.takeIf { it.size >= 2 }?.let { NotificationPredictionSeries(kind, it) }
        }
    }

    private fun loadJournal(baselineTime: Long, horizonMinutes: Int): PredictionJournal {
        val start = baselineTime - JOURNAL_LOOKBACK_MS
        val end = baselineTime + horizonMinutes * 60_000L
        if (Looper.myLooper() == Looper.getMainLooper()) {
            // The always-on overlay draws here and must not wait for Room; it draws again
            // when the journal it missed is loaded.
            return journalCache.getWithoutWaiting(start, end) ?: PredictionJournal.EMPTY.also {
                BatteryTrace.bump("notify.prediction.main_thread_journal_skip", 20L)
            }
        }
        return runBlocking(Dispatchers.IO) { journalCache.get(start, end) }
    }
}
