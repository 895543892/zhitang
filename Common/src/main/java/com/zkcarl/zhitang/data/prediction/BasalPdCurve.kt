package com.zkcarl.zhitang.data.prediction

import android.content.SharedPreferences
import com.zkcarl.zhitang.data.journal.IobCurvePoint

/**
 * Wire/prefs encoding of the rapid PD curve used for basal microboluses.
 * Phone resolves the curve from a built-in profile (or user choice); wear
 * reads the mirrored points so both sides share the same DIA without Room.
 */
object BasalPdCurve {
    const val PREFS_KEY = com.zkcarl.zhitang.settings.KEY_BASAL_PD_CURVE
    const val PROFILE_ID_KEY = com.zkcarl.zhitang.settings.KEY_BASAL_PD_PROFILE_ID
    const val DEFAULT_PROFILE_ID = "aspart"

    /** Fallback when prefs have no curve yet (6 h aspart-class triangle). */
    val FALLBACK_POINTS: List<IobCurvePoint> = listOf(
        IobCurvePoint(0, 0f),
        IobCurvePoint(55, 1f),
        IobCurvePoint(180, 0.35f),
        IobCurvePoint(360, 0f),
    )

    fun encode(points: List<IobCurvePoint>): String =
        points.joinToString(";") { "${it.minute},${it.activity}" }

    fun decode(encoded: String?): List<IobCurvePoint> {
        if (encoded.isNullOrBlank()) return FALLBACK_POINTS
        val parsed = encoded.split(';').mapNotNull { raw ->
            val parts = raw.split(',')
            if (parts.size != 2) return@mapNotNull null
            val minute = parts[0].toIntOrNull() ?: return@mapNotNull null
            val activity = parts[1].toFloatOrNull() ?: return@mapNotNull null
            if (!activity.isFinite()) return@mapNotNull null
            IobCurvePoint(minute.coerceAtLeast(0), activity.coerceAtLeast(0f))
        }
        return if (parsed.size >= 2) parsed else FALLBACK_POINTS
    }

    fun load(preferences: SharedPreferences): List<IobCurvePoint> =
        decode(preferences.getString(PREFS_KEY, null))

    fun save(preferences: SharedPreferences, points: List<IobCurvePoint>, profileId: String) {
        preferences.edit()
            .putString(PREFS_KEY, encode(points))
            .putString(PROFILE_ID_KEY, profileId.ifBlank { DEFAULT_PROFILE_ID })
            .apply()
    }

    fun profileId(preferences: SharedPreferences): String =
        preferences.getString(PROFILE_ID_KEY, null)?.takeIf { it.isNotBlank() }
            ?: DEFAULT_PROFILE_ID

    fun lookbackMs(points: List<IobCurvePoint>): Long {
        val endMinute = points.lastOrNull()?.minute?.coerceAtLeast(0) ?: 360
        return maxOf(BasalIobMath.LOOKBACK_MS, endMinute * 60_000L)
    }
}
