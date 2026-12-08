package com.zkcarl.zhitang.ui

import android.app.ActivityManager
import android.app.AlarmManager
import android.app.ApplicationExitInfo
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import android.os.PowerManager
import com.zkcarl.zhitang.CurrentDisplaySource
import com.zkcarl.zhitang.Notify
import com.zkcarl.zhitang.alerts.AlarmDeliveryAnalysis
import com.zkcarl.zhitang.alerts.AlarmDeliveryJournal
import com.zkcarl.zhitang.alerts.AlarmWakeCheck

internal object AlarmWakeProbe {
    private const val PREFS = "alarm_delivery_journal"
    private const val DISMISS_MORNING = "dismiss_morning_night"

    fun morningDismissedNight(context: Context): String? =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(DISMISS_MORNING, null)

    fun dismissMorning(context: Context, nightKey: String) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putString(DISMISS_MORNING, nightKey)
            .apply()
    }

    fun snapshot(context: Context, nowMs: Long = System.currentTimeMillis()): AlarmWakeCheck {
        AlarmDeliveryJournal.noteProcessStart()
        inspectProcessKills(context, nowMs)
        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager
        val notificationsEnabled = notificationManager?.areNotificationsEnabled() != false
        val channelsBlocked = alarmChannelsBlocked(notificationManager)
        val dndBlocking = dndBlocksAlarms(notificationManager)
        val fullScreenAllowed = Build.VERSION.SDK_INT < Build.VERSION_CODES.UPSIDE_DOWN_CAKE ||
            notificationManager?.canUseFullScreenIntent() != false
        val exactAllowed = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            (context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager)?.canScheduleExactAlarms() != false
        } else {
            true
        }
        val batteryUnrestricted = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            (context.getSystemService(Context.POWER_SERVICE) as? PowerManager)
                ?.isIgnoringBatteryOptimizations(context.packageName) == true
        } else {
            true
        }
        val lastReadingAt = runCatching {
            CurrentDisplaySource.resolveCurrent(maxAgeMillis = 24 * 60 * 60_000L)?.timeMillis ?: 0L
        }.getOrDefault(0L)
        val lastReadingAge = if (lastReadingAt > 0L) (nowMs - lastReadingAt).coerceAtLeast(0L) else Long.MAX_VALUE
        val episodes = AlarmDeliveryJournal.episodes()
        val lastNight = AlarmDeliveryAnalysis.lastCompletedNightKey(nowMs)
        val lastNightFailed = AlarmDeliveryAnalysis.reportForNight(episodes, lastNight, nowMs).failed
        val consecutive = AlarmDeliveryAnalysis.consecutiveFailedNights(episodes, nowMs)
        val recentlyKilled = AlarmDeliveryJournal.lastKillAtMs() > nowMs - 36 * 60 * 60_000L
        return AlarmWakeCheck(
            notificationsEnabled = notificationsEnabled,
            alarmChannelsBlocked = channelsBlocked,
            dndBlockingAlarms = dndBlocking,
            fullScreenAllowed = fullScreenAllowed,
            exactAlarmsAllowed = exactAllowed,
            batteryUnrestricted = batteryUnrestricted,
            recentlyKilled = recentlyKilled,
            lastReadingAgeMs = lastReadingAge,
            lastNightFailed = lastNightFailed,
            consecutiveFailedNights = consecutive,
        )
    }

    private fun alarmChannelsBlocked(manager: NotificationManager?): Boolean {
        if (manager == null || Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return false
        val ids = listOf(
            Notify.CHANNEL_LOW,
            Notify.CHANNEL_HIGH,
            Notify.CHANNEL_LOSS,
            Notify.CHANNEL_MISSED_READING,
            "glucoseAlarm",
        )
        return ids.any { id ->
            val channel = manager.getNotificationChannel(id) ?: return@any false
            channel.importance == NotificationManager.IMPORTANCE_NONE
        }
    }

    private fun dndBlocksAlarms(manager: NotificationManager?): Boolean {
        if (manager == null || Build.VERSION.SDK_INT < Build.VERSION_CODES.M) return false
        if (manager.currentInterruptionFilter == NotificationManager.INTERRUPTION_FILTER_ALL) return false
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val ids = listOf(Notify.CHANNEL_LOW, Notify.CHANNEL_HIGH, "glucoseAlarm")
            val bypass = ids.any { id -> manager.getNotificationChannel(id)?.canBypassDnd() == true }
            if (bypass) return false
        }
        return true
    }

    private fun inspectProcessKills(context: Context, nowMs: Long) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.R) return
        val manager = context.getSystemService(Context.ACTIVITY_SERVICE) as? ActivityManager ?: return
        val exits = runCatching {
            manager.getHistoricalProcessExitReasons(context.packageName, 0, 8)
        }.getOrDefault(emptyList())
        val killed = exits.firstOrNull { info ->
            info.timestamp >= nowMs - 36 * 60 * 60_000L && isUnexpectedKill(info.reason)
        } ?: return
        AlarmDeliveryJournal.noteProcessKilled(killed.timestamp, reasonLabel(killed.reason))
    }

    private fun isUnexpectedKill(reason: Int): Boolean = when (reason) {
        ApplicationExitInfo.REASON_LOW_MEMORY,
        ApplicationExitInfo.REASON_SIGNALED,
        ApplicationExitInfo.REASON_EXCESSIVE_RESOURCE_USAGE,
        ApplicationExitInfo.REASON_CRASH,
        ApplicationExitInfo.REASON_ANR,
        ApplicationExitInfo.REASON_OTHER,
        -> true
        else -> false
    }

    private fun reasonLabel(reason: Int): String = when (reason) {
        ApplicationExitInfo.REASON_LOW_MEMORY -> "low-memory"
        ApplicationExitInfo.REASON_SIGNALED -> "signaled"
        ApplicationExitInfo.REASON_EXCESSIVE_RESOURCE_USAGE -> "resource"
        ApplicationExitInfo.REASON_CRASH -> "crash"
        ApplicationExitInfo.REASON_ANR -> "anr"
        else -> "other"
    }
}
