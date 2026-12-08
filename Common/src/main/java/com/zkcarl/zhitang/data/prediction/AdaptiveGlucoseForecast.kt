package com.zkcarl.zhitang.data.prediction

import java.util.TimeZone
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.sin
import kotlin.math.sqrt

/**
 * CGM history as the adaptive forecast reads it: ascending readings in mg/dL, each tagged
 * with the sensor segment it belongs to.
 *
 * A value is only ever read inside one segment. Interpolating across a sensor change would
 * make a jump between two sensors' calibrations look like a glucose movement, so a feature
 * window that reaches back into the previous sensor is simply unavailable.
 */
class AdaptiveHistory(
    val times: LongArray,
    val mgdl: FloatArray,
    val segment: IntArray,
) {
    init {
        require(times.size == mgdl.size && times.size == segment.size)
    }

    val size: Int get() = times.size

    /** The longest gap a value is interpolated across: 2.5 readings, at least 6 minutes. */
    val maxGapMs: Long by lazy {
        val gaps = (1 until size).map { times[it] - times[it - 1] }.filter { it > 0 }.sorted()
        val cadence = if (gaps.isEmpty()) 5 * MINUTE_MS else gaps[gaps.size / 2]
        max(6 * MINUTE_MS, (cadence * 2.5).toLong())
    }

    private val prefix: DoubleArray by lazy {
        val sums = DoubleArray(size + 1)
        for (i in 0 until size) sums[i + 1] = sums[i] + mgdl[i]
        sums
    }

    /** Last index with time ≤ [t], or −1. */
    fun indexAtOrBefore(t: Long): Int {
        var lo = 0
        var hi = size - 1
        var found = -1
        while (lo <= hi) {
            val mid = (lo + hi) ushr 1
            if (times[mid] <= t) { found = mid; lo = mid + 1 } else hi = mid - 1
        }
        return found
    }

    /** mg/dL at [t] inside [segmentId], interpolated across at most [maxGapMs]; NaN otherwise. */
    fun valueAt(t: Long, segmentId: Int): Float {
        val i = indexAtOrBefore(t)
        if (i < 0 || segment[i] != segmentId) return Float.NaN
        if (times[i] == t) return mgdl[i]
        if (i + 1 >= size || segment[i + 1] != segmentId) return Float.NaN
        val t0 = times[i]
        val t1 = times[i + 1]
        if (t1 - t0 > maxGapMs) return Float.NaN
        return mgdl[i] + (mgdl[i + 1] - mgdl[i]) * ((t - t0).toFloat() / (t1 - t0).toFloat())
    }

    /**
     * Whether [segmentId] has readings across all of [fromMs, toMs] with no gap longer than
     * [maxGapMs]. Five spot lookups can each find a value while a hole sits between them.
     */
    fun continuous(fromMs: Long, toMs: Long, segmentId: Int): Boolean {
        val first = indexAtOrBefore(fromMs)
        val last = indexAtOrBefore(toMs)
        if (first < 0 || last < first) return false
        for (i in first..last) {
            if (segment[i] != segmentId) return false
            if (i > first && times[i] - times[i - 1] > maxGapMs) return false
        }
        return true
    }

    /** Mean of the readings in [fromMs, toMs], all sensors; NaN when there are none. */
    fun meanBetween(fromMs: Long, toMs: Long): Float {
        val hi = indexAtOrBefore(toMs)
        if (hi < 0) return Float.NaN
        val lo = indexAtOrBefore(fromMs - 1) + 1
        if (lo > hi) return Float.NaN
        return ((prefix[hi + 1] - prefix[lo]) / (hi + 1 - lo)).toFloat()
    }

    companion object {
        /**
         * Builds the history from parallel lists, starting a new segment wherever the sensor
         * changes. Non-finite and implausible values are dropped; equal timestamps keep the first.
         */
        fun of(times: LongArray, mgdl: FloatArray, sensors: List<String?>): AdaptiveHistory {
            val order = times.indices.sortedBy { times[it] }
            val keptTimes = ArrayList<Long>(times.size)
            val keptValues = ArrayList<Float>(times.size)
            val keptSegments = ArrayList<Int>(times.size)
            var segmentId = -1
            var lastSensor: String? = null
            for (i in order) {
                val v = mgdl[i]
                if (!v.isFinite() || v < 10f || v > 700f) continue
                if (keptTimes.isNotEmpty() && keptTimes.last() == times[i]) continue
                val sensor = sensors.getOrNull(i)
                if (segmentId < 0 || sensor != lastSensor) {
                    segmentId++
                    lastSensor = sensor
                }
                keptTimes += times[i]
                keptValues += v
                keptSegments += segmentId
            }
            return AdaptiveHistory(keptTimes.toLongArray(), keptValues.toFloatArray(), keptSegments.toIntArray())
        }
    }
}

/**
 * A fitted personal forecast: one ridge regression per horizon, predicting the change from
 * the current reading. Immutable; [AdaptiveGlucoseForecast.fit] makes a new one.
 */
class AdaptiveForecastModel(
    val version: Int,
    val trainedAtMs: Long,
    /** Horizons in minutes, ascending; the forecast has one point per horizon. */
    val horizons: IntArray,
    val means: DoubleArray,
    val scales: DoubleArray,
    /** weights[k] = intercept followed by one weight per feature, or null when horizon k had too little data. */
    val weights: Array<DoubleArray?>,
    /** Training rows behind the 30-minute horizon: the size of the personal evidence. */
    val trainingRows: Int,
    /** Days of history the training window covered. */
    val trainingDays: Float,
    /**
     * 30-minute holdout error of this model and of "no change" on the most recent days, in
     * mg/dL; NaN when there was not enough history to hold any back.
     */
    val holdoutRmse: Float,
    val holdoutPersistenceRmse: Float,
    /** mg/dL subtracted from each horizon's predicted change. Zero below 60 minutes. */
    val horizonBiasMgdl: FloatArray = FloatArray(horizons.size),
) {
    /**
     * Whether the model earned its place on held-back recent data. A model that could not be
     * checked yet counts as reliable; one that lost to "no change" does not.
     */
    val reliable: Boolean
        get() = !holdoutRmse.isFinite() || !holdoutPersistenceRmse.isFinite() ||
            holdoutRmse <= holdoutPersistenceRmse * AdaptiveGlucoseForecast.RELIABILITY_MARGIN

    fun encode(): String = buildString {
        append(version).append('|').append(trainedAtMs).append('|')
        append(horizons.joinToString(",")).append('|')
        append(means.joinToString(",")).append('|')
        append(scales.joinToString(",")).append('|')
        append(weights.joinToString(";") { it?.joinToString(",") ?: "-" }).append('|')
        append(trainingRows).append('|').append(trainingDays).append('|')
        append(holdoutRmse).append('|').append(holdoutPersistenceRmse)
        append('|').append(horizonBiasMgdl.joinToString(","))
    }

    companion object {
        fun decode(encoded: String?): AdaptiveForecastModel? = runCatching {
            val parts = encoded?.split('|') ?: return null
            if (parts.size !in 10..11) return null
            fun doubles(s: String) = s.split(',').map { it.toDouble() }.toDoubleArray()
            val horizons = parts[2].split(',').map { it.toInt() }.toIntArray()
            val model = AdaptiveForecastModel(
                version = parts[0].toInt(),
                trainedAtMs = parts[1].toLong(),
                horizons = horizons,
                means = doubles(parts[3]),
                scales = doubles(parts[4]),
                weights = parts[5].split(';').map { if (it == "-") null else doubles(it) }.toTypedArray(),
                trainingRows = parts[6].toInt(),
                trainingDays = parts[7].toFloat(),
                holdoutRmse = parts[8].toFloat(),
                holdoutPersistenceRmse = parts[9].toFloat(),
                horizonBiasMgdl = if (parts.size >= 11 && parts[10].isNotEmpty()) {
                    val parsed = parts[10].split(',').map { it.toFloat() }.toFloatArray()
                    if (parsed.size == horizons.size) parsed else FloatArray(horizons.size)
                } else {
                    FloatArray(horizons.size)
                },
            )
            model.takeIf {
                it.version == AdaptiveGlucoseForecast.MODEL_VERSION &&
                    it.weights.size == it.horizons.size &&
                    it.means.size == AdaptiveGlucoseForecast.FEATURES &&
                    it.scales.size == AdaptiveGlucoseForecast.FEATURES
            }
        }.getOrNull()
    }
}

/**
 * The adaptive ("personal") glucose forecast.
 *
 * What it learns, per horizon, is how much of the recent movement tends to carry on for this
 * person on their sensors, how strongly glucose drifts back toward their own recent average,
 * and — when the journal has them — how insulin on board and carbs on board move glucose.
 * Features: the change over the last 5, 15, 30 and 60 minutes, the distance from the trailing
 * 24 h mean, the level, the time of day, IOB, insulin activity, and COB.
 *
 * Why this and not something larger: on the prediction benchmark (testMobile `predictionbench`)
 * the CGM features beat "no change" for every one of 25 people on Dexcom G6 (AZT1D; median −12 %
 * RMSE at 30 min) and every one of 23 on 15-minute Libre 2 (HUPA-UCM, held out from the choice;
 * −16 %). Logged insulin and carbs are three extra features (IOB, activity, COB) so a dose or a
 * meal is not treated as an unexplained glucose move; they are zero when the journal is empty,
 * which keeps the CGM-only solve.
 *
 * Forecast alerts (PRE_LOW / PRE_HIGH) read this through ForecastProjectionAccess when the
 * model can answer; dose hints stay with the standard forecast.
 */
object AdaptiveGlucoseForecast {
    /** Bumped when training / reliability rules change so phones retrain. */
    const val MODEL_VERSION = 3
    const val CGM_FEATURES = 8
    const val FEATURES = 11

    /** One point every 5 minutes out to two hours. */
    val HORIZONS: IntArray = IntArray(24) { (it + 1) * 5 }

    /** Two days of rows on the 5-minute grid. */
    const val MIN_TRAINING_ROWS = 576
    /** Near horizons need less evidence than the full 2 h stack. */
    const val MIN_TRAINING_ROWS_NEAR = 288
    const val TRAINING_WINDOW_DAYS = 28
    const val HOLDOUT_DAYS = 2
    /** A holdout check needs this much history before the held-back days. */
    const val MIN_DAYS_FOR_HOLDOUT = 4

    /**
     * A model may be this much worse than "no change" on holdout and still count as
     * reliable. 1.02 was so tight that ordinary day-to-day noise kept marking ready
     * models as "not better than no change".
     */
    const val RELIABILITY_MARGIN = 1.12f

    /** Light ridge; 1.0 shrank coefficients toward zero and collapsed toward "no change". */
    private const val LAMBDA = 0.25
    /** Half-life for recency weights (~3 days): recent meals/insulin patterns matter more. */
    private const val RECENCY_HALFLIFE_MS = 3.0 * 24 * 60 * MINUTE_MS
    private const val GRID_MS = 5 * MINUTE_MS
    private const val DAY_MS = 24L * 60 * MINUTE_MS

    /**
     * The feature vector at [t] into [out]. False when the hour behind [t] is not covered by
     * one sensor, or [t] itself has no reading.
     */
    fun features(
        history: AdaptiveHistory,
        t: Long,
        timeZone: TimeZone,
        out: DoubleArray,
        treatments: AdaptiveTreatments = AdaptiveTreatments.NONE,
    ): Boolean {
        val i = history.indexAtOrBefore(t)
        if (i < 0) return false
        val seg = history.segment[i]
        val v0 = history.valueAt(t, seg)
        val v5 = history.valueAt(t - 5 * MINUTE_MS, seg)
        val v15 = history.valueAt(t - 15 * MINUTE_MS, seg)
        val v30 = history.valueAt(t - 30 * MINUTE_MS, seg)
        val v60 = history.valueAt(t - 60 * MINUTE_MS, seg)
        val mean = history.meanBetween(t - DAY_MS, t)
        if (!(v0.isFinite() && v5.isFinite() && v15.isFinite() && v30.isFinite() && v60.isFinite() && mean.isFinite())) {
            return false
        }
        if (!history.continuous(t - 60 * MINUTE_MS, t, seg)) return false
        val tod = 2.0 * PI * (Math.floorMod(t + timeZone.getOffset(t), DAY_MS).toDouble() / DAY_MS)
        out[0] = (v0 - v5).toDouble()
        out[1] = (v0 - v15).toDouble()
        out[2] = (v0 - v30).toDouble()
        out[3] = (v0 - v60).toDouble()
        out[4] = (v0 - mean).toDouble()
        out[5] = v0.toDouble()
        out[6] = sin(tod)
        out[7] = cos(tod)
        treatments.fill(t, out, CGM_FEATURES)
        return true
    }

    /**
     * Fits a model on [history] as of [nowMs]. Only outcomes at or before [nowMs] are used, so
     * a replay that hands this the past alone gets exactly what a phone would have learned.
     * Null when there are fewer than [MIN_TRAINING_ROWS] usable rows.
     */
    fun fit(
        history: AdaptiveHistory,
        nowMs: Long,
        timeZone: TimeZone = TimeZone.getDefault(),
        treatments: AdaptiveTreatments = AdaptiveTreatments.NONE,
    ): AdaptiveForecastModel? {
        val rows = trainingRows(history, nowMs, timeZone, treatments)
        if (rows.count30() < MIN_TRAINING_ROWS) return null
        val spanDays = (nowMs - rows.times.first()) / DAY_MS.toFloat()

        // Hold the most recent days back once, to check the model against "no change".
        var holdoutRmse = Float.NaN
        var holdoutPersistence = Float.NaN
        val horizonBias = FloatArray(HORIZONS.size)
        if (spanDays >= MIN_DAYS_FOR_HOLDOUT) {
            val cut = nowMs - HOLDOUT_DAYS * DAY_MS
            // Training rows whose outcome lies past the cut would see the holdout.
            val trainMask = BooleanArray(rows.size) { rows.times[it] + HORIZONS.last() * MINUTE_MS <= cut }
            val early = solve(rows, trainMask, nowMs = cut)
            if (early != null) {
                val k30 = HORIZONS.indexOf(30)
                var sse = 0.0
                var ssePersist = 0.0
                var n = 0
                for (r in 0 until rows.size) {
                    if (rows.times[r] < cut) continue
                    val target = rows.targets[k30][r]
                    if (!target.isFinite()) continue
                    val predicted = early.predictDelta(rows.features[r], k30) ?: continue
                    sse += (predicted - target) * (predicted - target)
                    ssePersist += target.toDouble() * target
                    n++
                }
                if (n >= 100) {
                    holdoutRmse = sqrt(sse / n).toFloat()
                    holdoutPersistence = sqrt(ssePersist / n).toFloat()
                }
                for (k in HORIZONS.indices) {
                    if (HORIZONS[k] < 60) continue
                    val residuals = ArrayList<Double>()
                    for (r in 0 until rows.size) {
                        if (rows.times[r] < cut) continue
                        val target = rows.targets[k][r]
                        if (!target.isFinite()) continue
                        val predicted = early.predictDelta(rows.features[r], k) ?: continue
                        residuals += predicted - target
                    }
                    if (residuals.size >= 50) {
                        residuals.sort()
                        horizonBias[k] = residuals[residuals.size / 2].toFloat()
                    }
                }
            }
        }
        val full = solve(rows, BooleanArray(rows.size) { true }, nowMs = nowMs) ?: return null
        return AdaptiveForecastModel(
            version = MODEL_VERSION,
            trainedAtMs = nowMs,
            horizons = HORIZONS.copyOf(),
            means = full.means,
            scales = full.scales,
            weights = full.weights,
            trainingRows = rows.count30(),
            trainingDays = spanDays,
            holdoutRmse = holdoutRmse,
            holdoutPersistenceRmse = holdoutPersistence,
            horizonBiasMgdl = horizonBias,
        )
    }

    /**
     * The forecast at [originMs] as changes from the reading there, one per horizon (NaN where
     * the model has no weights), or null when the features cannot be formed — a new sensor's
     * first hour, a gap, no reading at [originMs].
     */
    fun forecastDeltas(
        model: AdaptiveForecastModel,
        history: AdaptiveHistory,
        originMs: Long,
        timeZone: TimeZone = TimeZone.getDefault(),
        treatments: AdaptiveTreatments = AdaptiveTreatments.NONE,
    ): FloatArray? {
        val f = DoubleArray(FEATURES)
        if (!features(history, originMs, timeZone, f, treatments)) return null
        val fitted = Fitted(model.means, model.scales, model.weights)
        return FloatArray(model.horizons.size) { k ->
            val raw = fitted.predictDelta(f, k)?.toFloat() ?: return@FloatArray Float.NaN
            val bias = model.horizonBiasMgdl.getOrElse(k) { 0f }
            if (bias.isFinite()) raw - bias else raw
        }
    }

    private class Rows(
        val times: LongArray,
        val features: Array<DoubleArray>,
        /** targets[k][row]: change at HORIZONS[k], NaN where unobserved. */
        val targets: Array<FloatArray>,
    ) {
        val size: Int get() = times.size
        fun count30(): Int {
            val k = HORIZONS.indexOf(30)
            return targets[k].count { it.isFinite() }
        }
    }

    private fun trainingRows(
        history: AdaptiveHistory,
        nowMs: Long,
        timeZone: TimeZone,
        treatments: AdaptiveTreatments,
    ): Rows {
        val times = ArrayList<Long>()
        val features = ArrayList<DoubleArray>()
        val targets = ArrayList<FloatArray>()
        if (history.size == 0) return Rows(LongArray(0), emptyArray(), Array(HORIZONS.size) { FloatArray(0) })
        val first = maxOf(history.times[0] + 60 * MINUTE_MS, nowMs - TRAINING_WINDOW_DAYS * DAY_MS)
        var t = first - Math.floorMod(first, GRID_MS) + GRID_MS
        val last = nowMs - HORIZONS.first() * MINUTE_MS
        while (t <= last) {
            val f = DoubleArray(FEATURES)
            if (features(history, t, timeZone, f, treatments)) {
                val seg = history.segment[history.indexAtOrBefore(t)]
                val level = f[5].toFloat()
                times += t
                features += f
                targets += FloatArray(HORIZONS.size) { k ->
                    val target = t + HORIZONS[k] * MINUTE_MS
                    if (target > nowMs) Float.NaN else history.valueAt(target, seg) - level
                }
            }
            t += GRID_MS
        }
        return Rows(
            times.toLongArray(),
            features.toTypedArray(),
            Array(HORIZONS.size) { k -> FloatArray(targets.size) { targets[it][k] } },
        )
    }

    private class Fitted(val means: DoubleArray, val scales: DoubleArray, val weights: Array<DoubleArray?>) {
        fun predictDelta(f: DoubleArray, k: Int): Double? {
            val w = weights.getOrNull(k) ?: return null
            var y = w[0]
            for (c in 0 until FEATURES) y += w[c + 1] * (f[c] - means[c]) / scales[c]
            return y
        }
    }

    private fun solve(rows: Rows, mask: BooleanArray, nowMs: Long): Fitted? {
        val used = (0 until rows.size).filter { mask[it] }
        if (used.isEmpty()) return null
        val weightsByRow = DoubleArray(rows.size) { r ->
            val age = (nowMs - rows.times[r]).toDouble().coerceAtLeast(0.0)
            // exp(-ln2 * age / halfLife): ~1 for today, ~0.5 three days ago.
            kotlin.math.exp(-kotlin.math.ln(2.0) * age / RECENCY_HALFLIFE_MS).coerceIn(0.15, 1.0)
        }
        val means = DoubleArray(FEATURES)
        val scales = DoubleArray(FEATURES) { 1.0 }
        val wSum = used.sumOf { weightsByRow[it] }.coerceAtLeast(1e-9)
        for (c in 0 until FEATURES) {
            val m = used.sumOf { weightsByRow[it] * rows.features[it][c] } / wSum
            val sd = sqrt(
                used.sumOf {
                    val d = rows.features[it][c] - m
                    weightsByRow[it] * d * d
                } / wSum
            )
            means[c] = m
            scales[c] = if (sd > 1e-9) sd else 1.0
        }
        val weights = Array(HORIZONS.size) { k ->
            val target = rows.targets[k]
            val ok = used.filter { target[it].isFinite() }
            val minRows = if (HORIZONS[k] <= 45) MIN_TRAINING_ROWS_NEAR else MIN_TRAINING_ROWS
            if (ok.size < minRows) return@Array null
            val okW = ok.sumOf { weightsByRow[it] }.coerceAtLeast(1e-9)
            val yMean = ok.sumOf { weightsByRow[it] * target[it].toDouble() } / okW
            val a = Array(FEATURES) { DoubleArray(FEATURES) }
            val b = DoubleArray(FEATURES)
            val x = DoubleArray(FEATURES)
            for (r in ok) {
                val w = weightsByRow[r]
                for (c in 0 until FEATURES) x[c] = (rows.features[r][c] - means[c]) / scales[c]
                val y = target[r] - yMean
                for (i in 0 until FEATURES) {
                    b[i] += w * x[i] * y
                    for (j in 0 until FEATURES) a[i][j] += w * x[i] * x[j]
                }
            }
            for (i in 0 until FEATURES) a[i][i] += LAMBDA
            doubleArrayOf(yMean) + gaussianSolve(a, b)
        }
        if (weights.all { it == null }) return null
        return Fitted(means, scales, weights)
    }

    /** Gaussian elimination with partial pivoting for the small, symmetric positive-definite systems above. */
    internal fun gaussianSolve(a: Array<DoubleArray>, b: DoubleArray): DoubleArray {
        val n = b.size
        val m = Array(n) { i -> a[i].copyOf() + b[i] }
        for (col in 0 until n) {
            val pivot = (col until n).maxByOrNull { abs(m[it][col]) }!!
            val tmp = m[col]; m[col] = m[pivot]; m[pivot] = tmp
            val p = m[col][col]
            if (abs(p) < 1e-12) continue
            for (r in col + 1 until n) {
                val factor = m[r][col] / p
                for (c in col..n) m[r][c] -= factor * m[col][c]
            }
        }
        val x = DoubleArray(n)
        for (r in n - 1 downTo 0) {
            var s = m[r][n]
            for (c in r + 1 until n) s -= m[r][c] * x[c]
            x[r] = if (abs(m[r][r]) < 1e-12) 0.0 else s / m[r][r]
        }
        return x
    }
}

private const val MINUTE_MS = 60_000L
