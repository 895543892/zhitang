package com.zkcarl.zhitang.license

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LicenseIntegrityTests {
    @Test
    fun allowedSigningPinsIncludeEveryoneKeystoreSha256() {
        val pins = LicenseIntegrity.ALLOWED_SIGNING_CERT_SHA256_HEX
        assertTrue(pins.isNotEmpty())
        assertTrue(
            pins.any {
                it.replace(":", "").equals(
                    "364FAA248FA32DA0DAFE11AB889415E9388B629B6E946D1A42D24E56C4E6669D",
                    ignoreCase = true,
                )
            },
        )
        assertEquals(64, pins.first().replace(":", "").length)
    }

    @Test
    fun wallClockGraceIsTwentyFourHoursNotFiveMinutes() {
        // Protects travelers: an 8-hour timezone rewind must stay inside grace.
        val graceField = LicenseIntegrity::class.java.getDeclaredField("CLOCK_GRACE_MS")
        graceField.isAccessible = true
        val grace = graceField.getLong(LicenseIntegrity)
        assertTrue(grace >= 24L * 60L * 60L * 1000L)
        val eightHours = 8L * 60L * 60L * 1000L
        val last = 1_700_000_000_000L
        val now = last - eightHours
        assertFalse(now + grace < last)
        val twentyFiveHours = 25L * 60L * 60L * 1000L
        assertTrue((last - twentyFiveHours) + grace < last)
    }
}
