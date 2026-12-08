package com.zkcarl.zhitang.license

import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Debug
import android.os.SystemClock
import com.zkcarl.zhitang.BuildConfig
import java.security.MessageDigest

internal object LicenseIntegrity {
    /** Wall-clock rollback tolerance (travel / timezone / manual adjust). */
    private const val CLOCK_GRACE_MS = 24L * 60L * 60L * 1000L
    private const val KEY_LAST_SEEN = "last_seen_ms"
    private const val KEY_LAST_ELAPSED = "last_elapsed_realtime_ms"

    /**
     * SHA-256 digests of allowed APK signing certificates (uppercase hex).
     * Certificate rotation: append the new cert here before shipping a re-signed build.
     * Kept in sync with Common/everyone.keystore via scripts/dist/release-contract.py.
     */
    val ALLOWED_SIGNING_CERT_SHA256_HEX: List<String> = listOf(
        "364FAA248FA32DA0DAFE11AB889415E9388B629B6E946D1A42D24E56C4E6669D",
    )

    fun releaseHardening(): Boolean = BuildConfig.isReleaseID != 0

    fun environmentOk(context: Context): Boolean {
        if (!releaseHardening()) return true
        if (debuggable(context) || Debug.isDebuggerConnected() || Debug.waitingForDebugger()) {
            return false
        }
        if (LicenseNative.available && LicenseNative.runtimeHostile()) return false
        if (!apkSignatureOk(context)) return false
        return true
    }

    /**
     * Uptime ([SystemClock.elapsedRealtime]) is the primary progression signal.
     * Wall clock is only a coarse check with [CLOCK_GRACE_MS] so timezone travel
     * does not lock paid features. A true multi-day rollback still fails here;
     * that only degrades entitlement, never readings or alarms.
     */
    fun clockOk(context: Context, now: Long): Boolean {
        val prefs = context.applicationContext.getSharedPreferences("zhitang_license", Context.MODE_PRIVATE)
        val lastWall = prefs.getLong(KEY_LAST_SEEN, 0L)
        val lastElapsed = prefs.getLong(KEY_LAST_ELAPSED, 0L)
        val elapsed = SystemClock.elapsedRealtime()

        if (lastWall > 0L && now + CLOCK_GRACE_MS < lastWall) {
            return false
        }

        // Only advance markers while uptime moves forward (or first observation).
        if (lastElapsed > 0L && elapsed < lastElapsed) {
            return true
        }

        val followWall = lastWall == 0L || now >= lastWall || now + CLOCK_GRACE_MS >= lastWall
        val editor = prefs.edit().putLong(KEY_LAST_ELAPSED, elapsed)
        if (followWall) {
            editor.putLong(KEY_LAST_SEEN, now)
        }
        editor.apply()
        return true
    }

    private fun debuggable(context: Context): Boolean {
        val flags = context.applicationInfo.flags
        return flags and android.content.pm.ApplicationInfo.FLAG_DEBUGGABLE != 0
    }

    private fun apkSignatureOk(context: Context): Boolean {
        if (LicenseNative.available) {
            val nativeOk = runCatching { LicenseNative.apkIntact(context) }.getOrDefault(false)
            if (!nativeOk) return false
        }
        val digest = signingSha256(context) ?: return false
        return expectedPins().any { MessageDigest.isEqual(digest, it) }
    }

    private fun signingSha256(context: Context): ByteArray? = runCatching {
        val pm = context.packageManager
        val pkg = context.packageName
        val signatures = if (Build.VERSION.SDK_INT >= 28) {
            val info = pm.getPackageInfo(pkg, PackageManager.GET_SIGNING_CERTIFICATES)
            val signing = info.signingInfo ?: return@runCatching null
            if (signing.hasMultipleSigners()) signing.apkContentsSigners else signing.signingCertificateHistory
        } else {
            @Suppress("DEPRECATION")
            pm.getPackageInfo(pkg, PackageManager.GET_SIGNATURES).signatures
        }
        val first = signatures?.firstOrNull() ?: return@runCatching null
        MessageDigest.getInstance("SHA-256").digest(first.toByteArray())
    }.getOrNull()

    private fun expectedPins(): List<ByteArray> =
        ALLOWED_SIGNING_CERT_SHA256_HEX.map(::hexToBytes)

    private fun hexToBytes(hex: String): ByteArray {
        val clean = hex.trim().replace(":", "").uppercase()
        require(clean.length % 2 == 0) { "pin hex length" }
        return ByteArray(clean.length / 2) { i ->
            clean.substring(i * 2, i * 2 + 2).toInt(16).toByte()
        }
    }
}
