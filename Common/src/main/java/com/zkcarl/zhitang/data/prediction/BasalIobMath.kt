package com.zkcarl.zhitang.data.prediction

import com.zkcarl.zhitang.data.journal.IobCurvePoint
import com.zkcarl.zhitang.data.journal.IobDose
import com.zkcarl.zhitang.data.journal.IobResult
import com.zkcarl.zhitang.data.journal.JournalIobMath
import java.util.TimeZone
import kotlin.math.max
import kotlin.math.min

/**
 * AAPS-style basal deviation IOB and prediction.
 *
 * Steady scheduled basal is already in the glucose baseline. Only the excess
 * (or deficit) versus the profile moves the forecast. Without a saved profile,
 * absolute temp basal rates are treated as the whole excess (1.2.67 lite).
 */
object BasalIobMath {
    const val STEP_MS = 5L * 60_000L
    /** Rapid PD lookback for basal microboluses (aspart-class DIA). */
    const val LOOKBACK_MS = 6L * 60L * 60L * 1000L

    data class TempBasalSegment(
        val startMillis: Long,
        val endMillis: Long,
        val rateUh: Float
    )

    fun coveringSegment(
        atMillis: Long,
        segments: List<TempBasalSegment>
    ): TempBasalSegment? = segments.firstOrNull { atMillis >= it.startMillis && atMillis < it.endMillis }

    fun actualRateUh(
        atMillis: Long,
        profile: BasalProfile?,
        profileConfigured: Boolean,
        segments: List<TempBasalSegment>,
        timeZone: TimeZone = TimeZone.getDefault()
    ): Float {
        coveringSegment(atMillis, segments)?.let { return it.rateUh.coerceAtLeast(0f) }
        if (!profileConfigured || profile == null) return 0f
        return profile.rateAt(atMillis, timeZone).coerceAtLeast(0f)
    }

    fun scheduledRateUh(
        atMillis: Long,
        profile: BasalProfile?,
        profileConfigured: Boolean,
        timeZone: TimeZone = TimeZone.getDefault()
    ): Float {
        if (!profileConfigured || profile == null) return 0f
        return profile.rateAt(atMillis, timeZone).coerceAtLeast(0f)
    }

    /**
     * Rate that contributes to basal IOB / prediction: temp absolute when no
     * profile; otherwise actual − scheduled (suspend → negative).
     */
    fun excessRateUh(
        atMillis: Long,
        profile: BasalProfile?,
        profileConfigured: Boolean,
        segments: List<TempBasalSegment>,
        timeZone: TimeZone = TimeZone.getDefault()
    ): Float {
        val actual = actualRateUh(atMillis, profile, profileConfigured, segments, timeZone)
        if (!profileConfigured || profile == null) {
            return if (coveringSegment(atMillis, segments) != null) actual else 0f
        }
        return actual - scheduledRateUh(atMillis, profile, profileConfigured, timeZone)
    }

    fun microboluses(
        fromMillis: Long,
        toMillis: Long,
        profile: BasalProfile?,
        profileConfigured: Boolean,
        segments: List<TempBasalSegment>,
        curvePoints: List<IobCurvePoint>,
        timeZone: TimeZone = TimeZone.getDefault()
    ): List<IobDose> {
        if (toMillis <= fromMillis || curvePoints.size < 2) return emptyList()
        val doses = ArrayList<IobDose>()
        var t = fromMillis
        while (t < toMillis) {
            val stepEnd = min(t + STEP_MS, toMillis)
            val mid = (t + stepEnd) / 2L
            val excess = excessRateUh(mid, profile, profileConfigured, segments, timeZone)
            if (excess != 0f) {
                val hours = (stepEnd - t) / 3_600_000f
                val units = excess * hours
                if (units != 0f) {
                    doses += IobDose(mid, units, curvePoints)
                }
            }
            t = stepEnd
        }
        return doses
    }

    fun computeDeviationIob(
        atMillis: Long,
        profile: BasalProfile?,
        profileConfigured: Boolean,
        segments: List<TempBasalSegment>,
        curvePoints: List<IobCurvePoint>,
        timeZone: TimeZone = TimeZone.getDefault(),
        lookbackMs: Long = LOOKBACK_MS
    ): IobResult {
        val doses = microboluses(
            fromMillis = atMillis - lookbackMs,
            toMillis = atMillis,
            profile = profile,
            profileConfigured = profileConfigured,
            segments = segments,
            curvePoints = curvePoints,
            timeZone = timeZone
        )
        return JournalIobMath.compute(doses, atMillis)
    }

    /**
     * Display-unit glucose change from basal deviation between [baselineMillis]
     * and [atMillis], including residual action of excess infused before baseline.
     */
    fun predictionDeltaDisplay(
        baselineMillis: Long,
        atMillis: Long,
        sensitivityDisplay: Float,
        profile: BasalProfile?,
        profileConfigured: Boolean,
        segments: List<TempBasalSegment>,
        curvePoints: List<IobCurvePoint>,
        timeZone: TimeZone = TimeZone.getDefault(),
        lookbackMs: Long = LOOKBACK_MS
    ): Float {
        if (atMillis <= baselineMillis || sensitivityDisplay == 0f || curvePoints.size < 2) return 0f
        val from = baselineMillis - lookbackMs
        val to = max(atMillis, baselineMillis)
        val doses = microboluses(
            fromMillis = from,
            toMillis = to,
            profile = profile,
            profileConfigured = profileConfigured,
            segments = segments,
            curvePoints = curvePoints,
            timeZone = timeZone
        )
        if (doses.isEmpty()) return 0f
        var delta = 0.0
        for (dose in doses) {
            val future = deliveredFraction(curvePoints, dose.timestampMillis, atMillis)
            val base = deliveredFraction(curvePoints, dose.timestampMillis, baselineMillis)
            delta += -(dose.amountUnits * sensitivityDisplay * (future - base)).toDouble()
        }
        return delta.toFloat()
    }

    private fun deliveredFraction(
        points: List<IobCurvePoint>,
        doseTimestampMillis: Long,
        atMillis: Long
    ): Float {
        if (atMillis <= doseTimestampMillis) return 0f
        return (1f - JournalIobMath.remainingCurveFraction(points, doseTimestampMillis, atMillis))
            .coerceIn(0f, 1f)
    }
}
