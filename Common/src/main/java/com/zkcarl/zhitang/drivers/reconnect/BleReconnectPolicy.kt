package com.zkcarl.zhitang.drivers.reconnect

/**
 * Shared reconnect timing for BLE CGM drivers.
 *
 * Drivers keep their own GATT state machines; this only owns the **when** of
 * retry — handler delay plus an AlarmManager wake once the delay is long enough
 * that Doze may drop `postDelayed`.
 */
object BleReconnectPolicy {
    /** Below this, in-process Handler delay is enough; no exact alarm. */
    const val ALARM_MIN_DELAY_MS = 10_000L

    const val BASE_DELAY_MS = 3_000L
    const val MAX_DELAY_MS = 30_000L
    const val FAILURE_STREAK_BACKOFF_THRESHOLD = 2

    /**
     * Exponential backoff capped at [MAX_DELAY_MS].
     * First failures stay at [BASE_DELAY_MS]; after [FAILURE_STREAK_BACKOFF_THRESHOLD]
     * consecutive failures the delay doubles each step.
     */
    fun backoffDelayMs(
        consecutiveFailures: Int,
        baseDelayMs: Long = BASE_DELAY_MS,
        maxDelayMs: Long = MAX_DELAY_MS,
        streakThreshold: Int = FAILURE_STREAK_BACKOFF_THRESHOLD,
    ): Long {
        if (consecutiveFailures < streakThreshold) return baseDelayMs
        val doublings = (consecutiveFailures - streakThreshold + 1).coerceAtMost(30)
        val shifted = baseDelayMs shl doublings
        return shifted.coerceAtMost(maxDelayMs)
    }

    fun shouldScheduleExactAlarm(delayMs: Long): Boolean = delayMs >= ALARM_MIN_DELAY_MS
}
