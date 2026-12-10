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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.zkcarl.zhitang.R
import com.zkcarl.zhitang.data.sensor.CalibrationHealthKind
import com.zkcarl.zhitang.data.sensor.SensorLifetimeStatusKind
import com.zkcarl.zhitang.data.sensor.SensorLifecycleSnapshot
import com.zkcarl.zhitang.data.sensor.SignalNoiseKind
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
    val statusText = when (snapshot.lifetimeStatusKind) {
        SensorLifetimeStatusKind.UNKNOWN -> stringResource(R.string.sensor_lifecycle_remaining_unknown)
        SensorLifetimeStatusKind.EXPIRED -> stringResource(R.string.sensor_lifecycle_expired)
        SensorLifetimeStatusKind.HOURS_LEFT ->
            stringResource(R.string.sensor_lifecycle_hours_left, snapshot.lifetimeStatusAmount)
        SensorLifetimeStatusKind.DAYS_LEFT ->
            stringResource(R.string.sensor_lifecycle_days_left, snapshot.lifetimeStatusAmount)
    }
    PaperSurface(modifier = modifier, weight = PaperWeight.Hero) {
        Text(
            stringResource(R.string.sensor_lifecycle_title),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(snapshot.displayName, style = MaterialTheme.typography.titleMedium)
        snapshot.serial?.let {
            Text(
                stringResource(R.string.sensor_lifecycle_serial, it),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Text(
            statusText,
            style = MaterialTheme.typography.bodyMedium,
            color = statusColor,
        )
        if (snapshot.expiryBehaviourResId != 0) {
            Text(
                stringResource(snapshot.expiryBehaviourResId),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        if (snapshot.pastRatedWear) {
            Text(
                stringResource(R.string.sensor_lifecycle_past_rated),
                style = MaterialTheme.typography.labelMedium,
                color = AppTokens.warn,
            )
        }
        snapshot.signalQualityPercent?.let { q ->
            val signalColor = when {
                q >= 70 -> AppTokens.target
                q >= 40 -> AppTokens.warn
                else -> AppTokens.high
            }
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    stringResource(R.string.sensor_lifecycle_signal_quality, q),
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
                stringResource(R.string.sensor_lifecycle_cal_mae, mae.toInt()),
                style = MaterialTheme.typography.bodySmall,
                color = driftColor,
            )
        }
        snapshot.calibrationHealthKind?.let { kind ->
            val tip = when (kind) {
                CalibrationHealthKind.STABLE -> stringResource(R.string.sensor_lifecycle_cal_stable)
                CalibrationHealthKind.DRIFT -> stringResource(R.string.sensor_lifecycle_cal_drift)
                CalibrationHealthKind.LARGE_ERROR -> stringResource(R.string.sensor_lifecycle_cal_large_error)
            }
            Text(
                tip,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        snapshot.signalNoiseKind?.let { kind ->
            val tip = when (kind) {
                SignalNoiseKind.FAIR -> stringResource(R.string.sensor_lifecycle_noise_fair)
                SignalNoiseKind.WEAK -> stringResource(R.string.sensor_lifecycle_noise_weak)
            }
            Text(
                tip,
                style = MaterialTheme.typography.labelMedium,
                color = AppTokens.warn,
            )
        }
        if (snapshot.recentCalibrations.isNotEmpty()) {
            Text(
                stringResource(R.string.sensor_lifecycle_recent_calibrations),
                style = MaterialTheme.typography.labelMedium,
            )
            snapshot.recentCalibrations.take(3).forEach { row ->
                val time = DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.SHORT)
                    .format(Date(row.atMs))
                val err = row.errorMgdl?.let {
                    stringResource(R.string.sensor_lifecycle_cal_error, it.toInt())
                } ?: "—"
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(time, style = MaterialTheme.typography.bodySmall)
                    Text(
                        stringResource(R.string.sensor_lifecycle_cal_row, row.meterMgdl.toInt(), err),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}
