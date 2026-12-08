package com.zkcarl.zhitang

import org.junit.Assert.assertEquals
import org.junit.Test

class NotificationReadingAgeTests {
    private fun format(reading: Long, now: Long) = NotificationReadingAge.format(
        reading,
        now,
        "刚刚",
        { minutes -> "${minutes} 分钟前" },
        { hours -> "${hours} 小时前" }
    )

    @Test
    fun missingReadingHasNoAge() {
        assertEquals("", format(0L, 1_000L))
    }

    @Test
    fun underAMinuteIsJustNow() {
        assertEquals("刚刚", format(10_000L, 40_000L))
    }

    @Test
    fun wholeMinutesStayRelative() {
        assertEquals("3 分钟前", format(0L + 1L, 3 * 60_000L + 1L))
    }

    @Test
    fun hoursAfterTheFirstHour() {
        assertEquals("2 小时前", format(1L, 2 * 60 * 60_000L + 1L))
    }

    @Test
    fun joinsAgeAheadOfStatus() {
        assertEquals("3 分钟前 · 已连接", NotificationReadingAge.join("3 分钟前", "已连接").toString())
        assertEquals("3 分钟前", NotificationReadingAge.join("3 分钟前", "").toString())
        assertEquals("已连接", NotificationReadingAge.join("", "已连接").toString())
    }
}
