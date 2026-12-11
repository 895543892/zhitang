package com.zkcarl.zhitang.ui

import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

/**
 * Keeps the first Preview surfaces from regressing to global singleton reads.
 * Full Roborazzi screenshot CI is the next step once these stay parameterized.
 */
class AlertSettingsPreviewContractTests {
    private fun repoRoot(): File {
        var dir = File(".").absoluteFile
        repeat(8) {
            if (File(dir, "Common/src/mobile/java/com/zkcarl/zhitang/ui/alerts/AlertSettingsScreen.kt").isFile) {
                return dir
            }
            dir = dir.parentFile ?: error("repo root not found")
        }
        error("repo root not found")
    }

    private fun source(relative: String): String =
        File(repoRoot(), relative).readText()

    @Test
    fun alertSettingsAcceptsIsMmolParameter() {
        val body = source("Common/src/mobile/java/com/zkcarl/zhitang/ui/alerts/AlertSettingsScreen.kt")
        assertTrue(body.contains("isMmol: Boolean = Applic.unit == 1"))
        assertTrue(body.contains("@Preview(name = \"Alert card · mmol\""))
        assertTrue(body.contains("@Preview(name = \"Alert card · mg/dL\""))
    }

    @Test
    fun dashboardHeroPreviewIsParameterized() {
        val body = source("Common/src/mobile/java/com/zkcarl/zhitang/ui/DashboardPreviews.kt")
        assertTrue(body.contains("fun DashboardGlucoseHeroPreviewContent"))
        assertTrue(body.contains("isMmol: Boolean"))
        assertTrue(!body.contains("Applic.unit"))
        assertTrue(!body.contains("Natives."))
    }
}
