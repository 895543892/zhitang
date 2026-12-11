package com.zkcarl.zhitang.shizuku

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.provider.Settings

/**
 * Manufacturer background / autostart probing. Shizuku cannot flip every OEM
 * switch, but it can improve the readiness copy and deep-link target.
 */
object OemBackgroundProbe {

    data class Result(
        val manufacturer: String,
        val brand: String,
        val family: Family,
        val detail: String,
        val deepLinkAvailable: Boolean,
    )

    enum class Family {
        Stock,
        Xiaomi,
        Huawei,
        Oppo,
        Vivo,
        Samsung,
        Other,
    }

    fun probe(context: Context): Result {
        val manufacturer = Build.MANUFACTURER.orEmpty()
        val brand = Build.BRAND.orEmpty()
        val family = detectFamily(manufacturer, brand)
        val shellHint = if (ShizukuAccess.isReady()) shellAutostartHint(family) else null
        val deepLink = deepLinkIntent(context, family)
        val detail = buildString {
            append(familyLabel(family))
            if (shellHint != null) {
                append(" · ")
                append(shellHint)
            }
        }
        return Result(
            manufacturer = manufacturer,
            brand = brand,
            family = family,
            detail = detail,
            deepLinkAvailable = deepLink != null,
        )
    }

    fun openVendorPage(context: Context): Boolean {
        val family = detectFamily(Build.MANUFACTURER.orEmpty(), Build.BRAND.orEmpty())
        val intent = deepLinkIntent(context, family)
            ?: Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                data = android.net.Uri.parse("package:${context.packageName}")
            }
        return runCatching {
            context.startActivity(intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
            true
        }.getOrDefault(false)
    }

    fun detectFamily(manufacturer: String, brand: String): Family {
        val m = manufacturer.lowercase()
        val b = brand.lowercase()
        return when {
            listOf("xiaomi", "redmi", "poco", "blackshark").any { m.contains(it) || b.contains(it) } -> Family.Xiaomi
            listOf("huawei", "honor").any { m.contains(it) || b.contains(it) } -> Family.Huawei
            listOf("oppo", "realme", "oneplus").any { m.contains(it) || b.contains(it) } -> Family.Oppo
            listOf("vivo", "iqoo").any { m.contains(it) || b.contains(it) } -> Family.Vivo
            listOf("samsung").any { m.contains(it) || b.contains(it) } -> Family.Samsung
            listOf("google", "android").any { m.contains(it) || b.contains(it) } -> Family.Stock
            else -> Family.Other
        }
    }

    private fun familyLabel(family: Family): String = when (family) {
        Family.Stock -> "stock Android"
        Family.Xiaomi -> "MIUI / HyperOS"
        Family.Huawei -> "EMUI / Harmony"
        Family.Oppo -> "ColorOS / OxygenOS"
        Family.Vivo -> "OriginOS / Funtouch"
        Family.Samsung -> "One UI"
        Family.Other -> "OEM"
    }

    private fun shellAutostartHint(family: Family): String? {
        // Best-effort probes; absence of a setting is not proof the OEM is clear.
        val cmds = when (family) {
            Family.Xiaomi -> listOf(
                "settings get secure miui_optimization",
                "cmd package query-activities --brief -a miui.intent.action.OP_AUTO_START",
            )
            Family.Huawei -> listOf(
                "pm path com.huawei.systemmanager",
            )
            Family.Oppo -> listOf(
                "pm path com.coloros.safecenter",
                "pm path com.oplus.safecenter",
            )
            Family.Vivo -> listOf(
                "pm path com.iqoo.secure",
                "pm path com.vivo.permissionmanager",
            )
            Family.Samsung -> listOf(
                "pm path com.samsung.android.lool",
            )
            else -> emptyList()
        }
        if (cmds.isEmpty()) return "check battery unrestricted"
        val hits = cmds.map { ShizukuShell.exec(it) }
            .count { it.ok && it.stdout.isNotBlank() && !it.stdout.contains("Error", ignoreCase = true) }
        return if (hits > 0) "vendor manager present — open OEM page" else "open OEM battery / autostart page"
    }

    private fun deepLinkIntent(context: Context, family: Family): Intent? {
        val candidates = when (family) {
            Family.Xiaomi -> listOf(
                Intent("miui.intent.action.OP_AUTO_START").setPackage("com.miui.securitycenter"),
                Intent().setComponent(
                    ComponentName(
                        "com.miui.securitycenter",
                        "com.miui.permcenter.autostart.AutoStartManagementActivity",
                    )
                ),
                Intent().setComponent(
                    ComponentName(
                        "com.miui.powerkeeper",
                        "com.miui.powerkeeper.ui.HiddenAppsConfigActivity",
                    )
                ),
            )
            Family.Huawei -> listOf(
                Intent().setComponent(
                    ComponentName(
                        "com.huawei.systemmanager",
                        "com.huawei.systemmanager.startupmgr.ui.StartupNormalAppListActivity",
                    )
                ),
                Intent().setComponent(
                    ComponentName(
                        "com.huawei.systemmanager",
                        "com.huawei.systemmanager.appcontrol.activity.StartupAppControlActivity",
                    )
                ),
            )
            Family.Oppo -> listOf(
                Intent().setComponent(
                    ComponentName(
                        "com.coloros.safecenter",
                        "com.coloros.safecenter.permission.startup.StartupAppListActivity",
                    )
                ),
                Intent().setComponent(
                    ComponentName(
                        "com.oplus.safecenter",
                        "com.oplus.safecenter.permission.startup.StartupAppListActivity",
                    )
                ),
                Intent().setComponent(
                    ComponentName(
                        "com.oneplus.security",
                        "com.oneplus.security.chainlaunch.view.ChainLaunchAppListActivity",
                    )
                ),
            )
            Family.Vivo -> listOf(
                Intent().setComponent(
                    ComponentName(
                        "com.iqoo.secure",
                        "com.iqoo.secure.ui.phoneoptimize.AddWhiteListActivity",
                    )
                ),
                Intent().setComponent(
                    ComponentName(
                        "com.vivo.permissionmanager",
                        "com.vivo.permissionmanager.activity.BgStartUpManagerActivity",
                    )
                ),
            )
            Family.Samsung -> listOf(
                Intent().setComponent(
                    ComponentName(
                        "com.samsung.android.lool",
                        "com.samsung.android.sm.battery.ui.BatteryActivity",
                    )
                ),
                Intent().setComponent(
                    ComponentName(
                        "com.samsung.android.sm",
                        "com.samsung.android.sm.ui.battery.BatteryActivity",
                    )
                ),
            )
            else -> emptyList()
        }
        val pm = context.packageManager
        return candidates.firstOrNull { intent ->
            pm.resolveActivity(intent, PackageManager.MATCH_DEFAULT_ONLY) != null
        }
    }
}
