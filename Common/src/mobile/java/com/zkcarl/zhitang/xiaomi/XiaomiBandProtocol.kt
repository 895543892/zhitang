package com.zkcarl.zhitang.xiaomi

import com.zkcarl.zhitang.ExchangeTrend
import com.zkcarl.zhitang.data.GlucoseUiSnapshot
import com.zkcarl.zhitang.ui.GlucosePoint
import org.json.JSONArray
import org.json.JSONObject
import kotlin.math.roundToInt

/**
 * Phone → band JSON frames matching `vela-band9pro/src/common/protocol.js`.
 */
object XiaomiBandProtocol {
    const val PROTOCOL_VERSION = 1
    const val WEAR_ENTRY_ROUTE = "/pages/index"
    /** Cap recent sparkline points so interconnect payloads stay small. */
    const val MAX_RECENT_POINTS = 48

    fun clearJson(): String =
        JSONObject()
            .put("type", "clear")
            .put("v", PROTOCOL_VERSION)
            .toString()

    /**
     * Build a glucose frame from the coherent UI snapshot. Returns null when there
     * is no usable reading (band should keep showing「等待手机」).
     *
     * @param recentMgdl optional recent history in mg/dL (oldest → newest). When
     *   empty, the band still shows the latest reading without a sparkline.
     */
    fun glucoseJsonFromSnapshot(
        snapshot: GlucoseUiSnapshot,
        recentMgdl: List<Int> = emptyList(),
    ): String? {
        val current = snapshot.current ?: return null
        val mgdl = current.sharedMgdl
        if (mgdl <= 0) return null
        val trend = ExchangeTrend.resolve(current.sensorId, current.timeMillis, current.rate)
        val unit = if (snapshot.isMmol) "mmol" else "mgdl"
        val sensor = shortSensorLabel(snapshot.sensorName.ifBlank { current.sensorId.orEmpty() })
        val (loMgdl, hiMgdl) = targetsAsMgdl(snapshot)
        val pts = downsampleMgdl(recentMgdl, MAX_RECENT_POINTS)
        val o = JSONObject()
            .put("type", "glucose")
            .put("v", PROTOCOL_VERSION)
            .put("mgdl", mgdl)
            .put("unit", unit)
            .put("trend", trend.name.ifBlank { "None" })
            .put("arrow", trend.arrow.ifBlank { "·" })
            .put("ts", current.timeMillis)
            .put("sensor", sensor)
            .put("lo", loMgdl)
            .put("hi", hiMgdl)
        if (pts.isNotEmpty()) {
            o.put("pts", JSONArray(pts))
        }
        return o.toString()
    }

    /** Convert display-unit thresholds on the snapshot to integer mg/dL. */
    fun targetsAsMgdl(snapshot: GlucoseUiSnapshot): Pair<Int, Int> {
        val lo = snapshot.targetLow
        val hi = snapshot.targetHigh
        return if (snapshot.isMmol) {
            (lo * 18f).roundToInt().coerceAtLeast(1) to
                (hi * 18f).roundToInt().coerceAtLeast(2)
        } else {
            lo.roundToInt().coerceAtLeast(1) to hi.roundToInt().coerceAtLeast(2)
        }
    }

    /**
     * Map history points (values already in mg/dL) to capped integer mg/dL list.
     * Ensures the newest reading is retained when downsampling.
     */
    fun recentMgdlFromPoints(points: List<GlucosePoint>): List<Int> {
        if (points.isEmpty()) return emptyList()
        val mgdl = points.mapNotNull { p ->
            val v = p.value
            if (!v.isFinite() || v <= 0f) null else v.roundToInt()
        }
        return downsampleMgdl(mgdl, MAX_RECENT_POINTS)
    }

    internal fun downsampleMgdl(values: List<Int>, max: Int): List<Int> {
        if (values.isEmpty() || values.size <= max) return values
        if (max <= 1) return listOf(values.last())
        val step = values.size.toDouble() / max
        val out = ArrayList<Int>(max)
        for (i in 0 until max - 1) {
            out.add(values[kotlin.math.floor(i * step).toInt()])
        }
        out.add(values.last())
        return out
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
