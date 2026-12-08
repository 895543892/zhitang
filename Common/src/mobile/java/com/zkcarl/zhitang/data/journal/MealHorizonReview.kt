package com.zkcarl.zhitang.data.journal

import com.zkcarl.zhitang.ui.GlucosePoint
import com.zkcarl.zhitang.ui.util.GlucoseFormatter
import kotlin.math.abs

/**
 * Structured post-meal review at 2h / 3h / 4h with late-rise detection.
 */
data class MealHorizonSnapshot(
    val hours: Int,
    val glucoseMgdl: Float?,
    val complete: Boolean,
)

data class MealHorizonReview(
    val mealAtMs: Long,
    val startMgdl: Float,
    val peakMgdl: Float?,
    val peakAtMs: Long?,
    val snapshots: List<MealHorizonSnapshot>,
    val tirPercent: Float?,
    val lateRise: Boolean,
    val iobResidualHint: String? = null,
) {
    val peakMinutes: Int?
        get() = peakAtMs?.let { ((it - mealAtMs) / 60_000L).toInt().coerceAtLeast(0) }

    fun glucoseAtHours(hours: Int): Float? =
        snapshots.firstOrNull { it.hours == hours }?.glucoseMgdl

    companion object {
        private val HORIZONS = listOf(2, 3, 4)
        private const val SAMPLE_SLACK_MS = 12L * 60L * 1000L
        private const val TARGET_LOW = 70f
        private const val TARGET_HIGH = 180f
        /** Snacks this small rarely produce a meaningful late-rise signal. */
        private const val MIN_CARBS_FOR_LATE_RISE_G = 15f

        fun of(
            mealAtMs: Long,
            samples: List<Pair<Long, Float>>,
            nowMs: Long,
            carbsGrams: Float? = null,
        ): MealHorizonReview? {
            if (samples.isEmpty()) return null
            val start = nearest(samples, mealAtMs, SAMPLE_SLACK_MS) ?: return null
            val endAt = mealAtMs + 4L * 60L * 60L * 1000L
            val window = samples.filter { it.first in mealAtMs..endAt }
            val peak = window.maxByOrNull { it.second }
            val snapshots = HORIZONS.map { hours ->
                val at = mealAtMs + hours * 60L * 60L * 1000L
                val complete = nowMs >= at
                val value = if (complete) nearest(samples, at, SAMPLE_SLACK_MS)?.second else null
                MealHorizonSnapshot(hours, value, complete)
            }
            val tir = if (window.isNotEmpty()) {
                100f * window.count { it.second in TARGET_LOW..TARGET_HIGH } / window.size
            } else null
            val at3 = snapshots.firstOrNull { it.hours == 3 }?.glucoseMgdl
            val at4 = snapshots.firstOrNull { it.hours == 4 }?.glucoseMgdl
            val at2 = snapshots.firstOrNull { it.hours == 2 }?.glucoseMgdl
            val carbsOk = carbsGrams == null || carbsGrams >= MIN_CARBS_FOR_LATE_RISE_G
            val lateRise = carbsOk && when {
                at4 != null && at2 != null -> at4 - at2 >= 25f
                at3 != null && at2 != null -> at3 - at2 >= 20f
                else -> false
            }
            return MealHorizonReview(
                mealAtMs = mealAtMs,
                startMgdl = start.second,
                peakMgdl = peak?.second,
                peakAtMs = peak?.first,
                snapshots = snapshots,
                tirPercent = tir,
                lateRise = lateRise,
            )
        }

        /**
         * @param historyInDisplayUnit when true, [GlucosePoint.value] is already in the
         * unit implied by [isMmol] (journal / chart). Stats readings are mg/dL — pass false.
         */
        fun fromHistory(
            mealAtMs: Long,
            history: List<GlucosePoint>,
            isMmol: Boolean,
            nowMs: Long,
            historyInDisplayUnit: Boolean = true,
            carbsGrams: Float? = null,
        ): MealHorizonReview? {
            if (history.isEmpty()) return null
            val samples = history.mapNotNull { point ->
                val display = point.value
                if (!display.isFinite() || display <= 0f) return@mapNotNull null
                val mgdl = when {
                    !historyInDisplayUnit -> display
                    isMmol -> GlucoseFormatter.mmolToMg(display)
                    else -> display
                }
                point.timestamp to mgdl
            }
            return of(mealAtMs, samples, nowMs, carbsGrams = carbsGrams)
        }

        private fun nearest(
            samples: List<Pair<Long, Float>>,
            atMs: Long,
            slackMs: Long,
        ): Pair<Long, Float>? = samples
            .filter { abs(it.first - atMs) <= slackMs }
            .minByOrNull { abs(it.first - atMs) }
    }
}

/** Aggregate late-rise rate by meal tag / template for period reports. */
data class MealTypePeriodStat(
    val labelZh: String,
    val mealCount: Int,
    val lateRiseCount: Int,
    val meanPeakMgdl: Float?,
    val meanTirPercent: Float?,
) {
    val lateRisePercent: Float
        get() = if (mealCount == 0) 0f else 100f * lateRiseCount / mealCount
}
