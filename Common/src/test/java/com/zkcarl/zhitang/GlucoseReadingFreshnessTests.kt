package com.zkcarl.zhitang

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class GlucoseReadingFreshnessTests {
    private val now = 1_700_000_000_000L

    @Test
    fun missingTimestampIsUnknown() {
        assertEquals(GlucoseReadingFreshness.Band.UNKNOWN, GlucoseReadingFreshness.band(null, now))
        assertEquals(GlucoseReadingFreshness.Band.UNKNOWN, GlucoseReadingFreshness.band(0L, now))
        assertEquals(GlucoseReadingFreshness.Band.UNKNOWN, GlucoseReadingFreshness.band(-1L, now))
        assertNull(GlucoseReadingFreshness.nextBandChangeDelayMs(null, now))
        assertNull(GlucoseReadingFreshness.nextBandChangeDelayMs(0L, now))
    }

    @Test
    fun freshThroughSixMinutesInclusive() {
        assertEquals(
            GlucoseReadingFreshness.Band.FRESH,
            GlucoseReadingFreshness.band(now, now),
        )
        assertEquals(
            GlucoseReadingFreshness.Band.FRESH,
            GlucoseReadingFreshness.band(now - GlucoseReadingFreshness.FRESH_MAX_MS, now),
        )
    }

    @Test
    fun agingAfterSixThroughFifteenMinutesInclusive() {
        assertEquals(
            GlucoseReadingFreshness.Band.AGING,
            GlucoseReadingFreshness.band(now - GlucoseReadingFreshness.FRESH_MAX_MS - 1L, now),
        )
        assertEquals(
            GlucoseReadingFreshness.Band.AGING,
            GlucoseReadingFreshness.band(now - GlucoseReadingFreshness.AGING_MAX_MS, now),
        )
    }

    @Test
    fun staleAfterFifteenMinutes() {
        assertEquals(
            GlucoseReadingFreshness.Band.STALE,
            GlucoseReadingFreshness.band(now - GlucoseReadingFreshness.AGING_MAX_MS - 1L, now),
        )
    }

    @Test
    fun nextDelayWakesAtBandEdgesThenStops() {
        val freshAge = 2L * 60_000L
        val freshDelay = GlucoseReadingFreshness.nextBandChangeDelayMs(now - freshAge, now)
        assertEquals(GlucoseReadingFreshness.FRESH_MAX_MS - freshAge + 1L, freshDelay)

        val agingAge = 10L * 60_000L
        val agingDelay = GlucoseReadingFreshness.nextBandChangeDelayMs(now - agingAge, now)
        assertEquals(GlucoseReadingFreshness.AGING_MAX_MS - agingAge + 1L, agingDelay)

        assertNull(
            GlucoseReadingFreshness.nextBandChangeDelayMs(
                now - GlucoseReadingFreshness.AGING_MAX_MS - 1L,
                now,
            ),
        )
        assertTrue(freshDelay!! > 0L && agingDelay!! > 0L)
    }
}
