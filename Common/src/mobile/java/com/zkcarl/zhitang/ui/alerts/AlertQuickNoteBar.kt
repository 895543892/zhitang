package com.zkcarl.zhitang.ui.alerts

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.unit.dp
import com.zkcarl.zhitang.alerts.AlertSeverity
import com.zkcarl.zhitang.ui.isAppInDarkTheme
import com.zkcarl.zhitang.ui.theme.AppTokens
import com.zkcarl.zhitang.ui.theme.paperFilterChipShapes

enum class AlertQuickNote(val labelZh: String, val journalHintZh: String) {
    JUST_ATE("刚吃饭", "刚进食"),
    EXERCISE("运动", "运动中/刚运动"),
    INSULIN("打了胰岛素", "已注射胰岛素"),
    STRESS("压力/生病", "压力或身体不适"),
}

@Composable
fun AlertQuickNoteBar(
    severity: AlertSeverity,
    title: String,
    onQuickNote: (AlertQuickNote) -> Unit,
    modifier: Modifier = Modifier,
) {
    val dark = isAppInDarkTheme()
    val washSeed = when (severity) {
        AlertSeverity.URGENT -> if (dark) AppTokens.urgentWashDark else AppTokens.urgentWash
        AlertSeverity.WARNING -> if (dark) AppTokens.warnWashDark else AppTokens.warnWash
        AlertSeverity.INFO -> MaterialTheme.colorScheme.surfaceContainerLow
    }
    // Blend into page surface so severity reads as a whisper, not a banner.
    val wash = lerp(MaterialTheme.colorScheme.surface, washSeed, 0.42f)
    val accent = when (severity) {
        AlertSeverity.URGENT -> if (dark) AppTokens.highDark else AppTokens.high
        AlertSeverity.WARNING -> AppTokens.warn
        AlertSeverity.INFO -> MaterialTheme.colorScheme.primary
    }
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = accent.copy(alpha = 0.18f),
                shape = MaterialTheme.shapes.medium,
            ),
        color = wash,
        shape = MaterialTheme.shapes.medium,
        tonalElevation = 0.dp,
        shadowElevation = 0.dp,
    ) {
        Column(
            Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = "一键备注（写入日志，便于复盘）",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Row(
                Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                AlertQuickNote.entries.forEach { note ->
                    FilterChip(
                        selected = false,
                        onClick = { onQuickNote(note) },
                        label = { Text(note.labelZh) },
                        shapes = paperFilterChipShapes(),
                    )
                }
            }
        }
    }
}
