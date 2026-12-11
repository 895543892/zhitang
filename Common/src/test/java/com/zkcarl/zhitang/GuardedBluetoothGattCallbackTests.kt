package com.zkcarl.zhitang

import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

/**
 * Source-level contracts for the P0 BLE crash guard: the framework must never
 * see a raw SuperGattCallback, and CrashGuard must leave a breadcrumb file.
 */
class GuardedBluetoothGattCallbackTests {
    private fun repoRoot(): File {
        var dir = File(".").absoluteFile
        repeat(8) {
            if (File(dir, "Common/src/main/java/com/zkcarl/zhitang/SuperGattCallback.java").isFile) return dir
            dir = dir.parentFile ?: error("repo root not found")
        }
        error("repo root not found")
    }

    private fun source(relative: String): String =
        File(repoRoot(), relative).takeIf { it.isFile }?.readText()
            ?: error("missing $relative")

    @Test
    fun connectGattRegistersGuardedCallbackNotRawThis() {
        val body = source("Common/src/main/java/com/zkcarl/zhitang/SuperGattCallback.java")
        assertTrue(body.contains("asGuardedCallback()"))
        assertTrue(body.contains("device.connectGatt(Applic.app, cb.useAutoConnect(), guarded"))
        assertTrue(!body.contains("device.connectGatt(Applic.app, cb.useAutoConnect(), cb,"))
        assertTrue(!body.contains("device.connectGatt(Applic.app, cb.useAutoConnect(), cb);"))
    }

    @Test
    fun crashGuardInstalledInApplicOnCreate() {
        val body = source("Common/src/main/java/com/zkcarl/zhitang/Applic.java")
        assertTrue(body.contains("CrashGuard.install(this)"))
        assertTrue(body.contains("bleRetryScheduler"))
    }

    @Test
    fun tryerUsesBleRetryNotSchedulerSleep() {
        for (path in listOf(
            "Common/src/main/java/com/zkcarl/zhitang/AccuGattCallback.java",
            "Common/src/main/java/com/zkcarl/zhitang/DexGattCallback.java",
            "Common/src/mobile/java/com/zkcarl/zhitang/SiGattCallback.java",
            "Common/src/wear/java/com/zkcarl/zhitang/SiGattCallback.java",
        )) {
            val body = source(path)
            assertTrue("$path should call bleTry", body.contains("bleTry(() -> connected, worked)"))
            // Active tryer implementations are a one-liner through bleTry; anything
            // longer is a leftover sleep loop (ignore block comments).
            val tryer = Regex("""private\s+void\s+tryer\s*\([^)]*\)\s*\{([^}]*)\}""")
                .find(body)?.groupValues?.get(1).orEmpty()
            assertTrue("$path tryer should delegate to bleTry", tryer.contains("bleTry"))
            assertTrue("$path tryer must not sleep", !tryer.contains("sleep("))
        }
    }
}
