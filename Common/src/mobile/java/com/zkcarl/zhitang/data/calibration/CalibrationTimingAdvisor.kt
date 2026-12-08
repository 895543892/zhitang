package com.zkcarl.zhitang.data.calibration

import kotlin.math.abs

/**
 * Advises whether the current window is suitable for fingerstick calibration.
 * Blocks recommendations during rapid post-meal swings.
 */
enum class CalibrationAdvice {
    SUITABLE,
    WAIT_STABILIZE,
    WAIT_POST_MEAL,
    WAIT_TREND,
}

data class CalibrationTimingVerdict(
    val advice: CalibrationAdvice,
    val titleZh: String,
    val detailZh: String,
    val allowPrompt: Boolean,
)

object CalibrationTimingAdvisor {
    private const val RAPID_MGDL_PER_MIN = 1.5f
    private const val UNSTABLE_RANGE_MGDL = 25f
    private const val POST_MEAL_GUARD_MS = 90L * 60L * 1000L

    fun verdict(
        nowMs: Long,
        recentMgdl: List<Pair<Long, Float>>,
        lastMealAtMs: Long?,
        rateMgdlPerMin: Float? = null,
    ): CalibrationTimingVerdict {
        if (lastMealAtMs != null && nowMs - lastMealAtMs in 0..POST_MEAL_GUARD_MS) {
            val remainMin = ((POST_MEAL_GUARD_MS - (nowMs - lastMealAtMs)) / 60_000L).coerceAtLeast(1)
            return CalibrationTimingVerdict(
                advice = CalibrationAdvice.WAIT_POST_MEAL,
                titleZh = "餐后波动期，暂不建议校准",
                detailZh = "距上一餐约还需等待 ${remainMin} 分钟，尖峰期校准容易把曲线带偏。",
                allowPrompt = false,
            )
        }
        val rate = rateMgdlPerMin ?: estimateRate(recentMgdl)
        if (rate != null && abs(rate) >= RAPID_MGDL_PER_MIN) {
            return CalibrationTimingVerdict(
                advice = CalibrationAdvice.WAIT_TREND,
                titleZh = "血糖变化过快",
                detailZh = "当前变化约 ${"%.1f".format(rate)} mg/dL·min，请等趋势走平后再校准。",
                allowPrompt = false,
            )
        }
        val window = recentMgdl.filter { nowMs - it.first <= 20L * 60L * 1000L }
        if (window.size >= 3) {
            val span = (window.maxOf { it.second } - window.minOf { it.second })
            if (span >= UNSTABLE_RANGE_MGDL) {
                return CalibrationTimingVerdict(
                    advice = CalibrationAdvice.WAIT_STABILIZE,
                    titleZh = "近20分钟波动较大",
                    detailZh = "振幅约 ${span.toInt()} mg/dL，平稳后再校准更可靠。",
                    allowPrompt = false,
                )
            }
        }
        return CalibrationTimingVerdict(
            advice = CalibrationAdvice.SUITABLE,
            titleZh = "当前适合校准",
            detailZh = "近期相对平稳，可用指血校准。",
            allowPrompt = true,
        )
    }

    private fun estimateRate(recent: List<Pair<Long, Float>>): Float? {
        if (recent.size < 2) return null
        val sorted = recent.sortedBy { it.first }
        val a = sorted[sorted.lastIndex - 1]
        val b = sorted.last()
        val dtMin = (b.first - a.first) / 60_000f
        if (dtMin < 0.5f) return null
        return (b.second - a.second) / dtMin
    }
}
