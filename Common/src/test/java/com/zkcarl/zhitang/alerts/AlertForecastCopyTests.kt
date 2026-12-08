package com.zkcarl.zhitang.alerts

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AlertForecastCopyTests {
    @Test
    fun forecastMessageKeepsPossibleWordingAndArrival() {
        assertEquals("可能偏低 · 约 20 分钟后", AlertForecastCopy.message("可能偏低", "约 20 分钟后"))
        assertEquals("可能偏高 · 约 15 分钟后", AlertForecastCopy.message("可能偏高", "约 15 分钟后"))
    }

    @Test
    fun onlyForecastTypesUseArrivalCopy() {
        assertTrue(AlertForecastCopy.isForecast(AlertType.PRE_LOW))
        assertTrue(AlertForecastCopy.isForecast(AlertType.PRE_HIGH))
        assertFalse(AlertForecastCopy.isForecast(AlertType.LOW))
        assertFalse(AlertForecastCopy.isForecast(null))
    }

    @Test
    fun forecastMinutesFollowTheAlertLookAhead() {
        assertEquals(20, AlertForecastCopy.minutes(null))
        assertEquals(
            15,
            AlertForecastCopy.minutes(AlertConfig(type = AlertType.PRE_LOW, forecastMinutes = 15))
        )
    }
}
