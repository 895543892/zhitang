package com.zkcarl.zhitang.ui

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import com.zkcarl.zhitang.SensorIdentity

/** Role changes do not change the user's time window. Resume follow on a new timeline point. */
internal class ChartAutoFollowState {
    private var sensorId: String? = null
    private var handoffTimestamp: Long? = null

    fun observe(currentSensorId: String?, latestTimestamp: Long): Boolean {
        if (!sensorId.isNullOrBlank() && !currentSensorId.isNullOrBlank() &&
            !SensorIdentity.matches(sensorId, currentSensorId)) handoffTimestamp = latestTimestamp
        sensorId = currentSensorId
        if (handoffTimestamp?.let { latestTimestamp > it } == true) handoffTimestamp = null
        return canFollow(latestTimestamp)
    }

    fun canFollow(latestTimestamp: Long): Boolean = handoffTimestamp?.let { latestTimestamp > it } ?: true
}

internal fun chartTimeAtProgress(from: Long, to: Long, progress: Float): Long =
    from + ((to - from).toDouble() * progress.coerceIn(0f, 1f).toDouble()).toLong()

/** Interpolate a zoom so the visible window edges travel together, not in two steps. */
internal fun chartDurationAtProgress(from: Long, to: Long, progress: Float): Long =
    chartTimeAtProgress(from, to, progress).coerceAtLeast(1L)

internal data class ChartViewportFrame(
    val centerTime: Long,
    val duration: Long,
)

/**
 * Morph one viewport into another by moving the start and end edges on the same
 * progress. Changing duration first and recentering afterwards makes the curve
 * jump, then stretch.
 */
internal fun chartViewportAtProgress(
    fromCenter: Long,
    fromDuration: Long,
    toCenter: Long,
    toDuration: Long,
    progress: Float,
): ChartViewportFrame {
    val fromStart = fromCenter - fromDuration / 2L
    val fromEnd = fromCenter + fromDuration / 2L
    val toStart = toCenter - toDuration / 2L
    val toEnd = toCenter + toDuration / 2L
    val start = chartTimeAtProgress(fromStart, toStart, progress)
    val end = chartTimeAtProgress(fromEnd, toEnd, progress)
    val duration = (end - start).coerceAtLeast(1L)
    return ChartViewportFrame(centerTime = start + duration / 2L, duration = duration)
}

internal suspend fun animateChartTime(
    from: Long,
    to: Long,
    stiffness: Float = Spring.StiffnessMediumLow,
    onFrame: (Long) -> Unit,
) {
    Animatable(0f).animateTo(
        1f,
        spring(
            dampingRatio = Spring.DampingRatioNoBouncy,
            stiffness = stiffness,
        ),
    ) { onFrame(chartTimeAtProgress(from, to, value)) }
}

internal suspend fun animateChartViewport(
    fromCenter: Long,
    fromDuration: Long,
    toCenter: Long,
    toDuration: Long,
    onFrame: (ChartViewportFrame) -> Unit,
) {
    Animatable(0f).animateTo(
        1f,
        spring(
            dampingRatio = Spring.DampingRatioNoBouncy,
            stiffness = Spring.StiffnessMedium,
        ),
    ) {
        onFrame(
            chartViewportAtProgress(
                fromCenter = fromCenter,
                fromDuration = fromDuration,
                toCenter = toCenter,
                toDuration = toDuration,
                progress = value,
            ),
        )
    }
}
