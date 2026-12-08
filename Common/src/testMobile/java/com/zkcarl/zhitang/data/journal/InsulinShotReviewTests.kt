package com.zkcarl.zhitang.data.journal

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class InsulinShotReviewTests {
    private val doseTime = 1_700_000_000_000L

    private fun trianglePreset(countsTowardIob: Boolean = true) = JournalInsulinPreset(
        id = 1L,
        displayName = "门冬（诺和锐）",
        onsetMinutes = 0,
        durationMinutes = 60,
        accentColor = 0,
        curveJson = "0:0;30:1;60:0",
        isBuiltIn = false,
        isArchived = false,
        countsTowardIob = countsTowardIob,
        sortOrder = 0,
    )

    private fun shot(amount: Float = 10f, presetId: Long? = 1L) = JournalEntry(
        id = 1,
        timestamp = doseTime,
        sensorSerial = null,
        type = JournalEntryType.INSULIN,
        title = "门冬（诺和锐）",
        note = null,
        amount = amount,
        glucoseValueMgDl = null,
        durationMinutes = null,
        intensity = null,
        insulinPresetId = presetId,
        foodId = null,
        proteinGrams = null,
        fatGrams = null,
        source = JournalEntrySource.MANUAL,
        sourceRecordId = null,
        createdAt = doseTime,
        updatedAt = doseTime,
    )

    @Test
    fun remainingIobFallsAlongTheCurve() {
        val presets = mapOf(1L to trianglePreset())
        val atInjection = InsulinShotReview.of(shot(), presets, doseTime)!!
        assertEquals(10f, atInjection.remainingIobUnits!!, 0.01f)
        assertFalse(atInjection.spent)
        val halfSpent = InsulinShotReview.of(shot(), presets, doseTime + 30L * 60_000L)!!
        assertTrue(halfSpent.remainingIobUnits!! in 4f..6f)
        val done = InsulinShotReview.of(shot(), presets, doseTime + 90L * 60_000L)!!
        assertTrue(done.spent)
        assertTrue(done.remainingIobUnits!! < 0.05f)
    }

    @Test
    fun basalThatDoesNotCountTowardIobHasNoContribution() {
        val presets = mapOf(1L to trianglePreset(countsTowardIob = false))
        val review = InsulinShotReview.of(shot(), presets, doseTime)!!
        assertFalse(review.countsTowardIob)
        assertNull(review.remainingIobUnits)
    }

    @Test
    fun aMealIsNotAShot() {
        val meal = shot().copy(type = JournalEntryType.CARBS, insulinPresetId = null)
        assertNull(InsulinShotReview.of(meal, emptyMap(), doseTime))
    }

    @Test
    fun missingAmountIsNotAReview() {
        assertNull(InsulinShotReview.of(shot(amount = 0f), mapOf(1L to trianglePreset()), doseTime))
    }

    @Test
    fun nameFallsBackToTheEntryTitle() {
        val review = InsulinShotReview.of(shot(presetId = 99L), emptyMap(), doseTime)
        assertNotNull(review)
        assertEquals("门冬（诺和锐）", review!!.presetName)
        assertFalse(review.countsTowardIob)
    }
}
