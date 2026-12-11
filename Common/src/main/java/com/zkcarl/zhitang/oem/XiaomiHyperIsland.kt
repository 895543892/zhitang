package com.zkcarl.zhitang.oem

import android.app.Notification
import android.content.Context
import android.graphics.drawable.Icon
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import com.zkcarl.zhitang.R
import org.json.JSONObject

/**
 * Xiaomi HyperOS 超级岛 / 焦点通知 extras (`miui.focus.param` + `miui.focus.pics`).
 *
 * Stock HyperOS only promotes notifications from apps that completed Xiaomi's
 * Super Island / focus-notification allowlisting. Personal developers cannot
 * register for that service (enterprise-only). Extras are still attached so:
 * - allowlisted / whitelist-debug devices show the island
 * - user-side enhancers (e.g. LSPosed HyperIsland) receive structured payload
 * - our settings page can report why the system is ignoring us
 */
object XiaomiHyperIsland {
    const val PREF_ENABLED = "xiaomi_hyper_island_enabled"
    private const val PREFS = "com.zkcarl.zhitang_preferences"
    private const val EXTRA_PARAM = "miui.focus.param"
    private const val EXTRA_PICS = "miui.focus.pics"
    private const val PIC_IMAGE_TEXT = "miui.focus.pic_imageText"
    private const val PIC_AOD = "miui.focus.pic_aod"
    private const val PIC_TICKER = "miui.focus.pic_ticker"

    data class Status(
        val deviceFamily: Boolean,
        val systemIslandProp: Boolean,
        /** 0=none, 1=OS1 focus, 2=OS2 focus, 3=OS3 island templates. */
        val focusProtocol: Int,
        val appFocusPermission: Boolean,
        val userEnabled: Boolean,
    ) {
        val canExpectSystemIsland: Boolean
            get() = deviceFamily && systemIslandProp && focusProtocol >= 3 &&
                appFocusPermission && userEnabled
    }

    fun isDeviceFamily(): Boolean {
        val m = Build.MANUFACTURER.orEmpty().lowercase()
        val b = Build.BRAND.orEmpty().lowercase()
        return listOf(m, b).any { s ->
            s.contains("xiaomi") || s.contains("redmi") || s.contains("poco") ||
                s.contains("blackshark")
        } || systemProperty("ro.miui.ui.version.name").isNotBlank() ||
            systemProperty("ro.mi.os.version.name").isNotBlank()
    }

    fun isEnabled(context: Context): Boolean {
        return context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getBoolean(PREF_ENABLED, true)
    }

    fun setEnabled(context: Context, enabled: Boolean) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putBoolean(PREF_ENABLED, enabled)
            .apply()
    }

    fun resolveStatus(context: Context): Status {
        val family = isDeviceFamily()
        return Status(
            deviceFamily = family,
            systemIslandProp = systemPropertyBoolean("persist.sys.feature.island", false),
            focusProtocol = runCatching {
                Settings.System.getInt(context.contentResolver, "notification_focus_protocol", 0)
            }.getOrDefault(0),
            appFocusPermission = hasFocusPermission(context),
            userEnabled = isEnabled(context),
        )
    }

    /** Xiaomi public API for “focus notification” permission for this package. */
    fun hasFocusPermission(context: Context): Boolean {
        return try {
            val uri = Uri.parse("content://miui.statusbar.notification.public")
            val extras = Bundle().apply { putString("package", context.packageName) }
            val result = context.contentResolver.call(uri, "canShowFocus", null, extras)
            result?.getBoolean("canShowFocus", false) == true
        } catch (_: Throwable) {
            false
        }
    }

    /**
     * Attaches island / focus extras to an already-built notification.
     * No-op when the user turned the feature off.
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
            val extras = notification.extras ?: Bundle().also { notification.extras = it }
            extras.putString(EXTRA_PARAM, json)

            val appIcon = Icon.createWithResource(context, context.applicationInfo.icon)
            val pics = Bundle().apply {
                putParcelable(PIC_IMAGE_TEXT, appIcon)
                putParcelable(PIC_AOD, appIcon)
                putParcelable(PIC_TICKER, appIcon)
            }
            extras.putBundle(EXTRA_PICS, pics)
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
            .put(
                "picInfo",
                JSONObject()
                    .put("type", 1)
                    .put("pic", PIC_IMAGE_TEXT),
            )
            .put("textInfo", textInfo)

        val right = JSONObject()
            .put("title", trend.ifBlank { "·" })
            .put("content", status)

        val big = JSONObject()
            .put("imageTextInfoLeft", left)
            .put("textInfo", right)

        val small = JSONObject()
            .put(
                "picInfo",
                JSONObject()
                    .put("type", 1)
                    .put("pic", PIC_IMAGE_TEXT),
            )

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
                    .put("shareContent", shareBody)
                    .put("pic", PIC_IMAGE_TEXT),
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
            .put("filterWhenNoPermission", false)
            .put("sequence", sequence)
            .put("ticker", ticker)
            .put("tickerPic", PIC_TICKER)
            .put("aodTitle", value)
            .put("aodPic", PIC_AOD)
            .put("param_island", island)
            .put("baseInfo", base)

        return JSONObject().put("param_v2", root).toString()
    }

    private fun argbToCss(argb: Int): String {
        val rgb = argb and 0xFFFFFF
        return String.format("#%06X", rgb)
    }

    private fun systemProperty(key: String): String {
        return try {
            val clazz = Class.forName("android.os.SystemProperties")
            val get = clazz.getDeclaredMethod("get", String::class.java, String::class.java)
            (get.invoke(null, key, "") as? String).orEmpty()
        } catch (_: Throwable) {
            ""
        }
    }

    private fun systemPropertyBoolean(key: String, default: Boolean): Boolean {
        return try {
            val clazz = Class.forName("android.os.SystemProperties")
            val get = clazz.getDeclaredMethod("getBoolean", String::class.java, Boolean::class.javaPrimitiveType)
            get.invoke(null, key, default) as Boolean
        } catch (_: Throwable) {
            default
        }
    }
}
