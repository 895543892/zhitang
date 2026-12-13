package com.zkcarl.zhitang.data.prediction

import android.content.SharedPreferences
import com.zkcarl.zhitang.data.journal.IobCurvePoint
import com.zkcarl.zhitang.data.journal.JournalBuiltInCurveProfile
import com.zkcarl.zhitang.data.journal.JournalInsulinPreset
import com.zkcarl.zhitang.data.journal.builtInJournalCurve
import com.zkcarl.zhitang.data.journal.JournalDosePresetPolicy

/**
 * Chooses the rapid PD curve for basal microboluses: user profile id when set,
 * else the first bolus-eligible insulin preset's built-in curve, else aspart.
 */
object BasalPdCurveResolver {

    fun resolve(
        preferences: SharedPreferences,
        presets: List<JournalInsulinPreset> = emptyList(),
    ): Pair<String, List<IobCurvePoint>> {
        val requested = BasalPdCurve.profileId(preferences)
        val fromId = JournalBuiltInCurveProfile.fromStorage(requested)
        if (fromId != null) {
            val points = builtInJournalCurve(fromId)
            if (points.size >= 2) return requested to points
        }
        val fromPreset = presets.firstOrNull { preset ->
            !preset.isArchived && JournalDosePresetPolicy.participatesInBolusIob(preset)
        }
        val profile = fromPreset?.curveProfileId
            ?.let(JournalBuiltInCurveProfile::fromStorage)
            ?: JournalBuiltInCurveProfile.ASPART
        val points = builtInJournalCurve(profile)
        val id = profile.storageValue
        return id to if (points.size >= 2) points else BasalPdCurve.FALLBACK_POINTS
    }

    fun persistResolved(
        preferences: SharedPreferences,
        presets: List<JournalInsulinPreset> = emptyList(),
    ): List<IobCurvePoint> {
        val (id, points) = resolve(preferences, presets)
        BasalPdCurve.save(preferences, thin(points), id)
        return thin(points)
    }

    /** Keep wire/prefs payloads small (same cap as WearJournalBridge curves). */
    private fun thin(points: List<IobCurvePoint>, cap: Int = 24): List<IobCurvePoint> {
        if (points.size <= cap) return points
        if (cap < 2) return points.take(cap)
        val last = points.lastIndex
        return List(cap) { i -> points[Math.round(i.toDouble() * last / (cap - 1)).toInt()] }
    }

    fun curveForMath(
        preferences: SharedPreferences,
        presets: List<JournalInsulinPreset> = emptyList(),
    ): List<IobCurvePoint> {
        val stored = preferences.getString(BasalPdCurve.PREFS_KEY, null)
        if (!stored.isNullOrBlank()) return BasalPdCurve.decode(stored)
        return persistResolved(preferences, presets)
    }
}
