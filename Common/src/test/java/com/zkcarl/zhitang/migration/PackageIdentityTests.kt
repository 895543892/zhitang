package com.zkcarl.zhitang.migration

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PackageIdentityTests {
    @Test
    fun canonicalIdIsTheZhitangPackage() {
        assertEquals("com.zkcarl.zhitang", PackageIdentity.CANONICAL_APPLICATION_ID)
        assertEquals("com.zkcarl.zhitang.legacydata", PackageIdentity.authorityFor("com.zkcarl.zhitang"))
        assertEquals("com.zkcarl.zhitang.ng.legacydata", PackageIdentity.authorityFor("com.zkcarl.zhitang.ng"))
    }

    @Test
    fun legacyListDoesNotIncludeUpstreamZhitang() {
        assertFalse(PackageIdentity.LEGACY_APPLICATION_IDS.contains("com.zkcarl.zhitang"))
        assertTrue(PackageIdentity.LEGACY_APPLICATION_IDS.contains("com.zkcarl.zhitang.ng"))
    }

    @Test
    fun overlayCandidateListDropsTheRunningPackage() {
        assertEquals(
            PackageIdentity.LEGACY_APPLICATION_IDS,
            PackageIdentity.legacyCandidates("com.zkcarl.zhitang")
        )
        assertFalse(
            PackageIdentity.legacyCandidates("com.zkcarl.zhitang.ng").contains("com.zkcarl.zhitang.ng")
        )
    }
}
