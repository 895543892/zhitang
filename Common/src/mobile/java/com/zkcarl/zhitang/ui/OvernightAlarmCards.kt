package com.zkcarl.zhitang.ui

import com.zkcarl.zhitang.ui.theme.AppRadii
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
import com.zkcarl.zhitang.R
import com.zkcarl.zhitang.alerts.AlarmDeliveryAnalysis
import com.zkcarl.zhitang.ui.theme.paperButtonShapes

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
        shape = RoundedCornerShape(AppRadii.control),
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
