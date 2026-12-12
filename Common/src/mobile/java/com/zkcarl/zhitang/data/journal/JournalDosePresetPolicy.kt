package com.zkcarl.zhitang.data.journal

/**
 * AAPS-aligned eligibility for bolus IOB / prediction / dose assist.
 *
 * Steady-state and incomplete-reference GIR profiles describe repeated dosing or
 * truncated clamps — not one injection. They may still be shown as library
 * references, but must not enter classic bolus IOB maths (same spirit as AAPS
 * treating basal via rate profiles, not as a daily Tresiba “bolus curve”).
 */
object JournalDosePresetPolicy {
    /**
     * Whether this preset’s doses may contribute to bolus IOB, eIOB, and the
     * journal arm of glucose prediction.
     *
     * Requires the user toggle [JournalInsulinPreset.countsTowardIob] **and**
     * evidence that supports a per-dose PD curve ([JournalCurveEvidence.supportsPerDoseCalculation]).
     */
    fun participatesInBolusIob(preset: JournalInsulinPreset): Boolean =
        preset.countsTowardIob && preset.curveEvidence.supportsPerDoseCalculation

    fun preferredPreset(presets: List<JournalInsulinPreset>): JournalInsulinPreset? {
        return presets
            .asSequence()
            .filterNot { it.isArchived }
            .filter { it.useForCalculation }
            .minByOrNull { it.sortOrder }
    }

    fun activeInsulinUnitsAt(
        entries: List<JournalEntry>,
        presetsById: Map<Long, JournalInsulinPreset>,
        atMillis: Long
    ): Float {
        return entries.sumOf { entry ->
            if (entry.type != JournalEntryType.INSULIN) return@sumOf 0.0
            val preset = entry.insulinPresetId?.let(presetsById::get) ?: return@sumOf 0.0
            if (!participatesInBolusIob(preset) || !preset.useForCalculation) return@sumOf 0.0
            val amount = entry.amount?.takeIf { it.isFinite() && it > 0f } ?: return@sumOf 0.0
            val snapshot = parseJournalCurve(entry.insulinCurveJsonSnapshot)
            val points = if (snapshot.size >= 2) snapshot else preset.curvePoints
            val remaining = JournalIobCalculator.remainingCurveFraction(
                points = points,
                doseTimestampMillis = entry.timestamp,
                atMillis = atMillis
            )
            (amount * remaining).toDouble()
        }.toFloat()
    }
}
