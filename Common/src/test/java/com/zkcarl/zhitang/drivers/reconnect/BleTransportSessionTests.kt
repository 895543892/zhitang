package com.zkcarl.zhitang.drivers.reconnect

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BleTransportSessionTests {
    @Test
    fun ageSinceUsesElapsedDelta() {
        assertEquals(Long.MAX_VALUE, BleTransportSession.ageSince(0L, 1000L))
        assertEquals(500L, BleTransportSession.ageSince(1_000L, 1_500L))
        assertEquals(0L, BleTransportSession.ageSince(2_000L, 1_500L))
    }

    @Test
    fun staleWhenAgeExceedsTimeout() {
        assertFalse(BleTransportSession.isStale(1_000L, 5_000L, 3_000L))
        assertFalse(BleTransportSession.isStale(1_000L, 5_000L, 6_000L))
        assertTrue(BleTransportSession.isStale(1_000L, 5_000L, 6_001L))
        assertFalse(BleTransportSession.isStale(0L, 0L, 10_000L))
        assertTrue(BleTransportSession.isStale(0L, 1L, 10_000L))
    }
}
