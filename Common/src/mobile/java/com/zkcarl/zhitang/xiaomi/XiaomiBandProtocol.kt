package com.zkcarl.zhitang.xiaomi

import com.zkcarl.zhitang.ExchangeTrend
import com.zkcarl.zhitang.data.GlucoseUiSnapshot
import org.json.JSONObject

/**
 * Phone → band JSON frames matching `vela-band9pro/src/common/protocol.js`.
 */
object XiaomiBandProtocol {
    const val PROTOCOL_VERSION = 1
    const val WEAR_ENTRY_ROUTE = "/pages/index"

    fun clearJson(): String =
        JSONObject()
            .put("type", "clear")
            .put("v", PROTOCOL_VERSION)
            .toString()

    /**
     * Build a glucose frame from the coherent UI snapshot. Returns null when there
     * is no usable reading (band should keep showing「等待手机」).
     */
    fun glucoseJsonFromSnapshot(snapshot: GlucoseUiSnapshot): String? {
        val current = snapshot.current ?: return null
        val mgdl = current.sharedMgdl
        if (mgdl <= 0) return null
        val trend = ExchangeTrend.resolve(current.sensorId, current.timeMillis, current.rate)
        val unit = if (snapshot.isMmol) "mmol" else "mgdl"
        val sensor = shortSensorLabel(snapshot.sensorName.ifBlank { current.sensorId.orEmpty() })
        return JSONObject()
            .put("type", "glucose")
            .put("v", PROTOCOL_VERSION)
            .put("mgdl", mgdl)
            .put("unit", unit)
            .put("trend", trend.name.ifBlank { "None" })
            .put("arrow", trend.arrow.ifBlank { "·" })
            .put("ts", current.timeMillis)
            .put("sensor", sensor)
            .toString()
    }

    /** Keep the band meta line short (≈ one short name). */
    internal fun shortSensorLabel(raw: String): String {
        val trimmed = raw.trim()
        if (trimmed.isEmpty()) return ""
        // Prefer a human brand-ish token before a long serial.
        val space = trimmed.indexOf(' ')
        if (space in 1..12) return trimmed.substring(0, space)
        return if (trimmed.length <= 16) trimmed else trimmed.take(14) + "…"
    }
}
