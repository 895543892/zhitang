package com.zkcarl.zhitang.drivers.reconnect

/**
 * Per-manager helper: Handler delay stays in the driver; this only owns the
 * AlarmManager backup token + registration for [BleReconnectWakeReceiver].
 */
class BleReconnectWakeBridge(
    private val driverId: String,
    private val serialProvider: () -> String,
    private val addressProvider: () -> String?,
    private val onWake: (token: Long) -> Unit,
) {
    @Volatile
    private var token: Long = 0L

    private val wakeHandler = BleReconnectWakeReceiver.Handler { id, serial, address, wakeToken ->
        if (id != driverId) return@Handler
        val mineSerial = serialProvider().trim()
        val mineAddress = addressProvider()?.trim().orEmpty()
        val serialMatch = serial.isNotEmpty() && mineSerial.equals(serial, ignoreCase = true)
        val addressMatch = !address.isNullOrBlank() && mineAddress.equals(address, ignoreCase = true)
        if (!serialMatch && !addressMatch) return@Handler
        if (wakeToken != token) return@Handler
        onWake(wakeToken)
    }

    fun register() {
        BleReconnectWakeReceiver.register(wakeHandler)
    }

    fun unregister() {
        cancel()
        BleReconnectWakeReceiver.unregister(wakeHandler)
        token += 1L
    }

    /** Bump token, schedule exact alarm when [delayMs] qualifies, return the token. */
    fun scheduleBackup(delayMs: Long): Long {
        token += 1L
        val t = token
        val serial = serialProvider().trim()
        val address = addressProvider()
        if (serial.isNotEmpty() || !address.isNullOrBlank()) {
            BleReconnectWakeScheduler.schedule(
                driverId = driverId,
                serial = serial,
                address = address,
                token = t,
                delayMs = delayMs,
            )
        }
        return t
    }

    fun cancel() {
        BleReconnectWakeScheduler.cancel(driverId, serialProvider().trim(), addressProvider())
    }

    fun currentToken(): Long = token

    fun invalidate() {
        token += 1L
        cancel()
    }
}
