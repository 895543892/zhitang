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
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.distinctUntilChangedBy
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

/**
 * Posts / updates a dedicated ongoing notification carrying the latest glucose
 * + arrow for HyperOS Super Island — **inside 知糖**, no HyperBridge app.
 *
 * Strategy (fail soft; never touch main glucose / alarm / floating / band):
 * 1. Always attach official `miui.focus.param` (Xiaomi island JSON).
 * 2. If [HyperOsIslandCapability] says DIRECT_FOCUS → plain notify.
 * 3. If SHIZUKU_BYPASS (typical CN allowlist) → [HyperOsIslandCnBypass] then notify.
 * 4. Otherwise quiet ongoing only (still useful as a glanceable shade row).
 */
object HyperOsIslandPush {
    private const val LOG_ID = "HyperOsIsland"
    const val NOTIFICATION_ID = 0x484F49 // 'HOI'

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val postMutex = Mutex()
    private var collectJob: Job? = null

    @Volatile private var lastContentKey: String = ""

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
        cancel(context.applicationContext)
    }

    private suspend fun publish(context: Context, snap: GlucoseUiSnapshot, force: Boolean) {
        if (!HyperOsIslandSettings.isEnabled(context)) {
            cancel(context)
            return
        }
        val frame = HyperOsIslandPayload.fromSnapshot(snap)
        if (frame == null) {
            Log.i(LOG_ID, "no reading — cancel island notification")
            cancel(context)
            return
        }
        if (!force && frame.contentKey == lastContentKey) return
        try {
            val posted = postMutex.withLock { post(context, frame) }
            if (posted) {
                lastContentKey = frame.contentKey
                Log.i(LOG_ID, "posted ${frame.title} (${frame.unitLabel})")
            }
        } catch (t: Throwable) {
            Log.w(LOG_ID, "post failed: ${t.message}")
        }
    }

    private suspend fun post(context: Context, frame: HyperOsIslandPayload.Frame): Boolean {
        ensureChannel(context)
        val open = PendingIntent.getActivity(
            context,
            0,
            Intent(context, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
        val extras = Bundle().apply {
            putBoolean(HyperOsIslandPayload.EXTRA_MARKER, true)
            putString(HyperOsIslandPayload.EXTRA_VALUE, frame.valueText)
            putString(HyperOsIslandPayload.EXTRA_ARROW, frame.arrow)
            putString(HyperOsIslandPayload.EXTRA_UNIT, frame.unitLabel)
            putString(HyperOsIslandPayload.FOCUS_PARAM, frame.focusParamJson)
        }
        val notification = NotificationCompat.Builder(context, HyperOsIslandPayload.CHANNEL_ID)
            .setSmallIcon(R.drawable.novalue)
            .setContentTitle(frame.title)
            .setContentText(frame.text)
            .setSubText("知糖")
            .setContentIntent(open)
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            .setSilent(true)
            .setCategory(NotificationCompat.CATEGORY_STATUS)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .setShowWhen(false)
            .setLocalOnly(true)
            .addExtras(extras)
            .build()
        runCatching {
            notification.extras.putString(HyperOsIslandPayload.FOCUS_PARAM, frame.focusParamJson)
            notification.extras.putBoolean(HyperOsIslandPayload.EXTRA_MARKER, true)
        }

        val cap = HyperOsIslandCapability.current(context)
        return try {
            when (cap.mode) {
                HyperOsIslandCapability.Mode.DIRECT_FOCUS -> {
                    NotificationManagerCompat.from(context).notify(NOTIFICATION_ID, notification)
                    true
                }
                HyperOsIslandCapability.Mode.SHIZUKU_BYPASS -> {
                    HyperOsIslandCnBypass.withBypass(context) {
                        NotificationManagerCompat.from(context).notify(NOTIFICATION_ID, notification)
                    }
                    true
                }
                HyperOsIslandCapability.Mode.NOTIFICATION_ONLY -> {
                    // Still post: shade row + Focus extras for ROMs that accept them later.
                    NotificationManagerCompat.from(context).notify(NOTIFICATION_ID, notification)
                    true
                }
            }
        } catch (t: SecurityException) {
            Log.w(LOG_ID, "notify denied (POST_NOTIFICATIONS?): ${t.message}")
            false
        }
    }

    private fun cancel(context: Context) {
        runCatching {
            NotificationManagerCompat.from(context).cancel(NOTIFICATION_ID)
        }
    }

    private fun ensureChannel(context: Context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val manager = context.getSystemService(NotificationManager::class.java) ?: return
        val existing = manager.getNotificationChannel(HyperOsIslandPayload.CHANNEL_ID)
        if (existing != null) return
        val channel = NotificationChannel(
            HyperOsIslandPayload.CHANNEL_ID,
            context.getString(R.string.hyperos_island_channel_name),
            NotificationManager.IMPORTANCE_LOW,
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
