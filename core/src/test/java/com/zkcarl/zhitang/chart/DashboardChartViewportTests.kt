package com.zkcarl.zhitang.chart

import org.junit.Assert.assertEquals
import org.junit.Test

class DashboardChartViewportTests {
    @Test
    fun coerceChartYUsesInsetWhenThereIsRoom() {
        assertEquals(12f, coerceChartYToDrawableRange(12f, chartHeight = 100f, edgeInset = 6f), 0.001f)
        assertEquals(6f, coerceChartYToDrawableRange(-20f, chartHeight = 100f, edgeInset = 6f), 0.001f)
        assertEquals(94f, coerceChartYToDrawableRange(140f, chartHeight = 100f, edgeInset = 6f), 0.001f)
    }

    @Test
    fun coerceChartYHandlesCollapsedInsetRange() {
        val chartHeight = 1f
        val edgeInset = 19.5f
        assertEquals(1f, coerceChartYToDrawableRange(20f, chartHeight, edgeInset), 0.001f)
        assertEquals(0f, coerceChartYToDrawableRange(-20f, chartHeight, edgeInset), 0.001f)
        assertEquals(0.5f, coerceChartYToDrawableRange(Float.NaN, chartHeight, edgeInset), 0.001f)
    }

    @Test
    fun previewCenterAnchorsAtWindowEnd() {
        val windowEnd = 1_000_000_000L
        assertEquals(
            windowEnd,
            previewCenterTimeForWindowEnd(windowEnd) + DashboardChartViewport.PREVIEW_WINDOW_DURATION_MS / 2L
        )
    }

    @Test
    fun previewCenterKeepsViewportInsideBand() {
        val hour = 60L * 60L * 1000L
        val previewCenter = 12L * hour
        assertEquals(12L * hour, previewCenterTimeContainingViewport(previewCenter, 12L * hour, 6L * hour))
        assertEquals(14L * hour, previewCenterTimeContainingViewport(previewCenter, 23L * hour, 6L * hour))
        assertEquals(10L * hour, previewCenterTimeContainingViewport(previewCenter, 1L * hour, 6L * hour))
    }

    @Test
    fun indexBoundsMatchInclusiveWindow() {
        val points = listOf(10L, 20L, 20L, 30L, 40L, 40L, 40L, 50L, 60L)
            .map { ChartPointModel(it, 100f) }
        fun windowed(start: Long, end: Long): List<Long> {
            val from = points.firstIndexAtOrAfter(start)
            val to = points.firstIndexAfter(end)
            return (from until to).map { points[it].timestamp }
        }
        assertEquals(listOf(20L, 20L, 30L, 40L, 40L, 40L), windowed(20, 40))
        assertEquals(emptyList<Long>(), windowed(0, 100).let {
            windowed(61, 100)
        })
    }
}
