package com.zkcarl.zhitang.ui

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DashboardChartExpandAnchorTests {

    @Test
    fun chartAloneAtTopIsExpandAnchor() {
        assertTrue(
            isDashboardChartExpandAnchor(
                firstVisibleItemIndex = 0,
                firstVisibleItemScrollOffset = 0,
                chartItemIndex = 0,
            )
        )
    }

    @Test
    fun bannersAtAbsoluteTopStillCountAsExpandAnchor() {
        assertTrue(
            isDashboardChartExpandAnchor(
                firstVisibleItemIndex = 0,
                firstVisibleItemScrollOffset = 0,
                chartItemIndex = 2,
            )
        )
    }

    @Test
    fun chartFlushAtViewportTopAfterScrollingBannersAwayIsExpandAnchor() {
        assertTrue(
            isDashboardChartExpandAnchor(
                firstVisibleItemIndex = 2,
                firstVisibleItemScrollOffset = 0,
                chartItemIndex = 2,
            )
        )
    }

    @Test
    fun partialBannerScrollIsNotExpandAnchor() {
        assertFalse(
            isDashboardChartExpandAnchor(
                firstVisibleItemIndex = 0,
                firstVisibleItemScrollOffset = 12,
                chartItemIndex = 2,
            )
        )
    }

    @Test
    fun chartScrolledUpWithinViewportIsNotExpandAnchor() {
        assertFalse(
            isDashboardChartExpandAnchor(
                firstVisibleItemIndex = 2,
                firstVisibleItemScrollOffset = 8,
                chartItemIndex = 2,
            )
        )
    }

    @Test
    fun contentBelowChartIsNotExpandAnchor() {
        assertFalse(
            isDashboardChartExpandAnchor(
                firstVisibleItemIndex = 3,
                firstVisibleItemScrollOffset = 0,
                chartItemIndex = 2,
            )
        )
    }
}
