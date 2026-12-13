package com.zkcarl.zhitang.data.prediction

import com.zkcarl.zhitang.data.journal.IobCurvePoint
import java.util.TimeZone
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class BasalIobMathTests {
    private val utc: TimeZone = TimeZone.getTimeZone("UTC")
    private val curve = listOf(
        IobCurvePoint(0, 0f),
        IobCurvePoint(60, 1f),
        IobCurvePoint(180, 0.4f),
        IobCurvePoint(360, 0f)
    )

    @Test
    fun withoutProfileAbsoluteTempIsExcess() {
        val segments = listOf(
            BasalIobMath.TempBasalSegment(0L, 60L * 60_000L, 2f)
        )
        assertEquals(
            2f,
            BasalIobMath.excessRateUh(30L * 60_000L, null, false, segments, utc),
            0f
        )
        assertEquals(
            0f,
            BasalIobMath.excessRateUh(90L * 60_000L, null, false, segments, utc),
            0f
        )
    }

    @Test
    fun withProfileTempIsDeviationFromScheduled() {
        val profile = BasalProfile.single(1f)
        val segments = listOf(
            BasalIobMath.TempBasalSegment(0L, 60L * 60_000L, 1.5f)
        )
        assertEquals(
            0.5f,
            BasalIobMath.excessRateUh(30L * 60_000L, profile, true, segments, utc),
            0.001f
        )
        assertEquals(
            0f,
            BasalIobMath.excessRateUh(90L * 60_000L, profile, true, segments, utc),
            0.001f
        )
    }

    @Test
    fun suspendYieldsNegativeExcess() {
        val profile = BasalProfile.single(1f)
        val segments = listOf(
            BasalIobMath.TempBasalSegment(0L, 60L * 60_000L, 0f)
        )
        assertEquals(
            -1f,
            BasalIobMath.excessRateUh(10L * 60_000L, profile, true, segments, utc),
            0.001f
        )
    }

    @Test
    fun predictionDeltaDropsGlucoseForPositiveExcess() {
        val profile = BasalProfile.single(1f)
        val segments = listOf(
            BasalIobMath.TempBasalSegment(0L, 60L * 60_000L, 2f)
        )
        val delta = BasalIobMath.predictionDeltaDisplay(
            baselineMillis = 0L,
            atMillis = 60L * 60_000L,
            sensitivityDisplay = 50f,
            profile = profile,
            profileConfigured = true,
            segments = segments,
            curvePoints = curve,
            timeZone = utc,
            lookbackMs = 0L
        )
        assertTrue(delta < 0f)
    }

    @Test
    fun noTempAndConfiguredProfileLeavesPredictionUnchanged() {
        val profile = BasalProfile.single(1.2f)
        val delta = BasalIobMath.predictionDeltaDisplay(
            baselineMillis = 0L,
            atMillis = 2L * 60L * 60_000L,
            sensitivityDisplay = 50f,
            profile = profile,
            profileConfigured = true,
            segments = emptyList(),
            curvePoints = curve,
            timeZone = utc
        )
        assertEquals(0f, delta, 0.001f)
    }
}
