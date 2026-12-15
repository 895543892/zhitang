package com.zkcarl.zhitang.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.zkcarl.zhitang.GlucoseRangeColors
import com.zkcarl.zhitang.ui.theme.AppRadii

/** Band edges soften over this fraction of the preview strip's height. */
private const val PREVIEW_BAND_FADE_FRACTION = 0.025f

@Composable
internal fun PreviewWindowNavigator(
    modifier: Modifier = Modifier,
    renderData: List<GlucosePoint>,
    chartModel: com.zkcarl.zhitang.chart.HistoryChartModel,
    previewCenterTime: Long,
    viewMode: Int,
    rangeThresholds: ChartRangeThresholds,
    rangePalette: ChartRangePalette,
    isMmol: Boolean,
    currentCenterTime: Long,
    currentVisibleDuration: Long
) {
    val previewDuration = PREVIEW_WINDOW_DURATION_MS
    val previewHalfDuration = previewDuration / 2
    val previewStart = previewCenterTime - previewHalfDuration
    val previewEnd = previewCenterTime + previewHalfDuration
    val secondaryLineColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.55f)
    val isDark = com.zkcarl.zhitang.ui.isAppInDarkTheme()
    val paletteRevision = GlucosePaletteState.revision
    val targetBandColor = remember(isDark, paletteRevision) {
        Color(GlucoseRangeColors.targetBackground(isDark)).copy(alpha = if (isDark) 0.08f else 0.12f)
    }
    val windowFillColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.11f)
    val windowStrokeColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.65f)
    val surfaceColor = MaterialTheme.colorScheme.surfaceContainerLowest.copy(alpha = 0.98f)
    val minimumWindowWidthPx = with(LocalDensity.current) { 12.dp.toPx() }
    val isRawMode = viewMode == 1 || viewMode == 3
    val previewPath = remember { Path() }
    val previewRun = remember { ChartLineRun() }

    // The main-line value is the model's, resolved once; nothing here derives.
    fun activeValue(index: Int): Float {
        val renderPoint = renderData[index]
        return chartModel.primary?.valueAt(renderPoint.timestamp)
            ?: if (isRawMode) renderPoint.rawValue else renderPoint.value
    }

    fun windowBoundsPx(width: Float): Pair<Float, Float> {
        val safeWidth = width.coerceAtLeast(1f)
        val windowStartTime = currentCenterTime - currentVisibleDuration / 2
        val windowEndTime = currentCenterTime + currentVisibleDuration / 2
        val left = (((windowStartTime - previewStart).toFloat() / previewDuration.toFloat()) * safeWidth).coerceIn(0f, safeWidth)
        val right = (((windowEndTime - previewStart).toFloat() / previewDuration.toFloat()) * safeWidth).coerceIn(0f, safeWidth)
        return left to maxOf(right, left + minimumWindowWidthPx)
    }

    Surface(
        modifier = modifier.zIndex(2f),
        shape = RoundedCornerShape(AppRadii.card),
        color = surfaceColor,
        tonalElevation = 2.dp,
        shadowElevation = 0.dp
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(PreviewWindowHeight)
        ) {
            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp, vertical = 8.dp)
            ) {
                if (renderData.isEmpty()) return@Canvas

                val startIdx = renderData.binarySearchBy(previewStart) { it.timestamp }
                    .let { if (it < 0) -it - 2 else it }
                    .coerceIn(0, renderData.lastIndex)
                val endExclusive = renderData.binarySearchBy(previewEnd) { it.timestamp }
                    .let { if (it < 0) -it else it + 1 }
                    .coerceIn(startIdx + 1, renderData.size)

                var minValue = rangeThresholds.low
                var maxValue = rangeThresholds.high
                for (index in startIdx until endExclusive) {
                    val value = activeValue(index)
                    if (value.isFinite() && value > 0.1f) {
                        minValue = minOf(minValue, value)
                        maxValue = maxOf(maxValue, value)
                    }
                }
                if (maxValue <= minValue) {
                    val fallbackMax = if (isMmol) 14f else 252f
                    minValue = 0f
                    maxValue = fallbackMax
                } else {
                    val padding = maxOf((maxValue - minValue) * 0.18f, if (isMmol) 0.5f else 9f)
                    minValue = (minValue - padding).coerceAtLeast(0f)
                    maxValue += padding
                }

                val yRange = (maxValue - minValue).coerceAtLeast(0.1f)
                val widthPx = size.width
                val heightPx = size.height
                fun timeToX(timestamp: Long): Float =
                    ((timestamp - previewStart).toFloat() / previewDuration.toFloat()) * widthPx
                fun valueToY(value: Float): Float =
                    heightPx - (((value - minValue) / yRange) * heightPx)

                // Same band geometry as the main chart, so the preview reads as a
                // miniature of the trace above it instead of a flat primary line.
                val previewFadePx = (heightPx * PREVIEW_BAND_FADE_FRACTION)
                    .coerceIn(1f, GlucoseChartBands.DEFAULT_FADE_PX)
                val rangeStops = GlucoseChartBands.verticalStops(
                    veryHigh = rangePalette.veryHigh,
                    high = rangePalette.high,
                    inRange = rangePalette.inRange,
                    low = rangePalette.low,
                    veryLow = rangePalette.veryLow,
                    yVeryHigh = valueToY(rangeThresholds.veryHigh),
                    yHigh = valueToY(rangeThresholds.high),
                    yLow = valueToY(rangeThresholds.low),
                    yVeryLow = valueToY(rangeThresholds.veryLow),
                    chartHeightPx = heightPx,
                    fadePx = previewFadePx
                )
                val rangeBrush = Brush.verticalGradient(
                    *rangeStops.toTypedArray(),
                    startY = 0f,
                    endY = heightPx
                )

                val bandTop = valueToY(rangeThresholds.high).coerceIn(0f, heightPx)
                val bandBottom = valueToY(rangeThresholds.low).coerceIn(0f, heightPx)
                drawRoundRect(
                    color = targetBandColor,
                    topLeft = Offset(0f, minOf(bandTop, bandBottom)),
                    size = Size(widthPx, kotlin.math.abs(bandBottom - bandTop)),
                    cornerRadius = CornerRadius(10f, 10f)
                )

                previewPath.rewind()
                previewRun.reset()
                var started = false
                var lastTimestamp = 0L
                var lastSensorSerial: String? = null
                val gapThreshold = ChartGap.THRESHOLD_MS
                for (index in startIdx until endExclusive) {
                    val value = activeValue(index)
                    if (!value.isFinite() || value < 0.1f) {
                        continue
                    }
                    val timestamp = renderData[index].timestamp
                    val sensorSerial = renderData[index].sensorSerial
                    val x = timeToX(timestamp)
                    val y = valueToY(value).coerceIn(-64f, heightPx + 64f)
                    val sensorChanged = started &&
                        lastSensorSerial != null &&
                        sensorSerial != null &&
                        sensorSerial != lastSensorSerial
                    if (!started || (timestamp - lastTimestamp) > gapThreshold || sensorChanged) {
                        previewPath.moveTo(x, y)
                        previewRun.begin(x, y)
                        started = true
                    } else {
                        previewPath.lineTo(x, y)
                        previewRun.extend()
                    }
                    lastTimestamp = timestamp
                    lastSensorSerial = sensorSerial
                }
                previewRun.flush()
                val previewStroke = 2.5.dp.toPx()
                drawPath(
                    path = previewPath,
                    brush = rangeBrush,
                    style = Stroke(width = previewStroke, cap = StrokeCap.Round, join = StrokeJoin.Round)
                )
                previewRun.isolatedPoints.forEach { point ->
                    drawCircle(brush = rangeBrush, radius = previewStroke / 2f, center = point)
                }

                val currentStart = currentCenterTime - currentVisibleDuration / 2
                val currentEnd = currentCenterTime + currentVisibleDuration / 2
                val windowStartX = timeToX(currentStart).coerceIn(0f, widthPx)
                val windowEndX = timeToX(currentEnd).coerceIn(0f, widthPx)
                val windowWidth = (windowEndX - windowStartX).coerceAtLeast(12.dp.toPx())

                drawRoundRect(
                    color = windowFillColor,
                    topLeft = Offset(windowStartX, 0f),
                    size = Size(windowWidth, heightPx),
                    cornerRadius = CornerRadius(12f, 12f)
                )
                drawRoundRect(
                    color = windowStrokeColor,
                    topLeft = Offset(windowStartX, 0f),
                    size = Size(windowWidth, heightPx),
                    cornerRadius = CornerRadius(12f, 12f),
                    style = Stroke(width = 2.dp.toPx())
                )

                val leftHandleX = windowStartX + 1.dp.toPx()
                val rightHandleX = windowStartX + windowWidth - 1.dp.toPx()
                drawLine(
                    color = secondaryLineColor,
                    start = Offset(leftHandleX, 10.dp.toPx()),
                    end = Offset(leftHandleX, heightPx - 10.dp.toPx()),
                    strokeWidth = 1.dp.toPx(),
                    cap = StrokeCap.Round
                )
                drawLine(
                    color = secondaryLineColor,
                    start = Offset(rightHandleX, 10.dp.toPx()),
                    end = Offset(rightHandleX, heightPx - 10.dp.toPx()),
                    strokeWidth = 1.dp.toPx(),
                    cap = StrokeCap.Round
                )
            }
        }
    }
}
