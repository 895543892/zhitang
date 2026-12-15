package com.zkcarl.zhitang.drivers.reconnect

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.SystemClock
import com.zkcarl.zhitang.Applic
import com.zkcarl.zhitang.Log

/**
 * Exact AlarmManager wake for BLE reconnect when Handler delays may be frozen.
 * PendingIntents target [BleReconnectWakeReceiver] (exported=false).
 *
 * Uses [AlarmManager.ELAPSED_REALTIME_WAKEUP] so a wall-clock step cannot fire early
 * or stall the reconnect backup.
 */
object BleReconnectWakeScheduler {
    private const val TAG = "BleReconnectWake"

    fun schedule(
        driverId: String,
        serial: String,
        address: String?,
        token: Long,
        delayMs: Long,
    ): Boolean {
        if (!BleReconnectPolicy.shouldScheduleExactAlarm(delayMs)) return false
        val appContext = Applic.app ?: return false
        if (serial.isBlank() && address.isNullOrBlank()) return false
        cancel(driverId, serial, address)
        val alarmManager = appContext.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return false
        val triggerAtElapsedMs = SystemClock.elapsedRealtime() + delayMs
        return try {
            val pi = pendingIntent(
                appContext,
                driverId,
                serial,
                address,
                token,
                PendingIntent.FLAG_UPDATE_CURRENT,
            ) ?: return false
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                alarmManager.setExactAndAllowWhileIdle(
                    AlarmManager.ELAPSED_REALTIME_WAKEUP,
                    triggerAtElapsedMs,
                    pi,
                )
            } else {
                @Suppress("DEPRECATION")
                alarmManager.setExact(
                    AlarmManager.ELAPSED_REALTIME_WAKEUP,
                    triggerAtElapsedMs,
                    pi,
                )
            }
            Log.d(TAG, "Scheduled $driverId wake in ${delayMs}ms serial=$serial")
            true
        } catch (t: Throwable) {
            Log.e(TAG, "Failed to schedule $driverId wake: ${t.message}")
            false
        }
    }

    fun cancel(driverId: String, serial: String, address: String?) {
        val appContext = Applic.app ?: return
        val alarmManager = appContext.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return
        try {
            val pi = pendingIntent(
                appContext,
                driverId,
                serial,
                address,
                token = 0L,
                flags = PendingIntent.FLAG_NO_CREATE,
            ) ?: return
            alarmManager.cancel(pi)
        } catch (_: Throwable) {
        }
    }

    private fun pendingIntent(
        context: Context,
        driverId: String,
        serial: String,
        address: String?,
        token: Long,
        flags: Int,
    ): PendingIntent? {
        val intent = Intent(context, BleReconnectWakeReceiver::class.java).apply {
            action = BleReconnectWakeReceiver.ACTION_BLE_RECONNECT
            putExtra(BleReconnectWakeReceiver.EXTRA_DRIVER_ID, driverId)
            putExtra(BleReconnectWakeReceiver.EXTRA_SERIAL, serial)
            putExtra(BleReconnectWakeReceiver.EXTRA_TOKEN, token)
            if (!address.isNullOrBlank()) {
                putExtra(BleReconnectWakeReceiver.EXTRA_ADDRESS, address)
            }
        }
        val requestCode = requestCode(driverId, serial, address)
        return PendingIntent.getBroadcast(
            context,
            requestCode,
            intent,
            flags or PendingIntent.FLAG_IMMUTABLE,
        )
    }

    private fun requestCode(driverId: String, serial: String, address: String?): Int {
        val key = "$driverId|${serial.ifBlank { address.orEmpty() }}"
        return key.hashCode()
    }
}
