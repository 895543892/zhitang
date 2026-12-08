package com.zkcarl.zhitang

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class DegradedStateBusTests {
    @Before
    fun reset() {
        DegradedStateBus.clear()
    }

    @Test
    fun bleDownWinsOverLaterStaleTick() {
        DegradedStateBus.publishBleDown("SENSOR", 1_000L, "Loss of signal")
        DegradedStateBus.publishReadingStale(1_000L, nowMillis = 1_000L + 10 * 60_000L)
        assertTrue(DegradedStateBus.current() is DegradedState.BleDown)
    }

    @Test
    fun clearReturnsOk() {
        DegradedStateBus.publishReadingStale(1_000L, nowMillis = 2_000L)
        DegradedStateBus.clear()
        assertEquals(DegradedState.Ok, DegradedStateBus.current())
    }

    @Test
    fun readingStaleCarriesAge() {
        DegradedStateBus.publishReadingStale(1_000L, nowMillis = 1_000L + 5 * 60_000L)
        val state = DegradedStateBus.current() as DegradedState.ReadingStale
        assertEquals(1_000L, state.lastReadingMillis)
        assertEquals(5 * 60_000L, state.ageMillis)
    }
}
