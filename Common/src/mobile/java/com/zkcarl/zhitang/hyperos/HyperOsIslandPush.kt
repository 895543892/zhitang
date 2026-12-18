package com.zkcarl.zhitang.hyperos

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path
import android.graphics.drawable.BitmapDrawable
import android.graphics.drawable.Drawable
import android.graphics.drawable.Icon
import android.os.Build
import android.os.Bundle
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.zkcarl.zhitang.GlucoseRangeColors
import com.zkcarl.zhitang.Log
import com.zkcarl.zhitang.MainActivity
import com.zkcarl.zhitang.R
import com.zkcarl.zhitang.data.GlucoseUiSnapshot
import com.zkcarl.zhitang.data.GlucoseUiSnapshotStore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.distinctUntilChangedBy
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

/**
 * Posts glucose onto HyperOS Super Island the same way the glow app does:
 * the app itself posts an official Focus V3 notification, and Shizuku only
 * cuts XMSF networking around the first post.
 *
 * No AOSP shortCriticalText, no custom RemoteViews, no shell-posted notification.
 * Those paths either drop the island or replace the collapsed pill.
 */
object HyperOsIslandPush {
    private const val LOG_ID = "HyperOsIsland"
    const val NOTIFICATION_ID = 0x484F49 // 'HOI'
    /** Leftover id from the removed island chart notification. */
    private const val LEGACY_CHART_ID = 0x484F43 // 'HOC'
    private val LEGACY_CHANNEL_IDS = arrayOf(
        "hyperos_island",
        "hyperos_island_v2",
        "hyperos_island_v3",
    )
    private const val CHANNEL_ID = HyperOsIslandPayload.CHANNEL_ID

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val postMutex = Mutex()
    private var collectJob: Job? = null

    @Volatile private var lastContentKey: String = ""
    @Volatile private var lastStatus: String = ""
    private val statusFlow = MutableStateFlow("")
    @Volatile private var postedOnce: Boolean = false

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
        clearLegacyChart(app)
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
        clearLegacyChart(context)

        if (!cap.xiaomiDevice) {
            setStatus("unsupported ${frame.title}")
            return false
        }
        if (!cap.shizukuReady) {
            setStatus("need-shizuku ${frame.title}")
            Log.w(LOG_ID, "island needs Shizuku")
            return false
        }

        return try {
            val notification = buildFocusNotification(context, frame)
            val firstPost = force || !postedOnce
            val gate = if (firstPost) {
                val (_, result) = HyperOsIslandCnBypass.withBypass(context) {
                    HyperOsIslandShellNotify.cancel(NOTIFICATION_ID)
                    deliver(context, notification)
                }
                result
            } else {
                deliver(context, notification)
                HyperOsIslandCnBypass.GateResult(true, "update-skip-gate")
            }
            setStatus(buildString {
                append(if (gate.gated) "FOCUS ok gate=${gate.detail}" else "FOCUS no-gate ${gate.detail}")
                append(if (hideShade) " shade=hide" else " shade=show")
                append(" ").append(frame.title)
            })
            true
        } catch (t: SecurityException) {
            setStatus("notify-denied:${t.message}")
            Log.w(LOG_ID, "notify denied: ${t.message}")
            false
        }
    }

    private fun deliver(context: Context, notification: Notification) {
        NotificationManagerCompat.from(context).notify(NOTIFICATION_ID, notification)
    }

    private fun openIntent(context: Context): PendingIntent =
        PendingIntent.getActivity(
            context,
            0,
            Intent(context, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )

    /** Official Focus notification. No promoted extras and no RemoteViews. */
    private fun buildFocusNotification(
        context: Context,
        frame: HyperOsIslandPayload.Frame,
    ): Notification {
        val builder = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.hyperos_island_icon)
            .setContentTitle(frame.title)
            .setContentText(frame.expandSub.ifBlank { frame.text })
            .setContentIntent(openIntent(context))
            .setColor(rangeColor(context, frame))
            .setPriority(NotificationCompat.PRIORITY_MAX)
            .setDefaults(NotificationCompat.DEFAULT_ALL)
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            .setCategory(NotificationCompat.CATEGORY_STATUS)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .setShowWhen(false)
            .addExtras(focusExtras(frame, context))
        islandIconBitmap(context)?.let { builder.setLargeIcon(it) }
        val notification = builder.build()
        Log.i(LOG_ID, "built FOCUS V3 ${frame.title}")
        return notification
    }

    private fun focusExtras(
        frame: HyperOsIslandPayload.Frame,
        context: Context,
    ): Bundle = Bundle().apply {
        putBoolean(HyperOsIslandPayload.EXTRA_MARKER, true)
        putString(HyperOsIslandPayload.EXTRA_VALUE, frame.valueText)
        putString(HyperOsIslandPayload.EXTRA_ARROW, frame.arrow)
        putString(HyperOsIslandPayload.EXTRA_UNIT, frame.unitLabel)
        putBundle(HyperOsIslandPayload.FOCUS_PICS, focusPics(context, frame))
        putString(HyperOsIslandPayload.FOCUS_PARAM, frame.focusParamJson)
    }

    private fun focusPics(context: Context, frame: HyperOsIslandPayload.Frame): Bundle =
        Bundle().apply {
            val icon = islandIcon(context)
            putParcelable(HyperOsIslandPayload.PIC_GLUCOSE, icon)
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
        canvas.drawText(valueText, size / 2f, y, paint)
        return bmp
    }

    private fun islandIcon(context: Context): Icon {
        islandIconBitmap(context)?.let { return Icon.createWithBitmap(it) }
        return Icon.createWithResource(context, R.drawable.hyperos_island_icon)
    }

    /** Circular app icon with a little inset, so the island slot stays tidy. */
    private fun islandIconBitmap(context: Context): Bitmap? =
        runCatching {
            val drawable = context.packageManager.getApplicationIcon(context.packageName)
            circularIcon(drawableToBitmap(drawable, 192), 192)
        }.getOrNull()

    private fun circularIcon(source: Bitmap, size: Int): Bitmap {
        val out = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(out)
        val inset = size * 0.06f
        val path = Path().apply {
            addCircle(size / 2f, size / 2f, size / 2f - inset, Path.Direction.CW)
        }
        canvas.clipPath(path)
        canvas.drawBitmap(source, 0f, 0f, Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG))
        return out
    }

    private fun rangeColor(context: Context, frame: HyperOsIslandPayload.Frame): Int {
        val night = (context.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
            Configuration.UI_MODE_NIGHT_YES
        return GlucoseRangeColors.trafficColorForValue(
            frame.displayValue,
            frame.targetLow,
            frame.targetHigh,
            frame.veryLow,
            frame.veryHigh,
            night,
            frame.isMmol,
            0xFF2E7D6F.toInt(),
        )
    }

    private fun drawableToBitmap(drawable: Drawable, size: Int): Bitmap {
        if (drawable is BitmapDrawable && drawable.bitmap != null) {
            return Bitmap.createScaledBitmap(drawable.bitmap, size, size, true)
        }
        val bmp = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bmp)
        drawable.setBounds(0, 0, size, size)
        drawable.draw(canvas)
        return bmp
    }

    private fun clearLegacyChart(context: Context) {
        runCatching {
            NotificationManagerCompat.from(context).cancel(LEGACY_CHART_ID)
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
        if (manager.getNotificationChannel(CHANNEL_ID) == null) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                context.getString(R.string.hyperos_island_channel_name),
                NotificationManager.IMPORTANCE_HIGH,
            ).apply {
                description = context.getString(R.string.hyperos_island_channel_desc)
                setShowBadge(false)
                enableLights(true)
                lockscreenVisibility = Notification.VISIBILITY_PUBLIC
            }
            manager.createNotificationChannel(channel)
        }
    }
}
