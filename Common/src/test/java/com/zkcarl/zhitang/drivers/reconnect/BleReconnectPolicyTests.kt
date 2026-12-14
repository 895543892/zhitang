package com.zkcarl.zhitang.drivers.reconnect

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BleReconnectPolicyTests {
    @Test
    fun shortDelaysSkipExactAlarm() {
        assertFalse(BleReconnectPolicy.shouldScheduleExactAlarm(1_500L))
        assertFalse(BleReconnectPolicy.shouldScheduleExactAlarm(9_999L))
        assertTrue(BleReconnectPolicy.shouldScheduleExactAlarm(10_000L))
    }

    @Test
    fun backoffStaysFlatThenDoubles() {
        assertEquals(3_000L, BleReconnectPolicy.backoffDelayMs(0))
        assertEquals(3_000L, BleReconnectPolicy.backoffDelayMs(1))
        assertEquals(6_000L, BleReconnectPolicy.backoffDelayMs(2))
        assertEquals(12_000L, BleReconnectPolicy.backoffDelayMs(3))
        assertEquals(30_000L, BleReconnectPolicy.backoffDelayMs(20))
    }
}
