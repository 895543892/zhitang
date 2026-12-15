package com.zkcarl.zhitang.drivers.reconnect

import android.os.Handler
import android.os.SystemClock
import com.zkcarl.zhitang.Log

/**
 * Shared BLE **transport session** collaborator.
 *
 * Drivers keep protocol-specific GATT phases; this owns the repeated connect-retry
 * plumbing: Handler reconnect schedule, [BleReconnectWakeScheduler] Doze backup,
 * and elapsedRealtime activity/stale clocks.
 *
 * Wall-clock glucose timestamps stay in the driver. Link health here uses
 * [SystemClock.elapsedRealtime] so a clock step is not silence or a stalled timer.
 */
class BleTransportSession(
    driverId: String,
    serialProvider: () -> String,
    addressProvider: () -> String?,
    private val handler: Handler,
    private val logTag: String,
    private val canFire: () -> Boolean = { true },
    private val onFire: () -> Unit,
) {
    private val wake = BleReconnectWakeBridge(
        driverId = driverId,
        serialProvider = serialProvider,
        addressProvider = addressProvider,
        onWake = { token -> handleWake(token) },
    )

    @Volatile
    private var reconnectReason: String = ""

    @Volatile
    private var lastActivityElapsedMs: Long = 0L

    @Volatile
    private var reconnectDueAtElapsedMs: Long = 0L

    private val reconnectRunnable = Runnable {
        if (!canFire()) return@Runnable
        wake.cancel()
        reconnectDueAtElapsedMs = 0L
        val reason = reconnectReason
        reconnectReason = ""
        if (reason.isNotEmpty()) {
            Log.i(logTag, "Reconnect requested: $reason")
        }
        onFire()
    }

    fun register() {
        wake.register()
    }

    fun unregister() {
        cancelReconnect()
        wake.unregister()
    }

    /**
     * Arm Handler delay + exact-alarm backup (when [BleReconnectPolicy] says so).
     * Replaces any previously scheduled reconnect.
     */
    fun scheduleReconnect(reason: String, delayMs: Long) {
        if (!canFire()) return
        reconnectReason = reason
        handler.removeCallbacks(reconnectRunnable)
        val delay = delayMs.coerceAtLeast(0L)
        reconnectDueAtElapsedMs = SystemClock.elapsedRealtime() + delay
        Log.i(logTag, "schedule reconnect in ${delay}ms: $reason")
        handler.postDelayed(reconnectRunnable, delay)
        // Doze can drop Handler delays; Exact alarm backs up long waits (shared policy).
        wake.scheduleBackup(delay)
    }

    fun cancelReconnect() {
        handler.removeCallbacks(reconnectRunnable)
        wake.invalidate()
        reconnectReason = ""
        reconnectDueAtElapsedMs = 0L
    }

    /** Soft cancel without bumping the wake token (e.g. non-stop [close]). */
    fun cancelAlarmOnly() {
        handler.removeCallbacks(reconnectRunnable)
        wake.cancel()
        reconnectReason = ""
        reconnectDueAtElapsedMs = 0L
    }

    fun reason(): String = reconnectReason

    fun reconnectDueAtElapsedMs(): Long = reconnectDueAtElapsedMs

    fun noteActivity(nowElapsedMs: Long = SystemClock.elapsedRealtime()) {
        lastActivityElapsedMs = nowElapsedMs
    }

    fun lastActivityElapsedMs(): Long = lastActivityElapsedMs

    fun ageSinceActivityMs(nowElapsedMs: Long = SystemClock.elapsedRealtime()): Long =
        ageSince(lastActivityElapsedMs, nowElapsedMs)

    fun isStale(timeoutMs: Long, nowElapsedMs: Long = SystemClock.elapsedRealtime()): Boolean =
        isStale(lastActivityElapsedMs, timeoutMs, nowElapsedMs)

    private fun handleWake(token: Long) {
        if (token != wake.currentToken()) return
        if (!canFire()) return
        handler.post {
            if (token != wake.currentToken() || !canFire()) return@post
            handler.removeCallbacks(reconnectRunnable)
            wake.cancel()
            reconnectDueAtElapsedMs = 0L
            Log.d(logTag, "reconnect wake fired")
            onFire()
        }
    }

    companion object {
        fun ageSince(lastElapsedMs: Long, nowElapsedMs: Long): Long {
            if (lastElapsedMs <= 0L) return Long.MAX_VALUE
            return (nowElapsedMs - lastElapsedMs).coerceAtLeast(0L)
        }

        fun isStale(lastElapsedMs: Long, timeoutMs: Long, nowElapsedMs: Long): Boolean {
            if (timeoutMs <= 0L) return false
            return ageSince(lastElapsedMs, nowElapsedMs) > timeoutMs
        }
    }
}
