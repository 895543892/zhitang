package com.zkcarl.zhitang.hyperos

import android.content.Context
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import com.zkcarl.zhitang.Log
import com.zkcarl.zhitang.shizuku.ShizukuAccess

/**
 * Probe HyperOS Super Island / Focus capability. Soft-fail everywhere.
 *
 * Important CN finding (HyperOS 3/4 field reports + HyperBridge):
 * - `canShowFocus=true` does **not** mean `miui.focus.param` is accepted —
 *   Xiaomi still authenticates via MiPush/XMSF / APP_ID on many CN builds.
 * - HyperOS 4 also promotes AOSP ongoing + `shortCriticalText` into the island
 *   **without** Focus APP_ID — that is the reliable CN path on API 36+.
 */
object HyperOsIslandCapability {
    private const val LOG_ID = "HyperOsIslandCap"
    private const val FOCUS_PROTOCOL = "notification_focus_protocol"
    private const val ISLAND_PROP = "persist.sys.feature.island"
    private const val FOCUS_PROVIDER = "content://miui.statusbar.notification.public"

    data class Snapshot(
        val xiaomiDevice: Boolean,
        val cnRom: Boolean,
        val focusProtocol: Int,
        val islandFeature: Boolean,
        val canShowFocus: Boolean,
        val shizukuReady: Boolean,
        val apiLevel: Int = Build.VERSION.SDK_INT,
    ) {
        /** Declared HyperOS island / Focus protocol surface. */
        val supportsIsland: Boolean
            get() = xiaomiDevice && (focusProtocol >= 3 || islandFeature || cnRom || apiLevel >= 36)

        /** AOSP promoted-ongoing text path (HyperOS 4 island without Focus APP_ID). */
        val supportsAospIsland: Boolean
            get() = xiaomiDevice && apiLevel >= 36 && (islandFeature || focusProtocol >= 3 || cnRom)

        val mode: Mode
            get() = when {
                !xiaomiDevice -> Mode.NOTIFICATION_ONLY
                // CN: always prefer Shizuku XMSF blip when ready — canShowFocus lies.
                cnRom && shizukuReady -> Mode.SHIZUKU_BYPASS
                // HyperOS 4 / API 36+: promoted ongoing + shortCriticalText (no APP_ID).
                supportsAospIsland -> Mode.AOSP_PROMOTED
                canShowFocus && !cnRom -> Mode.DIRECT_FOCUS
                shizukuReady -> Mode.SHIZUKU_BYPASS
                else -> Mode.NOTIFICATION_ONLY
            }
    }

    enum class Mode {
        /** Global/EEA-style: post with `miui.focus.param` as this package. */
        DIRECT_FOCUS,
        /** API 36+ promoted ongoing + shortCriticalText (HyperOS 4 CN-friendly). */
        AOSP_PROMOTED,
        /** CN allowlist / MiPush auth: gate XMSF then notify with focus extras. */
        SHIZUKU_BYPASS,
        /** Quiet ongoing only. */
        NOTIFICATION_ONLY,
    }

    @Volatile private var cached: Snapshot? = null

    fun invalidate() {
        cached = null
    }

    fun current(context: Context, force: Boolean = false): Snapshot {
        if (!force) cached?.let { return it }
        val xiaomi = isXiaomiDevice()
        val snap = Snapshot(
            xiaomiDevice = xiaomi,
            cnRom = xiaomi && isCnRom(),
            focusProtocol = focusProtocolVersion(context),
            islandFeature = islandFeatureEnabled(),
            canShowFocus = canShowFocus(context),
            shizukuReady = ShizukuAccess.isReady(),
            apiLevel = Build.VERSION.SDK_INT,
        )
        cached = snap
        Log.i(
            LOG_ID,
            "xiaomi=${snap.xiaomiDevice} cn=${snap.cnRom} api=${snap.apiLevel} " +
                "protocol=${snap.focusProtocol} island=${snap.islandFeature} " +
                "canFocus=${snap.canShowFocus} shizuku=${snap.shizukuReady} → ${snap.mode}",
        )
        return snap
    }

    fun diagnosticLine(context: Context): String {
        val s = current(context, force = true)
        return "api=${s.apiLevel} cn=${s.cnRom} protocol=${s.focusProtocol} " +
            "island=${s.islandFeature} canFocus=${s.canShowFocus} " +
            "shizuku=${s.shizukuReady} mode=${s.mode}"
    }

    fun isXiaomiDevice(): Boolean {
        val m = Build.MANUFACTURER.orEmpty().lowercase()
        val b = Build.BRAND.orEmpty().lowercase()
        return m.contains("xiaomi") || m.contains("redmi") || m.contains("poco") ||
            b.contains("xiaomi") || b.contains("redmi") || b.contains("poco") ||
            b.contains("blackshark") ||
            systemProperty("ro.miui.ui.version.name").isNotBlank() ||
            systemProperty("ro.mi.os.version.name").isNotBlank()
    }

    /** CN HyperOS fingerprint / region markers (CNXM, ro.miui.region=CN, …). */
    fun isCnRom(): Boolean {
        val region = systemProperty("ro.miui.region").ifBlank {
            systemProperty("ro.product.locale.region")
        }
        if (region.equals("CN", ignoreCase = true)) return true
        val display = Build.DISPLAY.orEmpty()
        val finger = Build.FINGERPRINT.orEmpty()
        val hay = "$display $finger ${systemProperty("ro.build.version.incremental")}"
        return hay.contains("CNXM", ignoreCase = true) ||
            hay.contains("CNXC", ignoreCase = true) ||
            Regex("""\bCN[A-Z]{2,}\b""").containsMatchIn(hay)
    }

    fun focusProtocolVersion(context: Context): Int =
        runCatching {
            Settings.System.getInt(context.contentResolver, FOCUS_PROTOCOL, 0)
        }.getOrDefault(0)

    fun islandFeatureEnabled(): Boolean =
        systemPropertyBoolean(ISLAND_PROP, false)

    fun canShowFocus(context: Context): Boolean =
        runCatching {
            val extras = Bundle().apply {
                putString("package", context.packageName)
            }
            val uri = Uri.parse(FOCUS_PROVIDER)
            context.contentResolver.call(uri, "canShowFocus", null, extras)
                ?.getBoolean("canShowFocus", false)
                ?: false
        }.getOrDefault(false)

    private fun systemProperty(key: String): String =
        runCatching {
            val clazz = Class.forName("android.os.SystemProperties")
            val method = clazz.getDeclaredMethod("get", String::class.java, String::class.java)
            method.invoke(null, key, "") as? String ?: ""
        }.getOrDefault("")

    private fun systemPropertyBoolean(key: String, default: Boolean): Boolean =
        runCatching {
            val clazz = Class.forName("android.os.SystemProperties")
            val method = clazz.getDeclaredMethod(
                "getBoolean",
                String::class.java,
                Boolean::class.javaPrimitiveType,
            )
            method.invoke(null, key, default) as? Boolean ?: default
        }.getOrDefault(default)
}
