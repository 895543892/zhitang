package com.zkcarl.zhitang.hyperos

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class HyperOsIslandCapabilityTests {
    @Test
    fun mode_directWhenCanShowFocus() {
        val snap = HyperOsIslandCapability.Snapshot(
            xiaomiDevice = true,
            focusProtocol = 3,
            islandFeature = true,
            canShowFocus = true,
            shizukuReady = false,
        )
        assertTrue(snap.supportsIsland)
        assertEquals(HyperOsIslandCapability.Mode.DIRECT_FOCUS, snap.mode)
    }

    @Test
    fun mode_shizukuWhenBlockedButReady() {
        val snap = HyperOsIslandCapability.Snapshot(
            xiaomiDevice = true,
            focusProtocol = 3,
            islandFeature = false,
            canShowFocus = false,
            shizukuReady = true,
        )
        assertTrue(snap.supportsIsland)
        assertEquals(HyperOsIslandCapability.Mode.SHIZUKU_BYPASS, snap.mode)
    }

    @Test
    fun mode_notificationOnlyWithoutIslandOrShizuku() {
        val noIsland = HyperOsIslandCapability.Snapshot(
            xiaomiDevice = false,
            focusProtocol = 0,
            islandFeature = false,
            canShowFocus = false,
            shizukuReady = true,
        )
        assertFalse(noIsland.supportsIsland)
        assertEquals(HyperOsIslandCapability.Mode.NOTIFICATION_ONLY, noIsland.mode)

        val cnNoShizuku = HyperOsIslandCapability.Snapshot(
            xiaomiDevice = true,
            focusProtocol = 3,
            islandFeature = true,
            canShowFocus = false,
            shizukuReady = false,
        )
        assertEquals(HyperOsIslandCapability.Mode.NOTIFICATION_ONLY, cnNoShizuku.mode)
    }
}
