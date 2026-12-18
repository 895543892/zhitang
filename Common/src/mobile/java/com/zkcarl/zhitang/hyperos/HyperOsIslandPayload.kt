package com.zkcarl.zhitang.hyperos

import com.zkcarl.zhitang.ExchangeTrend
import com.zkcarl.zhitang.data.GlucoseUiSnapshot
import com.zkcarl.zhitang.ui.util.GlucoseFormatter
import org.json.JSONObject

/**
 * Formats [GlucoseUiSnapshot] for HyperOS Island / HyperBridge.
 *
 * Display rules match the rest of the app: mmol/L one decimal, mg/dL integer;
 * trend glyph from [ExchangeTrend] (↑ / ↗ / → / ↘ / ↓ …).
 */
object HyperOsIslandPayload {
    /** Stable channel id — also the HyperBridge translator `conditions.channel_id`. */
    const val CHANNEL_ID = "hyperos_island"
    const val EXTRA_MARKER = "com.zkcarl.zhitang.island"
    const val EXTRA_VALUE = "com.zkcarl.zhitang.island.value"
    const val EXTRA_ARROW = "com.zkcarl.zhitang.island.arrow"
    const val EXTRA_UNIT = "com.zkcarl.zhitang.island.unit"
    const val FOCUS_PARAM = "miui.focus.param"

    data class Frame(
        val valueText: String,
        val arrow: String,
        val unitLabel: String,
        /** Compact pill line: `6.0 →`. */
        val title: String,
        /** Shade / expanded subtitle. */
        val text: String,
        /** Xiaomi Focus / Super Island JSON for `miui.focus.param`. */
        val focusParamJson: String,
        val contentKey: String,
    )

    /**
     * Build a frame from the coherent UI snapshot. Returns null when there is
     * no usable reading (caller should cancel / keep previous island).
     */
    fun fromSnapshot(snapshot: GlucoseUiSnapshot): Frame? {
        val current = snapshot.current ?: return null
        if (current.sharedMgdl <= 0) return null
        val valueText = current.primaryStr.ifBlank {
            GlucoseFormatter.format(current.primaryValue, snapshot.isMmol)
        }
        if (valueText.isBlank() || valueText == "---") return null
        val trend = ExchangeTrend.resolve(current.sensorId, current.timeMillis, current.rate)
        val arrow = trend.arrow.ifBlank { "→" }
        val unit = snapshot.unitLabel.ifBlank {
            if (snapshot.isMmol) "mmol/L" else "mg/dL"
        }
        val title = "$valueText $arrow"
        val text = unit
        return Frame(
            valueText = valueText,
            arrow = arrow,
            unitLabel = unit,
            title = title,
            text = text,
            focusParamJson = buildFocusParam(valueText, arrow, unit),
            contentKey = listOf(
                valueText,
                arrow,
                unit,
                current.timeMillis,
                snapshot.isMmol,
            ).joinToString("|"),
        )
    }

    /**
     * Minimal `param_v2` that HyperOS SystemUI (and HyperBridge RAW_PARAM_V2)
     * understand: compact pill shows value+arrow; expanded card repeats them.
     */
    fun buildFocusParam(valueText: String, arrow: String, unitLabel: String): String {
        val pill = "$valueText $arrow"
        val small = JSONObject()
            .put(
                "textInfo",
                JSONObject()
                    .put("title", valueText)
                    .put("content", arrow),
            )
        val bigLeft = JSONObject()
            .put("type", 1)
            .put(
                "textInfo",
                JSONObject()
                    .put("title", pill)
                    .put("content", unitLabel),
            )
        val big = JSONObject()
            .put("imageTextInfoLeft", bigLeft)
        val island = JSONObject()
            .put("islandProperty", 1)
            .put("smallIslandArea", small)
            .put("bigIslandArea", big)
        val base = JSONObject()
            .put("type", 1)
            .put("title", "知糖")
            .put("content", pill)
            .put("subTitle", unitLabel)
        val param = JSONObject()
            .put("protocol", 1)
            .put("business", "custom")
            .put("enableFloat", false)
            .put("updatable", true)
            .put("ticker", pill)
            .put("aodTitle", pill)
            .put("param_island", island)
            .put("baseInfo", base)
        return JSONObject().put("param_v2", param).toString()
    }
}
