package com.zkcarl.zhitang.hyperos

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class HyperOsIslandCapabilityTests {
    @Test
    fun cnRom_prefersShizukuBypassEvenWhenCanShowFocus() {
        // Field reports: canShowFocus=true still ignores miui.focus.param without APP_ID.
        val snap = HyperOsIslandCapability.Snapshot(
            xiaomiDevice = true,
            cnRom = true,
            focusProtocol = 3,
            islandFeature = true,
            canShowFocus = true,
            shizukuReady = true,
            apiLevel = 36,
        )
        assertEquals(HyperOsIslandCapability.Mode.SHIZUKU_BYPASS, snap.mode)
    }

    @Test
    fun cnRom_withoutShizuku_fallsToAospWhenApi36() {
        val snap = HyperOsIslandCapability.Snapshot(
            xiaomiDevice = true,
            cnRom = true,
            focusProtocol = 3,
            islandFeature = true,
            canShowFocus = false,
            shizukuReady = false,
            apiLevel = 36,
        )
        assertEquals(HyperOsIslandCapability.Mode.AOSP_PROMOTED, snap.mode)
    }

    @Test
    fun global_directWhenCanShowFocus() {
        val snap = HyperOsIslandCapability.Snapshot(
            xiaomiDevice = true,
            cnRom = false,
            focusProtocol = 3,
            islandFeature = true,
            canShowFocus = true,
            shizukuReady = false,
            apiLevel = 35,
        )
        assertEquals(HyperOsIslandCapability.Mode.DIRECT_FOCUS, snap.mode)
    }

    @Test
    fun aospPromotedOnApi36Xiaomi() {
        val snap = HyperOsIslandCapability.Snapshot(
            xiaomiDevice = true,
            cnRom = false,
            focusProtocol = 3,
            islandFeature = true,
            canShowFocus = false,
            shizukuReady = false,
            apiLevel = 36,
        )
        assertTrue(snap.supportsAospIsland)
        assertEquals(HyperOsIslandCapability.Mode.AOSP_PROMOTED, snap.mode)
    }

    @Test
    fun nonXiaomi_notificationOnly() {
        val snap = HyperOsIslandCapability.Snapshot(
            xiaomiDevice = false,
            cnRom = false,
            focusProtocol = 0,
            islandFeature = false,
            canShowFocus = false,
            shizukuReady = true,
            apiLevel = 36,
        )
        assertFalse(snap.supportsIsland)
        assertEquals(HyperOsIslandCapability.Mode.NOTIFICATION_ONLY, snap.mode)
    }
}
