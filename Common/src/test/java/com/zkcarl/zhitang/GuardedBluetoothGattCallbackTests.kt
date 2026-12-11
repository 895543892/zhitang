package com.zkcarl.zhitang

import android.bluetooth.BluetoothGatt
import android.bluetooth.BluetoothGattCallback
import android.bluetooth.le.ScanCallback
import android.bluetooth.le.ScanResult
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config
import java.io.File

/**
 * Behavioral contracts for the BLE crash guards: exceptions inside framework
 * callbacks must not escape, and CrashGuard must persist readable breadcrumbs.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class GuardedBluetoothGattCallbackTests {

    @Test
    fun securityExceptionInGattCallbackDoesNotEscape() {
        val failures = mutableListOf<String>()
        val delegate = object : BluetoothGattCallback() {
            override fun onConnectionStateChange(gatt: BluetoothGatt?, status: Int, newState: Int) {
                throw SecurityException("BLUETOOTH_CONNECT")
            }
        }
        val guarded = GuardedGattCallback(delegate) { what, _ -> failures.add(what) }
        guarded.onConnectionStateChange(null, 0, 2)
        assertEquals(listOf("onConnectionStateChange"), failures)
    }

    @Test
    fun emptyFailureHandlerStillSwallows() {
        val delegate = object : BluetoothGattCallback() {
            override fun onServicesDiscovered(gatt: BluetoothGatt?, status: Int) {
                throw SecurityException("revoked")
            }
        }
        // A no-op / null-safe failure path must not rethrow either.
        val guarded = GuardedGattCallback(delegate) { _, _ -> }
        guarded.onServicesDiscovered(null, 0)
    }

    @Test
    fun securityExceptionInScanCallbackDoesNotEscape() {
        val failures = mutableListOf<String>()
        val delegate = object : ScanCallback() {
            override fun onScanResult(callbackType: Int, result: ScanResult?) {
                throw SecurityException("BLUETOOTH_CONNECT")
            }
        }
        val guarded = GuardedScanCallback(delegate) { what, _ -> failures.add(what) }
        guarded.onScanResult(1, null)
        assertEquals(listOf("onScanResult"), failures)
    }

    @Test
    fun crashGuardWritesTwoBreadcrumbsAndSurvivesWriteFailures() {
        val context = RuntimeEnvironment.getApplication()
        CrashGuard.clear(context)
        val file = CrashGuard.breadcrumbFile(context)
        assertFalse(file.exists())

        CrashGuard.writeBreadcrumb(context, Thread.currentThread(), RuntimeException("first"))
        CrashGuard.writeBreadcrumb(context, Thread.currentThread(), IllegalStateException("second"))
        assertTrue(file.isFile)
        val text = file.readText()
        assertTrue(text.contains("first"))
        assertTrue(text.contains("second"))
        assertEquals(2, text.lineSequence().count { it.startsWith("==== ") })

        // writeBreadcrumb must never throw even when the destination is hostile.
        val blocked = File(context.filesDir, CrashGuard.FILE_NAME)
        blocked.delete()
        blocked.mkdirs() // same path as a directory → FileOutputStream fails
        try {
            CrashGuard.writeBreadcrumb(context, Thread.currentThread(), RuntimeException("blocked"))
        } finally {
            blocked.delete()
        }
    }

    @Test
    fun crashGuardRotatesAtCapAndRecordsNonfatal() {
        val context = RuntimeEnvironment.getApplication()
        CrashGuard.clear(context)
        val file = CrashGuard.breadcrumbFile(context)
        // Seed a file already at the soft cap so the next append rotates.
        file.writeBytes(ByteArray(CrashGuard.MAX_BYTES.toInt()) { 'x'.code.toByte() })
        assertTrue(file.length() >= CrashGuard.MAX_BYTES)
        CrashGuard.writeBreadcrumb(context, Thread.currentThread(), RuntimeException("after-rotate"))
        val prev = CrashGuard.previousBreadcrumbFile(context)
        assertTrue(prev.isFile)
        assertTrue(file.readText().contains("after-rotate"))

        CrashGuard.install(context)
        CrashGuard.recordFailure(context, "sensor-A", "onConnectionStateChange", SecurityException("revoked"))
        val nonfatal = CrashGuard.nonfatalSnapshot()
        assertTrue(nonfatal.any { it.contains("sensor-A") && it.contains("onConnectionStateChange") })
        val exported = CrashGuard.readForExport(context)
        assertTrue(exported.contains("after-rotate"))
        assertTrue(exported.contains("nonfatal"))
        assertTrue(file.readText().contains("nonfatal"))
    }
}
