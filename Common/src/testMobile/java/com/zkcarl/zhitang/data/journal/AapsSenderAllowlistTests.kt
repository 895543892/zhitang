package com.zkcarl.zhitang.data.journal

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AapsSenderAllowlistTests {
    @Test
    fun acceptsOfficialAapsPackages() {
        assertTrue(AapsSenderAllowlist.isAllowedPackage("info.nightscout.androidaps"))
        assertTrue(AapsSenderAllowlist.isAllowedPackage("info.nightscout.client"))
        assertTrue(AapsSenderAllowlist.isAllowedPackage("info.nightscout.androidaps.nsclient"))
    }

    @Test
    fun acceptsNightscoutPrefixedForks() {
        assertTrue(AapsSenderAllowlist.isAllowedPackage("info.nightscout.androidaps.fork"))
        assertTrue(AapsSenderAllowlist.isAllowedPackage("org.nightscout.custom"))
    }

    @Test
    fun rejectsUnrelatedPackages() {
        assertFalse(AapsSenderAllowlist.isAllowedPackage(null))
        assertFalse(AapsSenderAllowlist.isAllowedPackage(""))
        assertFalse(AapsSenderAllowlist.isAllowedPackage("com.malware.fakeaaps"))
        assertFalse(AapsSenderAllowlist.isAllowedPackage("com.zkcarl.zhitang"))
    }
}
