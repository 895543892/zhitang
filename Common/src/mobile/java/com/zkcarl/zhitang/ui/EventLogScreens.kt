package com.zkcarl.zhitang.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import kotlinx.coroutines.flow.flowOf
import com.zkcarl.zhitang.R
import com.zkcarl.zhitang.alerts.AlertType
import com.zkcarl.zhitang.data.eventlog.AlertEventLogEntity
import com.zkcarl.zhitang.data.eventlog.EventLogStore
import com.zkcarl.zhitang.data.eventlog.NightscoutSendLogEntity
import com.zkcarl.zhitang.ui.components.AppScaffold
import com.zkcarl.zhitang.ui.components.AppTopBar
import com.zkcarl.zhitang.ui.components.CardPosition
import com.zkcarl.zhitang.ui.components.SettingsItem
import com.zkcarl.zhitang.ui.components.scrollsUnderTopBar
import com.zkcarl.zhitang.ui.symbols.Symbols
import java.text.DateFormat
import java.util.Date

@Composable
fun NightscoutSendLogScreen(navController: NavController) {
    val rowsFlow = remember { EventLogStore.observeNightscoutSends() ?: flowOf(emptyList()) }
    val rows by rowsFlow.collectAsStateWithLifecycle(initialValue = emptyList())
    val listState = rememberLazyListState().scrollsUnderTopBar()
    AppScaffold(
        contentWindowInsets = WindowInsets(0.dp),
        topBar = {
            AppTopBar(
                title = stringResource(R.string.nightscout_send_log_title),
                onNavigateBack = { navController.popBackStack() },
                actions = {
                    if (rows.isNotEmpty()) {
                        TextButton(onClick = { EventLogStore.clearNightscoutSends() }) {
                            Text(stringResource(R.string.event_log_clear))
                        }
                    }
                },
            )
        },
    ) { padding ->
        if (rows.isEmpty()) {
            Text(
                text = stringResource(R.string.event_log_empty),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier
                    .padding(padding)
                    .padding(24.dp)
                    .fillMaxWidth(),
            )
        } else {
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                items(rows, key = { it.id }) { row ->
                    NightscoutSendRow(row)
                }
                item { Spacer(Modifier.height(48.dp)) }
            }
        }
    }
}

@Composable
fun AlertEventLogScreen(navController: NavController) {
    val rowsFlow = remember { EventLogStore.observeAlertEvents() ?: flowOf(emptyList()) }
    val rows by rowsFlow.collectAsStateWithLifecycle(initialValue = emptyList())
    val listState = rememberLazyListState().scrollsUnderTopBar()
    AppScaffold(
        contentWindowInsets = WindowInsets(0.dp),
        topBar = {
            AppTopBar(
                title = stringResource(R.string.alert_event_log_title),
                onNavigateBack = { navController.popBackStack() },
                actions = {
                    if (rows.isNotEmpty()) {
                        TextButton(onClick = { EventLogStore.clearAlertEvents() }) {
                            Text(stringResource(R.string.event_log_clear))
                        }
                    }
                },
            )
        },
    ) { padding ->
        if (rows.isEmpty()) {
            Text(
                text = stringResource(R.string.event_log_empty),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier
                    .padding(padding)
                    .padding(24.dp)
                    .fillMaxWidth(),
            )
        } else {
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                items(rows, key = { it.id }) { row ->
                    AlertEventRow(row)
                }
                item { Spacer(Modifier.height(48.dp)) }
            }
        }
    }
}

@Composable
private fun NightscoutSendRow(row: NightscoutSendLogEntity) {
    val context = LocalContext.current
    val time = remember(row.atMs) {
        DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.MEDIUM).format(Date(row.atMs))
    }
    val channelLabel = nightscoutChannelLabel(context, row.channel)
    val status = when {
        row.ok -> context.getString(R.string.nightscout_send_log_ok, row.httpCode)
        row.httpCode > 0 -> context.getString(R.string.nightscout_send_log_http, row.httpCode)
        row.httpCode == -2 -> context.getString(R.string.nightscout_status_response_invalid_url)
        row.httpCode == -3 -> context.getString(R.string.nightscout_send_log_no_token)
        else -> context.getString(R.string.status_connection_failed)
    }
    val subtitle = buildString {
        append(time)
        append(" · ")
        append(status)
        if (row.summary.isNotBlank()) {
            append('\n')
            append(row.summary)
        }
    }
    SettingsItem(
        title = channelLabel,
        subtitle = subtitle,
        icon = if (row.ok) Symbols.CloudUpload else Symbols.CloudUploadFilled,
        iconTint = if (row.ok) {
            MaterialTheme.colorScheme.primary
        } else {
            MaterialTheme.colorScheme.error
        },
        position = CardPosition.SINGLE,
    )
}

@Composable
private fun AlertEventRow(row: AlertEventLogEntity) {
    val context = LocalContext.current
    val time = remember(row.atMs) {
        DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.MEDIUM).format(Date(row.atMs))
    }
    val type = AlertType.fromId(row.alertTypeId)
    val title = type?.let { context.getString(it.nameResId) }
        ?: context.getString(R.string.alert_event_log_unknown_type, row.alertTypeId)
    val actionLabel = when (row.action) {
        "fired" -> context.getString(R.string.alert_event_action_fired)
        "cleared" -> context.getString(R.string.alert_event_action_cleared)
        "snoozed" -> context.getString(R.string.alert_event_action_snoozed)
        "dismissed" -> context.getString(R.string.alert_event_action_dismissed)
        else -> row.action
    }
    val detailLabel = alertEventDetailLabel(context, row.detail)
    val subtitle = buildString {
        append(time)
        append(" · ")
        append(actionLabel)
        if (detailLabel.isNotBlank()) {
            append('\n')
            append(detailLabel)
        }
    }
    SettingsItem(
        title = title,
        subtitle = subtitle,
        icon = Symbols.NotificationsActiveFilled,
        iconTint = when (row.action) {
            "fired" -> MaterialTheme.colorScheme.error
            "snoozed" -> MaterialTheme.colorScheme.tertiary
            else -> MaterialTheme.colorScheme.onSurfaceVariant
        },
        position = CardPosition.SINGLE,
    )
}

private fun nightscoutChannelLabel(context: android.content.Context, channel: String): String =
    when {
        channel == "primary" -> context.getString(R.string.nightscout_send_channel_entries)
        channel.startsWith("device-status") -> context.getString(R.string.nightscout_send_channel_device_status)
        channel == "sensor-start" -> context.getString(R.string.nightscout_send_channel_sensor_start)
        channel == "delete" -> context.getString(R.string.nightscout_send_channel_delete)
        else -> channel
    }

private fun alertEventDetailLabel(context: android.content.Context, detail: String): String =
    when {
        detail.isBlank() -> ""
        detail == "new-reading-arrived" -> context.getString(R.string.alert_event_reason_new_reading)
        detail == "persistent-high-cleared" ->
            context.getString(R.string.alert_event_reason_persistent_high_cleared)
        detail == "persistent-high-falling" ->
            context.getString(R.string.alert_event_reason_persistent_high_falling)
        detail == "sensor-expiry-not-due" ->
            context.getString(R.string.alert_event_reason_sensor_expiry_not_due)
        detail.endsWith("-time-inactive") ->
            context.getString(R.string.alert_event_reason_time_inactive)
        detail.endsWith("-disabled") ->
            context.getString(R.string.alert_event_reason_disabled)
        detail.startsWith("until ") || detail.startsWith("preemptive until ") -> ""
        else -> detail
    }
