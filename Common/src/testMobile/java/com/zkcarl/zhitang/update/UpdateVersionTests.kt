package com.zkcarl.zhitang.update

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Version ordering and artifact selection for the in-app updater.
 *
 * These two are the only places where a wrong answer is silently destructive: a bad comparison
 * offers a downgrade (or hides a real update forever), and a bad artifact match offers a `-dub`
 * or `-wear` APK that installs as a second app or not at all.
 */
class UpdateVersionTests {

    @Test
    fun `newer patch beats older patch`() {
        assertTrue(AppVersion.isNewer("1.1.0-Alpha", "1.0.9-Alpha"))
        assertFalse(AppVersion.isNewer("1.0.9-Alpha", "1.1.0-Alpha"))
    }

    @Test
    fun `identical versions are not newer`() {
        assertFalse(AppVersion.isNewer("1.1.0-Alpha", "1.1.0-Alpha"))
        assertEquals(0, AppVersion.compare("1.1.0-Alpha", "1.1.0-Alpha"))
    }

    @Test
    fun `leading v is ignored`() {
        assertEquals(0, AppVersion.compare("v1.1.0", "1.1.0"))
        assertTrue(AppVersion.isNewer("v1.2.0", "1.1.0"))
    }

    @Test
    fun `missing components count as zero`() {
        assertEquals(0, AppVersion.compare("1.1", "1.1.0"))
        assertTrue(AppVersion.isNewer("1.1.1", "1.1"))
    }

    @Test
    fun `final release outranks a qualifier of the same number`() {
        assertTrue(AppVersion.isNewer("1.1.0", "1.1.0-Alpha"))
        assertFalse(AppVersion.isNewer("1.1.0-Alpha", "1.1.0"))
    }

    @Test
    fun `qualifiers compare digit-aware, not lexicographically`() {
        // Plain string ordering would put Alpha10 before Alpha2.
        assertTrue(AppVersion.isNewer("1.1.0-Alpha10", "1.1.0-Alpha2"))
        assertTrue(AppVersion.isNewer("1.1.0-Alpha2", "1.1.0-Alpha"))
    }

    @Test
    fun `double digit minor sorts above single digit`() {
        assertTrue(AppVersion.isNewer("1.10.0-Alpha", "1.9.0-Alpha"))
    }

    @Test
    fun `mobile release picks the untagged apk`() {
        val assets = listOf(
            "知糖-1.1.0-Alpha.apk",
            "知糖-1.1.0-Alpha-dub.apk",
            "知糖-1.1.0-Alpha-dub2.apk",
            "知糖-1.1.0-Alpha-wear.apk",
            "update-manifest.json"
        )
        assertEquals(
            "知糖-1.1.0-Alpha.apk",
            UpdateArtifacts.selectAssetName(assets, "com.zkcarl.zhitang")
        )
    }

    @Test
    fun `ascii zhitang prefix is accepted for github uploads`() {
        val assets = listOf(
            "zhitang-1.2.5.apk",
            "zhitang-1.2.5-wear.apk",
            "update-manifest.json"
        )
        assertEquals(
            "zhitang-1.2.5.apk",
            UpdateArtifacts.selectAssetName(assets, "com.zkcarl.zhitang")
        )
        assertNull(UpdateArtifacts.selectAssetName(assets, "com.zkcarl.zhitang.dub"))
    }

    @Test
    fun `dub variants pick their own apk`() {
        val assets = listOf(
            "知糖-1.1.0-Alpha.apk",
            "知糖-1.1.0-Alpha-dub.apk",
            "知糖-1.1.0-Alpha-dub2.apk"
        )
        assertEquals(
            "知糖-1.1.0-Alpha-dub.apk",
            UpdateArtifacts.selectAssetName(assets, "com.zkcarl.zhitang.ng.dub")
        )
        assertEquals(
            "知糖-1.1.0-Alpha-dub2.apk",
            UpdateArtifacts.selectAssetName(assets, "com.zkcarl.zhitang.ng.dub2")
        )
    }

    @Test
    fun `a wear-dub build never matches the phone dub build`() {
        // "知糖-<v>-wear-dub.apk" ends with "-dub.apk"; a suffix test would take it.
        val assets = listOf("知糖-1.1.0-Alpha-wear-dub.apk")
        assertNull(UpdateArtifacts.selectAssetName(assets, "com.zkcarl.zhitang.ng.dub"))
        assertNull(UpdateArtifacts.selectAssetName(assets, "com.zkcarl.zhitang.ng"))
    }

    @Test
    fun `debug builds are never offered an artifact`() {
        val assets = listOf("知糖-1.1.0-Alpha.apk", "知糖-1.1.0-Alpha-debug.apk")
        assertNull(UpdateArtifacts.expectedTokens("com.zkcarl.zhitang.ng.debug"))
        assertNull(UpdateArtifacts.selectAssetName(assets, "com.zkcarl.zhitang.ng.debug"))
    }

    @Test
    fun `foreign filenames are ignored`() {
        val assets = listOf("OtherApp-1.1.0.apk", "知糖-1.1.0-Alpha.zip", "notes.txt")
        assertNull(UpdateArtifacts.selectAssetName(assets, "com.zkcarl.zhitang.ng"))
    }

    @Test
    fun `capitalized Zhitang prefix matches the phone apk`() {
        val assets = listOf("Zhitang-1.2.98.apk", "Zhitang-1.2.98-wear.apk")
        assertEquals(
            "Zhitang-1.2.98.apk",
            UpdateArtifacts.selectAssetName(assets, "com.zkcarl.zhitang"),
        )
    }
}
