package com.zkcarl.zhitang.migration

import java.io.File
import org.junit.Assert.assertTrue
import org.junit.Test

class ApplicationIdSourceTests {
    @Test
    fun defaultApplicationIdIsZhitangUnlessLegacyBridge() {
        val gradle = File("").absoluteFile.let { working ->
            generateSequence(working) { it.parentFile }
                .firstOrNull { File(it, "src/main/java/com/zkcarl/zhitang/MessageSender.kt").exists() }
                ?: working
        }.resolve("build.gradle").readText()
        // 1.2.101+: install identity is fixed to com.zkcarl.zhitang (legacyPackage bridge retired).
        assertTrue(Regex("""(?m)^\s*applicationId\s*=\s*"com\.zkcarl\.zhitang"""").containsMatchIn(gradle))
        assertTrue(gradle.contains("outputFileName.set(\"zhitang-\${appVersionName}\${suffix}.apk\")"))
    }
}
