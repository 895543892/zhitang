package tk.glucodata.migration

import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.rules.TemporaryFolder
import org.junit.Rule

class LegacyDataLayoutTests {
    @JvmField
    @Rule
    val folder = TemporaryFolder()

    @Test
    fun sanitizeRejectsParentAndAbsoluteSegments() {
        assertNull(LegacyDataLayout.sanitizeRelative("../settings.dat"))
        assertNull(LegacyDataLayout.sanitizeRelative("/settings.dat"))
        assertNull(LegacyDataLayout.sanitizeRelative("sensors/../settings.dat"))
        assertNull(LegacyDataLayout.sanitizeRelative("sensors//x"))
        assertEquals("sensors/D76C/data", LegacyDataLayout.sanitizeRelative("sensors/D76C/data"))
    }

    @Test
    fun resolveStaysInsideRoot() {
        val root = folder.newFolder("files")
        val inside = LegacyDataLayout.resolveUnder(root, "sensors/abc")
        assertNotNull(inside)
        assertTrue(inside!!.path.startsWith(root.canonicalPath))
        assertNull(LegacyDataLayout.resolveUnder(root, "../databases/x"))
    }

    @Test
    fun packageNamedPreferencesFollowTheNewApplicationId() {
        assertEquals(
            "com.zkcarl.zhitang_preferences.xml",
            LegacyDataLayout.mappedFileName(
                LegacyDataLayout.SHARED_PREFS,
                "tk.glucodata.ng_preferences.xml",
                "tk.glucodata.ng",
                "com.zkcarl.zhitang"
            )
        )
        assertEquals(
            "tk.glucodata_preferences.xml",
            LegacyDataLayout.mappedFileName(
                LegacyDataLayout.SHARED_PREFS,
                "tk.glucodata_preferences.xml",
                "tk.glucodata.ng",
                "com.zkcarl.zhitang"
            )
        )
        assertEquals(
            "sensors/x",
            LegacyDataLayout.mappedFileName(
                LegacyDataLayout.FILES,
                "sensors/x",
                "tk.glucodata.ng",
                "com.zkcarl.zhitang"
            )
        )
    }

    @Test
    fun nativeSettingsAndMarkerAreDistinctFiles() {
        val files = folder.newFolder("app-files")
        assertFalse(LegacyDataLayout.hasNativeSettings(files))
        File(files, "settings.dat").writeText("x")
        assertTrue(LegacyDataLayout.hasNativeSettings(files))
        assertEquals(".package_migrated", LegacyDataLayout.markerFile(files).name)
    }
}
