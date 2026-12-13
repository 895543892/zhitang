package com.zkcarl.zhitang.data.journal

import android.content.SharedPreferences
import com.zkcarl.zhitang.WearJournalSync
import com.zkcarl.zhitang.data.prediction.BasalIobMath
import com.zkcarl.zhitang.data.prediction.BasalPdCurve
import com.zkcarl.zhitang.data.prediction.BasalProfile
import com.zkcarl.zhitang.data.prediction.BasalProfileStore
import java.util.TimeZone

/** Basal deviation helpers for the watch's synced journal + mirrored prefs. */
object WearBasalJournal {

    fun profileConfigured(preferences: SharedPreferences): Boolean =
        BasalProfileStore.isSaved(preferences) ||
            !preferences.getString(BasalProfileStore.PROFILE_KEY, null).isNullOrBlank()

    fun profile(preferences: SharedPreferences): BasalProfile =
        BasalProfileStore.load(preferences)

    fun pdCurve(preferences: SharedPreferences): List<IobCurvePoint> =
        BasalPdCurve.load(preferences)

    fun tempBasalSegments(journal: WearJournalSync.Journal): List<BasalIobMath.TempBasalSegment> {
        val temps = journal.entries
            .filter { it.type == WearJournalSync.TYPE_TEMP_BASAL && !it.pending }
            .sortedBy { it.timestampMs }
        if (temps.isEmpty()) return emptyList()
        return temps.mapIndexedNotNull { index, entry ->
            val duration = entry.durationMinutes?.coerceAtLeast(1) ?: return@mapIndexedNotNull null
            val rate = entry.amount.takeIf { it.isFinite() && it >= 0f } ?: return@mapIndexedNotNull null
            val ownEnd = entry.timestampMs + duration * 60_000L
            val nextStart = temps.getOrNull(index + 1)?.timestampMs ?: Long.MAX_VALUE
            BasalIobMath.TempBasalSegment(entry.timestampMs, minOf(ownEnd, nextStart), rate)
        }
    }

    fun deviationIob(
        journal: WearJournalSync.Journal,
        preferences: SharedPreferences,
        atMillis: Long,
        timeZone: TimeZone = TimeZone.getDefault(),
    ): IobResult {
        val curve = pdCurve(preferences)
        if (curve.size < 2) return IobResult(0f, 0f)
        return BasalIobMath.computeDeviationIob(
            atMillis = atMillis,
            profile = profile(preferences),
            profileConfigured = profileConfigured(preferences),
            segments = tempBasalSegments(journal),
            curvePoints = curve,
            timeZone = timeZone,
            lookbackMs = BasalPdCurve.lookbackMs(curve),
        )
    }
}
