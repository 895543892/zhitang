package com.zkcarl.zhitang.data.prediction

import com.zkcarl.zhitang.data.journal.CarbEntry
import com.zkcarl.zhitang.data.journal.IobDose
import com.zkcarl.zhitang.data.journal.JournalIobMath
import kotlin.math.roundToInt

/**
 * ISF and carb ratio from how glucose actually moved after logged insulin and carbs.
 *
 * Over a two-hour window: glucose change ≈ −ISF × insulin that acted + (ISF/ICR) ×
 * carbs that absorbed. Enough windows with both signals replace the 500/1800 rules;
 * otherwise those fields are left null and the TDD estimate stays in place.
 */
object PredictionCoefficientFitter {
    const val HORIZON_MINUTES = 120
    const val SAMPLE_STEP_MINUTES = 15
    const val MIN_SAMPLES = 24
    private const val MINUTE_MS = 60_000L
    private val HORIZON_MS = HORIZON_MINUTES * MINUTE_MS
    private val STEP_MS = SAMPLE_STEP_MINUTES * MINUTE_MS

    data class Result(
        val insulinSensitivityMgDlPerUnit: Float?,
        val carbRatioGramsPerUnit: Float?,
        val samples: Int,
    )

    fun fit(
        history: AdaptiveHistory,
        nowMs: Long,
        doses: List<IobDose>,
        carbs: List<CarbEntry>,
        absorptionGramsPerHour: Float = PredictionModelProfile.DEFAULT_CARB_ABSORPTION_GRAMS_PER_HOUR,
    ): Result? {
        if (history.size < 12 || (doses.isEmpty() && carbs.isEmpty())) return null
        val insulinX = ArrayList<Double>()
        val carbX = ArrayList<Double>()
        val y = ArrayList<Double>()
        if (history.size == 0) return null
        val first = history.times[0] + HORIZON_MS
        var t = first - Math.floorMod(first, STEP_MS) + STEP_MS
        val last = nowMs - HORIZON_MS
        while (t <= last) {
            val i = history.indexAtOrBefore(t)
            if (i >= 0) {
                val seg = history.segment[i]
                val g0 = history.valueAt(t, seg)
                val g1 = history.valueAt(t + HORIZON_MS, seg)
                if (g0.isFinite() && g1.isFinite() && history.continuous(t, t + HORIZON_MS, seg)) {
                    val insulinActed = insulinActed(doses, t, t + HORIZON_MS).toDouble()
                    val carbsAbsorbed = carbsAbsorbed(carbs, t, t + HORIZON_MS, absorptionGramsPerHour).toDouble()
                    if (insulinActed >= 0.15 || carbsAbsorbed >= 4.0) {
                        insulinX += insulinActed
                        carbX += carbsAbsorbed
                        y += (g1 - g0).toDouble()
                    }
                }
            }
            t += STEP_MS
        }
        if (y.size < MIN_SAMPLES) return Result(null, null, y.size)

        val insulinVar = variance(insulinX)
        val carbVar = variance(carbX)
        val coef = regress(insulinX, carbX, y) ?: return Result(null, null, y.size)
        val isf = if (insulinVar >= 0.04 && coef.insulin < -4.0) {
            roundToStep((-coef.insulin).toFloat(), 1f).coerceIn(
                PredictionModelProfile.INSULIN_SENSITIVITY_MIN,
                PredictionModelProfile.INSULIN_SENSITIVITY_MAX
            )
        } else {
            null
        }
        val carbEffect = coef.carbs
        val icr = if (isf != null && carbVar >= 8.0 && carbEffect > 0.4) {
            roundToStep((isf / carbEffect).toFloat(), PredictionModelProfile.CARB_RATIO_STEP)
                .coerceIn(PredictionModelProfile.CARB_RATIO_MIN, PredictionModelProfile.CARB_RATIO_MAX)
        } else {
            null
        }
        return Result(isf, icr, y.size)
    }

    private class Coef(val insulin: Double, val carbs: Double)

    /** y ≈ a·insulin + b·carbs + intercept, after centering. */
    private fun regress(insulin: List<Double>, carbs: List<Double>, y: List<Double>): Coef? {
        val n = y.size
        val yMean = y.sum() / n
        val iMean = insulin.sum() / n
        val cMean = carbs.sum() / n
        val a = Array(2) { DoubleArray(2) }
        val b = DoubleArray(2)
        for (r in 0 until n) {
            val x0 = insulin[r] - iMean
            val x1 = carbs[r] - cMean
            val yy = y[r] - yMean
            a[0][0] += x0 * x0
            a[0][1] += x0 * x1
            a[1][0] += x1 * x0
            a[1][1] += x1 * x1
            b[0] += x0 * yy
            b[1] += x1 * yy
        }
        a[0][0] += 1e-3
        a[1][1] += 1e-3
        val solved = AdaptiveGlucoseForecast.gaussianSolve(a, b)
        if (solved.any { !it.isFinite() }) return null
        return Coef(solved[0], solved[1])
    }

    private fun insulinActed(doses: List<IobDose>, t0: Long, t1: Long): Float {
        var sum = 0f
        for (dose in doses) {
            val delivered0 = delivered(dose, t0)
            val delivered1 = delivered(dose, t1)
            sum += dose.amountUnits * (delivered1 - delivered0).coerceAtLeast(0f)
        }
        return sum
    }

    private fun delivered(dose: IobDose, at: Long): Float {
        if (at < dose.timestampMillis) return 0f
        val remaining = JournalIobMath.remainingCurveFraction(dose.curvePoints, dose.timestampMillis, at)
        return (1f - remaining).coerceIn(0f, 1f)
    }

    private fun carbsAbsorbed(
        carbs: List<CarbEntry>,
        t0: Long,
        t1: Long,
        absorptionGramsPerHour: Float,
    ): Float {
        var sum = 0f
        for (entry in carbs) {
            val minutes = entry.absorptionMinutes
                ?: (entry.grams / absorptionGramsPerHour * 60f).coerceIn(30f, 360f)
            val p0 = progress(entry.timestampMillis, minutes, t0)
            val p1 = progress(entry.timestampMillis, minutes, t1)
            sum += entry.grams * (p1 - p0).coerceAtLeast(0f)
        }
        return sum
    }

    private fun progress(startMillis: Long, durationMinutes: Float, atMillis: Long): Float {
        if (atMillis <= startMillis) return 0f
        val elapsedMinutes = (atMillis - startMillis) / 60_000f
        return (elapsedMinutes / durationMinutes.coerceAtLeast(1f)).coerceIn(0f, 1f)
    }

    private fun variance(values: List<Double>): Double {
        if (values.size < 2) return 0.0
        val mean = values.sum() / values.size
        return values.sumOf { (it - mean) * (it - mean) } / values.size
    }

    private fun roundToStep(value: Float, step: Float): Float {
        if (!value.isFinite() || step <= 0f) return value
        return (value / step).roundToInt() * step
    }
}
