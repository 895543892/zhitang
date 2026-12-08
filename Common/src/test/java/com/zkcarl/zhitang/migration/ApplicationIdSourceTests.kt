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
        assertTrue(gradle.contains("\"com.zkcarl.zhitang\""))
        assertTrue(gradle.contains("legacyPackage"))
        assertTrue(gradle.contains("\"com.zkcarl.zhitang.ng\""))
    }
}
