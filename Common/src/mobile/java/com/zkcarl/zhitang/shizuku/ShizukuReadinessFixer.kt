package com.zkcarl.zhitang.shizuku

import android.Manifest
import android.app.AlarmManager
import android.app.NotificationManager
import android.content.Context
import android.net.ConnectivityManager
import android.os.Build
import android.os.PowerManager
import android.provider.Settings
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.zkcarl.zhitang.data.settings.FloatingSettingsRepository

/**
 * P0: one-tap CGM readiness fixes via Shizuku shell. Each item keeps the normal
 * Settings deep-link as fallback when Shizuku is absent or the fix fails.
 */
object ShizukuReadinessFixer {

    enum class ItemId {
        Battery,
        Overlay,
        ExactAlarm,
        FullScreenIntent,
        Notifications,
        DataSaver,
        DndAccess,
    }

    enum class Outcome { Fixed, AlreadyOk, Skipped, Failed, NeedShizuku }

    data class ItemResult(
        val id: ItemId,
        val outcome: Outcome,
        val detail: String = "",
    )

    data class BatchResult(
        val items: List<ItemResult>,
    ) {
        val fixedCount: Int get() = items.count { it.outcome == Outcome.Fixed }
        val failedCount: Int get() = items.count { it.outcome == Outcome.Failed }
    }

    fun fixAll(context: Context): BatchResult {
        if (!ShizukuAccess.isReady()) {
            return BatchResult(ItemId.entries.map { ItemResult(it, Outcome.NeedShizuku) })
        }
        val app = context.applicationContext
        return BatchResult(
            listOf(
                fixBattery(app),
                fixOverlay(app),
                fixExactAlarm(app),
                fixFullScreenIntent(app),
                fixNotifications(app),
                fixDataSaver(app),
                fixDndAccess(app),
            )
        )
    }

    fun fixItem(context: Context, id: ItemId): ItemResult {
        if (!ShizukuAccess.isReady()) return ItemResult(id, Outcome.NeedShizuku)
        val app = context.applicationContext
        return when (id) {
            ItemId.Battery -> fixBattery(app)
            ItemId.Overlay -> fixOverlay(app)
            ItemId.ExactAlarm -> fixExactAlarm(app)
            ItemId.FullScreenIntent -> fixFullScreenIntent(app)
            ItemId.Notifications -> fixNotifications(app)
            ItemId.DataSaver -> fixDataSaver(app)
            ItemId.DndAccess -> fixDndAccess(app)
        }
    }

    /** Shared mapper used by CGM readiness rows and settings. */
    fun itemIdForReadiness(id: String): ItemId? = when (id) {
        "battery_optimization" -> ItemId.Battery
        "overlay" -> ItemId.Overlay
        "exact_alarms" -> ItemId.ExactAlarm
        "full_screen_intent" -> ItemId.FullScreenIntent
        "notification_permission", "notifications" -> ItemId.Notifications
        "data_saver" -> ItemId.DataSaver
        "dnd_access" -> ItemId.DndAccess
        else -> null
    }

    /** Silent overlay grant for the floating glucose toggle (P2). */
    fun ensureOverlayPermission(context: Context): Boolean {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.M) return true
        if (Settings.canDrawOverlays(context)) return true
        if (!ShizukuAccess.isReady()) return false
        val result = fixOverlay(context.applicationContext)
        return result.outcome == Outcome.Fixed || result.outcome == Outcome.AlreadyOk
    }

    fun commandsFor(context: Context, id: ItemId): List<String> {
        val pkg = context.packageName
        val uid = context.applicationInfo.uid
        return when (id) {
            ItemId.Battery -> listOf(
                "dumpsys deviceidle whitelist +$pkg",
                "cmd deviceidle whitelist +$pkg",
                "appops set $pkg REQUEST_IGNORE_BATTERY_OPTIMIZATIONS allow",
                "appops set --uid $uid RUN_ANY_IN_BACKGROUND allow",
            )
            ItemId.Overlay -> listOf(
                "pm grant $pkg android.permission.SYSTEM_ALERT_WINDOW",
                "appops set $pkg SYSTEM_ALERT_WINDOW allow",
            )
            ItemId.ExactAlarm -> listOf(
                "appops set $pkg SCHEDULE_EXACT_ALARM allow",
                "pm grant $pkg android.permission.SCHEDULE_EXACT_ALARM",
            )
            ItemId.FullScreenIntent -> listOf(
                "appops set $pkg USE_FULL_SCREEN_INTENT allow",
                "pm grant $pkg android.permission.USE_FULL_SCREEN_INTENT",
            )
            ItemId.Notifications -> buildList {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    add("pm grant $pkg android.permission.POST_NOTIFICATIONS")
                }
                add("appops set $pkg POST_NOTIFICATION allow")
            }
            ItemId.DataSaver -> listOf(
                "cmd netpolicy add restrict-background-whitelist $uid",
                "appops set --uid $uid RUN_IN_BACKGROUND allow",
                "appops set $pkg RUN_IN_BACKGROUND allow",
            )
            ItemId.DndAccess -> listOf(
                "cmd notification allow_dnd $pkg",
            )
        }
    }

    private fun fixBattery(context: Context): ItemResult {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.M) {
            return ItemResult(ItemId.Battery, Outcome.Skipped, "unsupported")
        }
        val pm = context.getSystemService(Context.POWER_SERVICE) as? PowerManager
        if (pm?.isIgnoringBatteryOptimizations(context.packageName) == true) {
            return ItemResult(ItemId.Battery, Outcome.AlreadyOk)
        }
        val results = ShizukuShell.execAll(commandsFor(context, ItemId.Battery))
        val ready = pm?.isIgnoringBatteryOptimizations(context.packageName) == true
        return if (ready) {
            ItemResult(ItemId.Battery, Outcome.Fixed)
        } else {
            ItemResult(ItemId.Battery, Outcome.Failed, summarize(results))
        }
    }

    private fun fixOverlay(context: Context): ItemResult {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.M) {
            return ItemResult(ItemId.Overlay, Outcome.AlreadyOk)
        }
        val prefs = context.getSharedPreferences("com.zkcarl.zhitang_preferences", Context.MODE_PRIVATE)
        val floatingOn = prefs.getBoolean(FloatingSettingsRepository.KEY_ENABLED, false)
        if (Settings.canDrawOverlays(context)) {
            return ItemResult(ItemId.Overlay, Outcome.AlreadyOk)
        }
        // Still fix even if floating is off — so enabling later is instant.
        val results = ShizukuShell.execAll(commandsFor(context, ItemId.Overlay))
        val ready = Settings.canDrawOverlays(context)
        return when {
            ready -> ItemResult(ItemId.Overlay, Outcome.Fixed)
            !floatingOn -> ItemResult(ItemId.Overlay, Outcome.Failed, summarize(results))
            else -> ItemResult(ItemId.Overlay, Outcome.Failed, summarize(results))
        }
    }

    private fun fixExactAlarm(context: Context): ItemResult {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) {
            return ItemResult(ItemId.ExactAlarm, Outcome.Skipped, "unsupported")
        }
        val alarms = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager
        if (alarms?.canScheduleExactAlarms() != false) {
            return ItemResult(ItemId.ExactAlarm, Outcome.AlreadyOk)
        }
        val results = ShizukuShell.execAll(commandsFor(context, ItemId.ExactAlarm))
        val ready = alarms?.canScheduleExactAlarms() != false
        return if (ready) {
            ItemResult(ItemId.ExactAlarm, Outcome.Fixed)
        } else {
            ItemResult(ItemId.ExactAlarm, Outcome.Failed, summarize(results))
        }
    }

    private fun fixFullScreenIntent(context: Context): ItemResult {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            return ItemResult(ItemId.FullScreenIntent, Outcome.Skipped, "unsupported")
        }
        val nm = context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager
        if (nm?.canUseFullScreenIntent() != false) {
            return ItemResult(ItemId.FullScreenIntent, Outcome.AlreadyOk)
        }
        val results = ShizukuShell.execAll(commandsFor(context, ItemId.FullScreenIntent))
        val ready = nm?.canUseFullScreenIntent() != false
        return if (ready) {
            ItemResult(ItemId.FullScreenIntent, Outcome.Fixed)
        } else {
            ItemResult(ItemId.FullScreenIntent, Outcome.Failed, summarize(results))
        }
    }

    private fun fixNotifications(context: Context): ItemResult {
        val permissionOk = Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) ==
            android.content.pm.PackageManager.PERMISSION_GRANTED
        val channelOk = NotificationManagerCompat.from(context).areNotificationsEnabled()
        if (permissionOk && channelOk) {
            return ItemResult(ItemId.Notifications, Outcome.AlreadyOk)
        }
        val results = ShizukuShell.execAll(commandsFor(context, ItemId.Notifications))
        val nowPermissionOk = Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) ==
            android.content.pm.PackageManager.PERMISSION_GRANTED
        // App notification master switch may still need a Settings tap on some OEMs.
        return if (nowPermissionOk) {
            ItemResult(
                ItemId.Notifications,
                if (NotificationManagerCompat.from(context).areNotificationsEnabled()) {
                    Outcome.Fixed
                } else {
                    Outcome.Fixed
                },
                if (!NotificationManagerCompat.from(context).areNotificationsEnabled()) {
                    "permission granted; app notification switch may still be off"
                } else {
                    ""
                },
            )
        } else {
            ItemResult(ItemId.Notifications, Outcome.Failed, summarize(results))
        }
    }

    private fun fixDataSaver(context: Context): ItemResult {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.N) {
            return ItemResult(ItemId.DataSaver, Outcome.Skipped, "unsupported")
        }
        val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager
        val restricted = cm?.restrictBackgroundStatus == ConnectivityManager.RESTRICT_BACKGROUND_STATUS_ENABLED
        if (!restricted) {
            return ItemResult(ItemId.DataSaver, Outcome.AlreadyOk)
        }
        val results = ShizukuShell.execAll(commandsFor(context, ItemId.DataSaver))
        val stillRestricted = cm?.restrictBackgroundStatus == ConnectivityManager.RESTRICT_BACKGROUND_STATUS_ENABLED
        return if (!stillRestricted) {
            ItemResult(ItemId.DataSaver, Outcome.Fixed)
        } else {
            ItemResult(ItemId.DataSaver, Outcome.Failed, summarize(results))
        }
    }

    private fun fixDndAccess(context: Context): ItemResult {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.M) {
            return ItemResult(ItemId.DndAccess, Outcome.Skipped, "unsupported")
        }
        val nm = context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager
        if (nm?.isNotificationPolicyAccessGranted == true) {
            return ItemResult(ItemId.DndAccess, Outcome.AlreadyOk)
        }
        val results = ShizukuShell.execAll(commandsFor(context, ItemId.DndAccess))
        val ready = nm?.isNotificationPolicyAccessGranted == true
        return if (ready) {
            ItemResult(ItemId.DndAccess, Outcome.Fixed)
        } else {
            ItemResult(ItemId.DndAccess, Outcome.Failed, summarize(results))
        }
    }

    private fun summarize(results: List<Pair<String, ShizukuShell.Result>>): String =
        results.joinToString("; ") { (cmd, r) ->
            val short = cmd.substringBefore(' ').ifBlank { cmd }
            "$short→${r.exitCode}"
        }
}
