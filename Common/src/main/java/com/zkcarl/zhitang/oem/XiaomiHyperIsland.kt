package com.zkcarl.zhitang.oem

import android.app.Notification
import android.content.Context
import android.os.Build
import android.os.Bundle
import com.zkcarl.zhitang.R
import org.json.JSONObject

/**
 * Xiaomi HyperOS 超级岛 / 焦点通知 extras (`miui.focus.param`).
 *
 * Client-side only: on HyperOS 2/3 the system may promote the ongoing glucose
 * notification into the island when the scene is allowed. Official production
 * listing still needs Xiaomi scene review; without it the extras are harmless
 * and the shade notification stays as today.
 */
object XiaomiHyperIsland {
    const val PREF_ENABLED = "xiaomi_hyper_island_enabled"
    private const val PREFS = "com.zkcarl.zhitang_preferences"
    private const val EXTRA_PARAM = "miui.focus.param"

    fun isDeviceFamily(): Boolean {
        val m = Build.MANUFACTURER.orEmpty().lowercase()
        val b = Build.BRAND.orEmpty().lowercase()
        return listOf(m, b).any { s ->
            s.contains("xiaomi") || s.contains("redmi") || s.contains("poco") ||
                s.contains("blackshark")
        }
    }

    fun isEnabled(context: Context): Boolean {
        if (!isDeviceFamily()) return false
        return context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getBoolean(PREF_ENABLED, true)
    }

    fun setEnabled(context: Context, enabled: Boolean) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putBoolean(PREF_ENABLED, enabled)
            .apply()
    }

    /**
     * Attaches island / focus extras to an already-built notification.
     * Safe no-op off Xiaomi devices or when the user turned the feature off.
     */
    @JvmStatic
    fun decorateGlucose(
        context: Context,
        notification: Notification?,
        valueText: String?,
        unitLabel: String?,
        trendLabel: String?,
        highlightArgb: Int,
        statusLine: String?,
        readingMillis: Long,
    ) {
        if (notification == null || !isEnabled(context)) return
        val value = valueText?.trim().orEmpty().ifBlank { "—" }
        val unit = unitLabel?.trim().orEmpty()
        val trend = trendLabel?.trim().orEmpty()
        val status = statusLine?.trim().orEmpty()
            .ifBlank { context.getString(R.string.xiaomi_island_status_default) }
        val highlight = argbToCss(highlightArgb)
        val ticker = buildString {
            append(value)
            if (unit.isNotEmpty()) append(' ').append(unit)
            if (trend.isNotEmpty()) append(' ').append(trend)
        }
        val share = buildString {
            append(context.getString(R.string.glucose))
            append(' ').append(value)
            if (unit.isNotEmpty()) append(' ').append(unit)
            if (trend.isNotEmpty()) append(' ').append(trend)
        }
        try {
            val json = buildParamJson(
                business = "health_cgm",
                value = value,
                unit = unit,
                trend = trend,
                status = status,
                ticker = ticker,
                highlight = highlight,
                shareTitle = context.getString(R.string.app_name),
                shareBody = share,
                sequence = readingMillis.coerceAtLeast(1L),
            )
            if (notification.extras == null) {
                notification.extras = Bundle()
            }
            notification.extras.putString(EXTRA_PARAM, json)
        } catch (t: Throwable) {
            android.util.Log.w("XiaomiHyperIsland", "decorate failed", t)
        }
    }

    /** Visible for tests — builds the `miui.focus.param` payload. */
    internal fun buildParamJson(
        business: String,
        value: String,
        unit: String,
        trend: String,
        status: String,
        ticker: String,
        highlight: String,
        shareTitle: String,
        shareBody: String,
        sequence: Long,
    ): String {
        val textInfo = JSONObject()
            .put("frontTitle", "血糖")
            .put("title", value)
            .put("content", unit.ifBlank { " " })
            .put("showHighlightColor", true)
            .put("narrowFont", true)

        val left = JSONObject()
            .put("type", 1)
            .put("picInfo", JSONObject().put("type", 1))
            .put("textInfo", textInfo)

        val right = JSONObject()
            .put("title", trend.ifBlank { "·" })
            .put("content", status)

        val big = JSONObject()
            .put("imageTextInfoLeft", left)
            .put("textInfo", right)

        val small = JSONObject()
            .put("picInfo", JSONObject().put("type", 1))

        val island = JSONObject()
            .put("islandProperty", 1)
            .put("islandTimeout", 3600)
            .put("dismissIsland", false)
            .put("highlightColor", highlight)
            .put("bigIslandArea", big)
            .put("smallIslandArea", small)
            .put(
                "shareData",
                JSONObject()
                    .put("title", shareTitle)
                    .put("content", shareBody)
                    .put("shareContent", shareBody),
            )

        val base = JSONObject()
            .put("type", 2)
            .put("title", ticker)
            .put("content", status)
            .put("colorTitle", highlight)

        val root = JSONObject()
            .put("protocol", 1)
            .put("business", business)
            .put("islandFirstFloat", false)
            .put("enableFloat", false)
            .put("updatable", true)
            .put("timeout", 720)
            .put("reopen", "reopen")
            .put("sequence", sequence)
            .put("ticker", ticker)
            .put("aodTitle", value)
            .put("param_island", island)
            .put("baseInfo", base)

        return JSONObject().put("param_v2", root).toString()
    }

    private fun argbToCss(argb: Int): String {
        val rgb = argb and 0xFFFFFF
        return String.format("#%06X", rgb)
    }
}
