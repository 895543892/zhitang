package com.zkcarl.zhitang.data.journal

import com.zkcarl.zhitang.ui.GlucosePoint
import com.zkcarl.zhitang.ui.util.GlucoseFormatter
import kotlin.math.abs

/**
 * What happened to glucose in the two hours after a meal. Same window 三诺's post-meal
 * report uses; we only look at readings already on the phone, no photo or AI food guess.
 */
data class MealGlucoseReview(
    val mealAtMs: Long,
    val startMgdl: Float,
    val endMgdl: Float?,
    val peakMgdl: Float?,
    val windowComplete: Boolean,
) {
    val deltaMgdl: Float? get() = endMgdl?.minus(startMgdl)

    fun signedDelta(isMmol: Boolean): String? {
        val delta = deltaMgdl ?: return null
        val number = GlucoseFormatter.formatFromMgDl(abs(delta), isMmol)
        val unit = if (isMmol) "mmol/L" else "mg/dL"
        val sign = if (delta >= 0f) "+" else "−"
        return "$sign$number $unit"
    }

    fun peakLabel(isMmol: Boolean): String? {
        val peak = peakMgdl ?: return null
        val number = GlucoseFormatter.formatFromMgDl(peak, isMmol)
        val unit = if (isMmol) "mmol/L" else "mg/dL"
        return "$number $unit"
    }

    fun startLabel(isMmol: Boolean): String {
        val number = GlucoseFormatter.formatFromMgDl(startMgdl, isMmol)
        val unit = if (isMmol) "mmol/L" else "mg/dL"
        return "$number $unit"
    }

    companion object {
        const val WINDOW_MS = 2L * 60L * 60L * 1000L
        const val SAMPLE_SLACK_MS = 12L * 60L * 1000L

        fun of(
            mealAtMs: Long,
            samples: List<Pair<Long, Float>>,
            nowMs: Long,
        ): MealGlucoseReview? {
            if (samples.isEmpty()) return null
            val start = nearest(samples, mealAtMs, SAMPLE_SLACK_MS) ?: return null
            val endAt = mealAtMs + WINDOW_MS
            val window = samples.filter { it.first in mealAtMs..endAt }
            val peak = window.maxByOrNull { it.second }
            val complete = nowMs >= endAt
            val end = if (complete) nearest(samples, endAt, SAMPLE_SLACK_MS) else null
            return MealGlucoseReview(
                mealAtMs = mealAtMs,
                startMgdl = start.second,
                endMgdl = end?.second,
                peakMgdl = peak?.second,
                windowComplete = complete,
            )
        }

        fun fromHistory(
            mealAtMs: Long,
            history: List<GlucosePoint>,
            isMmol: Boolean,
            nowMs: Long,
        ): MealGlucoseReview? {
            if (history.isEmpty()) return null
            val samples = history.mapNotNull { point ->
                val display = point.value
                if (!display.isFinite() || display <= 0f) return@mapNotNull null
                val mgdl = if (isMmol) GlucoseFormatter.mmolToMg(display) else display
                point.timestamp to mgdl
            }
            return of(mealAtMs, samples, nowMs)
        }

        private fun nearest(
            samples: List<Pair<Long, Float>>,
            atMs: Long,
            slackMs: Long,
        ): Pair<Long, Float>? {
            return samples
                .filter { abs(it.first - atMs) <= slackMs }
                .minByOrNull { abs(it.first - atMs) }
        }
    }
}
