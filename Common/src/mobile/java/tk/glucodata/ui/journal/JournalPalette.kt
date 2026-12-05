package tk.glucodata.ui.journal

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import tk.glucodata.data.journal.JournalEntryType
import tk.glucodata.ui.isAppInDarkTheme
import tk.glucodata.ui.theme.AppTokens

fun journalTypeColor(type: JournalEntryType): Color = when (type) {
    JournalEntryType.INSULIN, JournalEntryType.TEMP_BASAL -> AppTokens.iob
    JournalEntryType.CARBS -> AppTokens.cob
    JournalEntryType.FINGERSTICK -> AppTokens.high
    JournalEntryType.ACTIVITY -> Color(0xFFA66D39)
    JournalEntryType.NOTE -> Color(0xFF79639A)
}

fun journalTypeWash(type: JournalEntryType, dark: Boolean): Color = when (type) {
    JournalEntryType.INSULIN, JournalEntryType.TEMP_BASAL ->
        if (dark) AppTokens.iobWashDark else AppTokens.iobWash
    JournalEntryType.CARBS ->
        if (dark) AppTokens.cobWashDark else AppTokens.cobWash
    JournalEntryType.FINGERSTICK ->
        if (dark) AppTokens.alertWashDark else AppTokens.alertWash
    else -> Color.Transparent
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
