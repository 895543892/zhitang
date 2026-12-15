package com.zkcarl.zhitang.drivers.gatt

import org.junit.Assert.assertEquals
import org.junit.Test

class BleGattTimeoutBackoffTests {
    @Test
    fun firstTimeoutYieldsZeroFloor() {
        val backoff = BleGattTimeoutBackoff(baseMs = 30_000L, maxMs = 300_000L, streakResetMs = 1_800_000L)
        assertEquals(0L, backoff.nextFloorMs(1_000L))
    }

    @Test
    fun streakDoublesUntilCap() {
        val backoff = BleGattTimeoutBackoff(baseMs = 30_000L, maxMs = 120_000L, streakResetMs = 1_800_000L)
        assertEquals(0L, backoff.nextFloorMs(1_000L))
        assertEquals(30_000L, backoff.nextFloorMs(2_000L))
        assertEquals(60_000L, backoff.nextFloorMs(3_000L))
        assertEquals(120_000L, backoff.nextFloorMs(4_000L))
        assertEquals(120_000L, backoff.nextFloorMs(5_000L))
    }

    @Test
    fun longGapResetsStreak() {
        val backoff = BleGattTimeoutBackoff(baseMs = 30_000L, maxMs = 300_000L, streakResetMs = 100_000L)
        assertEquals(0L, backoff.nextFloorMs(1_000L))
        assertEquals(30_000L, backoff.nextFloorMs(2_000L))
        assertEquals(0L, backoff.nextFloorMs(200_000L))
    }
}
