package com.zkcarl.zhitang.chart

/**
 * Pure viewport math shared by the dashboard chart and its preview strip.
 *
 * Kept free of Compose so the same rules can be unit-tested and later live in
 * `:core` without pulling UI into the model layer.
 */
object DashboardChartViewport {
    /** Width of the preview navigator's time window. */
    const val PREVIEW_WINDOW_DURATION_MS = 24L * 60L * 60L * 1000L
}

/**
 * Clamp a chart Y into the drawable band, respecting [edgeInset] when the band
 * has room and falling back to the full height when the inset collapses it.
 */
fun coerceChartYToDrawableRange(
    value: Float,
    chartHeight: Float,
    edgeInset: Float
): Float {
    val safeHeight = if (chartHeight.isFinite() && chartHeight > 0f) chartHeight else 0f
    val safeInset = if (edgeInset.isFinite() && edgeInset > 0f) edgeInset else 0f
    if (!value.isFinite()) return safeHeight / 2f

    val minY = safeInset
    val maxY = safeHeight - safeInset
    return if (maxY >= minY) {
        value.coerceIn(minY, maxY)
    } else {
        value.coerceIn(0f, safeHeight)
    }
}

/** First index whose timestamp is at or after [timestamp]; the points ascend in time. */
fun List<ChartPointModel>.firstIndexAtOrAfter(timestamp: Long): Int {
    var low = 0
    var high = size
    while (low < high) {
        val mid = (low + high) ushr 1
        if (this[mid].timestamp < timestamp) low = mid + 1 else high = mid
    }
    return low
}

/** First index whose timestamp is after [timestamp]; the points ascend in time. */
fun List<ChartPointModel>.firstIndexAfter(timestamp: Long): Int {
    var low = 0
    var high = size
    while (low < high) {
        val mid = (low + high) ushr 1
        if (this[mid].timestamp <= timestamp) low = mid + 1 else high = mid
    }
    return low
}

/** Preview strip center that puts [windowEndTime] at the strip's right edge. */
fun previewCenterTimeForWindowEnd(windowEndTime: Long): Long {
    return windowEndTime - DashboardChartViewport.PREVIEW_WINDOW_DURATION_MS / 2L
}

/**
 * Adjust the preview center so the main viewport stays inside the preview band.
 * When the viewport is already as wide as the preview, the centers coincide.
 */
fun previewCenterTimeContainingViewport(
    previewCenterTime: Long,
    viewportCenterTime: Long,
    visibleDuration: Long
): Long {
    val previewDuration = DashboardChartViewport.PREVIEW_WINDOW_DURATION_MS
    if (visibleDuration >= previewDuration) {
        return viewportCenterTime
    }

    val previewHalfDuration = previewDuration / 2L
    val previewStart = previewCenterTime - previewHalfDuration
    val previewEnd = previewCenterTime + previewHalfDuration
    val viewportStart = viewportCenterTime - visibleDuration / 2L
    val viewportEnd = viewportCenterTime + visibleDuration / 2L

    return when {
        viewportStart < previewStart -> viewportStart + previewHalfDuration
        viewportEnd > previewEnd -> viewportEnd - previewHalfDuration
        else -> previewCenterTime
    }
}
