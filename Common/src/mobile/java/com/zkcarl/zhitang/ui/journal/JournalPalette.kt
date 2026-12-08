package com.zkcarl.zhitang.ui.journal

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import com.zkcarl.zhitang.data.journal.JournalEntryType
import com.zkcarl.zhitang.ui.isAppInDarkTheme
import com.zkcarl.zhitang.ui.theme.AppTokens

fun journalTypeColor(type: JournalEntryType): Color = when (type) {
    JournalEntryType.INSULIN, JournalEntryType.TEMP_BASAL -> AppTokens.iob
    JournalEntryType.CARBS -> AppTokens.cob
    JournalEntryType.FINGERSTICK -> AppTokens.high
    JournalEntryType.ACTIVITY -> Color(0xFF6C6C70)
    JournalEntryType.NOTE -> Color(0xFF6C6C70)
}

fun journalTypeWash(type: JournalEntryType, dark: Boolean): Color = when (type) {
    JournalEntryType.FINGERSTICK ->
        if (dark) AppTokens.alertWashDark else AppTokens.alertWash
    else -> if (dark) AppTokens.cardDark else AppTokens.cardLight
}

fun journalTypeSelectedContainerColor(type: JournalEntryType, surfaceColor: Color): Color {
    return lerp(surfaceColor, journalTypeColor(type), 0.18f)
}

fun journalTypeSubtleContainerColor(type: JournalEntryType, surfaceColor: Color): Color {
    return lerp(surfaceColor, journalTypeColor(type), 0.08f)
}

@Composable
fun journalTypeSelectedContainerColor(type: JournalEntryType): Color {
    return journalTypeSelectedContainerColor(type, MaterialTheme.colorScheme.surfaceContainerHigh)
}

@Composable
fun journalTypeSubtleContainerColor(type: JournalEntryType): Color {
    return journalTypeSubtleContainerColor(type, MaterialTheme.colorScheme.surfaceContainerHigh)
}

@Composable
fun journalTypeWash(type: JournalEntryType): Color = journalTypeWash(type, isAppInDarkTheme())

fun journalMetricAccent(dark: Boolean): Color =
    if (dark) AppTokens.metricAccentDark else AppTokens.metricAccent

fun journalMetricCard(dark: Boolean): Color =
    if (dark) AppTokens.metricCardDark else AppTokens.metricCard

fun journalMetricWell(dark: Boolean): Color =
    if (dark) AppTokens.metricWellDark else AppTokens.metricWell

fun journalMetricIcon(dark: Boolean): Color =
    if (dark) AppTokens.metricIconDark else AppTokens.metricIcon

@Composable
fun journalMetricAccent(): Color = journalMetricAccent(isAppInDarkTheme())

@Composable
fun journalMetricCard(): Color = journalMetricCard(isAppInDarkTheme())

@Composable
fun journalMetricWell(): Color = journalMetricWell(isAppInDarkTheme())

@Composable
fun journalMetricIcon(): Color = journalMetricIcon(isAppInDarkTheme())
