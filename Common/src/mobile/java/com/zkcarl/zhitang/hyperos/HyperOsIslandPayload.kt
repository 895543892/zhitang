package com.zkcarl.zhitang.hyperos

import com.zkcarl.zhitang.ExchangeTrend
import com.zkcarl.zhitang.data.GlucoseUiSnapshot
import com.zkcarl.zhitang.ui.util.GlucoseFormatter
import org.json.JSONObject
import java.text.DateFormat
import java.util.Date
import java.util.Locale

/**
 * Formats [GlucoseUiSnapshot] for HyperOS Island.
 *
 * Display rules match the rest of the app: mmol/L one decimal, mg/dL integer;
 * trend glyph from [ExchangeTrend] (↑ / ↗ / → / ↘ / ↓ …).
 *
 * Focus JSON follows official Super Island V3:
 * collapsed island is text only, glucose on the left and the arrow on the right;
 * expand uses iconTextInfo plus a small icon.
 */
object HyperOsIslandPayload {
    /**
     * v4 channel: IMPORTANCE_HIGH, same importance as the glow app island channel.
     * Bumped so old installs drop quieter channels that never reached the island.
     */
    const val CHANNEL_ID = "hyperos_island_v4"
    const val EXTRA_MARKER = "com.zkcarl.zhitang.island"
    const val EXTRA_VALUE = "com.zkcarl.zhitang.island.value"
    const val EXTRA_ARROW = "com.zkcarl.zhitang.island.arrow"
    const val EXTRA_UNIT = "com.zkcarl.zhitang.island.unit"
    const val FOCUS_PARAM = "miui.focus.param"
    const val FOCUS_PICS = "miui.focus.pics"
    /** Icon key referenced by param_v2 pic fields. */
    const val PIC_GLUCOSE = "miui.focus.pic_glucose"
    /** Small-island picture of the glucose digits, used instead of the app logo. */
    const val PIC_VALUE = "miui.focus.pic_value"
    /** Own group so API 36+ does not silent-group with floating FGS. */
    const val GROUP_KEY = "com.zkcarl.zhitang.hyperos_island"

    data class Frame(
        val valueText: String,
        val arrow: String,
        val rate: Float,
        val unitLabel: String,
        /** Compact pill line: `6.0 →`. */
        val title: String,
        val text: String,
        val expandTitle: String,
        val expandContent: String,
        val expandSub: String,
        val focusParamJson: String,
        val contentKey: String,
        val displayValue: Float,
        val targetLow: Float,
        val targetHigh: Float,
        val veryLow: Float,
        val veryHigh: Float,
        val isMmol: Boolean,
    )

    fun fromSnapshot(
        snapshot: GlucoseUiSnapshot,
        showInShade: Boolean = false,
        locale: Locale = Locale.getDefault(),
        nowMillis: Long = System.currentTimeMillis(),
    ): Frame? {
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
        val expandSub = expandSubtitle(
            arrow = arrow,
            trendIndex = trend.index,
            value = current.primaryValue,
            snapshot = snapshot,
            readingMillis = current.timeMillis,
            locale = locale,
            nowMillis = nowMillis,
        )
        return Frame(
            valueText = valueText,
            arrow = arrow,
            rate = current.rate,
            unitLabel = unit,
            title = title,
            text = unit,
            expandTitle = valueText,
            expandContent = unit,
            expandSub = expandSub,
            focusParamJson = buildFocusParam(
                valueText = valueText,
                arrow = arrow,
                unitLabel = unit,
                expandSub = expandSub,
                showInShade = showInShade,
            ),
            contentKey = listOf(
                valueText,
                arrow,
                current.rate,
                unit,
                current.timeMillis,
                snapshot.isMmol,
                showInShade,
                expandSub,
                snapshot.revision,
            ).joinToString("|"),
            displayValue = current.primaryValue,
            targetLow = snapshot.targetLow,
            targetHigh = snapshot.targetHigh,
            veryLow = snapshot.veryLow,
            veryHigh = snapshot.veryHigh,
            isMmol = snapshot.isMmol,
        )
    }

    /**
     * Official Focus V3 `param_v2`.
     * Collapsed island: glucose left of the camera, arrow on the right. No logo, no unit.
     * Expand: official iconTextInfo with the value, unit, and trend line.
     * [showInShade]=false → `isShowNotification:false`.
     */
    fun buildFocusParam(
        valueText: String,
        arrow: String,
        unitLabel: String,
        expandSub: String = "",
        showInShade: Boolean = false,
    ): String {
        val pill = "$valueText $arrow"
        val valuePic = JSONObject()
            .put("type", 1)
            .put("pic", PIC_VALUE)
        val island = JSONObject()
            .put("islandProperty", 2)
            .put("dismissIsland", false)
            .put(
                "smallIslandArea",
                JSONObject().put("picInfo", valuePic),
            )
            .put("bigIslandArea", bigIslandArea(valueText, arrow))
        val iconText = JSONObject()
            .put("title", valueText)
            .put("content", unitLabel)
            .put(
                "animIconInfo",
                JSONObject()
                    .put("type", 0)
                    .put("src", PIC_GLUCOSE),
            )
        if (expandSub.isNotBlank()) {
            iconText.put("subContent", expandSub)
        }
        val param = JSONObject()
            .put("business", "zhitang_glucose")
            .put("enableFloat", false)
            .put("islandFirstFloat", false)
            .put("updatable", true)
            .put("isShowNotification", showInShade)
            .put("ticker", pill)
            .put("tickerPic", PIC_GLUCOSE)
            .put("aodTitle", pill)
            .put("aodPic", PIC_GLUCOSE)
            .put("param_island", island)
            .put("iconTextInfo", iconText)
            .put(
                "picInfo",
                JSONObject()
                    .put("type", 1)
                    .put("pic", PIC_GLUCOSE)
                    .put("picDark", PIC_GLUCOSE),
            )
        return JSONObject().put("param_v2", param).toString()
    }

    fun expandSubtitle(
        arrow: String,
        trendIndex: Int,
        value: Float,
        snapshot: GlucoseUiSnapshot,
        readingMillis: Long,
        locale: Locale = Locale.getDefault(),
        nowMillis: Long = System.currentTimeMillis(),
    ): String {
        val parts = mutableListOf<String>()
        val trend = trendLabel(trendIndex, locale)
        parts += if (trend.isBlank()) arrow else "$arrow $trend"
        rangeLabel(value, snapshot, locale)?.let { parts += it }
        readingAge(readingMillis, locale, nowMillis)?.let { parts += it }
        return parts.joinToString(" · ")
    }

    fun trendLabel(trendIndex: Int, locale: Locale = Locale.getDefault()): String {
        val zh = locale.language.startsWith("zh")
        return when (trendIndex) {
            ExchangeTrend.DOUBLE_UP -> if (zh) "快速上升" else "Rising fast"
            ExchangeTrend.SINGLE_UP -> if (zh) "上升" else "Rising"
            ExchangeTrend.FORTY_FIVE_UP -> if (zh) "缓慢上升" else "Rising slowly"
            ExchangeTrend.FLAT -> if (zh) "平稳" else "Steady"
            ExchangeTrend.FORTY_FIVE_DOWN -> if (zh) "缓慢下降" else "Falling slowly"
            ExchangeTrend.SINGLE_DOWN -> if (zh) "下降" else "Falling"
            ExchangeTrend.DOUBLE_DOWN -> if (zh) "快速下降" else "Falling fast"
            else -> ""
        }
    }

    fun rangeLabel(
        value: Float,
        snapshot: GlucoseUiSnapshot,
        locale: Locale = Locale.getDefault(),
    ): String? {
        if (!value.isFinite() || value <= 0f) return null
        val zh = locale.language.startsWith("zh")
        val low = snapshot.targetLow
        val high = snapshot.targetHigh
        val veryLow = snapshot.veryLow
        val veryHigh = snapshot.veryHigh
        return when {
            veryLow.isFinite() && veryLow > 0f && value < veryLow ->
                if (zh) "很低" else "Very low"
            low.isFinite() && low > 0f && value < low ->
                if (zh) "偏低" else "Low"
            veryHigh.isFinite() && veryHigh > 0f && value > veryHigh ->
                if (zh) "很高" else "Very high"
            high.isFinite() && high > 0f && value > high ->
                if (zh) "偏高" else "High"
            else -> if (zh) "范围内" else "In range"
        }
    }

    private fun readingAge(readingMillis: Long, locale: Locale, nowMillis: Long): String? {
        if (readingMillis <= 0L) return null
        val zh = locale.language.startsWith("zh")
        val age = nowMillis - readingMillis
        if (age in 0 until 60_000L) return if (zh) "刚刚" else "Just now"
        return DateFormat.getTimeInstance(DateFormat.SHORT, locale).format(Date(readingMillis))
    }

    /**
     * Narrow big island: A area is the glucose digits, B area is the arrow.
     * Official 图文组件1 allows the large text without an icon.
     */
    private fun bigIslandArea(valueText: String, arrow: String): JSONObject {
        return JSONObject()
            .put(
                "imageTextInfoLeft",
                JSONObject()
                    .put("type", 1)
                    .put(
                        "textInfo",
                        JSONObject()
                            .put("title", valueText)
                            .put("narrowFont", true),
                    ),
            )
            .put(
                "textInfo",
                JSONObject().put("title", arrow),
            )
    }
}
