package com.zkcarl.zhitang.data.journal

/**
 * What one logged injection still contributes to IOB. Same place as the meal
 * review card: open the shot, don't put this on the home tile.
 */
data class InsulinShotReview(
    val presetName: String,
    val amountUnits: Float,
    val timestampMs: Long,
    val remainingIobUnits: Float?,
    val remainingEiobUnits: Float?,
    val countsTowardIob: Boolean,
    val spent: Boolean,
) {
    companion object {
        private const val SPENT_UNITS = 0.05f

        fun of(
            entry: JournalEntry,
            presetsById: Map<Long, JournalInsulinPreset>,
            nowMs: Long,
        ): InsulinShotReview? {
            if (entry.type != JournalEntryType.INSULIN) return null
            val amount = entry.amount?.takeIf { it.isFinite() && it > 0f } ?: return null
            val preset = entry.insulinPresetId?.let(presetsById::get)
            val name = preset?.displayName?.takeIf { it.isNotBlank() }
                ?: entry.title.trim().takeIf { it.isNotEmpty() }
                ?: return null
            if (preset == null || !preset.countsTowardIob) {
                return InsulinShotReview(
                    presetName = name,
                    amountUnits = amount,
                    timestampMs = entry.timestamp,
                    remainingIobUnits = null,
                    remainingEiobUnits = null,
                    countsTowardIob = false,
                    spent = false,
                )
            }
            val dose = JournalIobCalculator.dosesFromModels(listOf(entry), presetsById).singleOrNull()
                ?: return InsulinShotReview(
                    presetName = name,
                    amountUnits = amount,
                    timestampMs = entry.timestamp,
                    remainingIobUnits = null,
                    remainingEiobUnits = null,
                    countsTowardIob = true,
                    spent = false,
                )
            val remaining = JournalIobCalculator.compute(listOf(dose), nowMs)
            val iob = remaining.iobUnits.coerceAtLeast(0f)
            val eiob = remaining.eiobUnits.coerceAtLeast(0f)
            val future = nowMs < entry.timestamp
            return InsulinShotReview(
                presetName = name,
                amountUnits = amount,
                timestampMs = entry.timestamp,
                remainingIobUnits = iob,
                remainingEiobUnits = eiob,
                countsTowardIob = true,
                spent = !future && iob < SPENT_UNITS,
            )
        }
    }
}
