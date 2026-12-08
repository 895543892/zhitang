package com.zkcarl.zhitang.alerts

import android.content.Context
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone
import org.json.JSONArray
import org.json.JSONObject
import com.zkcarl.zhitang.AlertDeliveryPolicy
import com.zkcarl.zhitang.Applic

/**
 * Timestamped evidence that an alarm actually reached the user.
 *
 * Permission checks cannot prove a night alarm was delivered. Each production
 * firing records trigger, notification post, full-screen show, acknowledgement
 * and SMS escalation so the next morning can show a gap instead of waiting
 * for a missed hypo.
 */
data class AlarmDeliveryEpisode(
    val id: String,
    val alertTypeId: Int,
    val customAlertId: String? = null,
    val deliveryMode: String? = null,
    val wantsFullScreen: Boolean = false,
    val triggeredAtMs: Long = 0L,
    val notificationPostedAtMs: Long = 0L,
    val fullScreenShownAtMs: Long = 0L,
    val acknowledgedAtMs: Long = 0L,
    val smsSentAtMs: Long = 0L,
) {
    val notificationPosted: Boolean get() = notificationPostedAtMs > 0L
    val fullScreenShown: Boolean get() = fullScreenShownAtMs > 0L
    val acknowledged: Boolean get() = acknowledgedAtMs > 0L
    val smsSent: Boolean get() = smsSentAtMs > 0L
}

data class AlarmNightReport(
    val nightKey: String,
    val episodes: List<AlarmDeliveryEpisode>,
    val undelivered: List<AlarmDeliveryEpisode>,
    val unacknowledged: List<AlarmDeliveryEpisode>,
) {
    val failed: Boolean get() = undelivered.isNotEmpty()
}

data class AlarmWakeCheck(
    val notificationsEnabled: Boolean,
    val alarmChannelsBlocked: Boolean,
    val dndBlockingAlarms: Boolean,
    val fullScreenAllowed: Boolean,
    val exactAlarmsAllowed: Boolean,
    val batteryUnrestricted: Boolean,
    val recentlyKilled: Boolean,
    val lastReadingAgeMs: Long,
    val lastNightFailed: Boolean,
    val consecutiveFailedNights: Int,
) {
    val canWakeTonight: Boolean
        get() = notificationsEnabled &&
            !alarmChannelsBlocked &&
            !dndBlockingAlarms &&
            fullScreenAllowed &&
            exactAlarmsAllowed &&
            batteryUnrestricted &&
            !recentlyKilled &&
            lastReadingAgeMs in 0 until AlarmDeliveryAnalysis.STALE_READING_WARN_MS &&
            consecutiveFailedNights == 0
}

object AlarmDeliveryAnalysis {
    const val NIGHT_START_HOUR = 22
    const val NIGHT_END_HOUR = 8
    const val MORNING_START_HOUR = 6
    const val MORNING_END_HOUR = 14
    const val DELIVERY_GRACE_MS = 120_000L
    const val STALE_READING_WARN_MS = 15 * 60_000L
    const val STALE_READING_CRITICAL_MS = 30 * 60_000L
    const val MAX_EPISODES = 40

    fun nightKey(atMs: Long, timeZone: TimeZone = TimeZone.getDefault()): String? {
        val calendar = Calendar.getInstance(timeZone).apply { timeInMillis = atMs }
        val hour = calendar.get(Calendar.HOUR_OF_DAY)
        if (hour >= NIGHT_START_HOUR) {
            calendar.add(Calendar.DAY_OF_YEAR, 1)
        } else if (hour >= NIGHT_END_HOUR) {
            return null
        }
        return String.format(
            Locale.US,
            "%04d-%02d-%02d",
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH) + 1,
            calendar.get(Calendar.DAY_OF_MONTH),
        )
    }

    fun lastCompletedNightKey(nowMs: Long, timeZone: TimeZone = TimeZone.getDefault()): String {
        val calendar = Calendar.getInstance(timeZone).apply { timeInMillis = nowMs }
        if (calendar.get(Calendar.HOUR_OF_DAY) < NIGHT_END_HOUR) {
            calendar.add(Calendar.DAY_OF_YEAR, -1)
        }
        return String.format(
            Locale.US,
            "%04d-%02d-%02d",
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH) + 1,
            calendar.get(Calendar.DAY_OF_MONTH),
        )
    }

    fun isOvernight(atMs: Long, timeZone: TimeZone = TimeZone.getDefault()): Boolean =
        nightKey(atMs, timeZone) != null

    fun undelivered(episode: AlarmDeliveryEpisode, nowMs: Long): Boolean {
        if (episode.triggeredAtMs <= 0L) return false
        if (nowMs - episode.triggeredAtMs < DELIVERY_GRACE_MS) return false
        if (!episode.notificationPosted) return true
        return episode.wantsFullScreen && !episode.fullScreenShown
    }

    fun reportForNight(
        episodes: List<AlarmDeliveryEpisode>,
        nightKey: String,
        nowMs: Long,
        timeZone: TimeZone = TimeZone.getDefault(),
    ): AlarmNightReport {
        val nightEpisodes = episodes.filter { nightKey(it.triggeredAtMs, timeZone) == nightKey }
        return AlarmNightReport(
            nightKey = nightKey,
            episodes = nightEpisodes,
            undelivered = nightEpisodes.filter { undelivered(it, nowMs) },
            unacknowledged = nightEpisodes.filter { !it.acknowledged },
        )
    }

    fun consecutiveFailedNights(
        episodes: List<AlarmDeliveryEpisode>,
        nowMs: Long,
        timeZone: TimeZone = TimeZone.getDefault(),
    ): Int {
        var key = lastCompletedNightKey(nowMs, timeZone)
        var count = 0
        repeat(14) {
            val report = reportForNight(episodes, key, nowMs, timeZone)
            if (report.episodes.isEmpty() || !report.failed) return count
            count += 1
            key = previousNightKey(key, timeZone)
        }
        return count
    }

    fun shouldShowMorningReport(
        nowMs: Long,
        consecutiveFailedNights: Int,
        lastNightFailed: Boolean,
        timeZone: TimeZone = TimeZone.getDefault(),
    ): Boolean {
        if (consecutiveFailedNights >= 2) return true
        if (!lastNightFailed) return false
        val hour = Calendar.getInstance(timeZone).apply { timeInMillis = nowMs }.get(Calendar.HOUR_OF_DAY)
        return hour in MORNING_START_HOUR until MORNING_END_HOUR
    }

    fun previousNightKey(nightKey: String, timeZone: TimeZone = TimeZone.getDefault()): String {
        val parts = nightKey.split('-')
        val calendar = Calendar.getInstance(timeZone).apply {
            set(Calendar.YEAR, parts[0].toInt())
            set(Calendar.MONTH, parts[1].toInt() - 1)
            set(Calendar.DAY_OF_MONTH, parts[2].toInt())
            set(Calendar.HOUR_OF_DAY, 12)
            add(Calendar.DAY_OF_YEAR, -1)
        }
        return String.format(
            Locale.US,
            "%04d-%02d-%02d",
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH) + 1,
            calendar.get(Calendar.DAY_OF_MONTH),
        )
    }
}

object AlarmDeliveryJournal {
    private const val PREFS = "alarm_delivery_journal"
    private const val KEY_EPISODES = "episodes"
    private const val KEY_PROCESS_START = "process_start"
    private const val KEY_LAST_KILL = "last_kill"
    private const val KEY_LAST_KILL_REASON = "last_kill_reason"
    private val lock = Any()

    @JvmStatic
    @JvmOverloads
    fun noteTriggered(
        alertTypeId: Int,
        customAlertId: String? = null,
        deliveryMode: String? = null,
        nowMs: Long = System.currentTimeMillis(),
    ) {
        mutate { episodes ->
            val wantsFullScreen = AlertDeliveryPolicy.shouldAttachFullScreenIntent(
                AlertDeliveryPolicy.normalize(deliveryMode),
            )
            val open = episodes.indexOfLast { sameOpenEpisode(it, alertTypeId, customAlertId) }
            if (open >= 0) {
                val current = episodes[open]
                episodes[open] = current.copy(
                    deliveryMode = deliveryMode ?: current.deliveryMode,
                    wantsFullScreen = current.wantsFullScreen || wantsFullScreen,
                )
            } else {
                episodes += AlarmDeliveryEpisode(
                    id = "$nowMs-$alertTypeId-${customAlertId.orEmpty()}",
                    alertTypeId = alertTypeId,
                    customAlertId = customAlertId,
                    deliveryMode = deliveryMode,
                    wantsFullScreen = wantsFullScreen,
                    triggeredAtMs = nowMs,
                )
            }
            trim(episodes)
        }
    }

    @JvmStatic
    @JvmOverloads
    fun noteNotificationPosted(
        alertTypeId: Int,
        deliveryMode: String? = null,
        customAlertId: String? = null,
        nowMs: Long = System.currentTimeMillis(),
    ) {
        mutate { episodes ->
            val index = matchEpisode(episodes, alertTypeId, customAlertId)
            if (index < 0) {
                noteTriggered(alertTypeId, customAlertId, deliveryMode, nowMs)
                val created = matchEpisode(episodes, alertTypeId, customAlertId)
                if (created >= 0) {
                    episodes[created] = episodes[created].copy(notificationPostedAtMs = nowMs)
                }
            } else {
                val current = episodes[index]
                episodes[index] = current.copy(
                    notificationPostedAtMs = if (current.notificationPostedAtMs > 0L) current.notificationPostedAtMs else nowMs,
                    deliveryMode = deliveryMode ?: current.deliveryMode,
                    wantsFullScreen = current.wantsFullScreen || AlertDeliveryPolicy.shouldAttachFullScreenIntent(
                        AlertDeliveryPolicy.normalize(deliveryMode ?: current.deliveryMode),
                    ),
                )
            }
        }
    }

    @JvmStatic
    @JvmOverloads
    fun noteFullScreenShown(
        alertTypeId: Int,
        customAlertId: String? = null,
        nowMs: Long = System.currentTimeMillis(),
    ) {
        mutate { episodes ->
            val index = matchEpisode(episodes, alertTypeId, customAlertId)
            if (index >= 0 && episodes[index].fullScreenShownAtMs <= 0L) {
                episodes[index] = episodes[index].copy(fullScreenShownAtMs = nowMs, wantsFullScreen = true)
            }
        }
    }

    @JvmStatic
    @JvmOverloads
    fun noteAcknowledged(
        alertTypeId: Int,
        customAlertId: String? = null,
        nowMs: Long = System.currentTimeMillis(),
    ) {
        mutate { episodes ->
            val index = matchEpisode(episodes, alertTypeId, customAlertId)
            if (index >= 0 && episodes[index].acknowledgedAtMs <= 0L) {
                episodes[index] = episodes[index].copy(acknowledgedAtMs = nowMs)
            }
        }
    }

    @JvmStatic
    @JvmOverloads
    fun noteSmsSent(alertTypeId: Int, nowMs: Long = System.currentTimeMillis()) {
        mutate { episodes ->
            val index = matchEpisode(episodes, alertTypeId, null)
            if (index >= 0 && episodes[index].smsSentAtMs <= 0L) {
                episodes[index] = episodes[index].copy(smsSentAtMs = nowMs)
            }
        }
    }

    @JvmStatic
    fun episodes(): List<AlarmDeliveryEpisode> = synchronized(lock) { load() }

    @JvmStatic
    @JvmOverloads
    fun noteProcessStart(nowMs: Long = System.currentTimeMillis()) {
        prefs()?.edit()?.putLong(KEY_PROCESS_START, nowMs)?.apply()
    }

    @JvmStatic
    fun noteProcessKilled(atMs: Long, reason: String) {
        prefs()?.edit()
            ?.putLong(KEY_LAST_KILL, atMs)
            ?.putString(KEY_LAST_KILL_REASON, reason)
            ?.apply()
    }

    @JvmStatic
    fun lastKillAtMs(): Long = prefs()?.getLong(KEY_LAST_KILL, 0L) ?: 0L

    @JvmStatic
    fun lastKillReason(): String = prefs()?.getString(KEY_LAST_KILL_REASON, "").orEmpty()

    private fun mutate(block: (MutableList<AlarmDeliveryEpisode>) -> Unit) {
        synchronized(lock) {
            val episodes = load().toMutableList()
            block(episodes)
            save(episodes)
        }
    }

    private fun matchEpisode(
        episodes: List<AlarmDeliveryEpisode>,
        alertTypeId: Int,
        customAlertId: String?,
    ): Int {
        val open = episodes.indexOfLast { sameOpenEpisode(it, alertTypeId, customAlertId) }
        if (open >= 0) return open
        val lastSame = episodes.indexOfLast {
            it.alertTypeId == alertTypeId && (customAlertId == null || it.customAlertId == customAlertId)
        }
        if (lastSame >= 0) return lastSame
        if (alertTypeId < 0 && customAlertId == null) return episodes.lastIndex
        return -1
    }

    private fun sameOpenEpisode(
        episode: AlarmDeliveryEpisode,
        alertTypeId: Int,
        customAlertId: String?,
    ): Boolean {
        if (episode.acknowledged) return false
        if (customAlertId != null) return episode.customAlertId == customAlertId
        return alertTypeId < 0 || episode.alertTypeId == alertTypeId
    }

    private fun trim(episodes: MutableList<AlarmDeliveryEpisode>): MutableList<AlarmDeliveryEpisode> {
        while (episodes.size > AlarmDeliveryAnalysis.MAX_EPISODES) episodes.removeAt(0)
        return episodes
    }

    private fun load(): List<AlarmDeliveryEpisode> {
        val raw = prefs()?.getString(KEY_EPISODES, null) ?: return emptyList()
        return runCatching {
            val array = JSONArray(raw)
            buildList {
                for (i in 0 until array.length()) {
                    val obj = array.getJSONObject(i)
                    add(
                        AlarmDeliveryEpisode(
                            id = obj.optString("id"),
                            alertTypeId = obj.optInt("alertTypeId"),
                            customAlertId = obj.optString("customAlertId").takeIf { it.isNotEmpty() },
                            deliveryMode = obj.optString("deliveryMode").takeIf { it.isNotEmpty() },
                            wantsFullScreen = obj.optBoolean("wantsFullScreen"),
                            triggeredAtMs = obj.optLong("triggeredAtMs"),
                            notificationPostedAtMs = obj.optLong("notificationPostedAtMs"),
                            fullScreenShownAtMs = obj.optLong("fullScreenShownAtMs"),
                            acknowledgedAtMs = obj.optLong("acknowledgedAtMs"),
                            smsSentAtMs = obj.optLong("smsSentAtMs"),
                        ),
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    private fun save(episodes: List<AlarmDeliveryEpisode>) {
        val array = JSONArray()
        episodes.forEach { episode ->
            array.put(
                JSONObject()
                    .put("id", episode.id)
                    .put("alertTypeId", episode.alertTypeId)
                    .put("customAlertId", episode.customAlertId.orEmpty())
                    .put("deliveryMode", episode.deliveryMode.orEmpty())
                    .put("wantsFullScreen", episode.wantsFullScreen)
                    .put("triggeredAtMs", episode.triggeredAtMs)
                    .put("notificationPostedAtMs", episode.notificationPostedAtMs)
                    .put("fullScreenShownAtMs", episode.fullScreenShownAtMs)
                    .put("acknowledgedAtMs", episode.acknowledgedAtMs)
                    .put("smsSentAtMs", episode.smsSentAtMs),
            )
        }
        prefs()?.edit()?.putString(KEY_EPISODES, array.toString())?.apply()
    }

    private fun prefs() = (Applic.app as? Context)?.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
}
