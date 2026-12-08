package com.zkcarl.zhitang.data.meal

import kotlin.math.abs
import kotlin.math.sqrt

/**
 * Predicted Meal Assist curve vs actual CGM overlay metrics for post-meal review.
 */
data class MealAssistComparePoint(
    val offsetMinutes: Int,
    val predictedMgdl: Float,
    val actualMgdl: Float?,
) {
    val deltaMgdl: Float? get() = actualMgdl?.let { it - predictedMgdl }
}

data class MealAssistCompareReport(
    val mealAtMs: Long,
    val kind: MealTemplateKind,
    val points: List<MealAssistComparePoint>,
    val meanAbsoluteErrorMgdl: Float?,
    val peakPredictedMgdl: Float?,
    val peakActualMgdl: Float?,
    val peakTimingErrorMinutes: Int?,
    /** Positive = actual rose more than predicted (possible under-bolus / under-estimated fat). */
    val lateRiseBiasMgdl: Float?,
) {
    val likelyCauseZh: String?
        get() {
            val mae = meanAbsoluteErrorMgdl ?: return null
            if (mae < 15f) return "预测与实测接近"
            val late = lateRiseBiasMgdl ?: 0f
            val peakErr = peakTimingErrorMinutes ?: 0
            return when {
                late > 25f -> "脂肪/蛋白后升可能低估（或 IC 偏大）"
                late < -25f -> "后升高估，或追加胰岛素偏多"
                peakErr > 40 -> "达峰偏晚，考虑高脂慢升模板"
                peakErr < -40 -> "达峰偏早，考虑快升碳水模板"
                else -> "偏差可能来自 IC / ISF 或吸收时长"
            }
        }
}

object MealAssistCompare {
    fun report(
        mealAtMs: Long,
        kind: MealTemplateKind,
        predicted: List<Pair<Int, Float>>,
        actualSamples: List<Pair<Long, Float>>,
        horizonMinutes: Int = 240,
        stepMinutes: Int = 15,
    ): MealAssistCompareReport {
        val points = (0..horizonMinutes step stepMinutes).map { minute ->
            val pred = predicted.minByOrNull { abs(it.first - minute) }?.second
                ?: predicted.lastOrNull()?.second
                ?: return@map null
            val at = mealAtMs + minute * 60_000L
            val actual = actualSamples
                .filter { abs(it.first - at) <= 12L * 60_000L }
                .minByOrNull { abs(it.first - at) }
                ?.second
            MealAssistComparePoint(minute, pred, actual)
        }.filterNotNull()

        val paired = points.mapNotNull { p -> p.actualMgdl?.let { p.predictedMgdl to it } }
        val mae = paired.takeIf { it.isNotEmpty() }
            ?.map { abs(it.second - it.first) }
            ?.average()
            ?.toFloat()

        val peakPred = points.maxByOrNull { it.predictedMgdl }
        val peakAct = points.mapNotNull { p -> p.actualMgdl?.let { p.offsetMinutes to it } }
            .maxByOrNull { it.second }
        val peakTiming = if (peakPred != null && peakAct != null) {
            peakAct.first - peakPred.offsetMinutes
        } else null

        val lateWindow = points.filter { it.offsetMinutes in 150..240 }
        val lateBias = lateWindow.mapNotNull { it.deltaMgdl }.takeIf { it.isNotEmpty() }?.average()?.toFloat()

        return MealAssistCompareReport(
            mealAtMs = mealAtMs,
            kind = kind,
            points = points,
            meanAbsoluteErrorMgdl = mae,
            peakPredictedMgdl = peakPred?.predictedMgdl,
            peakActualMgdl = peakAct?.second,
            peakTimingErrorMinutes = peakTiming,
            lateRiseBiasMgdl = lateBias,
        )
    }

    /**
     * Predicted mg/dL path from biphasic carbs + IC/ISF + insulin action.
     * Prefer [insulinCurvePoints] from the logged insulin type when available.
     */
    fun predictedPath(
        startMgdl: Float,
        plan: BiphasicAbsorption.Plan,
        carbRatio: Float,
        isfMgdl: Float,
        insulinUnits: Float,
        insulinPeakMinutes: Int = 75,
        insulinDurationMinutes: Int = 240,
        insulinCurvePoints: List<Pair<Int, Float>> = emptyList(),
        horizonMinutes: Int = 240,
        stepMinutes: Int = 15,
    ): List<Pair<Int, Float>> {
        val ratio = carbRatio.coerceAtLeast(1f)
        val isf = isfMgdl.coerceAtLeast(1f)
        return (0..horizonMinutes step stepMinutes).map { minute ->
            val absorbed = BiphasicAbsorption.absorbedGrams(plan, minute.toFloat())
            val carbRise = (absorbed / ratio) * isf
            val insulinFrac = if (insulinCurvePoints.size >= 2) {
                cumulativeCurveFraction(insulinCurvePoints, minute.toFloat())
            } else {
                insulinAction(minute, insulinPeakMinutes, insulinDurationMinutes)
            }
            val insulinDrop = insulinUnits.coerceAtLeast(0f) * isf * insulinFrac
            minute to (startMgdl + carbRise - insulinDrop).coerceIn(40f, 400f)
        }
    }

    private fun cumulativeCurveFraction(points: List<Pair<Int, Float>>, upToMinute: Float): Float {
        if (points.size < 2 || upToMinute <= 0f) return 0f
        val total = integrate(points, points.last().first.toFloat())
        if (total <= 0.0001f) return 0f
        return (integrate(points, upToMinute) / total).coerceIn(0f, 1f)
    }

    private fun integrate(points: List<Pair<Int, Float>>, upToMinute: Float): Float {
        if (points.size < 2 || upToMinute <= points.first().first) return 0f
        var area = 0f
        for (index in 0 until points.lastIndex) {
            val start = points[index]
            val end = points[index + 1]
            if (upToMinute <= start.first) break
            val segmentEndMinute = minOf(upToMinute, end.first.toFloat())
            val segmentWidth = segmentEndMinute - start.first
            if (segmentWidth <= 0f) continue
            val fullWidth = (end.first - start.first).coerceAtLeast(1).toFloat()
            val endFraction = ((segmentEndMinute - start.first) / fullWidth).coerceIn(0f, 1f)
            val segmentEndActivity = start.second + ((end.second - start.second) * endFraction)
            area += ((start.second + segmentEndActivity) * 0.5f) * segmentWidth
            if (upToMinute <= end.first) break
        }
        return area
    }

    private fun insulinAction(minute: Int, peak: Int, duration: Int): Float {
        if (minute <= 0 || duration <= 0) return 0f
        if (minute >= duration) return 1f
        val t = minute.toFloat() / duration
        val p = peak.toFloat() / duration.coerceAtLeast(1)
        // Asymmetric rise to peak then decay — approximate IA curve.
        return if (t <= p) {
            val x = (t / p.coerceAtLeast(0.05f)).coerceIn(0f, 1f)
            0.55f * x * x * (3f - 2f * x)
        } else {
            val x = ((t - p) / (1f - p).coerceAtLeast(0.05f)).coerceIn(0f, 1f)
            0.55f + 0.45f * (x * x * (3f - 2f * x))
        }
    }
}
