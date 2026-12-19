package com.zkcarl.zhitang.hyperos

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.drawable.Icon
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
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.distinctUntilChangedBy
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

/**
 * Posts glucose onto HyperOS Super Island with the 1.2.110 engine.
 *
 * Focus notifications carry the island JSON and never mix
 * `requestPromotedOngoing` / `shortCriticalText`. The AOSP Live Update path
 * stays as the fallback when Shizuku cannot gate Focus. No chart and no
 * RemoteViews are attached.
 */
class HyperOsIslandPush private constructor() {
    companion object {
    private const val LOG_ID = "HyperOsIsland"
    const val NOTIFICATION_ID = 0x484F49 // 'HOI'
    private const val LEGACY_CHART_ID = 0x484F43 // 'HOC'
    private val LEGACY_CHANNEL_IDS = arrayOf(
        "hyperos_island",
        "hyperos_island_v2",
        "hyperos_island_v3",
        "hyperos_island_v4",
        "hyperos_island_v5",
        "hyperos_island_chart",
        "hyperos_island_chart_v2",
    )
    private const val CHANNEL_ID = HyperOsIslandPayload.CHANNEL_ID

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val postMutex = Mutex()
    private var collectJob: Job? = null

    @Volatile private var lastContentKey: String = ""
    @Volatile private var lastStatus: String = ""
    @Volatile private var postedOnce: Boolean = false
    private val statusFlow = MutableStateFlow("")

    fun lastStatus(): String = lastStatus

    fun statusFlow(): StateFlow<String> = statusFlow

    private fun setStatus(value: String) {
        lastStatus = value
        statusFlow.value = value
    }

    @JvmStatic
    fun start(context: Context) {
        val app = context.applicationContext
        ensureChannel(app)
        clearLegacy(app)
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
        postedOnce = false
        start(app)
        scope.launch {
            publish(app, GlucoseUiSnapshotStore.awaitRefresh(), force = true)
        }
    }

    fun onDisabled(context: Context) {
        lastContentKey = ""
        postedOnce = false
        setStatus("disabled")
        cancel(context.applicationContext)
    }

    fun forceRepublish(context: Context) {
        HyperOsIslandCapability.invalidate()
        lastContentKey = ""
        postedOnce = false
        scope.launch {
            publish(context.applicationContext, GlucoseUiSnapshotStore.awaitRefresh(), force = true)
        }
    }

    private suspend fun publish(context: Context, snap: GlucoseUiSnapshot, force: Boolean) {
        if (!HyperOsIslandSettings.isEnabled(context)) {
            cancel(context)
            return
        }
        val showInShade = !HyperOsIslandSettings.hideShade(context)
        val frame = HyperOsIslandPayload.fromSnapshot(snap, showInShade = showInShade)
        if (frame == null) {
            setStatus("no-reading")
            Log.i(LOG_ID, "no reading — cancel island notification")
            cancel(context)
            return
        }
        if (!force && frame.contentKey == lastContentKey) return
        try {
            val posted = postMutex.withLock { post(context, frame, force) }
            if (posted) {
                lastContentKey = frame.contentKey
                postedOnce = true
                Log.i(LOG_ID, "posted ${frame.title} status=$lastStatus")
            }
        } catch (t: Throwable) {
            setStatus("error:${t.message}")
            Log.w(LOG_ID, "post failed: ${t.message}")
        }
    }

    private suspend fun post(
        context: Context,
        frame: HyperOsIslandPayload.Frame,
        force: Boolean,
    ): Boolean {
        ensureChannel(context)
        val cap = HyperOsIslandCapability.current(context, force = true)
        val hideShade = HyperOsIslandSettings.hideShade(context)
        val rebuild = force || !postedOnce
        clearLegacy(context)

        if (!cap.xiaomiDevice) {
            setStatus("unsupported ${frame.title}")
            return false
        }

        // The requested left-number / right-arrow island is the Focus layout.
        // 1.2.110 already used this Focus post for hide-shade; use it whenever
        // Shizuku can gate, and keep the AOSP pill only as fallback.
        val needFocus = cap.shizukuReady

        return try {
            if (needFocus) {
                val notification = buildFocusNotification(context, frame)
                val (_, gate) = HyperOsIslandCnBypass.withBypass(context) {
                    deliver(context, notification, rebuild)
                }
                setStatus(
                    buildString {
                        append(if (gate.gated) "FOCUS ok gate=${gate.detail}" else "FOCUS no-gate ${gate.detail}")
                        append(if (hideShade) " shade=hide" else " shade=show")
                        append(' ').append(frame.valueText).append(' ').append(frame.arrow)
                    },
                )
                if (!gate.gated && cap.aospPromotedReady) {
                    Log.w(LOG_ID, "Focus gate failed — restore AOSP pill")
                    deliver(context, buildAospNotification(context, frame), rebuild = true)
                    setStatus("AOSP-fallback need-gate shade=show ${frame.title}")
                }
                true
            } else {
                if (hideShade) {
                    Log.w(LOG_ID, "hide-shade needs Shizuku — AOSP pill, shade visible")
                }
                if (!cap.aospPromotedReady) {
                    setStatus("need-live-updates ${frame.title}")
                    Log.w(LOG_ID, "promoted island blocked: canPost=false")
                    return false
                }
                val aosp = buildAospNotification(context, frame)
                deliver(context, aosp, rebuild)
                setStatus(
                    buildString {
                        append("AOSP")
                        if (hideShade) append(" need-shizuku-for-hide")
                        append(" shade=show ")
                        append(promoDiag(context, aosp))
                        append(' ').append(frame.title)
                    },
                )
                true
            }
        } catch (t: SecurityException) {
            setStatus("notify-denied:${t.message}")
            Log.w(LOG_ID, "notify denied: ${t.message}")
            false
        }
    }

    private suspend fun deliver(context: Context, notification: Notification, rebuild: Boolean) {
        val nm = NotificationManagerCompat.from(context)
        if (rebuild) {
            nm.cancel(NOTIFICATION_ID)
            delay(20)
        }
        nm.notify(NOTIFICATION_ID, notification)
    }

    private fun promoDiag(context: Context, notification: Notification): String {
        if (Build.VERSION.SDK_INT < 36) return "api<36"
        val nm = context.getSystemService(NotificationManager::class.java)
        val canPost = runCatching { nm?.canPostPromotedNotifications() }.getOrNull()
        val promotable = runCatching { notification.hasPromotableCharacteristics() }.getOrNull()
        val short = runCatching { notification.shortCriticalText }.getOrNull()
        val req = runCatching { notification.isRequestPromotedOngoing }.getOrNull()
        return "canPost=$canPost promotable=$promotable req=$req short=${short ?: "-"}"
    }

    private fun openIntent(context: Context): PendingIntent =
        PendingIntent.getActivity(
            context,
            0,
            Intent(context, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )

    /** Focus engine from 1.2.110: no promoted extras and no shortCriticalText. */
    private fun buildFocusNotification(
        context: Context,
        frame: HyperOsIslandPayload.Frame,
    ): Notification {
        if (Build.VERSION.SDK_INT < 36) {
            return NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(R.drawable.novalue)
                .setContentTitle(frame.expandTitle)
                .setContentText(frame.expandSub.ifBlank { frame.unitLabel })
                .setContentIntent(openIntent(context))
                .setOngoing(true)
                .setOnlyAlertOnce(true)
                .setGroup(HyperOsIslandPayload.GROUP_KEY)
                .setCategory(NotificationCompat.CATEGORY_STATUS)
                .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
                .setShowWhen(false)
                .addExtras(focusExtras(context, frame))
                .build()
        }
        val builder = Notification.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.novalue)
            .setContentTitle(frame.expandTitle)
            .setContentText(frame.expandSub.ifBlank { frame.unitLabel })
            .setContentIntent(openIntent(context))
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            .setGroup(HyperOsIslandPayload.GROUP_KEY)
            .setCategory(Notification.CATEGORY_STATUS)
            .setVisibility(Notification.VISIBILITY_PUBLIC)
            .setShowWhen(false)
        builder.addExtras(focusExtras(context, frame))
        Log.i(LOG_ID, "built FOCUS (no promoted / no shortCriticalText) ${frame.title}")
        return builder.build()
    }

    /** AOSP Live Update fallback from 1.2.110. Never attach Focus extras. */
    private fun buildAospNotification(
        context: Context,
        frame: HyperOsIslandPayload.Frame,
    ): Notification {
        if (Build.VERSION.SDK_INT < 36) {
            return NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(R.drawable.novalue)
                .setContentTitle(frame.title)
                .setContentText(frame.text)
                .setContentIntent(openIntent(context))
                .setOngoing(true)
                .setOnlyAlertOnce(true)
                .setGroup(HyperOsIslandPayload.GROUP_KEY)
                .setCategory(NotificationCompat.CATEGORY_STATUS)
                .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
                .setShowWhen(false)
                .build()
        }
        val builder = Notification.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.novalue)
            .setContentTitle(frame.title)
            .setContentText(frame.text)
            .setContentIntent(openIntent(context))
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            .setGroup(HyperOsIslandPayload.GROUP_KEY)
            .setCategory(Notification.CATEGORY_STATUS)
            .setVisibility(Notification.VISIBILITY_PUBLIC)
            .setShowWhen(false)
        val builderClass = builder::class.java
        runCatching {
            builderClass.getMethod("setShortCriticalText", String::class.java)
                .invoke(builder, frame.title)
        }.onFailure {
            Log.w(LOG_ID, "setShortCriticalText failed: ${it.message}")
        }
        runCatching {
            builderClass.getMethod("setRequestPromotedOngoing", java.lang.Boolean.TYPE)
                .invoke(builder, true)
        }.onFailure {
            Log.w(LOG_ID, "setRequestPromotedOngoing failed: ${it.message}")
        }
        builder.addExtras(
            Bundle().apply {
                putBoolean(Notification.EXTRA_REQUEST_PROMOTED_ONGOING, true)
                putBoolean(HyperOsIslandPayload.EXTRA_MARKER, true)
                putString(HyperOsIslandPayload.EXTRA_VALUE, frame.valueText)
                putString(HyperOsIslandPayload.EXTRA_ARROW, frame.arrow)
                putString(HyperOsIslandPayload.EXTRA_UNIT, frame.unitLabel)
            },
        )
        val notification = builder.build()
        Log.i(LOG_ID, "built AOSP short=${notification.shortCriticalText}")
        return notification
    }

    private fun focusExtras(
        context: Context,
        frame: HyperOsIslandPayload.Frame,
    ): Bundle = Bundle().apply {
        putBoolean(HyperOsIslandPayload.EXTRA_MARKER, true)
        putString(HyperOsIslandPayload.EXTRA_VALUE, frame.valueText)
        putString(HyperOsIslandPayload.EXTRA_ARROW, frame.arrow)
        putString(HyperOsIslandPayload.EXTRA_UNIT, frame.unitLabel)
        putString(HyperOsIslandPayload.FOCUS_PARAM, frame.focusParamJson)
        putBundle(HyperOsIslandPayload.FOCUS_PICS, focusPics(frame))
    }

    private fun focusPics(frame: HyperOsIslandPayload.Frame): Bundle =
        Bundle().apply {
            putParcelable(
                HyperOsIslandPayload.PIC_VALUE,
                Icon.createWithBitmap(valueBitmap(frame.valueText)),
            )
        }

    /** Square digits for the small island, so that slot does not fall back to the app logo. */
    private fun valueBitmap(valueText: String): Bitmap {
        val size = 192
        val bmp = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bmp)
        val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = 0xFFFFFFFF.toInt()
            textAlign = Paint.Align.CENTER
            typeface = android.graphics.Typeface.DEFAULT_BOLD
            textSize = if (valueText.length >= 4) 64f else 78f
        }
        val y = size / 2f - (paint.descent() + paint.ascent()) / 2f
        val dot = valueText.indexOf('.')
        if (dot <= 0 || dot == valueText.lastIndex) {
            canvas.drawText(valueText, size / 2f, y, paint)
            return bmp
        }
        // Draw the decimal as a baseline dot. Some island fonts turn '.' into ':'.
        val left = valueText.substring(0, dot)
        val right = valueText.substring(dot + 1)
        val leftW = paint.measureText(left)
        val rightW = paint.measureText(right)
        val gap = paint.textSize * 0.18f
        val radius = paint.textSize * 0.07f
        val total = leftW + gap + radius * 2f + gap + rightW
        var x = size / 2f - total / 2f
        paint.textAlign = Paint.Align.LEFT
        canvas.drawText(left, x, y, paint)
        x += leftW + gap
        canvas.drawCircle(x + radius, y - radius, radius, paint)
        x += radius * 2f + gap
        canvas.drawText(right, x, y, paint)
        return bmp
    }

    private fun clearLegacy(context: Context) {
        runCatching {
            val nm = NotificationManagerCompat.from(context)
            nm.cancel(LEGACY_CHART_ID)
            HyperOsIslandShellNotify.cancel(NOTIFICATION_ID)
        }
    }

    private fun cancel(context: Context) {
        runCatching {
            val nm = NotificationManagerCompat.from(context)
            nm.cancel(NOTIFICATION_ID)
            nm.cancel(LEGACY_CHART_ID)
            HyperOsIslandShellNotify.cancel(NOTIFICATION_ID)
        }
        postedOnce = false
    }

    private fun ensureChannel(context: Context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val manager = context.getSystemService(NotificationManager::class.java) ?: return
        for (legacy in LEGACY_CHANNEL_IDS) {
            runCatching { manager.deleteNotificationChannel(legacy) }
        }
        val existing = manager.getNotificationChannel(CHANNEL_ID)
        if (existing == null || existing.importance < NotificationManager.IMPORTANCE_DEFAULT) {
            if (existing != null) {
                runCatching { manager.deleteNotificationChannel(CHANNEL_ID) }
            }
            val channel = NotificationChannel(
                CHANNEL_ID,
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
    }
}
