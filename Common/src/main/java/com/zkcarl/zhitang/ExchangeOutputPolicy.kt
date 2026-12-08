package com.zkcarl.zhitang

/**
 * Decides which exchange destinations receive a resolved reading.
 *
 * The collapse interval is a per-destination throttle. A destination that is disabled, or that
 * is not eligible on this callback because it is behind the minute gate, must not advance any
 * other destination's interval. This matters when a fast destination resolves a payload before a
 * minute-gated destination gets its next callback.
 */
class ExchangeOutputPolicy {
    data class Decision(
        val sendZhitang: Boolean,
        val sendOutboundApi: Boolean,
        val sendGadgetbridge: Boolean,
        val sendDexcomShare: Boolean,
    )

    private enum class Destination {
        ZHITANG,
        OUTBOUND_API,
        GADGETBRIDGE,
        DEXCOM_SHARE,
    }

    private val gates = Destination.values().associateWith { ExchangeUpdateGate() }

    fun decide(
        sensorId: String?,
        payloadTimeMs: Long,
        intervalMinutes: Int,
        shouldBroadcastMinuteUpdate: Boolean,
        zhitangBroadcastEnabled: Boolean,
        outboundApiEnabled: Boolean,
        gadgetbridgeEnabled: Boolean,
        dexcomShareEnabled: Boolean = false,
    ): Decision = Decision(
        sendZhitang = shouldEmit(
            Destination.ZHITANG, zhitangBroadcastEnabled, true, sensorId, payloadTimeMs, intervalMinutes
        ),
        sendOutboundApi = shouldEmit(
            Destination.OUTBOUND_API, outboundApiEnabled, true, sensorId, payloadTimeMs, intervalMinutes
        ),
        sendGadgetbridge = shouldEmit(
            Destination.GADGETBRIDGE, gadgetbridgeEnabled, shouldBroadcastMinuteUpdate,
            sensorId, payloadTimeMs, intervalMinutes
        ),
        // Like OUTBOUND_API, Share is eligible on every reading: it is a five-minute stream with
        // its own 4.5-minute queue spacing, so the minute gate has nothing to thin.
        sendDexcomShare = shouldEmit(
            Destination.DEXCOM_SHARE, dexcomShareEnabled, true, sensorId, payloadTimeMs, intervalMinutes
        ),
    )

    private fun shouldEmit(
        destination: Destination,
        enabled: Boolean,
        eligible: Boolean,
        sensorId: String?,
        payloadTimeMs: Long,
        intervalMinutes: Int
    ): Boolean {
        if (!enabled || !eligible || payloadTimeMs <= 0L) {
            return false
        }
        return gates.getValue(destination).shouldEmit(sensorId, payloadTimeMs, intervalMinutes)
    }
}
