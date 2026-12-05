package tk.glucodata.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import tk.glucodata.logic.TrendEngine

/**
 * 精密监测工具色：页底浅灰/深灰蓝，卡片近白；颜色只表达风险与状态，不做装饰。
 * 主色深青蓝；高低目标低饱和；IOB/COB 淡洗。
 *
 * Contrast (WCAG AA): small text ≥4.5:1 against page/card; status hues used as
 * labels/icons also meet ≥4.5:1 on light paper (HIG accessibility.md / color.md).
 */
object AppTokens {
    val pageLight = Color(0xFFF2F3F5)
    val cardLight = Color(0xFFFBFBFC)
    val textPrimaryLight = Color(0xFF14181F)
    val textSecondaryLight = Color(0xFF4A5560)
    // Was #8B939C (~2.8:1) — below AA for captions; now ≥4.5:1 on page/card.
    val textTertiaryLight = Color(0xFF5F6973)
    val strokeLight = Color(0xFFD8DCE2)

    // Deep blue-grey, not pure black — night glance without OLED glow toys.
    // Dark Mode base vs elevated: page recedes, cards advance (HIG dark-mode.md).
    val pageDark = Color(0xFF0C1118)
    val cardDark = Color(0xFF1A2230)
    val textPrimaryDark = Color(0xFFE8EDF3)
    // Brighter secondary for captions; strokes stay quiet so grids don't glow.
    val textSecondaryDark = Color(0xFFB8C0CA)
    val textTertiaryDark = Color(0xFF9AA3AD)
    val strokeDark = Color(0xFF2E3642)

    // Status hues darkened on light paper so small labels clear 4.5:1.
    val high = Color(0xFFB4494C)
    val highDark = Color(0xFFE09A9C)
    val low = Color(0xFF3D5A80)
    val lowDark = Color(0xFF8EB0D6)
    val target = Color(0xFF2F7A5C)
    val targetDark = Color(0xFF6FBA9C)

    val iob = low
    val iobWash = Color(0xFFEEF2F6)
    val iobWashDark = Color(0xFF182232)
    val cob = target
    val cobWash = Color(0xFFECF5F1)
    val cobWashDark = Color(0xFF14261F)
    // Soft paper washes — severity cue without a saturated banner.
    val alertWash = Color(0xFFF6F1F1)
    val alertWashDark = Color(0xFF24191B)

    val cgmLineLight = Color(0xFF2C333C)
    // Near-white stroke on dark paper — louder than pastel primary blues.
    val cgmLineDark = Color(0xFFF0F4F8)
    val mealAssist = Color(0xFF8A6418)
    /** Colorblind-safer meal-assist amber (distinct from high red and target green). */
    val prediction = mealAssist
    val predictionDark = Color(0xFFD4AE6A)
    val cobLine = Color(0xFF2A8F82)
    val cobLineDark = Color(0xFF5DB8A6)
    val iobLine = Color(0xFF3D5A80)
    val iobLineDark = Color(0xFF8AACC8)
    val rawCgm = Color(0xFF7A8490)
    val rawCgmDark = Color(0xFFAEB6BF)
    val calibratedCgm = cgmLineLight

    /** Alert severity washes — warning vs urgent, not decorative gradients. */
    val warn = Color(0xFF8F5E14)
    val warnDark = Color(0xFFD4A45A)
    val warnWash = Color(0xFFF5F1EA)
    val warnWashDark = Color(0xFF221C16)
    val urgent = high
    val urgentWash = alertWash
    val urgentWashDark = alertWashDark

    val trendFlat = Color(0xFF7A8490)
    val trendFlatDark = Color(0xFFA8B0BA)
    val trendSlowUp = Color(0xFFB8872E)
    val trendSlowUpDark = Color(0xFFD4A85A)
    val trendFastUp = high
    val trendDown = low
    val trendFastDown = Color(0xFF6B4F8A)
    val trendFastDownDark = Color(0xFF9A7FC0)

    fun trendColor(state: TrendEngine.TrendState, dark: Boolean = false): Color = when (state) {
        TrendEngine.TrendState.Flat, TrendEngine.TrendState.Unknown ->
            if (dark) trendFlatDark else trendFlat
        TrendEngine.TrendState.FortyFiveUp ->
            if (dark) trendSlowUpDark else trendSlowUp
        TrendEngine.TrendState.SingleUp, TrendEngine.TrendState.DoubleUp ->
            if (dark) highDark else trendFastUp
        TrendEngine.TrendState.FortyFiveDown, TrendEngine.TrendState.SingleDown ->
            if (dark) lowDark else trendDown
        TrendEngine.TrendState.DoubleDown ->
            if (dark) trendFastDownDark else trendFastDown
    }
}

internal val ClinicLightColorScheme = lightColorScheme(
    primary = AppTokens.low,
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = AppTokens.iobWash,
    onPrimaryContainer = Color(0xFF1A2F7A),
    inversePrimary = AppTokens.lowDark,
    secondary = AppTokens.textSecondaryLight,
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFEBEDF0),
    onSecondaryContainer = Color(0xFF2C2C2E),
    tertiary = AppTokens.target,
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = AppTokens.cobWash,
    onTertiaryContainer = Color(0xFF0F3D28),
    background = AppTokens.pageLight,
    onBackground = AppTokens.textPrimaryLight,
    surface = AppTokens.pageLight,
    onSurface = AppTokens.textPrimaryLight,
    surfaceVariant = Color(0xFFE6E8EC),
    onSurfaceVariant = AppTokens.textSecondaryLight,
    surfaceTint = AppTokens.low,
    inverseSurface = AppTokens.pageDark,
    inverseOnSurface = AppTokens.textPrimaryDark,
    error = AppTokens.high,
    onError = Color(0xFFFFFFFF),
    errorContainer = AppTokens.alertWash,
    onErrorContainer = Color(0xFF6B1216),
    outline = AppTokens.strokeLight,
    outlineVariant = AppTokens.strokeLight,
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFFFFFFFF),
    surfaceContainerLowest = AppTokens.cardLight,
    surfaceContainerLow = AppTokens.cardLight,
    surfaceContainer = AppTokens.cardLight,
    surfaceContainerHigh = Color(0xFFEEEFF2),
    surfaceContainerHighest = Color(0xFFE6E8EC),
    surfaceDim = Color(0xFFE6E8EC),
)

internal val ClinicDarkColorScheme = darkColorScheme(
    primary = AppTokens.lowDark,
    onPrimary = Color(0xFF0B1638),
    primaryContainer = AppTokens.iobWashDark,
    onPrimaryContainer = Color(0xFFD6DEFF),
    inversePrimary = AppTokens.low,
    secondary = AppTokens.textSecondaryDark,
    onSecondary = Color(0xFF0C1118),
    secondaryContainer = Color(0xFF243040),
    onSecondaryContainer = AppTokens.textPrimaryDark,
    tertiary = AppTokens.targetDark,
    onTertiary = Color(0xFF042016),
    tertiaryContainer = AppTokens.cobWashDark,
    onTertiaryContainer = Color(0xFFCDEFDE),
    background = AppTokens.pageDark,
    onBackground = AppTokens.textPrimaryDark,
    surface = AppTokens.pageDark,
    onSurface = AppTokens.textPrimaryDark,
    // Keep dark surfaces in the same blue-grey family (not neutral M3 grey).
    // Elevated steps: card → high → highest so sheets/popovers advance.
    surfaceVariant = Color(0xFF243040),
    onSurfaceVariant = AppTokens.textSecondaryDark,
    surfaceTint = AppTokens.lowDark,
    inverseSurface = AppTokens.pageLight,
    inverseOnSurface = AppTokens.textPrimaryLight,
    error = AppTokens.highDark,
    onError = Color(0xFF3A0A0C),
    errorContainer = AppTokens.alertWashDark,
    onErrorContainer = Color(0xFFFFDAD8),
    outline = AppTokens.strokeDark,
    outlineVariant = AppTokens.strokeDark,
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFF2E3642),
    surfaceContainerLowest = AppTokens.cardDark,
    surfaceContainerLow = AppTokens.cardDark,
    surfaceContainer = AppTokens.cardDark,
    surfaceContainerHigh = Color(0xFF222B38),
    surfaceContainerHighest = Color(0xFF2A3342),
    surfaceDim = AppTokens.pageDark,
)
