package com.zkcarl.zhitang.drivers.gatt

import android.os.SystemClock

/**
 * Pure elapsedRealtime streak floor for GATT-op timeouts.
 *
 * Separate from [com.zkcarl.zhitang.drivers.reconnect.BleTransportSession] /
 * [com.zkcarl.zhitang.drivers.reconnect.BleReconnectPolicy] — those own connect
 * retry timing. This only answers "how long should we wait before the next
 * reconnect attempt after a streak of GATT operation timeouts?"
 */
class BleGattTimeoutBackoff(
    private val baseMs: Long = DEFAULT_BASE_MS,
    private val maxMs: Long = DEFAULT_MAX_MS,
    private val streakResetMs: Long = DEFAULT_STREAK_RESET_MS,
) {
    private var lastTimeoutElapsedMs: Long? = null
    private var floorMs: Long = 0L

    fun currentFloorMs(): Long = floorMs

    fun nextFloorMs(nowElapsedMs: Long = SystemClock.elapsedRealtime()): Long {
        val previous = lastTimeoutElapsedMs
        floorMs = when {
            previous == null || nowElapsedMs - previous >= streakResetMs -> 0L
            floorMs == 0L -> baseMs
            else -> (floorMs * 2).coerceAtMost(maxMs)
        }
        lastTimeoutElapsedMs = nowElapsedMs
        return floorMs
    }

    fun reset() {
        lastTimeoutElapsedMs = null
        floorMs = 0L
    }

    companion object {
        const val DEFAULT_BASE_MS = 30_000L
        const val DEFAULT_MAX_MS = 5 * 60_000L
        const val DEFAULT_STREAK_RESET_MS = 30 * 60_000L
    }
}
