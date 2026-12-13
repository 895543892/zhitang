package com.zkcarl.zhitang.data.prediction

import com.zkcarl.zhitang.data.journal.IobCurvePoint
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class BasalPdCurveTests {
    @Test
    fun encodeRoundTrip() {
        val points = listOf(
            IobCurvePoint(0, 0f),
            IobCurvePoint(60, 1f),
            IobCurvePoint(360, 0f),
        )
        val decoded = BasalPdCurve.decode(BasalPdCurve.encode(points))
        assertEquals(points, decoded)
    }

    @Test
    fun lookbackFollowsCurveEnd() {
        val short = listOf(IobCurvePoint(0, 0f), IobCurvePoint(120, 0f))
        assertEquals(BasalIobMath.LOOKBACK_MS, BasalPdCurve.lookbackMs(short))
        val long = listOf(IobCurvePoint(0, 0f), IobCurvePoint(480, 0f))
        assertTrue(BasalPdCurve.lookbackMs(long) >= 480L * 60_000L)
    }
}
