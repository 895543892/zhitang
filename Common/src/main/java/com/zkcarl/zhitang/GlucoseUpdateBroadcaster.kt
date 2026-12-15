package com.zkcarl.zhitang

import android.app.AlarmManager
import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.os.SystemClock
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

object GlucoseUpdateBroadcaster {
    const val ACTION_GLUCOSE_UPDATE = "com.zkcarl.zhitang.action.GLUCOSE_UPDATE"
    const val EXTRA_TICK_DELIVERED = "com.zkcarl.zhitang.extra.TICK_DELIVERED"
    const val EXTRA_REDRAW_NOW = "com.zkcarl.zhitang.extra.REDRAW_NOW"

    private const val LOG_ID = "GlucoseUpdateBroadcast"
    private const val MIN_BROADCAST_INTERVAL_MS = 1_000L
    private const val WIDGET_TICK_MS = 60_000L
    /** Mobile Glance receiver; referenced by name so main stays free of a mobile-only type. */
    private const val EXPRESSIVE_WIDGET_RECEIVER = "com.zkcarl.zhitang.widget.ExpressiveWidgetReceiver"
    private val lock = Any()
    private var lastBroadcastElapsedRealtime = 0L

    private val tickState = MutableStateFlow(0L)

    // Glance widget sessions observe this because update() recomposes the
    // captured content but does not re-run provideGlance.
    val tick: StateFlow<Long> get() = tickState

    // Outside the throttle both ways: a broadcast in the second before expiry (startup, a
    // settings change) must not swallow the one redraw that retires the number, and that
    // redraw must not hold back a fresh reading arriving right after it.
    private val freshnessDeadline = AlarmManager.OnAlarmListener {
        val lastReading: Long
        synchronized(lock) {
            pendingDeadlineMillis = 0L
            lastReading = pendingDeadlineReadingMillis
            pendingDeadlineReadingMillis = 0L
        }
        if (lastReading > 0L) {
            // A later reading may have landed through a path that did not re-arm this
            // alarm; re-check before blanking the home / widget surfaces.
            val latest = CurrentDisplaySource.resolveCurrent()?.timeMillis ?: 0L
            val status = DisplayDataState.resolve(
                sensorPresent = true,
                currentTimestampMillis = maxOf(lastReading, latest),
                latestHistoryTimestampMillis = latest,
            )
            if (status.isFresh) {
                DegradedStateBus.clear()
                armFreshnessDeadline(status.latestTimestampMillis)
            } else {
                DegradedStateBus.publishReadingStale(status.latestTimestampMillis.takeIf { it > 0L } ?: lastReading)
            }
        }
        deliver(null, throttled = false)
    }
    private var pendingDeadlineMillis = 0L
    private var pendingDeadlineReadingMillis = 0L
    private val widgetTick = AlarmManager.OnAlarmListener {
        deliver(null, throttled = false)
    }

    /**
     * Redraws the lock-screen overlay and widgets once [readingTimeMillis] passes
     * [Notify.glucosetimeout], so they swap the number for "No new value since …" whether
     * or not the glucose notification is enabled (its own deadline only runs when it is).
     * Non-wakeup: fires on time while the device is awake, otherwise on the next wake.
     *
     * Called for every live reading and by each surface that draws a fresh number, so a
     * reading restored after a process restart (which drops the in-process alarm) still
     * expires. One alarm serves them all at the earliest deadline: readings differ per
     * sensor (switching the primary can draw an older one), and the redraw it triggers
     * re-arms whatever each surface still shows, so a too-early deadline costs one redraw.
     */
    @JvmStatic
    fun armFreshnessDeadline(readingTimeMillis: Long) {
        if (Applic.isWearable || readingTimeMillis <= 0L) return
        val alarmManager = Applic.app?.getSystemService(AlarmManager::class.java) ?: return
        // DisplayDataState counts the exact threshold as fresh; go one ms past it.
        val deadline = readingTimeMillis + Notify.glucosetimeout + 1L
        synchronized(lock) {
            if (pendingDeadlineMillis in 1..deadline) return
            try {
                alarmManager.cancel(freshnessDeadline)
                ExactAlarms.scheduleListener(
                    alarmManager,
                    AlarmManager.RTC,
                    deadline,
                    "com.zkcarl.zhitang:glucose-freshness",
                    freshnessDeadline,
                    null
                )
                pendingDeadlineMillis = deadline
                pendingDeadlineReadingMillis = readingTimeMillis
            } catch (th: Throwable) {
                if (th is VirtualMachineError) throw th
                Log.stack(LOG_ID, "armFreshnessDeadline", th)
                DegradedStateBus.publishDriverError(null, "armFreshnessDeadline failed")
            }
        }
    }

    @JvmStatic
    fun hasActiveTickObservers(): Boolean {
        return tickState.subscriptionCount.value > 0
    }

    @JvmStatic
    @JvmOverloads
    fun send(context: Context? = null) {
        deliver(context, throttled = true)
    }

    /**
     * For a change no later reading will repair, such as a sensor leaving: skips this throttle
     * and the widget's own, either of which would otherwise drop the only redraw.
     */
    @JvmStatic
    @JvmOverloads
    fun sendNow(context: Context? = null) {
        deliver(context, throttled = false)
    }

    private fun deliver(context: Context?, throttled: Boolean) {
        val appContext = (context?.applicationContext ?: Applic.app) ?: return
        val now = SystemClock.elapsedRealtime()
        synchronized(lock) {
            if (throttled) {
                if (lastBroadcastElapsedRealtime > 0L &&
                    now - lastBroadcastElapsedRealtime < MIN_BROADCAST_INTERVAL_MS
                ) {
                    return
                }
                lastBroadcastElapsedRealtime = now
            }
            tickState.value = tickState.value + 1L
        }

        try {
            appContext.sendBroadcast(
                Intent(ACTION_GLUCOSE_UPDATE)
                    .setPackage(appContext.packageName)
                    .putExtra(EXTRA_TICK_DELIVERED, true)
                    .putExtra(EXTRA_REDRAW_NOW, !throttled)
            )
        } catch (th: Throwable) {
            if (th is VirtualMachineError) throw th
            Log.stack(LOG_ID, "send", th)
        }
        redrawHomeScreenWidgets(appContext, force = !throttled)
        armWidgetTick(appContext)
    }

    private fun redrawHomeScreenWidgets(context: Context, force: Boolean) {
        if (Applic.isWearable) return
        try {
            GlucoseWidget.update(force)
        } catch (th: Throwable) {
            if (th is VirtualMachineError) throw th
            Log.stack(LOG_ID, "legacy widget", th)
        }
        requestProviderUpdate(context, GlucoseWidget::class.java.name)
        // Glance receiver lives in the mobile source set; update by class name so
        // main does not take a compile-time dependency on it.
        requestProviderUpdate(context, EXPRESSIVE_WIDGET_RECEIVER)
    }

    private fun armWidgetTick(context: Context) {
        if (Applic.isWearable || !hasHomeScreenWidgets(context)) return
        val alarmManager = context.getSystemService(AlarmManager::class.java) ?: return
        val next = SystemClock.elapsedRealtime() + WIDGET_TICK_MS
        synchronized(lock) {
            try {
                alarmManager.cancel(widgetTick)
                ExactAlarms.scheduleListener(
                    alarmManager,
                    AlarmManager.ELAPSED_REALTIME,
                    next,
                    "com.zkcarl.zhitang:widget-tick",
                    widgetTick,
                    null
                )
            } catch (th: Throwable) {
                if (th is VirtualMachineError) throw th
                Log.stack(LOG_ID, "armWidgetTick", th)
            }
        }
    }

    private fun hasHomeScreenWidgets(context: Context): Boolean {
        return try {
            val manager = AppWidgetManager.getInstance(context)
            if (manager.getAppWidgetIds(ComponentName(context, GlucoseWidget::class.java)).isNotEmpty()) {
                return true
            }
            manager.getAppWidgetIds(ComponentName(context, EXPRESSIVE_WIDGET_RECEIVER)).isNotEmpty()
        } catch (th: Throwable) {
            if (th is VirtualMachineError) throw th
            false
        }
    }

    private fun requestProviderUpdate(context: Context, receiverClass: String) {
        try {
            val component = ComponentName(context, receiverClass)
            val ids = AppWidgetManager.getInstance(context).getAppWidgetIds(component)
            if (ids.isEmpty()) return
            context.sendBroadcast(
                Intent(AppWidgetManager.ACTION_APPWIDGET_UPDATE)
                    .setComponent(component)
                    .putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, ids)
            )
        } catch (th: Throwable) {
            if (th is VirtualMachineError) throw th
            Log.stack(LOG_ID, receiverClass, th)
        }
    }
}
