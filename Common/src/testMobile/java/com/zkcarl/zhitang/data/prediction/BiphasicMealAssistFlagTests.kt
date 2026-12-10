package com.zkcarl.zhitang.data.prediction

import com.zkcarl.zhitang.data.journal.JournalEntry
import com.zkcarl.zhitang.data.journal.JournalEntrySource
import com.zkcarl.zhitang.data.journal.JournalEntryType
import com.zkcarl.zhitang.ui.GlucosePoint
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class BiphasicMealAssistFlagTests {
    @Test
    fun togglingBiphasicChangesCarbProjection() {
        val now = 1_700_000_000_000L
        val history = listOf(
            GlucosePoint(value = 6.0f, time = "", timestamp = now - 10 * 60_000L),
            GlucosePoint(value = 6.2f, time = "", timestamp = now),
        )
        val meal = JournalEntry(
            id = 1L,
            timestamp = now - 5 * 60_000L,
            sensorSerial = null,
            type = JournalEntryType.CARBS,
            title = "Meal",
            note = null,
            amount = 60f,
            glucoseValueMgDl = null,
            durationMinutes = null,
            intensity = null,
            insulinPresetId = null,
            foodId = null,
            proteinGrams = 30f,
            fatGrams = 25f,
            source = JournalEntrySource.MANUAL,
            sourceRecordId = null,
            createdAt = now - 5 * 60_000L,
            updatedAt = now - 5 * 60_000L,
        )
        val base = PredictiveSimulationSettings(
            enabled = true,
            trendMomentumEnabled = false,
            horizonMinutes = 180,
            foodMacrosEnabled = true,
            biphasicMealAssist = true,
        )
        val biphasic = buildGlucosePrediction(
            history = history,
            journalEntries = listOf(meal),
            insulinPresetsById = emptyMap(),
            unit = "mmol/L",
            targetLow = 3.9f,
            targetHigh = 10f,
            settings = base,
        )
        val single = buildGlucosePrediction(
            history = history,
            journalEntries = listOf(meal),
            insulinPresetsById = emptyMap(),
            unit = "mmol/L",
            targetLow = 3.9f,
            targetHigh = 10f,
            settings = base.copy(biphasicMealAssist = false),
        )
        assertTrue(biphasic.isNotEmpty())
        assertTrue(single.isNotEmpty())
        val midBiphasic = biphasic[biphasic.size / 2].value
        val midSingle = single[single.size / 2].value
        assertNotEquals(midBiphasic, midSingle)
    }
}
