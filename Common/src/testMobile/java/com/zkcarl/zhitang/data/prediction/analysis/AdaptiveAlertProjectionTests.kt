package com.zkcarl.zhitang.data.prediction.analysis

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class AdaptiveAlertProjectionTests {
    @Test
    fun interpolatesBetweenFiveMinuteHorizons() {
        val horizons = intArrayOf(5, 10, 15, 20)
        val deltas = floatArrayOf(2f, 4f, 6f, 10f)
        assertEquals(0f, AdaptivePredictionStore.deltaAtMinutes(deltas, horizons, 0))
        assertEquals(2f, AdaptivePredictionStore.deltaAtMinutes(deltas, horizons, 5))
        assertEquals(3f, AdaptivePredictionStore.deltaAtMinutes(deltas, horizons, 7)!!, 0.001f)
        assertEquals(10f, AdaptivePredictionStore.deltaAtMinutes(deltas, horizons, 20))
        assertEquals(10f, AdaptivePredictionStore.deltaAtMinutes(deltas, horizons, 45))
    }

    @Test
    fun skipsANonFiniteSegment() {
        val horizons = intArrayOf(5, 10)
        val deltas = floatArrayOf(Float.NaN, 4f)
        assertNull(AdaptivePredictionStore.deltaAtMinutes(deltas, horizons, 7))
        assertEquals(4f, AdaptivePredictionStore.deltaAtMinutes(deltas, horizons, 10))
    }
}
