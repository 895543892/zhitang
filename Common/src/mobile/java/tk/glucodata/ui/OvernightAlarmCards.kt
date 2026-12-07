package tk.glucodata.ui

import android.content.Context
import android.text.format.DateFormat

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import java.util.Date
import tk.glucodata.R
import tk.glucodata.alerts.AlarmDeliveryAnalysis
import tk.glucodata.alerts.AlarmDeliveryEpisode
import tk.glucodata.alerts.AlarmDeliveryJournal
import tk.glucodata.alerts.AlarmWakeCheck
import tk.glucodata.alerts.AlertType
import tk.glucodata.ui.theme.paperButtonShapes

@Composable
fun OvernightAlarmMorningBanner(
    modifier: Modifier = Modifier,
    onOpenReadiness: () -> Unit,
) {
    val context = LocalContext.current
    var refreshTick by remember { mutableIntStateOf(0) }
    RefreshReadinessOnResume { refreshTick++ }
    val now = remember(refreshTick) { System.currentTimeMillis() }
    val check = remember(refreshTick) { AlarmWakeProbe.snapshot(context, now) }
    val nightKey = remember(now) { AlarmDeliveryAnalysis.lastCompletedNightKey(now) }
    var dismissed by remember { mutableStateOf(AlarmWakeProbe.morningDismissedNight(context)) }
    val show = AlarmDeliveryAnalysis.shouldShowMorningReport(
        nowMs = now,
        consecutiveFailedNights = check.consecutiveFailedNights,
        lastNightFailed = check.lastNightFailed,
    ) && dismissed != nightKey
    if (!show) return

    Surface(
        modifier = modifier.fillMaxWidth().padding(top = 8.dp),
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.errorContainer,
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(
                text = stringResource(R.string.overnight_alarm_morning_title),
                style = MaterialTheme.typography.titleMediumEmphasized,
                color = MaterialTheme.colorScheme.onErrorContainer,
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = if (check.consecutiveFailedNights >= 2) {
                    stringResource(R.string.overnight_alarm_morning_repeat, check.consecutiveFailedNights)
                } else {
                    stringResource(R.string.overnight_alarm_morning_body)
                },
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onErrorContainer,
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
            ) {
                TextButton(
                    onClick = {
                        AlarmWakeProbe.dismissMorning(context, nightKey)
                        dismissed = nightKey
                    },
                    shapes = paperButtonShapes(),
                ) {
                    Text(stringResource(R.string.cgm_readiness_dismiss_action))
                }
                TextButton(onClick = onOpenReadiness, shapes = paperButtonShapes()) {
                    Text(stringResource(R.string.cgm_readiness_review_action))
                }
            }
        }
    }
}

@Composable
fun OvernightWakeSection(refreshTick: Int) {
    val context = LocalContext.current
    val now = remember(refreshTick) { System.currentTimeMillis() }
    val check = remember(refreshTick) { AlarmWakeProbe.snapshot(context, now) }
    val episodes = remember(refreshTick) { AlarmDeliveryJournal.episodes().asReversed() }
    val lastNight = remember(now) { AlarmDeliveryAnalysis.lastCompletedNightKey(now) }
    val nightReport = remember(refreshTick, lastNight) {
        AlarmDeliveryAnalysis.reportForNight(episodes, lastNight, now)
    }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = if (check.canWakeTonight) {
            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.56f)
        } else {
            MaterialTheme.colorScheme.error.copy(alpha = 0.12f)
        },
        border = BorderStroke(
            1.dp,
            if (check.canWakeTonight) MaterialTheme.colorScheme.primary.copy(alpha = 0.24f)
            else MaterialTheme.colorScheme.error.copy(alpha = 0.24f),
        ),
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = stringResource(R.string.overnight_wake_title),
                style = MaterialTheme.typography.titleMediumEmphasized,
            )
            Text(
                text = stringResource(
                    if (check.canWakeTonight) R.string.overnight_wake_ready else R.string.overnight_wake_blocked,
                ),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            if (check.consecutiveFailedNights >= 2) {
                Text(
                    text = stringResource(R.string.overnight_alarm_morning_repeat, check.consecutiveFailedNights),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.error,
                )
            }
            wakeLines(context, check).forEach { line ->
                Text(
                    text = line,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            if (nightReport.failed) {
                Text(
                    text = stringResource(R.string.overnight_alarm_last_night_failed, nightReport.undelivered.size),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.error,
                )
            }
            Text(
                text = stringResource(R.string.overnight_alarm_chain_title),
                style = MaterialTheme.typography.titleSmall,
            )
            if (episodes.isEmpty()) {
                Text(
                    text = stringResource(R.string.overnight_alarm_chain_empty),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            } else {
                episodes.take(8).forEach { episode ->
                    Text(
                        text = episodeLine(context, episode),
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
            }
        }
    }
}

private fun wakeLines(context: Context, check: AlarmWakeCheck): List<String> = buildList {
    add(
        context.getString(
            if (check.notificationsEnabled) R.string.overnight_wake_notifications_ok
            else R.string.overnight_wake_notifications_blocked,
        ),
    )
    add(
        context.getString(
            if (check.alarmChannelsBlocked) R.string.overnight_wake_channel_blocked
            else R.string.overnight_wake_channel_ok,
        ),
    )
    add(
        context.getString(
            if (check.dndBlockingAlarms) R.string.overnight_wake_dnd_blocked
            else R.string.overnight_wake_dnd_ok,
        ),
    )
    add(
        context.getString(
            if (check.fullScreenAllowed) R.string.overnight_wake_fullscreen_ok
            else R.string.overnight_wake_fullscreen_blocked,
        ),
    )
    add(
        context.getString(
            if (check.exactAlarmsAllowed) R.string.overnight_wake_exact_ok
            else R.string.overnight_wake_exact_blocked,
        ),
    )
    add(
        context.getString(
            if (check.batteryUnrestricted) R.string.overnight_wake_battery_ok
            else R.string.overnight_wake_battery_blocked,
        ),
    )
    add(
        context.getString(
            if (check.recentlyKilled) R.string.overnight_wake_killed
            else R.string.overnight_wake_alive,
        ),
    )
    val ageMinutes = if (check.lastReadingAgeMs == Long.MAX_VALUE) -1 else (check.lastReadingAgeMs / 60_000L).toInt()
    add(
        if (ageMinutes < 0) context.getString(R.string.overnight_wake_reading_missing)
        else context.getString(R.string.overnight_wake_reading_age, ageMinutes),
    )
}

private fun episodeLine(context: Context, episode: AlarmDeliveryEpisode): String {
    val type = AlertType.fromId(episode.alertTypeId)
    val name = type?.let { context.getString(it.nameResId) }
        ?: context.getString(R.string.alert_event_log_unknown_type, episode.alertTypeId)
    return context.getString(
        R.string.overnight_alarm_chain_line,
        name,
        stamp(context, episode.triggeredAtMs),
        stamp(context, episode.notificationPostedAtMs),
        stamp(context, episode.fullScreenShownAtMs),
        stamp(context, episode.acknowledgedAtMs),
        stamp(context, episode.smsSentAtMs),
    )
}

private fun stamp(context: Context, atMs: Long): String {
    if (atMs <= 0L) return context.getString(R.string.overnight_alarm_stamp_missing)
    return DateFormat.getTimeFormat(context).format(Date(atMs))
}
