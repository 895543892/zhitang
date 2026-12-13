package com.zkcarl.zhitang.data.prediction

import org.json.JSONArray
import org.json.JSONObject
import kotlin.math.roundToInt

/**
 * Parse AAPS / Nightscout profile JSON into a [BasalProfile].
 *
 * Accepts:
 * - a profile document with `basal` / `basaldaily` array of `{time|timeAsSeconds, value|rate}`
 * - a Nightscout `/api/v1/profile` store with `store` map + `defaultProfile`
 * - a raw JSON array of basal blocks
 */
object BasalProfileImport {

    fun fromJsonText(raw: String): BasalProfile? {
        val trimmed = raw.trim()
        if (trimmed.isEmpty()) return null
        return runCatching {
            when {
                trimmed.startsWith('[') -> fromJsonArray(JSONArray(trimmed))
                else -> fromDocument(JSONObject(trimmed))
            }
        }.getOrNull()
    }

    /**
     * Nightscout `/api/v1/profile` returns an array of profile *documents*
     * (each with `store` / `defaultProfile`). A bare basal-block array still
     * parses as rates.
     */
    fun fromJsonArray(array: JSONArray): BasalProfile? {
        if (array.length() == 0) return null
        val first = array.optJSONObject(0)
        if (first != null && (first.has("store") || first.has("basal") || first.has("basaldaily"))) {
            for (i in 0 until array.length()) {
                fromDocument(array.optJSONObject(i) ?: continue)?.let { return it }
            }
            return null
        }
        return fromBasalArray(array)
    }

    fun fromDocument(root: JSONObject): BasalProfile? {
        root.optJSONArray("basal")?.let { return fromBasalArray(it) }
        root.optJSONArray("basaldaily")?.let { return fromBasalArray(it) }
        val store = root.optJSONObject("store") ?: return null
        val defaultName = root.optString("defaultProfile")
            .ifBlank { root.optString("default") }
            .ifBlank {
                store.keys().asSequence().firstOrNull().orEmpty()
            }
        if (defaultName.isBlank()) return null
        val profile = store.optJSONObject(defaultName) ?: return null
        return fromDocument(profile)
    }

    fun fromBasalArray(array: JSONArray): BasalProfile? {
        if (array.length() == 0) return null
        val blocks = ArrayList<BasalProfileBlock>(array.length())
        for (i in 0 until array.length()) {
            val item = array.optJSONObject(i) ?: continue
            val start = startMinuteOfDay(item) ?: continue
            val rate = rateUh(item) ?: continue
            blocks += BasalProfileBlock(start, rate)
        }
        if (blocks.isEmpty()) return null
        // Re-encode through BasalProfile so midnight / clamping rules apply.
        val encoded = blocks
            .sortedBy { it.startMinuteOfDay }
            .joinToString(";") { "${it.startMinuteOfDay},${it.unitsPerHour}" }
        return BasalProfile.decode(encoded).takeIf { it.dailyTotalUnits() > 0f || blocks.any { b -> b.unitsPerHour > 0f } }
            ?: BasalProfile.decode(encoded)
    }

    private fun startMinuteOfDay(item: JSONObject): Int? {
        if (item.has("timeAsSeconds")) {
            val seconds = item.optDouble("timeAsSeconds", Double.NaN)
            if (seconds.isFinite() && seconds >= 0) {
                return ((seconds / 60.0).roundToInt()).coerceIn(0, BasalProfile.LAST_MINUTE_OF_DAY)
            }
        }
        val time = item.optString("time").ifBlank { item.optString("start") }
        if (time.isBlank()) return null
        val parts = time.split(':')
        if (parts.size < 2) return null
        val hour = parts[0].toIntOrNull() ?: return null
        val minute = parts[1].toIntOrNull() ?: return null
        if (hour !in 0..23 || minute !in 0..59) return null
        return hour * 60 + minute
    }

    private fun rateUh(item: JSONObject): Float? {
        val keys = listOf("value", "rate", "amount", "basal")
        for (key in keys) {
            if (!item.has(key)) continue
            val rate = item.optDouble(key, Double.NaN).toFloat()
            if (rate.isFinite() && rate >= 0f) return rate
        }
        return null
    }
}
