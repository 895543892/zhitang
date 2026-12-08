package com.zkcarl.zhitang.ui.journal

import android.content.Context
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId
import com.zkcarl.zhitang.data.journal.JournalEntry
import com.zkcarl.zhitang.data.journal.JournalEntryType

/**
 * Quiet journal-only nudge when a meal window has passed without a food entry.
 * Default off; never posts a system notification.
 */
internal object MissedMealHint {
    const val PREF_ENABLED = "journal_missed_meal_hint_enabled"
    private const val PREF_DISMISS_DAY = "journal_missed_meal_hint_dismiss_day"
    private const val PREF_DISMISS_KIND = "journal_missed_meal_hint_dismiss_kind"

    enum class Kind { LUNCH, DINNER }

    fun prefs(context: Context) =
        context.getSharedPreferences(context.packageName + "_preferences", Context.MODE_PRIVATE)

    fun isEnabled(context: Context): Boolean =
        prefs(context).getBoolean(PREF_ENABLED, false)

    fun setEnabled(context: Context, enabled: Boolean) {
        prefs(context).edit().putBoolean(PREF_ENABLED, enabled).apply()
    }

    fun dismiss(context: Context, kind: Kind, dayEpoch: Long) {
        prefs(context).edit()
            .putLong(PREF_DISMISS_DAY, dayEpoch)
            .putString(PREF_DISMISS_KIND, kind.name)
            .apply()
    }

    fun activeHint(
        context: Context,
        entries: List<JournalEntry>,
        nowMillis: Long = System.currentTimeMillis(),
        zone: ZoneId = ZoneId.systemDefault(),
    ): Kind? {
        if (!isEnabled(context)) return null
        if (entries.isEmpty()) return null

        val now = java.time.Instant.ofEpochMilli(nowMillis).atZone(zone)
        val today = now.toLocalDate()
        val startOfDay = today.atStartOfDay(zone).toInstant().toEpochMilli()
        val dayEpoch = today.toEpochDay()

        // Need at least one journal entry today before nagging about a missing meal.
        val todays = entries.filter { it.timestamp in startOfDay..nowMillis }
        if (todays.isEmpty()) return null

        val foodTimes = todays
            .filter { it.type == JournalEntryType.CARBS }
            .map { java.time.Instant.ofEpochMilli(it.timestamp).atZone(zone).toLocalTime() }

        val lunchWindow = LocalTime.of(11, 30)..LocalTime.of(14, 0)
        val dinnerWindow = LocalTime.of(17, 30)..LocalTime.of(20, 30)
        val nowTime = now.toLocalTime()

        val kind = when {
            nowTime.isAfter(LocalTime.of(12, 0)) &&
                foodTimes.none { it in lunchWindow } &&
                nowTime.isBefore(LocalTime.of(17, 0)) -> Kind.LUNCH
            nowTime.isAfter(LocalTime.of(18, 30)) &&
                foodTimes.none { it in dinnerWindow } -> Kind.DINNER
            else -> null
        } ?: return null

        val prefs = prefs(context)
        if (prefs.getLong(PREF_DISMISS_DAY, -1L) == dayEpoch &&
            prefs.getString(PREF_DISMISS_KIND, null) == kind.name
        ) {
            return null
        }
        return kind
    }
}
