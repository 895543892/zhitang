package com.zkcarl.zhitang.shizuku

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.util.Log
import androidx.core.content.ContextCompat
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.regex.Pattern

/**
 * P1 diagnostics: grant READ_LOGS when possible, capture a redacted log + BLE
 * health snapshot for sharing from the Shizuku settings / readiness screens.
 */
object ShizukuDiagnostics {
    private const val TAG = "ShizukuDiagnostics"

    data class Bundle(
        val file: File,
        val summary: String,
    )

    fun ensureReadLogs(context: Context): Boolean {
        if (hasReadLogs(context)) return true
        if (!ShizukuAccess.isReady()) return false
        val pkg = context.packageName
        ShizukuShell.exec("pm grant $pkg android.permission.READ_LOGS")
        // Some builds also gate via appops.
        ShizukuShell.exec("appops set $pkg READ_LOGS allow")
        return hasReadLogs(context)
    }

    fun hasReadLogs(context: Context): Boolean =
        ContextCompat.checkSelfPermission(context, Manifest.permission.READ_LOGS) ==
            PackageManager.PERMISSION_GRANTED

    fun bluetoothHealthSnapshot(): String {
        if (!ShizukuAccess.isReady()) return "Shizuku not ready"
        val parts = mutableListOf<String>()
        parts += header("bluetooth")
        listOf(
            "cmd bluetooth_manager get-address",
            "settings get global bluetooth_on",
            "settings get secure bluetooth_hci_log",
            "dumpsys bluetooth_manager | head -n 80",
        ).forEach { cmd ->
            val r = ShizukuShell.exec(cmd)
            parts += "\$ $cmd"
            parts += r.combined.ifBlank { "(empty, exit=${r.exitCode})" }
            parts += ""
        }
        return parts.joinToString("\n")
    }

    fun restartBluetoothAdapter(): ShizukuShell.Result {
        if (!ShizukuAccess.isReady()) return ShizukuShell.Result(-1, "", "Shizuku not ready")
        // Soft cycle: disable then enable. Does not rewrite GATT state in-app.
        ShizukuShell.exec("svc bluetooth disable")
        // Sync shell helper (not suspend); keep Thread.sleep between disable/enable.
        try {
            Thread.sleep(800)
        } catch (_: InterruptedException) {
            Thread.currentThread().interrupt()
        }
        return ShizukuShell.exec("svc bluetooth enable")
    }

    fun exportDiagnosticBundle(context: Context): Bundle? {
        if (!ShizukuAccess.isReady()) return null
        ensureReadLogs(context)
        val outDir = File(context.cacheDir, "exports").apply { mkdirs() }
        outDir.listFiles { f -> f.name.startsWith("zhitang-shizuku-") }
            ?.forEach { it.delete() }
        val stamp = SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(Date())
        val file = File(outDir, "zhitang-shizuku-$stamp.txt")
        return try {
            val body = buildString {
                appendLine("知糖 Shizuku diagnostic")
                appendLine("time=$stamp")
                appendLine("sdk=${Build.VERSION.SDK_INT} release=${Build.VERSION.RELEASE}")
                appendLine("device=${Build.MANUFACTURER} ${Build.MODEL}")
                appendLine("package=${context.packageName}")
                appendLine()
                appendLine(bluetoothHealthSnapshot())
                appendLine()
                appendLine(header("oem"))
                appendLine(OemBackgroundProbe.probe(context).detail)
                appendLine()
                appendLine(header("logcat"))
                appendLine(redactedLogcat())
            }
            file.writeText(body)
            Bundle(file, "sdk=${Build.VERSION.SDK_INT}; log lines≈${body.lines().size}")
        } catch (t: Throwable) {
            Log.w(TAG, "export failed", t)
            file.delete()
            null
        }
    }

    private fun redactedLogcat(): String {
        val r = if (hasReadLogsViaShellOrPerm()) {
            ShizukuShell.exec("logcat -d -t 400 '*:W' 2>/dev/null || logcat -d -t 200")
        } else {
            ShizukuShell.exec("logcat -d -t 200")
        }
        if (!r.ok && r.combined.isBlank()) {
            return "(logcat unavailable: ${r.stderr.ifBlank { "exit ${r.exitCode}" }})"
        }
        return redact(r.stdout.ifBlank { r.combined })
    }

    private fun hasReadLogsViaShellOrPerm(): Boolean = true

    private fun header(name: String): String = "===== $name ====="

    private val MAC = Pattern.compile(
        """(?i)\b([0-9A-F]{2}:){5}[0-9A-F]{2}\b""",
    )
    private val LONG_HEX = Pattern.compile("""\b[0-9A-Fa-f]{16,}\b""")
    private val EMAIL = Pattern.compile(
        """[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}""",
    )
    private val PHONE = Pattern.compile("""(?<!\d)(?:\+?\d[\d\- ]{8,}\d)""")

    fun redact(raw: String): String {
        var text = raw
        text = MAC.matcher(text).replaceAll("XX:XX:XX:XX:XX:XX")
        text = EMAIL.matcher(text).replaceAll("[email]")
        text = PHONE.matcher(text).replaceAll("[phone]")
        text = LONG_HEX.matcher(text).replaceAll("[hex]")
        // Common sensor serial shapes (alphanumeric 8–20) next to Ottai/Libre tags.
        text = text.replace(Regex("""(?i)(serial|sensorId|sensor_id|SN)=([A-Za-z0-9\-_]{6,})""")) {
            "${it.groupValues[1]}=[id]"
        }
        return text
    }
}
