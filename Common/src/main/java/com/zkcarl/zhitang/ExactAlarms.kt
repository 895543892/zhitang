package com.zkcarl.zhitang

import android.app.AlarmManager
import android.app.PendingIntent
import android.os.Build
import android.os.Handler

/**
 * Exact-alarm scheduling that degrades cleanly when [AlarmManager.canScheduleExactAlarms]
 * is false (Play may refuse [USE_EXACT_ALARM], or the user revoked [SCHEDULE_EXACT_ALARM]).
 * Prefer this over bare setExact* + swallow-SecurityException: without a fallback the
 * alarm simply never fires.
 */
object ExactAlarms {

    @JvmStatic
    fun canExact(am: AlarmManager): Boolean =
        Build.VERSION.SDK_INT < Build.VERSION_CODES.S || am.canScheduleExactAlarms()

    /** RTC_WAKEUP with PendingIntent; falls back to inexact-but-still-waking. */
    @JvmStatic
    fun scheduleWakeup(am: AlarmManager, triggerAtMillis: Long, pi: PendingIntent) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.M) {
            am.setExact(AlarmManager.RTC_WAKEUP, triggerAtMillis, pi)
            return
        }
        if (canExact(am)) {
            am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAtMillis, pi)
        } else {
            am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAtMillis, pi)
        }
    }

    /** ELAPSED_REALTIME_WAKEUP with PendingIntent. */
    @JvmStatic
    fun scheduleElapsedWakeup(am: AlarmManager, triggerAtElapsed: Long, pi: PendingIntent) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.M) {
            am.setExact(AlarmManager.ELAPSED_REALTIME_WAKEUP, triggerAtElapsed, pi)
            return
        }
        if (canExact(am)) {
            am.setExactAndAllowWhileIdle(AlarmManager.ELAPSED_REALTIME_WAKEUP, triggerAtElapsed, pi)
        } else {
            am.setAndAllowWhileIdle(AlarmManager.ELAPSED_REALTIME_WAKEUP, triggerAtElapsed, pi)
        }
    }

    /**
     * API-24+ [AlarmManager.setExact] / [AlarmManager.set] with OnAlarmListener.
     * Used by freshness / widget ticks that do not need a PendingIntent.
     */
    @JvmStatic
    fun scheduleListener(
        am: AlarmManager,
        type: Int,
        triggerAtMillis: Long,
        tag: String,
        listener: AlarmManager.OnAlarmListener,
        handler: Handler?,
    ) {
        if (canExact(am)) {
            am.setExact(type, triggerAtMillis, tag, listener, handler)
        } else {
            am.set(type, triggerAtMillis, tag, listener, handler)
        }
    }
}
