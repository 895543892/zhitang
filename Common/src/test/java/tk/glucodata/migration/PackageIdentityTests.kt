package tk.glucodata.migration

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PackageIdentityTests {
    @Test
    fun canonicalIdIsTheZhitangPackage() {
        assertEquals("com.zkcarl.zhitang", PackageIdentity.CANONICAL_APPLICATION_ID)
        assertEquals("com.zkcarl.zhitang.legacydata", PackageIdentity.authorityFor("com.zkcarl.zhitang"))
        assertEquals("tk.glucodata.ng.legacydata", PackageIdentity.authorityFor("tk.glucodata.ng"))
    }

    @Test
    fun legacyListDoesNotIncludeUpstreamJuggluco() {
        assertFalse(PackageIdentity.LEGACY_APPLICATION_IDS.contains("tk.glucodata"))
        assertTrue(PackageIdentity.LEGACY_APPLICATION_IDS.contains("tk.glucodata.ng"))
    }

    @Test
    fun overlayCandidateListDropsTheRunningPackage() {
        assertEquals(
            PackageIdentity.LEGACY_APPLICATION_IDS,
            PackageIdentity.legacyCandidates("com.zkcarl.zhitang")
        )
        assertFalse(
            PackageIdentity.legacyCandidates("tk.glucodata.ng").contains("tk.glucodata.ng")
        )
    }
}
