package com.zkcarl.zhitang.drivers.reconnect

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.PowerManager
import com.zkcarl.zhitang.Log
import java.util.concurrent.CopyOnWriteArrayList

/**
 * Shared Doze wake for BLE reconnect. Drivers register a [Handler]; the receiver
 * stays exported=false and is only armed via explicit PendingIntent.
 */
class BleReconnectWakeReceiver : BroadcastReceiver() {
    fun interface Handler {
        fun onBleReconnectWake(driverId: String, serial: String, address: String?, token: Long)
    }

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != ACTION_BLE_RECONNECT) return
        val driverId = intent.getStringExtra(EXTRA_DRIVER_ID)?.trim().orEmpty()
        val serial = intent.getStringExtra(EXTRA_SERIAL)?.trim().orEmpty()
        val address = intent.getStringExtra(EXTRA_ADDRESS)?.trim().orEmpty().ifEmpty { null }
        val token = intent.getLongExtra(EXTRA_TOKEN, -1L)
        if (driverId.isEmpty() || (serial.isEmpty() && address.isNullOrEmpty())) return

        Log.d(TAG, "Wake driver=$driverId serial=$serial address=$address token=$token")
        val pm = context.getSystemService(Context.POWER_SERVICE) as? PowerManager
        val wl = pm?.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "zhitang:BleReconnectWake")
        wl?.acquire(10_000L)
        try {
            handlers.forEach { it.onBleReconnectWake(driverId, serial, address, token) }
        } finally {
            // WakeLock released by timeout if acquire succeeded; avoid double-release races.
        }
    }

    companion object {
        private const val TAG = "BleReconnectWake"
        const val ACTION_BLE_RECONNECT = "com.zkcarl.zhitang.drivers.reconnect.ACTION_BLE_RECONNECT"
        const val EXTRA_DRIVER_ID = "driver_id"
        const val EXTRA_SERIAL = "serial"
        const val EXTRA_ADDRESS = "address"
        const val EXTRA_TOKEN = "token"
        const val EXTRA_TRIGGER_AT_MS = "trigger_at_ms"

        const val DRIVER_OTTAI = "ottai"
        const val DRIVER_ANYTIME = "anytime"
        const val DRIVER_SIBIONICS = "sibionics"
        const val DRIVER_MEDTRUM = "medtrum"
        const val DRIVER_MQ = "mq"
        const val DRIVER_ICANHEALTH = "icanhealth"

        private val handlers = CopyOnWriteArrayList<Handler>()

        fun register(handler: Handler) {
            handlers.addIfAbsent(handler)
        }

        fun unregister(handler: Handler) {
            handlers.remove(handler)
        }
    }
}
