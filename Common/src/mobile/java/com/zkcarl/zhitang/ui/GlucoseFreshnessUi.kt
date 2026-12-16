package com.zkcarl.zhitang.ui

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import com.zkcarl.zhitang.GlucoseReadingFreshness
import com.zkcarl.zhitang.GlucoseReadingSource
import com.zkcarl.zhitang.MinuteTimeFormat
import com.zkcarl.zhitang.R
import com.zkcarl.zhitang.SensorTypeName
import com.zkcarl.zhitang.WallClock
import com.zkcarl.zhitang.drivers.ManagedSensorRuntime
import com.zkcarl.zhitang.ui.components.CompactSheetDragHandle
import com.zkcarl.zhitang.ui.components.StableModalBottomSheet
import com.zkcarl.zhitang.ui.theme.AppSpace
import com.zkcarl.zhitang.ui.theme.AppTokens
import kotlinx.coroutines.delay

/** Diameter of the hero freshness indicator. */
internal val GlucoseFreshnessDotSize = 5.dp

/** Gap between the primary figure and the freshness dot. */
internal val GlucoseFreshnessDotGap = 6.dp

internal data class GlucoseFrameRow(
    val timeText: String,
    val signalText: String,
    val sourceText: String,
)

/**
 * Live wall-clock ticker that only wakes when the freshness band can change.
 * Pass [clock] in tests; production uses [WallClock.SYSTEM].
 */
@Composable
internal fun rememberGlucoseFreshnessNowMillis(
    readingMillis: Long?,
    clock: WallClock = WallClock.SYSTEM,
): Long {
    var nowMillis by remember(readingMillis) { mutableLongStateOf(clock.nowMillis()) }
    LaunchedEffect(readingMillis, clock) {
        while (true) {
            nowMillis = clock.nowMillis()
            val delayMs = GlucoseReadingFreshness.nextBandChangeDelayMs(readingMillis, nowMillis)
                ?: break
            delay(delayMs)
        }
    }
    return nowMillis
}

@Composable
internal fun rememberGlucoseFreshnessDotColor(
    readingMillis: Long?,
    dark: Boolean = isAppInDarkTheme(),
    clock: WallClock = WallClock.SYSTEM,
): Color? {
    val nowMillis = rememberGlucoseFreshnessNowMillis(readingMillis, clock)
    val band = remember(readingMillis, nowMillis) {
        GlucoseReadingFreshness.band(readingMillis, nowMillis)
    }
    return glucoseFreshnessDotColor(band, dark)
}

/** Maps a freshness band to design tokens; [Band.UNKNOWN] → null (no dot). */
internal fun glucoseFreshnessDotColor(
    band: GlucoseReadingFreshness.Band,
    dark: Boolean,
): Color? = when (band) {
    GlucoseReadingFreshness.Band.FRESH -> if (dark) AppTokens.targetDark else AppTokens.target
    GlucoseReadingFreshness.Band.AGING -> if (dark) AppTokens.warnDark else AppTokens.warn
    GlucoseReadingFreshness.Band.STALE -> if (dark) AppTokens.highDark else AppTokens.high
    GlucoseReadingFreshness.Band.UNKNOWN -> null
}

/**
 * 5dp circle sitting on the primary figure's digit baseline (lifted from the
 * text box bottom by a fraction of the font size).
 */
@Composable
internal fun GlucoseFreshnessDot(
    color: Color,
    textStyle: TextStyle,
    modifier: Modifier = Modifier,
    size: Dp = GlucoseFreshnessDotSize,
) {
    val lift = with(LocalDensity.current) {
        val fontSize = textStyle.fontSize
        if (fontSize != TextUnit.Unspecified) fontSize.toDp() * 0.2f else 4.dp
    }
    Box(
        modifier = modifier
            .padding(start = GlucoseFreshnessDotGap, bottom = lift)
            .size(size)
            .background(color, CircleShape)
    )
}

/**
 * Newest-first detail rows for the last up to three glucose samples.
 *
 * Signal uses live RSSI only for the newest frame of the active sensor when the
 * driver reports a plausible dBm; older frames have no per-reading RSSI stored,
 * so they show an em dash. Source prefers driver / family name, then the
 * stable [GlucosePoint.source] label, then the serial.
 */
internal fun glucoseLastFrameRows(
    context: Context,
    history: List<GlucosePoint>,
    latestPoint: GlucosePoint?,
    preferredSensorId: String,
    limit: Int = 3,
): List<GlucoseFrameRow> {
    val newestFirst = when {
        history.isNotEmpty() -> history.asReversed().distinctBy { it.timestamp }.take(limit)
        latestPoint != null -> listOf(latestPoint)
        else -> emptyList()
    }
    if (newestFirst.isEmpty()) return emptyList()

    val preferredSnapshot = preferredSensorId.takeIf { it.isNotBlank() }?.let {
        ManagedSensorRuntime.resolveUiSnapshot(it, it)
    }
    val preferredRssi = preferredSnapshot?.rssi?.takeIf { it in -120..-1 }

    return newestFirst.mapIndexed { index, point ->
        val serial = point.sensorSerial?.takeIf { it.isNotBlank() }
        val snapshot = serial?.let { ManagedSensorRuntime.resolveUiSnapshot(it, preferredSensorId) }
        val signal = if (index == 0 && preferredRssi != null &&
            (serial.isNullOrBlank() || preferredSensorId.isBlank() ||
                com.zkcarl.zhitang.SensorIdentity.matches(serial, preferredSensorId))
        ) {
            context.getString(R.string.ottai_rssi_dbm, preferredRssi)
        } else {
            context.getString(R.string.dash)
        }
        GlucoseFrameRow(
            timeText = MinuteTimeFormat.format(point.timestamp),
            signalText = signal,
            sourceText = glucoseFrameSourceLabel(context, point, snapshot?.let {
                FrameSourceHints(
                    displayName = it.displayName,
                    vendorBrand = it.vendorBrand,
                    familyLabel = context.getString(
                        SensorTypeName.fromManagedFamily(it.uiFamily, it.vendorModel).labelRes
                    ),
                )
            }),
        )
    }
}

private data class FrameSourceHints(
    val displayName: String,
    val vendorBrand: String,
    val familyLabel: String,
)

private fun glucoseFrameSourceLabel(
    context: Context,
    point: GlucosePoint,
    hints: FrameSourceHints? = null,
): String {
    val transport = GlucoseReadingSource.cloneTransport(point.source)
    val sourceTag = when {
        point.source == GlucoseReadingSource.NIGHTSCOUT ->
            context.getString(R.string.sensor_type_nightscout)
        point.source == GlucoseReadingSource.API ->
            context.getString(R.string.glucose_reading_source_api)
        point.source == GlucoseReadingSource.MQ_FOLLOWER ->
            context.getString(R.string.sensor_type_mq)
        point.source == GlucoseReadingSource.IMPORT ->
            context.getString(R.string.glucose_reading_source_import)
        transport != null ->
            context.getString(R.string.glucose_reading_source_clone)
        else -> null
    }
    val driver = hints?.vendorBrand?.takeIf { it.isNotBlank() }
        ?: hints?.familyLabel?.takeIf {
            it.isNotBlank() && !it.equals(context.getString(R.string.unknown), ignoreCase = true)
        }
        ?: hints?.displayName?.takeIf { it.isNotBlank() }
        ?: point.sensorSerial?.takeIf { it.isNotBlank() }
        ?: context.getString(R.string.glucose_reading_source_sensor)
    return if (sourceTag != null && sourceTag != driver) {
        "$driver · $sourceTag"
    } else {
        sourceTag ?: driver
    }
}

@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
internal fun GlucoseLastFramesBottomSheet(
    frames: List<GlucoseFrameRow>,
    onDismiss: () -> Unit,
    onShareReading: (() -> Unit)? = null,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    StableModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        dragHandle = { CompactSheetDragHandle() },
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(bottom = 32.dp)
        ) {
            Text(
                text = stringResource(R.string.glucose_last_frames_title),
                style = MaterialTheme.typography.headlineSmall,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = stringResource(R.string.glucose_last_frames_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(modifier = Modifier.height(AppSpace.gutter))
            if (frames.isEmpty()) {
                Text(
                    text = stringResource(R.string.no_data_available),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            } else {
                frames.forEachIndexed { index, frame ->
                    if (index > 0) {
                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = 12.dp),
                            color = MaterialTheme.colorScheme.outlineVariant,
                        )
                    }
                    GlucoseFrameDetailRow(frame)
                }
            }
            if (onShareReading != null) {
                Spacer(modifier = Modifier.height(AppSpace.gutter))
                TextButton(
                    onClick = {
                        onShareReading()
                        onDismiss()
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(stringResource(R.string.glucose_share_status_card))
                }
            }
        }
    }
}

@Composable
private fun GlucoseFrameDetailRow(frame: GlucoseFrameRow) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        FrameMetaLine(
            label = stringResource(R.string.glucose_frame_time),
            value = frame.timeText,
        )
        FrameMetaLine(
            label = stringResource(R.string.glucose_frame_signal),
            value = frame.signalText,
        )
        FrameMetaLine(
            label = stringResource(R.string.glucose_frame_source),
            value = frame.sourceText,
        )
    }
}

@Composable
private fun FrameMetaLine(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.width(56.dp),
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge.copy(fontFeatureSettings = "tnum, lnum"),
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f),
        )
    }
}
