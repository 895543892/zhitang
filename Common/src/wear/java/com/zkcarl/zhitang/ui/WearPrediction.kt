package com.zkcarl.zhitang.ui

import android.content.Context
import com.zkcarl.zhitang.Applic
import com.zkcarl.zhitang.GlucosePoint
import com.zkcarl.zhitang.GlucoseRangeColors
import com.zkcarl.zhitang.Natives
import com.zkcarl.zhitang.WearJournalSync
import com.zkcarl.zhitang.data.journal.WearBasalJournal
import com.zkcarl.zhitang.data.prediction.BasalIobMath
import com.zkcarl.zhitang.data.prediction.BasalPdCurve
import com.zkcarl.zhitang.data.prediction.GlucosePredictionKernel
import com.zkcarl.zhitang.data.prediction.GlucosePredictionPoint
import com.zkcarl.zhitang.data.prediction.GlucoseTreatmentCurves

/**
 * The watch's predictive simulation.
 *
 * The forward model is the phone's own ([GlucosePredictionKernel]); only the
 * treatment term is built here, from the journal the watch has synced rather
 * than the phone's Room-backed one. Carbs use the shared absorption curve and
 * insulin the preset's own activity curve, which the journal payload carries
 * from v2 — before that the watch had no way to know a dose had been given, and
 * a forecast that ignores insulin on board runs high exactly when it matters.
 *
 * Settings come from the mirrored phone preferences, so the horizon and the
 * ratios are whatever the user set there.
 */
object WearPrediction {
    private const val PREFS = com.zkcarl.zhitang.settings.SettingsRegistry.FILE

    private const val STEP_MINUTES = 5

    /** Treatments older than this cannot still be acting (bolus / carbs). */
    private const val TREATMENT_LOOKBACK_MS = 12L * 60L * 60L * 1000L

    private fun prefs(): android.content.SharedPreferences? =
        Applic.app?.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    // Defaults track the phone's readers: predictive simulation and momentum
    // are both on there unless the user turned them off.
    fun isEnabled(): Boolean = prefs()?.let {
        com.zkcarl.zhitang.settings.SettingsRegistry.PREDICTION_ENABLED.readBool(it)
    } ?: false

    /**
     * The forecast from the end of [history], or empty when the simulation is
     * switched off or there is too little to project from.
     */
    fun forecast(
        history: List<GlucosePoint>,
        isMmol: Boolean,
        /** Project the raw lane instead of the auto one. */
        useRaw: Boolean = false,
    ): List<GlucosePredictionPoint> {
        val preferences = prefs() ?: return emptyList()
        val registry = com.zkcarl.zhitang.settings.SettingsRegistry
        if (!registry.PREDICTION_ENABLED.readBool(preferences)) return emptyList()
        if (history.size < 2) return emptyList()

        val carbRatio = registry.PREDICTION_CARB_RATIO.readFloat(preferences).coerceAtLeast(1f)
        val sensitivityMgdl = registry.PREDICTION_INSULIN_SENSITIVITY.readFloat(preferences)
        val absorption = registry.PREDICTION_CARB_ABSORPTION.readFloat(preferences)
        val horizon = registry.PREDICTION_HORIZON.readInt(preferences)
        val momentum = registry.PREDICTION_TREND_MOMENTUM.readBool(preferences)
        // The kernel works in display units throughout, so the sensitivity has
        // to be converted once here rather than per treatment.
        val sensitivityDisplay = if (isMmol) sensitivityMgdl / 18.0182f else sensitivityMgdl

        // Each lane is projected from its own readings, as the phone projects
        // every series it draws rather than only the primary one.
        val lane = history.mapNotNull { point ->
            val value = if (useRaw) point.rawValue else point.value
            if (value.isFinite() && value > 0.1f) GlucosePredictionKernel.Sample(point.timestamp, value) else null
        }
        if (lane.size < 2) return emptyList()
        val baselineTime = lane.last().timestamp
        val journal = runCatching { WearJournalSync.cached() }.getOrNull()
        val basalLookback = BasalPdCurve.lookbackMs(WearBasalJournal.pdCurve(preferences))
        val lookback = maxOf(TREATMENT_LOOKBACK_MS, basalLookback)
        val treatments = journal
            ?.takeIf { it.enabled }
            ?.entries
            ?.filter { it.timestampMs in (baselineTime - lookback)..(baselineTime + horizon * 60_000L) }
            .orEmpty()
        val presetsById = journal?.presets.orEmpty().associateBy { it.id }
        val basalSegments = journal?.takeIf { it.enabled }
            ?.let { WearBasalJournal.tempBasalSegments(it) }
            .orEmpty()
        val basalCurve = WearBasalJournal.pdCurve(preferences)
        val basalConfigured = WearBasalJournal.profileConfigured(preferences)
        val basalProfile = WearBasalJournal.profile(preferences)

        fun journalDeltaAt(timestamp: Long): Float {
            var delta = 0f
            treatments.forEach { entry ->
                val amount = entry.amount
                if (!amount.isFinite() || amount <= 0f) return@forEach
                when (entry.type) {
                    WearJournalSync.TYPE_CARBS -> {
                        delta += GlucoseTreatmentCurves.carbRise(
                            grams = amount,
                            startMillis = entry.timestampMs,
                            baselineMillis = baselineTime,
                            atMillis = timestamp,
                            absorptionMinutes = GlucoseTreatmentCurves.carbAbsorptionMinutes(amount, absorption),
                            carbRatioGramsPerUnit = carbRatio,
                            sensitivityDisplay = sensitivityDisplay,
                        )
                    }
                    WearJournalSync.TYPE_INSULIN -> {
                        // No curve means the phone did not send one — an older
                        // payload, or a preset that does not count toward IOB.
                        // Modelling a made-up curve would be worse than none.
                        val preset = presetsById[entry.presetId]
                        val curveMinutes = if (entry.curveMinutes.size >= 2) {
                            entry.curveMinutes
                        } else {
                            preset?.curveMinutes ?: return@forEach
                        }
                        val curveActivity = if (entry.curveActivity.size == curveMinutes.size) {
                            entry.curveActivity
                        } else {
                            preset?.curveActivity ?: return@forEach
                        }
                        if (curveMinutes.size < 2 || curveActivity.size != curveMinutes.size) return@forEach
                        val future = GlucoseTreatmentCurves.cumulativeCurveFraction(
                            curveMinutes, curveActivity, entry.timestampMs, timestamp
                        )
                        val atBaseline = GlucoseTreatmentCurves.cumulativeCurveFraction(
                            curveMinutes, curveActivity, entry.timestampMs, baselineTime
                        )
                        delta -= amount * sensitivityDisplay * (future - atBaseline)
                    }
                    WearJournalSync.TYPE_TEMP_BASAL -> Unit // handled via BasalIobMath below
                }
            }
            if (basalCurve.size >= 2) {
                delta += BasalIobMath.predictionDeltaDisplay(
                    baselineMillis = baselineTime,
                    atMillis = timestamp,
                    sensitivityDisplay = sensitivityDisplay,
                    profile = basalProfile,
                    profileConfigured = basalConfigured,
                    segments = basalSegments,
                    curvePoints = basalCurve,
                    lookbackMs = basalLookback,
                )
            }
            return delta
        }

        val thresholdLow = runCatching { Natives.targetlow() }.getOrNull()
            ?.takeIf { it.isFinite() && it > 0f } ?: GlucoseRangeColors.defaultLow(isMmol)
        val thresholdHigh = runCatching { Natives.targethigh() }.getOrNull()
            ?.takeIf { it.isFinite() && it > thresholdLow } ?: GlucoseRangeColors.defaultHigh(isMmol)

        return GlucosePredictionKernel.simulate(
            history = lane,
            isMmol = isMmol,
            trendMomentumEnabled = momentum,
            horizonMinutes = horizon,
            stepMinutes = STEP_MINUTES,
            targetLow = thresholdLow,
            targetHigh = thresholdHigh,
            journalDeltaAt = ::journalDeltaAt,
        )
    }
}
