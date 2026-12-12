package com.zkcarl.zhitang.data.journal

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class JournalDosePresetPolicyTests {

    private fun preset(
        evidence: JournalCurveEvidence,
        countsTowardIob: Boolean = true,
    ) = JournalInsulinPreset(
        id = 1L,
        displayName = "Test",
        onsetMinutes = 0,
        durationMinutes = 360,
        accentColor = 0,
        curveJson = "0:0;60:1;360:0",
        isBuiltIn = true,
        isArchived = false,
        countsTowardIob = countsTowardIob,
        sortOrder = 0,
        useForCalculation = true,
        curveEvidence = evidence,
    )

    @Test
    fun singleDoseWithToggleParticipates() {
        assertTrue(
            JournalDosePresetPolicy.participatesInBolusIob(
                preset(JournalCurveEvidence.SOURCE_SINGLE_DOSE, countsTowardIob = true)
            )
        )
    }

    @Test
    fun steadyStateNeverParticipatesEvenIfToggleOn() {
        assertFalse(
            JournalDosePresetPolicy.participatesInBolusIob(
                preset(JournalCurveEvidence.SOURCE_STEADY_STATE, countsTowardIob = true)
            )
        )
    }

    @Test
    fun referenceNeverParticipatesEvenIfToggleOn() {
        assertFalse(
            JournalDosePresetPolicy.participatesInBolusIob(
                preset(JournalCurveEvidence.SOURCE_REFERENCE, countsTowardIob = true)
            )
        )
    }

    @Test
    fun unverifiedRespectsToggle() {
        assertTrue(
            JournalDosePresetPolicy.participatesInBolusIob(
                preset(JournalCurveEvidence.UNVERIFIED, countsTowardIob = true)
            )
        )
        assertFalse(
            JournalDosePresetPolicy.participatesInBolusIob(
                preset(JournalCurveEvidence.UNVERIFIED, countsTowardIob = false)
            )
        )
    }

    @Test
    fun clampClearsFlagsForSteadyStateEntity() {
        val entity = JournalInsulinPresetEntity(
            id = 1L,
            displayName = "Tresiba",
            onsetMinutes = 0,
            durationMinutes = 1440,
            accentColor = 0,
            curveJson = "0:0;720:1;2520:0.2",
            isBuiltIn = true,
            isArchived = false,
            countsTowardIob = true,
            sortOrder = 14,
            useForCalculation = true,
            curveEvidence = JournalCurveEvidence.SOURCE_STEADY_STATE.storageValue,
        )
        val clamped = clampNonBolusEvidenceFlags(entity)
        assertFalse(clamped.countsTowardIob)
        assertFalse(clamped.useForCalculation)
    }
}
