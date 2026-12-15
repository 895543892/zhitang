package com.zkcarl.zhitang.alerts

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AlertSettingsPresetsTests {

    @Test
    fun standardMatchesProjectDefaults() {
        for (mmol in listOf(false, true)) {
            for (type in AlertType.settingsEntries) {
                assertEquals(
                    AlertDefaults.defaultConfig(type, mmol),
                    AlertSettingsPresets.configFor(AlertSettingsPreset.STANDARD, type, mmol),
                )
            }
        }
    }

    @Test
    fun nightEnablesEarlierLowsAndGapAlerts() {
        val low = AlertSettingsPresets.configFor(AlertSettingsPreset.NIGHT_SENSITIVE, AlertType.LOW, true)
        assertTrue(low.enabled)
        assertEquals(AlertSettingsPresets.NIGHT_LOW_MMOL, low.threshold)
        assertTrue(low.overrideDND)

        val preLow = AlertSettingsPresets.configFor(AlertSettingsPreset.NIGHT_SENSITIVE, AlertType.PRE_LOW, false)
        assertTrue(preLow.enabled)
        assertEquals(AlertSettingsPresets.NIGHT_PRE_LOW_MGDL, preLow.threshold)
        assertEquals(AlertSettingsPresets.NIGHT_FORECAST_MINUTES, preLow.forecastMinutes)

        val missed = AlertSettingsPresets.configFor(AlertSettingsPreset.NIGHT_SENSITIVE, AlertType.MISSED_READING, true)
        assertTrue(missed.enabled)
        assertEquals(AlertSettingsPresets.NIGHT_MISSED_READING_MINUTES, missed.durationMinutes)

        val falling = AlertSettingsPresets.configFor(AlertSettingsPreset.NIGHT_SENSITIVE, AlertType.FALLING_FAST, true)
        assertTrue(falling.enabled)

        val rising = AlertSettingsPresets.configFor(AlertSettingsPreset.NIGHT_SENSITIVE, AlertType.RISING_FAST, true)
        assertFalse(rising.enabled)
    }

    @Test
    fun quietRaisesBarsAndDisablesForecasts() {
        val high = AlertSettingsPresets.configFor(AlertSettingsPreset.QUIET, AlertType.HIGH, false)
        assertTrue(high.enabled)
        assertEquals(AlertSettingsPresets.QUIET_HIGH_MGDL, high.threshold)
        assertEquals(AlertDeliveryMode.NOTIFICATION_ONLY, high.deliveryMode)

        val veryLow = AlertSettingsPresets.configFor(AlertSettingsPreset.QUIET, AlertType.VERY_LOW, true)
        assertTrue(veryLow.enabled)
        assertEquals(AlertSettingsPresets.QUIET_VERY_LOW_MMOL, veryLow.threshold)
        assertTrue(veryLow.overrideDND)

        for (type in listOf(
            AlertType.PRE_LOW, AlertType.PRE_HIGH, AlertType.FALLING_FAST,
            AlertType.RISING_FAST, AlertType.MISSED_READING, AlertType.PERSISTENT_HIGH,
        )) {
            assertFalse(
                type.name,
                AlertSettingsPresets.configFor(AlertSettingsPreset.QUIET, type, true).enabled,
            )
        }
    }

    @Test
    fun everyPresetCoversAllSettingsEntries() {
        for (preset in AlertSettingsPreset.entries) {
            val configs = AlertSettingsPresets.configsFor(preset, isMmol = true)
            assertEquals(AlertType.settingsEntries.size, configs.size)
            assertEquals(AlertType.settingsEntries.toSet(), configs.map { it.type }.toSet())
        }
    }

    @Test
    fun fromIdRoundTrips() {
        for (preset in AlertSettingsPreset.entries) {
            assertEquals(preset, AlertSettingsPreset.fromId(preset.id))
        }
        assertEquals(null, AlertSettingsPreset.fromId(null))
        assertEquals(null, AlertSettingsPreset.fromId("nope"))
    }
}
