package com.zkcarl.zhitang.drivers.gatt

import android.os.Handler

/**
 * Tiny posting surface for [BleGattSession] so unit tests can drive drain/timeout
 * without a Looper / Robolectric. Production code uses [HandlerBleGattScheduler].
 */
interface BleGattScheduler {
    fun post(r: Runnable)
    fun postDelayed(r: Runnable, delayMs: Long)
    fun removeCallbacks(r: Runnable)
}

class HandlerBleGattScheduler(
    private val handler: Handler,
) : BleGattScheduler {
    override fun post(r: Runnable) {
        handler.post(r)
    }

    override fun postDelayed(r: Runnable, delayMs: Long) {
        handler.postDelayed(r, delayMs)
    }

    override fun removeCallbacks(r: Runnable) {
        handler.removeCallbacks(r)
    }
}
