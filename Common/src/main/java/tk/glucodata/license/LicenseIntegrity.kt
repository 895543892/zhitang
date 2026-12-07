package tk.glucodata.license

import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Debug
import tk.glucodata.BuildConfig
import java.security.MessageDigest

internal object LicenseIntegrity {
    private const val CLOCK_GRACE_MS = 5 * 60 * 1000L
    private const val KEY_LAST_SEEN = "last_seen_ms"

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

    fun clockOk(context: Context, now: Long): Boolean {
        val prefs = context.applicationContext.getSharedPreferences("zhitang_license", Context.MODE_PRIVATE)
        val last = prefs.getLong(KEY_LAST_SEEN, 0L)
        if (last > 0L && now + CLOCK_GRACE_MS < last) return false
        if (now > last) {
            prefs.edit().putLong(KEY_LAST_SEEN, now).apply()
        }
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
        val expected = expectedPin()
        return MessageDigest.isEqual(digest, expected)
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

    private fun expectedPin(): ByteArray = byteArrayOf(
        0x36, 0x4F, 0xAA.toByte(), 0x24, 0x8F.toByte(), 0xA3.toByte(), 0x2D, 0xA0.toByte(),
        0xDA.toByte(), 0xFE.toByte(), 0x11, 0xAB.toByte(), 0x88.toByte(), 0x94.toByte(), 0x15, 0xE9.toByte(),
        0x38, 0x8B.toByte(), 0x62, 0x9B.toByte(), 0x6E, 0x94.toByte(), 0x6D, 0x1A,
        0x42, 0xD2.toByte(), 0x4E, 0x56, 0xC4.toByte(), 0xE6.toByte(), 0x66, 0x9D.toByte(),
    )
}
