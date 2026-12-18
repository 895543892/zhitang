package com.zkcarl.zhitang.hyperos

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.zkcarl.zhitang.Log
import com.zkcarl.zhitang.MainActivity
import com.zkcarl.zhitang.R
import com.zkcarl.zhitang.data.GlucoseUiSnapshot
import com.zkcarl.zhitang.data.GlucoseUiSnapshotStore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.distinctUntilChangedBy
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

/**
 * Posts the latest glucose + arrow for HyperOS Super Island **inside 知糖**.
 *
 * CN HyperOS 3/4 reality:
 * - Official `miui.focus.param` often needs Xiaomi APP_ID auth → ignored.
 * - HyperOS 4 promotes AOSP ongoing + `shortCriticalText` into the island
 *   without that auth (field-proven).
 * - HyperBridge's Shizuku XMSF blip remains a secondary path for Focus extras.
 *
 * Never touches main glucose notify / floating overlay / band push.
 */
object HyperOsIslandPush {
    private const val LOG_ID = "HyperOsIsland"
    const val NOTIFICATION_ID = 0x484F49 // 'HOI'
    private const val LEGACY_CHANNEL_ID = "hyperos_island"

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val postMutex = Mutex()
    private var collectJob: Job? = null

    @Volatile private var lastContentKey: String = ""
    @Volatile private var lastStatus: String = ""

    fun lastStatus(): String = lastStatus

    @JvmStatic
    fun start(context: Context) {
        val app = context.applicationContext
        ensureChannel(app)
        if (collectJob?.isActive == true) return
        collectJob = scope.launch {
            GlucoseUiSnapshotStore.snapshot
                .distinctUntilChangedBy { it.revision }
                .collectLatest { snap ->
                    if (!HyperOsIslandSettings.isEnabled(app)) return@collectLatest
                    publish(app, snap, force = false)
                }
        }
        if (HyperOsIslandSettings.isEnabled(app)) {
            scope.launch {
                publish(app, GlucoseUiSnapshotStore.awaitRefresh(), force = true)
            }
        }
        Log.i(LOG_ID, "started enabled=${HyperOsIslandSettings.isEnabled(app)}")
    }

    fun onEnabled(context: Context) {
        val app = context.applicationContext
        HyperOsIslandCapability.invalidate()
        ensureChannel(app)
        lastContentKey = ""
        start(app)
        scope.launch {
            publish(app, GlucoseUiSnapshotStore.awaitRefresh(), force = true)
        }
    }

    fun onDisabled(context: Context) {
        lastContentKey = ""
        lastStatus = "disabled"
        cancel(context.applicationContext)
    }

    /** Settings / toast: force a fresh capability probe + republish. */
    fun forceRepublish(context: Context) {
        HyperOsIslandCapability.invalidate()
        lastContentKey = ""
        scope.launch {
            publish(context.applicationContext, GlucoseUiSnapshotStore.awaitRefresh(), force = true)
        }
    }

    private suspend fun publish(context: Context, snap: GlucoseUiSnapshot, force: Boolean) {
        if (!HyperOsIslandSettings.isEnabled(context)) {
            cancel(context)
            return
        }
        val frame = HyperOsIslandPayload.fromSnapshot(snap)
        if (frame == null) {
            lastStatus = "no-reading"
            Log.i(LOG_ID, "no reading — cancel island notification")
            cancel(context)
            return
        }
        if (!force && frame.contentKey == lastContentKey) return
        try {
            val posted = postMutex.withLock { post(context, frame) }
            if (posted) {
                lastContentKey = frame.contentKey
                Log.i(LOG_ID, "posted ${frame.title} status=$lastStatus")
            }
        } catch (t: Throwable) {
            lastStatus = "error:${t.message}"
            Log.w(LOG_ID, "post failed: ${t.message}")
        }
    }

    private suspend fun post(context: Context, frame: HyperOsIslandPayload.Frame): Boolean {
        ensureChannel(context)
        val notification = buildNotification(context, frame)
        val cap = HyperOsIslandCapability.current(context, force = true)
        return try {
            when (cap.mode) {
                HyperOsIslandCapability.Mode.SHIZUKU_BYPASS -> {
                    val (_, gate) = HyperOsIslandCnBypass.withBypass(context) {
                        // Cancel+notify like HyperBridge notifyWithCancel so SystemUI rebinds.
                        NotificationManagerCompat.from(context).cancel(NOTIFICATION_ID)
                        delay(20)
                        NotificationManagerCompat.from(context).notify(NOTIFICATION_ID, notification)
                    }
                    lastStatus = if (gate.gated) {
                        "ok gate=${gate.detail} ${frame.title}"
                    } else {
                        // Still posted (AOSP shortCriticalText / focus extras). Gate was best-effort.
                        "posted-no-gate ${gate.detail} ${frame.title}"
                    }
                    true
                }
                HyperOsIslandCapability.Mode.AOSP_PROMOTED,
                HyperOsIslandCapability.Mode.DIRECT_FOCUS,
                HyperOsIslandCapability.Mode.NOTIFICATION_ONLY,
                -> {
                    NotificationManagerCompat.from(context).notify(NOTIFICATION_ID, notification)
                    lastStatus = "${cap.mode} ${frame.title}"
                    true
                }
            }
        } catch (t: SecurityException) {
            lastStatus = "notify-denied:${t.message}"
            Log.w(LOG_ID, "notify denied: ${t.message}")
            false
        }
    }

    private fun buildNotification(context: Context, frame: HyperOsIslandPayload.Frame): Notification {
        val open = PendingIntent.getActivity(
            context,
            0,
            Intent(context, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
        // API 36+: use platform Builder so shortCriticalText / requestPromotedOngoing
        // actually land (HyperOS 4 island reads these without Xiaomi APP_ID).
        if (Build.VERSION.SDK_INT >= 36) {
            return buildPromotedNotification(context, frame, open)
        }
        val extras = Bundle().apply {
            putBoolean(HyperOsIslandPayload.EXTRA_MARKER, true)
            putString(HyperOsIslandPayload.EXTRA_VALUE, frame.valueText)
            putString(HyperOsIslandPayload.EXTRA_ARROW, frame.arrow)
            putString(HyperOsIslandPayload.EXTRA_UNIT, frame.unitLabel)
            putString(HyperOsIslandPayload.FOCUS_PARAM, frame.focusParamJson)
            putCharSequence(HyperOsIslandPayload.EXTRA_SHORT_CRITICAL_TEXT, frame.title)
        }
        val notification = NotificationCompat.Builder(context, HyperOsIslandPayload.CHANNEL_ID)
            .setSmallIcon(R.drawable.novalue)
            .setContentTitle(frame.title)
            .setContentText(frame.text)
            .setContentIntent(open)
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            .setSilent(true)
            .setCategory(NotificationCompat.CATEGORY_STATUS)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setShowWhen(false)
            .addExtras(extras)
            .build()
        runCatching {
            notification.extras.putString(HyperOsIslandPayload.FOCUS_PARAM, frame.focusParamJson)
        }
        return notification
    }

    @Suppress("NewApi")
    private fun buildPromotedNotification(
        context: Context,
        frame: HyperOsIslandPayload.Frame,
        open: PendingIntent,
    ): Notification {
        val builder = Notification.Builder(context, HyperOsIslandPayload.CHANNEL_ID)
            .setSmallIcon(R.drawable.novalue)
            .setContentTitle(frame.title)
            .setContentText(frame.text)
            .setContentIntent(open)
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            .setCategory(Notification.CATEGORY_STATUS)
            .setVisibility(Notification.VISIBILITY_PUBLIC)
            .setShowWhen(false)
            .setSound(null)
            .setVibrate(null)
        // Reflect so we still compile cleanly if an older stub is on the CI JDK.
        val builderClass = builder::class.java
        runCatching {
            builderClass.getMethod("setShortCriticalText", CharSequence::class.java)
                .invoke(builder, frame.title)
        }
        runCatching {
            builderClass.getMethod("setRequestPromotedOngoing", java.lang.Boolean.TYPE)
                .invoke(builder, java.lang.Boolean.TRUE)
        }
        val notification = builder.build()
        notification.extras.putBoolean(HyperOsIslandPayload.EXTRA_MARKER, true)
        notification.extras.putString(HyperOsIslandPayload.EXTRA_VALUE, frame.valueText)
        notification.extras.putString(HyperOsIslandPayload.EXTRA_ARROW, frame.arrow)
        notification.extras.putString(HyperOsIslandPayload.EXTRA_UNIT, frame.unitLabel)
        notification.extras.putString(HyperOsIslandPayload.FOCUS_PARAM, frame.focusParamJson)
        notification.extras.putCharSequence(
            HyperOsIslandPayload.EXTRA_SHORT_CRITICAL_TEXT,
            frame.title,
        )
        return notification
    }

    private fun cancel(context: Context) {
        runCatching {
            NotificationManagerCompat.from(context).cancel(NOTIFICATION_ID)
        }
    }

    private fun ensureChannel(context: Context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val manager = context.getSystemService(NotificationManager::class.java) ?: return
        // Drop the sticky LOW legacy channel so old installs don't keep a dead id around.
        runCatching { manager.deleteNotificationChannel(LEGACY_CHANNEL_ID) }
        if (manager.getNotificationChannel(HyperOsIslandPayload.CHANNEL_ID) != null) return
        val channel = NotificationChannel(
            HyperOsIslandPayload.CHANNEL_ID,
            context.getString(R.string.hyperos_island_channel_name),
            NotificationManager.IMPORTANCE_DEFAULT,
        ).apply {
            description = context.getString(R.string.hyperos_island_channel_desc)
            setShowBadge(false)
            enableVibration(false)
            setSound(null, null)
            lockscreenVisibility = Notification.VISIBILITY_PUBLIC
        }
        manager.createNotificationChannel(channel)
    }
}
