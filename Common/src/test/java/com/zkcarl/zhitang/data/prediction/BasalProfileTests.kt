package com.zkcarl.zhitang.data.prediction

import java.time.LocalDate
import java.time.ZoneOffset
import java.util.TimeZone
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class BasalProfileTests {
    private val utc: TimeZone = TimeZone.getTimeZone("UTC")

    @Test
    fun flatRateDailyTotalIsRateTimes24() {
        val profile = BasalProfile.single(1.25f)
        assertEquals(30f, profile.dailyTotalUnits(), 0.01f)
    }

    @Test
    fun splitBlocksCoverDayWithoutGaps() {
        val profile = BasalProfile.single(1f)
            .addBlock(6 * 60)
            .updateBlock(6 * 60, 1.5f)
            .addBlock(22 * 60)
            .updateBlock(22 * 60, 0.8f)
        assertEquals(3, profile.blocks.size)
        assertEquals(1f, profile.rateAtMinute(0), 0f)
        assertEquals(1.5f, profile.rateAtMinute(6 * 60), 0f)
        assertEquals(0.8f, profile.rateAtMinute(22 * 60), 0f)
        assertEquals(0.8f, profile.rateAtMinute(23 * 60 + 59), 0f)
        val expected = 1f * 6 + 1.5f * 16 + 0.8f * 2
        assertEquals(expected, profile.dailyTotalUnits(), 0.05f)
    }

    @Test
    fun encodeRoundTrip() {
        val profile = BasalProfile.single(0.9f).addBlock(12 * 60).updateBlock(12 * 60, 1.1f)
        val decoded = BasalProfile.decode(profile.encode())
        assertEquals(profile.blocks, decoded.blocks)
    }

    @Test
    fun rateAtUsesTimezoneClock() {
        val ts = LocalDate.of(2024, 6, 1).atTime(8, 0).toInstant(ZoneOffset.UTC).toEpochMilli()
        val profile = BasalProfile.single(0.5f).addBlock(8 * 60).updateBlock(8 * 60, 2f)
        assertEquals(2f, profile.rateAt(ts, utc), 0f)
        assertTrue(profile.rateAt(ts - 60_000L, utc) < 2f)
    }
}
