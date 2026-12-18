package com.zkcarl.zhitang.hyperos

import android.content.Context
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import com.zkcarl.zhitang.Log
import com.zkcarl.zhitang.shizuku.ShizukuAccess

/**
 * Probe whether this device / package can render HyperOS Super Island / Focus
 * notifications. Every probe is soft-fail — OEM ContentProviders and properties
 * vanish across ROM builds.
 *
 * Ladder used by [HyperOsIslandPush]:
 * 1. Device supports island + [canShowFocus] → direct `miui.focus.param`
 * 2. Device supports island + Shizuku ready → CN bypass then notify
 * 3. Else → quiet ongoing notification only
 */
object HyperOsIslandCapability {
    private const val LOG_ID = "HyperOsIslandCap"
    private const val FOCUS_PROTOCOL = "notification_focus_protocol"
    private const val ISLAND_PROP = "persist.sys.feature.island"
    private const val FOCUS_PROVIDER = "content://miui.statusbar.notification.public"

    data class Snapshot(
        val xiaomiDevice: Boolean,
        val focusProtocol: Int,
        val islandFeature: Boolean,
        val canShowFocus: Boolean,
        val shizukuReady: Boolean,
    ) {
        /** HyperOS 3+ island protocol (official docs: protocol ≥ 3). */
        val supportsIsland: Boolean
            get() = xiaomiDevice && (focusProtocol >= 3 || islandFeature)

        val mode: Mode
            get() = when {
                !supportsIsland -> Mode.NOTIFICATION_ONLY
                canShowFocus -> Mode.DIRECT_FOCUS
                shizukuReady -> Mode.SHIZUKU_BYPASS
                else -> Mode.NOTIFICATION_ONLY
            }
    }

    enum class Mode {
        /** Post with `miui.focus.param`; SystemUI should draw the island. */
        DIRECT_FOCUS,
        /** CN allowlist blocked; briefly gate XMSF via Shizuku then notify. */
        SHIZUKU_BYPASS,
        /** Soft degrade: quiet ongoing notification, no island. */
        NOTIFICATION_ONLY,
    }

    @Volatile private var cached: Snapshot? = null

    fun invalidate() {
        cached = null
    }

    fun current(context: Context, force: Boolean = false): Snapshot {
        if (!force) cached?.let { return it }
        val snap = Snapshot(
            xiaomiDevice = isXiaomiDevice(),
            focusProtocol = focusProtocolVersion(context),
            islandFeature = islandFeatureEnabled(),
            canShowFocus = canShowFocus(context),
            shizukuReady = ShizukuAccess.isReady(),
        )
        cached = snap
        Log.i(
            LOG_ID,
            "xiaomi=${snap.xiaomiDevice} protocol=${snap.focusProtocol} " +
                "island=${snap.islandFeature} canFocus=${snap.canShowFocus} " +
                "shizuku=${snap.shizukuReady} → ${snap.mode}",
        )
        return snap
    }

    fun isXiaomiDevice(): Boolean {
        val m = Build.MANUFACTURER.orEmpty().lowercase()
        val b = Build.BRAND.orEmpty().lowercase()
        return m.contains("xiaomi") || m.contains("redmi") || m.contains("poco") ||
            b.contains("xiaomi") || b.contains("redmi") || b.contains("poco") ||
            b.contains("blackshark")
    }

    fun focusProtocolVersion(context: Context): Int =
        runCatching {
            Settings.System.getInt(context.contentResolver, FOCUS_PROTOCOL, 0)
        }.getOrDefault(0)

    fun islandFeatureEnabled(): Boolean =
        runCatching {
            val clazz = Class.forName("android.os.SystemProperties")
            val method = clazz.getDeclaredMethod("getBoolean", String::class.java, Boolean::class.javaPrimitiveType)
            method.invoke(null, ISLAND_PROP, false) as? Boolean ?: false
        }.getOrDefault(false)

    /**
     * Official SystemUI probe: whether this package may show Focus / Island.
     * Returns false on non-MIUI, when the provider is missing, or when denied.
     */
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
}
