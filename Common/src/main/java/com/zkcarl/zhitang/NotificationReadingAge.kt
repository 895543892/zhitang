package com.zkcarl.zhitang

import android.content.Context

/** Relative reading age for the notification status line. */
object NotificationReadingAge {
    @JvmStatic
    fun format(readingMillis: Long, nowMillis: Long, justNow: String, minutesAgo: (Int) -> String, hoursAgo: (Int) -> String): String {
        if (readingMillis <= 0L) return ""
        val ageMinutes = ((nowMillis - readingMillis).coerceAtLeast(0L) / 60_000L).toInt()
        if (ageMinutes < 1) return justNow
        if (ageMinutes < 60) return minutesAgo(ageMinutes)
        return hoursAgo(ageMinutes / 60)
    }

    @JvmStatic
    @JvmOverloads
    fun format(context: Context, readingMillis: Long, nowMillis: Long = System.currentTimeMillis()): String =
        format(
            readingMillis,
            nowMillis,
            context.getString(R.string.notification_reading_just_now),
            { minutes -> context.getString(R.string.notification_reading_minutes_ago, minutes) },
            { hours -> context.getString(R.string.notification_reading_hours_ago, hours) }
        )

    @JvmStatic
    fun join(age: String, rest: CharSequence?): CharSequence {
        if (age.isEmpty()) return rest ?: ""
        if (rest == null || rest.isEmpty()) return age
        return "$age · $rest"
    }

    @JvmStatic
    fun minuteBucket(readingMillis: Long, nowMillis: Long): Long {
        if (readingMillis <= 0L) return 0L
        return (nowMillis - readingMillis).coerceAtLeast(0L) / 60_000L
    }
}
