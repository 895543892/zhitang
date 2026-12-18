package com.zkcarl.zhitang.hyperos

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class HyperOsIslandCapabilityTests {
    @Test
    fun xiaomi_withShizuku_usesFocusBypass() {
        val snap = HyperOsIslandCapability.Snapshot(
            xiaomiDevice = true,
            focusProtocol = 3,
            islandFeature = true,
            canPostPromoted = true,
            shizukuReady = true,
            apiLevel = 36,
        )
        assertEquals(HyperOsIslandCapability.Mode.SHIZUKU_BYPASS, snap.mode)
    }

    @Test
    fun xiaomi_withoutShizuku_doesNotUseAosp() {
        val snap = HyperOsIslandCapability.Snapshot(
            xiaomiDevice = true,
            focusProtocol = 3,
            islandFeature = true,
            canPostPromoted = true,
            shizukuReady = false,
            apiLevel = 36,
        )
        assertEquals(HyperOsIslandCapability.Mode.NOTIFICATION_ONLY, snap.mode)
        assertTrue(snap.aospPromotedReady)
    }

    @Test
    fun preOs4_usesShizukuBypass() {
        val snap = HyperOsIslandCapability.Snapshot(
            xiaomiDevice = true,
            focusProtocol = 3,
            islandFeature = true,
            canPostPromoted = false,
            shizukuReady = true,
            apiLevel = 34,
        )
        assertEquals(HyperOsIslandCapability.Mode.SHIZUKU_BYPASS, snap.mode)
    }

    @Test
    fun nonXiaomi_notificationOnly() {
        val snap = HyperOsIslandCapability.Snapshot(
            xiaomiDevice = false,
            focusProtocol = 0,
            islandFeature = false,
            canPostPromoted = false,
            shizukuReady = true,
            apiLevel = 36,
        )
        assertFalse(snap.supportsIsland)
        assertEquals(HyperOsIslandCapability.Mode.NOTIFICATION_ONLY, snap.mode)
    }
}
