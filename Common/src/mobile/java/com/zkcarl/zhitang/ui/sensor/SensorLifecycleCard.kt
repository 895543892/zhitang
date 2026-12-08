package com.zkcarl.zhitang.ui.sensor

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.zkcarl.zhitang.data.sensor.SensorLifecycleSnapshot
import com.zkcarl.zhitang.ui.components.PaperSurface
import com.zkcarl.zhitang.ui.components.PaperWeight
import com.zkcarl.zhitang.ui.theme.AppTokens
import java.text.DateFormat
import java.util.Date

/**
 * Sensor health centre header: connection/lifetime/calibration — status colour only,
 * never a full-bleed alert wash.
 */
@Composable
fun SensorLifecycleCard(snapshot: SensorLifecycleSnapshot, modifier: Modifier = Modifier) {
    val hours = snapshot.remainingHours
    val statusColor = when {
        hours == null -> MaterialTheme.colorScheme.onSurfaceVariant
        hours <= 0f -> AppTokens.high
        hours < 24f -> AppTokens.warn
        else -> AppTokens.target
    }
    PaperSurface(modifier = modifier, weight = PaperWeight.Hero) {
        Text(
            "传感健康",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(snapshot.displayName, style = MaterialTheme.typography.titleMedium)
        snapshot.serial?.let {
            Text(
                "序列号 $it",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Text(
            snapshot.statusZh,
            style = MaterialTheme.typography.bodyMedium,
            color = statusColor,
        )
        snapshot.signalQualityPercent?.let { q ->
            val signalColor = when {
                q >= 70 -> AppTokens.target
                q >= 40 -> AppTokens.warn
                else -> AppTokens.high
            }
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    "信号质量 $q%",
                    style = MaterialTheme.typography.labelMedium,
                    color = signalColor,
                )
                LinearProgressIndicator(
                    progress = { q / 100f },
                    modifier = Modifier.fillMaxWidth(),
                    color = signalColor,
                    trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                )
            }
        }
        snapshot.meanAbsCalibrationErrorMgdl?.let { mae ->
            val driftColor = when {
                mae < 15f -> AppTokens.target
                mae < 30f -> AppTokens.warn
                else -> AppTokens.high
            }
            Text(
                "近次校准平均误差 ≈ ${mae.toInt()} mg/dL",
                style = MaterialTheme.typography.bodySmall,
                color = driftColor,
            )
        }
        snapshot.calibrationHealthZh?.let { tip ->
            Text(
                tip,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        snapshot.noiseHintZh?.let { tip ->
            Text(
                tip,
                style = MaterialTheme.typography.labelMedium,
                color = AppTokens.warn,
            )
        }
        if (snapshot.recentCalibrations.isNotEmpty()) {
            Text("最近校准", style = MaterialTheme.typography.labelMedium)
            snapshot.recentCalibrations.take(3).forEach { row ->
                val time = DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.SHORT)
                    .format(Date(row.atMs))
                val err = row.errorMgdl?.let { "偏差 ${it.toInt()}" } ?: "—"
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(time, style = MaterialTheme.typography.bodySmall)
                    Text(
                        "指血 ${row.meterMgdl.toInt()} · $err",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
        if (snapshot.ignoreExpiryExperimental) {
            Text(
                "实验：已忽略探头到期",
                style = MaterialTheme.typography.labelSmall,
                color = AppTokens.warn,
            )
        }
    }
}
