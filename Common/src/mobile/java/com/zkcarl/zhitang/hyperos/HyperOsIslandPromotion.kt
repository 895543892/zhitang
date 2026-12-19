package com.zkcarl.zhitang.hyperos

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.os.Build
import android.provider.Settings
import com.zkcarl.zhitang.Log
import com.zkcarl.zhitang.shizuku.ShizukuAccess
import com.zkcarl.zhitang.shizuku.ShizukuShell

/**
 * Opens the system Live Update / 实时活动 page for 知糖, and optionally tries
 * Shizuku appops to allow [POST_PROMOTED_NOTIFICATIONS].
 */
class HyperOsIslandPromotion private constructor() {
    companion object {
    private const val LOG_ID = "HyperOsIslandPromo"
    private const val ACTION_PROMOTION =
        "android.settings.APP_NOTIFICATION_PROMOTION_SETTINGS"

    /** @return true if a settings activity was started. */
    fun openPromotionSettings(context: Context): Boolean {
        val pkg = context.packageName
        val intents = buildList {
            if (Build.VERSION.SDK_INT >= 36) {
                add(
                    Intent(Settings.ACTION_APP_NOTIFICATION_PROMOTION_SETTINGS).apply {
                        putExtra(Settings.EXTRA_APP_PACKAGE, pkg)
                    },
                )
                // Literal fallback if compile stub missed the constant on some CI JDKs.
                add(
                    Intent(ACTION_PROMOTION).apply {
                        putExtra(Settings.EXTRA_APP_PACKAGE, pkg)
                    },
                )
            }
            add(
                Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS).apply {
                    putExtra(Settings.EXTRA_APP_PACKAGE, pkg)
                },
            )
            add(
                Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                    data = android.net.Uri.fromParts("package", pkg, null)
                },
            )
        }
        for (intent in intents) {
            try {
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                context.startActivity(intent)
                Log.i(LOG_ID, "opened ${intent.action}")
                return true
            } catch (_: ActivityNotFoundException) {
                // try next
            } catch (t: Throwable) {
                Log.w(LOG_ID, "open ${intent.action} failed: ${t.message}")
            }
        }
        return false
    }

    /**
     * Best-effort: grant Live Update appop via Shizuku when the user cannot
     * find the switch. Returns a short status string for toast.
     */
    fun tryGrantViaShizuku(context: Context): String {
        if (!ShizukuAccess.isReady()) return "shizuku-not-ready"
        val pkg = context.packageName
        val cmds = listOf(
            "appops set $pkg POST_PROMOTED_NOTIFICATIONS allow",
            "appops set --uid $pkg POST_PROMOTED_NOTIFICATIONS allow",
            "cmd appops set $pkg POST_PROMOTED_NOTIFICATIONS allow",
        )
        val ok = cmds.any { ShizukuShell.exec(it).ok }
        HyperOsIslandCapability.invalidate()
        val canPost = HyperOsIslandCapability.canPostPromoted(context)
        return if (ok) "appops-ok canPost=$canPost" else "appops-fail canPost=$canPost"
    }
    }
}
