package tk.glucodata.alerts

import java.util.Calendar
import java.util.TimeZone
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AlarmDeliveryJournalTests {
    private val zone = TimeZone.getTimeZone("Asia/Shanghai")

    private fun at(year: Int, month: Int, day: Int, hour: Int, minute: Int = 0): Long {
        return Calendar.getInstance(zone).apply {
            set(Calendar.YEAR, year)
            set(Calendar.MONTH, month - 1)
            set(Calendar.DAY_OF_MONTH, day)
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis
    }

    private fun episode(
        triggeredAtMs: Long,
        notificationPostedAtMs: Long = triggeredAtMs + 1_000L,
        fullScreenShownAtMs: Long = triggeredAtMs + 2_000L,
        acknowledgedAtMs: Long = triggeredAtMs + 10_000L,
        wantsFullScreen: Boolean = true,
    ) = AlarmDeliveryEpisode(
        id = "e-$triggeredAtMs",
        alertTypeId = 0,
        wantsFullScreen = wantsFullScreen,
        triggeredAtMs = triggeredAtMs,
        notificationPostedAtMs = notificationPostedAtMs,
        fullScreenShownAtMs = fullScreenShownAtMs,
        acknowledgedAtMs = acknowledgedAtMs,
    )

    @Test
    fun nightKeyRollsPastMidnightToTheMorning() {
        assertEquals("2026-12-08", AlarmDeliveryAnalysis.nightKey(at(2026, 12, 7, 23, 10), zone))
        assertEquals("2026-12-08", AlarmDeliveryAnalysis.nightKey(at(2026, 12, 8, 3, 40), zone))
        assertEquals(null, AlarmDeliveryAnalysis.nightKey(at(2026, 12, 8, 9, 0), zone))
    }

    @Test
    fun missingNotificationOrFullScreenCountsAsUndeliveredAfterGrace() {
        val trigger = at(2026, 12, 8, 2, 0)
        val now = trigger + AlarmDeliveryAnalysis.DELIVERY_GRACE_MS + 1
        assertTrue(
            AlarmDeliveryAnalysis.undelivered(
                episode(trigger, notificationPostedAtMs = 0L, fullScreenShownAtMs = 0L),
                now,
            ),
        )
        assertTrue(
            AlarmDeliveryAnalysis.undelivered(
                episode(trigger, fullScreenShownAtMs = 0L),
                now,
            ),
        )
        assertFalse(AlarmDeliveryAnalysis.undelivered(episode(trigger), now))
        assertFalse(
            AlarmDeliveryAnalysis.undelivered(
                episode(trigger, notificationPostedAtMs = 0L),
                trigger + 30_000L,
            ),
        )
    }

    @Test
    fun notificationOnlyAlarmsDoNotRequireAFullScreenWindow() {
        val trigger = at(2026, 12, 8, 2, 0)
        val now = trigger + AlarmDeliveryAnalysis.DELIVERY_GRACE_MS + 1
        assertFalse(
            AlarmDeliveryAnalysis.undelivered(
                episode(trigger, fullScreenShownAtMs = 0L, wantsFullScreen = false),
                now,
            ),
        )
    }

    @Test
    fun consecutiveFailedNightsStopAtTheFirstCleanNight() {
        val first = episode(at(2026, 12, 6, 23, 0), notificationPostedAtMs = 0L, fullScreenShownAtMs = 0L)
        val second = episode(at(2026, 12, 7, 23, 30), notificationPostedAtMs = 0L, fullScreenShownAtMs = 0L)
        val morning = at(2026, 12, 8, 8, 30)
        assertEquals(2, AlarmDeliveryAnalysis.consecutiveFailedNights(listOf(first, second), morning, zone))

        val recovered = episode(at(2026, 12, 7, 23, 30))
        assertEquals(0, AlarmDeliveryAnalysis.consecutiveFailedNights(listOf(first, recovered), morning, zone))
    }

    @Test
    fun morningBannerShowsFailedLastNightAndRepeatsAfterTwoNights() {
        val morning = at(2026, 12, 8, 8, 0)
        val afternoon = at(2026, 12, 8, 16, 0)
        assertTrue(AlarmDeliveryAnalysis.shouldShowMorningReport(morning, 1, true, zone))
        assertFalse(AlarmDeliveryAnalysis.shouldShowMorningReport(afternoon, 1, true, zone))
        assertTrue(AlarmDeliveryAnalysis.shouldShowMorningReport(afternoon, 2, true, zone))
        assertFalse(AlarmDeliveryAnalysis.shouldShowMorningReport(morning, 0, false, zone))
    }

    @Test
    fun wakeCheckFailsWhenAChannelIsBlockedOrTheLastNightWasMissed() {
        val ready = AlarmWakeCheck(
            notificationsEnabled = true,
            alarmChannelsBlocked = false,
            dndBlockingAlarms = false,
            fullScreenAllowed = true,
            exactAlarmsAllowed = true,
            batteryUnrestricted = true,
            recentlyKilled = false,
            lastReadingAgeMs = 60_000L,
            lastNightFailed = false,
            consecutiveFailedNights = 0,
        )
        assertTrue(ready.canWakeTonight)
        assertFalse(ready.copy(alarmChannelsBlocked = true).canWakeTonight)
        assertFalse(ready.copy(consecutiveFailedNights = 1).canWakeTonight)
        assertFalse(ready.copy(lastReadingAgeMs = AlarmDeliveryAnalysis.STALE_READING_WARN_MS).canWakeTonight)
    }
}
