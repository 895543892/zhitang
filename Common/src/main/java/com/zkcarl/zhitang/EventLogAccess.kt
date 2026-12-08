package com.zkcarl.zhitang

/**
 * Registration seam for Nightscout send / alert event persistence.
 *
 * The Room store lives in the mobile source set; NightPost and the alert runtime
 * (main) only call through this bridge so wear/legacy builds stay no-ops.
 */
object EventLogAccess {
    private const val TAG = "EventLogAccess"

    interface Bridge {
        fun recordNightscoutSend(channel: String, httpCode: Int, summary: String?)
        fun recordAlertEvent(alertTypeId: Int, action: String, detail: String?)
    }

    @Volatile
    private var bridge: Bridge? = null

    @JvmStatic
    fun register(bridge: Bridge) {
        this.bridge = bridge
    }

    @JvmStatic
    fun recordNightscoutSend(channel: String, httpCode: Int, summary: String?) {
        runCatching { bridge?.recordNightscoutSend(channel, httpCode, summary) }
            .onFailure { Log.stack(TAG, "recordNightscoutSend", it) }
    }

    @JvmStatic
    fun recordAlertEvent(alertTypeId: Int, action: String, detail: String?) {
        runCatching { bridge?.recordAlertEvent(alertTypeId, action, detail) }
            .onFailure { Log.stack(TAG, "recordAlertEvent", it) }
    }
}
