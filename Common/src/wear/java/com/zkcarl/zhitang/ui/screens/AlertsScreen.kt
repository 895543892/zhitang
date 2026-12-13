package com.zkcarl.zhitang.ui.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.wear.compose.foundation.lazy.ScalingLazyColumn
import androidx.wear.compose.foundation.lazy.items
import androidx.wear.compose.material3.Button
import androidx.compose.foundation.layout.Arrangement
import androidx.wear.compose.material3.MaterialTheme
import androidx.wear.compose.material3.ScreenScaffold
import androidx.wear.compose.material3.SwitchButton
import androidx.wear.compose.material3.Text
import androidx.wear.compose.material3.TimeText
import com.zkcarl.zhitang.Applic
import com.zkcarl.zhitang.R
import com.zkcarl.zhitang.alerts.AlertRepository
import com.zkcarl.zhitang.alerts.AlertType
import com.zkcarl.zhitang.UiRefreshBus
import com.zkcarl.zhitang.WearToggleSync
import com.zkcarl.zhitang.alerts.SnoozeManager
import com.zkcarl.zhitang.ui.WearSectionTitle
import com.zkcarl.zhitang.ui.util.GlucoseFormatter
import kotlin.math.roundToInt

/**
 * Alert enable/disable, coarse LOW/HIGH threshold adjust, and snooze cancel.
 * Full threshold editing stays on the phone.
 */
@Composable
fun AlertsScreen() {
    val isMmol = remember { runCatching { Applic.unit == 1 }.getOrDefault(false) }
    var revision by remember { mutableIntStateOf(0) }

    androidx.compose.runtime.LaunchedEffect(Unit) {
        WearToggleSync.requestState()
        UiRefreshBus.revision.collect { revision++ }
    }

    ScreenScaffold(timeText = { TimeText() }) {
        ScalingLazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 22.dp),
        ) {
            item {
                WearSectionTitle(stringResource(R.string.alarms))
            }
            item {
                Text(
                    text = stringResource(R.string.wear_alert_threshold_adjust_hint),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 4.dp),
                )
            }
            items(AlertType.settingsEntries) { type ->
                val config = remember(type, revision) {
                    runCatching { AlertRepository.loadConfig(type) }.getOrNull()
                } ?: return@items
                val snoozed = remember(type, revision) {
                    runCatching { SnoozeManager.isSnoozed(type) }.getOrDefault(false)
                }
                val known = remember(type, revision) {
                    WearToggleSync.knownEnabled(WearToggleSync.SCOPE_ALERT, type.id.toString())
                }
                val syncedThreshold = remember(type, revision) {
                    WearToggleSync.knownThresholdMgdl(type.id.toString())
                }
                val thresholdMgdl = syncedThreshold ?: config.threshold
                SwitchButton(
                    checked = known ?: config.enabled,
                    onCheckedChange = { on ->
                        WearToggleSync.request(WearToggleSync.SCOPE_ALERT, type.id.toString(), on)
                    },
                    label = { Text(stringResource(type.nameResId)) },
                    secondaryLabel = thresholdMgdl?.let { threshold ->
                        {
                            Text(
                                if (isMmol) {
                                    String.format(
                                        java.util.Locale.getDefault(),
                                        "%.2f",
                                        GlucoseFormatter.mgToMmol(threshold),
                                    )
                                } else {
                                    threshold.roundToInt().toString()
                                }
                            )
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                )
                if (
                    thresholdMgdl != null &&
                    (type == AlertType.LOW || type == AlertType.HIGH)
                ) {
                    val stepMgdl = if (isMmol) GlucoseFormatter.mmolToMg(0.1f) else 5f
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Button(
                            onClick = {
                                val next = (thresholdMgdl - stepMgdl).coerceAtLeast(stepMgdl)
                                WearToggleSync.requestThreshold(type.id.toString(), next)
                            },
                            label = { Text("−") },
                            modifier = Modifier.weight(1f),
                        )
                        Button(
                            onClick = {
                                val next = thresholdMgdl + stepMgdl
                                WearToggleSync.requestThreshold(type.id.toString(), next)
                            },
                            label = { Text("+") },
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
                if (snoozed) {
                    Button(
                        onClick = {
                            runCatching { SnoozeManager.clearSnooze(type) }
                            revision++
                        },
                        label = { Text(stringResource(R.string.cancel)) },
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
        }
    }
}
