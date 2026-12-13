package com.zkcarl.zhitang.data.journal

import com.zkcarl.zhitang.data.prediction.BasalIobMath
import com.zkcarl.zhitang.data.prediction.BasalPdCurve
import com.zkcarl.zhitang.data.prediction.BasalProfile
import java.util.TimeZone
import kotlin.math.abs
import kotlin.math.roundToInt

/**
 * Single source of truth for insulin-on-board math, shared by the journal UI,
 * the outbound API snapshot and the com.zkcarl.zhitang.glucose.Minute broadcast. The arithmetic
 * itself is [JournalIobMath] in `src/main` -- the watch computes IOB/COB from
 * its synced journal (plan §4 category W, D1) and cannot see Room, so this
 * object keeps the phone's entry points and delegates.
 *
 * Two distinct quantities are computed from the same dose list:
 *  - [Result.iobUnits]: classic IOB — remaining future action,
 *    `sum(amount * (1 - deliveredCurveArea/totalCurveArea))`. Counts the full
 *    amount from injection time (t=0 -> 100%), monotonically falling. This is
 *    the semantic external consumers (GDH/AAPS-style) expect.
 *  - [Result.eiobUnits]: activity-based "effective" IOB —
 *    `sum(amount * remainingFraction(t) * activityLevel(t))`, i.e. how much of
 *    the remaining insulin is actively working right now. Zero until the
 *    action curve's onset, equals IOB at the activity peak, never exceeds IOB.
 *
 * When [BasalIobInput] is supplied, AAPS-style basal *deviation* IOB (temp basal
 * vs scheduled profile, or absolute temp when no profile is saved) is added to
 * both totals so dashboard, dose hints, and broadcasts match prediction.
 */
object JournalIobCalculator {

    data class Dose(
        val timestampMillis: Long,
        val amountUnits: Float,
        val preset: JournalInsulinPreset,
        val curvePoints: List<JournalCurvePoint>
    )

    data class Result(
        val iobUnits: Float,
        val eiobUnits: Float
    )

    /** Optional basal deviation context for total (bolus + basal) IOB. */
    data class BasalIobInput(
        val profile: BasalProfile?,
        val profileConfigured: Boolean,
        val timeZone: TimeZone = TimeZone.getDefault(),
        /** Rapid PD curve for basal microboluses; null → aspart-class built-in. */
        val curvePoints: List<JournalCurvePoint>? = null,
    )

    fun dosesFromEntities(
        entries: List<JournalEntryEntity>,
        presetsById: Map<Long, JournalInsulinPreset>
    ): List<Dose> = entries.mapNotNull { entry ->
        if (JournalEntryType.fromStorage(entry.entryType) != JournalEntryType.INSULIN) return@mapNotNull null
        toDose(
            entry.timestamp,
            entry.amount,
            entry.insulinPresetId,
            entry.insulinCurveJsonSnapshot,
            presetsById
        )
    }

    fun dosesFromModels(
        entries: List<JournalEntry>,
        presetsById: Map<Long, JournalInsulinPreset>
    ): List<Dose> = entries.mapNotNull { entry ->
        if (entry.type != JournalEntryType.INSULIN) return@mapNotNull null
        toDose(
            entry.timestamp,
            entry.amount,
            entry.insulinPresetId,
            entry.insulinCurveJsonSnapshot,
            presetsById
        )
    }

    private fun toDose(
        timestamp: Long,
        amount: Float?,
        presetId: Long?,
        curveJsonSnapshot: String?,
        presetsById: Map<Long, JournalInsulinPreset>
    ): Dose? {
        // Archived presets intentionally still count: insulin injected with a
        // since-disabled preset keeps acting. Steady-state / reference curves
        // never enter bolus IOB (AAPS: basal ≠ single-dose PD).
        val preset = presetId?.let(presetsById::get) ?: return null
        if (!JournalDosePresetPolicy.participatesInBolusIob(preset)) return null
        val units = amount?.takeIf { it.isFinite() && it > 0f } ?: return null
        val snapshotPoints = parseJournalCurve(curveJsonSnapshot)
        val points = if (snapshotPoints.size >= 2) snapshotPoints else preset.curvePoints
        return Dose(timestamp, units, preset, points)
    }

    fun compute(doses: List<Dose>, atMillis: Long): Result {
        val result = JournalIobMath.compute(
            doses.map { IobDose(it.timestampMillis, it.amountUnits, it.curvePoints) },
            atMillis,
        )
        return Result(result.iobUnits, result.eiobUnits)
    }

    fun computeBasalDeviation(
        entries: List<JournalEntry>,
        atMillis: Long,
        basal: BasalIobInput,
        curvePoints: List<JournalCurvePoint>,
        lookbackMs: Long = BasalIobMath.LOOKBACK_MS,
    ): Result {
        if (curvePoints.size < 2) return Result(0f, 0f)
        val result = BasalIobMath.computeDeviationIob(
            atMillis = atMillis,
            profile = basal.profile,
            profileConfigured = basal.profileConfigured,
            segments = tempBasalRateSegments(entries),
            curvePoints = curvePoints,
            timeZone = basal.timeZone,
            lookbackMs = lookbackMs,
        )
        return Result(result.iobUnits, result.eiobUnits)
    }

    fun computeTotal(
        doses: List<Dose>,
        entries: List<JournalEntry>,
        atMillis: Long,
        basal: BasalIobInput?,
        basalCurve: List<JournalCurvePoint>? = null,
        basalLookbackMs: Long = BasalIobMath.LOOKBACK_MS,
    ): Result {
        val bolus = compute(doses, atMillis)
        if (basal == null) return bolus
        val curve = basalCurve
            ?: basal.curvePoints?.takeIf { it.size >= 2 }
            ?: builtInJournalCurve(JournalBuiltInCurveProfile.ASPART)
        if (curve.size < 2) return bolus
        val lookback = if (basalCurve != null) basalLookbackMs else BasalPdCurve.lookbackMs(curve)
        val deviation = computeBasalDeviation(entries, atMillis, basal, curve, lookback)
        return Result(
            iobUnits = bolus.iobUnits + deviation.iobUnits,
            eiobUnits = bolus.eiobUnits + deviation.eiobUnits,
        )
    }

    fun remainingCurveFraction(
        points: List<JournalCurvePoint>,
        doseTimestampMillis: Long,
        atMillis: Long
    ): Float = JournalIobMath.remainingCurveFraction(points, doseTimestampMillis, atMillis)

    fun activityFractionAt(
        points: List<JournalCurvePoint>,
        doseTimestampMillis: Long,
        atMillis: Long
    ): Float = JournalIobMath.activityFractionAt(points, doseTimestampMillis, atMillis)

    fun buildActiveInsulinSummary(
        entries: List<JournalEntry>,
        presetsById: Map<Long, JournalInsulinPreset>,
        atMillis: Long,
        basal: BasalIobInput? = null,
    ): JournalActiveInsulinSummary? {
        val active = entries.mapNotNull { entry ->
            if (entry.type != JournalEntryType.INSULIN) return@mapNotNull null
            val dose = toDose(
                entry.timestamp,
                entry.amount,
                entry.insulinPresetId,
                entry.insulinCurveJsonSnapshot,
                presetsById
            )
                ?: return@mapNotNull null
            val activity = activityFractionAt(dose.curvePoints, dose.timestampMillis, atMillis)
            val remaining = remainingCurveFraction(dose.curvePoints, dose.timestampMillis, atMillis)
            // A dose is on board from injection until its curve is fully spent —
            // include the pre-onset window where activity is still ~0.
            if (activity <= 0.01f && remaining <= 0.001f) return@mapNotNull null
            Triple(dose, activity, remaining)
        }
        val basalCurve = basal?.let {
            it.curvePoints?.takeIf { points -> points.size >= 2 }
                ?: builtInJournalCurve(JournalBuiltInCurveProfile.ASPART)
        }
        val basalResult = if (basal != null && basalCurve != null && basalCurve.size >= 2) {
            computeBasalDeviation(
                entries,
                atMillis,
                basal,
                basalCurve,
                BasalPdCurve.lookbackMs(basalCurve),
            )
        } else {
            null
        }
        val basalIob = basalResult?.iobUnits ?: 0f
        val basalEiob = basalResult?.eiobUnits ?: 0f
        if (active.isEmpty() && abs(basalIob) < 0.005f && abs(basalEiob) < 0.005f) return null

        val totalUnits = active.sumOf { it.first.amountUnits.toDouble() }.toFloat()
        val weightedActivity = active.sumOf { (it.first.amountUnits * it.second).toDouble() }.toFloat()
        val bolusIob = active.sumOf { (it.first.amountUnits * it.third).toDouble() }.toFloat()
        val bolusEiob = active.sumOf { (it.first.amountUnits * it.third * it.second).toDouble() }.toFloat()
        return JournalActiveInsulinSummary(
            activeEntryCount = active.size,
            totalUnits = totalUnits,
            weightedActivityPercent = if (totalUnits > 0.001f) {
                ((weightedActivity / totalUnits) * 100f).roundToInt().coerceIn(0, 100)
            } else {
                0
            },
            activeUntil = active.maxOfOrNull { activeDose ->
                activeDose.first.timestampMillis +
                    ((activeDose.first.curvePoints.lastOrNull()?.minute ?: 0).coerceAtLeast(0) * 60_000L)
            },
            iobUnits = bolusIob + basalIob,
            eiobUnits = bolusEiob + basalEiob,
        )
    }
}
