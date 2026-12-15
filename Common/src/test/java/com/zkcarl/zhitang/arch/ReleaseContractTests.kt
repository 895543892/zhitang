package com.zkcarl.zhitang.arch

import java.io.File
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * In-app updates fail closed if the install identity drifts: the APK name, the
 * default applicationId, or versionCode going backwards. Same 1.0 / 1033 rebuilds
 * stay allowed; a new versionName must raise versionCode.
 */
class ReleaseContractTests {
    private val moduleRoot = File("").absoluteFile.let { working ->
        generateSequence(working) { it.parentFile }
            .firstOrNull { File(it, "src/main/java/com/zkcarl/zhitang/MessageSender.kt").exists() }
            ?: working
    }

    // Last shipping tag on main (1.2.101 / versionCode 1130). Rebuilds of the
    // same name stay allowed; a new versionName must raise versionCode.
    private val lastPublishedName = "1.2.101"
    private val lastPublishedCode = 1130

    @Test
    fun installIdentityStaysOnThePublishedContract() {
        val gradle = File(moduleRoot, "build.gradle").readText()
        val name = Regex("""(?m)^\s*appVersionName\s*=\s*'([^']+)'""").find(gradle)!!.groupValues[1]
        val code = Regex("""(?m)^\s*appVersionCode\s*=\s*(\d+)""").find(gradle)!!.groupValues[1].toInt()

        assertTrue(
            "default applicationId must stay com.zkcarl.zhitang",
            Regex("""(?m)^\s*applicationId\s*=\s*"com\.zkcarl\.zhitang"""").containsMatchIn(gradle),
        )
        assertTrue(
            "APK filename must start with zhitang- (ASCII release uploads)",
            gradle.contains("outputFileName.set(\"zhitang-\${appVersionName}\${suffix}.apk\")"),
        )
        assertTrue("versionCode $code is below last published $lastPublishedCode", code >= lastPublishedCode)
        if (name != lastPublishedName) {
            assertTrue(
                "versionName $name changed from $lastPublishedName, so versionCode must exceed $lastPublishedCode",
                code > lastPublishedCode,
            )
        }
    }
}
