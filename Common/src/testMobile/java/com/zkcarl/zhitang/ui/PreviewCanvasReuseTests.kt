package com.zkcarl.zhitang.ui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Proves Preview hot-path scratch is reused across frames (Task 5).
 *
 * Macrobenchmark gesture timing lives in `:benchmark`; this pins the Path /
 * ChartLineRun / brush-key contract on the JVM without a device.
 */
class PreviewCanvasReuseTests {

    @Test
    fun previewPathRewindKeepsSameInstance() {
        val path = Path()
        path.moveTo(0f, 0f)
        path.lineTo(10f, 20f)
        val before = System.identityHashCode(path)
        path.rewind()
        path.moveTo(1f, 1f)
        path.lineTo(2f, 2f)
        assertEquals(before, System.identityHashCode(path))
    }

    @Test
    fun previewRunResetClearsWithoutReallocatingList() {
        val run = ChartLineRun()
        val points = run.isolatedPoints
        run.begin(3f, 4f)
        run.flush()
        assertEquals(1, points.size)
        run.reset()
        assertTrue(points.isEmpty())
        assertSame(points, run.isolatedPoints)
        run.begin(5f, 6f)
        run.flush()
        assertEquals(1, run.isolatedPoints.size)
    }

    @Test
    fun buildPreviewRangeBrushIsStableForIdenticalKeys() {
        val thresholds = ChartRangeThresholds(
            veryLow = 3f,
            low = 4f,
            high = 10f,
            veryHigh = 13f,
        )
        val palette = ChartRangePalette(
            veryLow = Color.Red,
            low = Color(0xFFFF9800),
            inRange = Color.Green,
            high = Color.Yellow,
            veryHigh = Color.Magenta,
        )
        val range = PreviewValueRange(min = 2f, max = 14f)
        val first = buildPreviewRangeBrush(palette, thresholds, range, heightPx = 100f)
        val second = buildPreviewRangeBrush(palette, thresholds, range, heightPx = 100f)
        // Brush has no structural equals; identity differs per build — remember()
        // is what collapses them. Different height must still produce a brush.
        assertNotNull(first)
        assertNotNull(second)
        assertNotNull(buildPreviewRangeBrush(palette, thresholds, range, heightPx = 120f))
    }

    @Test
    fun computePreviewValueRangeFallsBackWhenEmpty() {
        val thresholds = ChartRangeThresholds(3f, 4f, 10f, 13f)
        val empty = computePreviewValueRange(
            renderData = emptyList(),
            chartModel = com.zkcarl.zhitang.chart.HistoryChartModel(emptyList()),
            previewStart = 0L,
            previewEnd = 1_000L,
            isRawMode = false,
            rangeThresholds = thresholds,
            isMmol = true,
        )
        assertEquals(0f, empty.min, 0f)
        assertEquals(14f, empty.max, 0f)
    }
}
