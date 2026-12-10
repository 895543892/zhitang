@file:OptIn(androidx.compose.ui.text.ExperimentalTextApi::class)

package com.zkcarl.zhitang.ui.theme

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zkcarl.zhitang.R

/**
 * Design V2 — cool neutral chrome + interactive blue accent.
 *
 * Large areas stay near-gray (3–5% blue cast). Only interactive chrome is blue.
 * Glucose band colors live in [com.zkcarl.zhitang.GlucoseRangeColors] — independent
 * presets; brand blue must never paint hypo/hyper digits.
 *
 * Structure rules:
 * 1. Level by type scale, not bold/color blocks.
 * 2. Group by surface steps + section space, not card strokes.
 * 3. No gradient chrome, blur glass, glow, or colored shadows.
 *    Only chart fill may use an 8%→0 vertical fade under the glucose line.
 */

enum class AppStyle { V1, V2 }

val LocalAppStyle = staticCompositionLocalOf { AppStyle.V2 }

val LocalAppStyleCurrent: AppStyle
    @Composable
    @ReadOnlyComposable
    get() = LocalAppStyle.current

// -----------------------------------------------------------------------------
// Raw palette (agent must not retune these hex values)
// -----------------------------------------------------------------------------

object AppTokensV2 {
    // Dark (default) — cool neutrals; accent only on interaction
    val bgDark = Color(0xFF0B0D11)
    val surface1Dark = Color(0xFF12151B)
    val surface2Dark = Color(0xFF1A1E26)
    val overlayDark = Color(0xFF232833)
    val hairlineDark = Color(0x14FFFFFF)
    val textPrimaryDark = Color(0xFFF2F4F7)
    val textSecondaryDark = Color(0xFF9AA1AC)
    val textTertiaryDark = Color(0xFF6E7582)
    /** Interactive blue on dark. */
    val accentDark = Color(0xFF5B8CFF)
    val onAccentDark = Color(0xFF0A1226)
    /** Selected / chip wash — low-sat blue over surface-2. */
    val accentWashDark = Color(0xFF1A2438)

    // Light (day) — gray page, white cards, black type; blue only interactive
    val bgLight = Color(0xFFF6F7F9)
    val surface1Light = Color(0xFFFFFFFF)
    val surface2Light = Color(0xFFECF0F6)
    val overlayLight = Color(0xFFFFFFFF)
    val hairlineLight = Color(0x14000000)
    val textPrimaryLight = Color(0xFF14171C)
    val textSecondaryLight = Color(0xFF5A6068)
    val textTertiaryLight = Color(0xFF8A9099)
    /** Text / icon accent. */
    val accentLight = Color(0xFF1E4FBF)
    /** Filled-button accent (+ white label). */
    val accentFillLight = Color(0xFF2A5FD9)
    val onAccentLight = Color(0xFFFFFFFF)
    /** Selected / chip wash. */
    val accentWashLight = Color(0xFFE8EFFC)

    // Chrome helpers that still need a status tint (not glucose digits — those
    // come from GlucoseRangeColors presets). Light = MUTED pressed; dark = lifted.
    val statusLow = Color(0xFF3E63DD)
    val statusLowDark = Color(0xFF6B86E8)
    val statusHigh = Color(0xFFE5484D)
    val statusHighDark = Color(0xFFE06B6E)
    val statusTarget = Color(0xFF30A46C)
    val statusTargetDark = Color(0xFF4EBA85)

    val scrimSheet = Color(0x14000000)
}

/** Glucose / alert hues. Do not paint navigation or cards with these. */
object StatusColorsV2 {
    val low: Color get() = AppTokensV2.statusLow
    val high: Color get() = AppTokensV2.statusHigh
    val target: Color get() = AppTokensV2.statusTarget
}

// -----------------------------------------------------------------------------
// ColorSchemeV2 — real surface steps (fixes five slots sharing one card color)
// -----------------------------------------------------------------------------

object ColorSchemeV2 {
    /**
     * M3 surface ladder (dark):
     * Lowest/Low = surface-1, Container(Base) = bg, High = surface-2, Highest = overlay.
     */
    val dark: ColorScheme = darkColorScheme(
        primary = AppTokensV2.accentDark,
        onPrimary = AppTokensV2.onAccentDark,
        primaryContainer = AppTokensV2.accentWashDark,
        onPrimaryContainer = AppTokensV2.accentDark,
        inversePrimary = AppTokensV2.accentFillLight,
        secondary = AppTokensV2.textSecondaryDark,
        onSecondary = AppTokensV2.bgDark,
        secondaryContainer = AppTokensV2.accentWashDark,
        onSecondaryContainer = AppTokensV2.textPrimaryDark,
        tertiary = AppTokensV2.textTertiaryDark,
        onTertiary = AppTokensV2.bgDark,
        tertiaryContainer = AppTokensV2.surface2Dark,
        onTertiaryContainer = AppTokensV2.textSecondaryDark,
        background = AppTokensV2.bgDark,
        onBackground = AppTokensV2.textPrimaryDark,
        surface = AppTokensV2.bgDark,
        onSurface = AppTokensV2.textPrimaryDark,
        surfaceVariant = AppTokensV2.surface2Dark,
        onSurfaceVariant = AppTokensV2.textSecondaryDark,
        surfaceTint = Color.Transparent,
        inverseSurface = AppTokensV2.textPrimaryDark,
        inverseOnSurface = AppTokensV2.bgDark,
        error = AppTokensV2.statusHigh,
        onError = AppTokensV2.onAccentDark,
        errorContainer = Color(0xFF3A2224),
        onErrorContainer = AppTokensV2.statusHigh,
        outline = AppTokensV2.hairlineDark,
        outlineVariant = AppTokensV2.hairlineDark,
        scrim = Color(0xFF000000),
        surfaceBright = AppTokensV2.overlayDark,
        surfaceDim = AppTokensV2.bgDark,
        surfaceContainerLowest = AppTokensV2.surface1Dark,
        surfaceContainerLow = AppTokensV2.surface1Dark,
        surfaceContainer = AppTokensV2.bgDark,
        surfaceContainerHigh = AppTokensV2.surface2Dark,
        surfaceContainerHighest = AppTokensV2.overlayDark,
    )

    val light: ColorScheme = lightColorScheme(
        // Filled controls use fill blue; ink blue sits on wash via onPrimaryContainer.
        primary = AppTokensV2.accentFillLight,
        onPrimary = AppTokensV2.onAccentLight,
        primaryContainer = AppTokensV2.accentWashLight,
        onPrimaryContainer = AppTokensV2.accentLight,
        inversePrimary = AppTokensV2.accentDark,
        secondary = AppTokensV2.textSecondaryLight,
        onSecondary = AppTokensV2.bgLight,
        secondaryContainer = AppTokensV2.accentWashLight,
        onSecondaryContainer = AppTokensV2.textPrimaryLight,
        tertiary = AppTokensV2.textTertiaryLight,
        onTertiary = AppTokensV2.bgLight,
        tertiaryContainer = AppTokensV2.surface2Light,
        onTertiaryContainer = AppTokensV2.accentLight,
        background = AppTokensV2.bgLight,
        onBackground = AppTokensV2.textPrimaryLight,
        surface = AppTokensV2.bgLight,
        onSurface = AppTokensV2.textPrimaryLight,
        surfaceVariant = AppTokensV2.surface2Light,
        onSurfaceVariant = AppTokensV2.textSecondaryLight,
        surfaceTint = Color.Transparent,
        inverseSurface = AppTokensV2.textPrimaryLight,
        inverseOnSurface = AppTokensV2.bgLight,
        error = AppTokensV2.statusHigh,
        onError = Color(0xFFFFFFFF),
        errorContainer = Color(0xFFF6EEEE),
        onErrorContainer = Color(0xFF5C2A2C),
        outline = AppTokensV2.hairlineLight,
        outlineVariant = AppTokensV2.hairlineLight,
        scrim = Color(0xFF000000),
        surfaceBright = AppTokensV2.surface1Light,
        surfaceDim = AppTokensV2.surface2Light,
        surfaceContainerLowest = AppTokensV2.surface1Light,
        surfaceContainerLow = AppTokensV2.surface1Light,
        surfaceContainer = AppTokensV2.bgLight,
        surfaceContainerHigh = AppTokensV2.surface2Light,
        surfaceContainerHighest = AppTokensV2.overlayLight,
    )

    fun scheme(darkTheme: Boolean): ColorScheme = if (darkTheme) dark else light
}

// -----------------------------------------------------------------------------
// TypographyV2 — large jumps; Chinese titles Medium only
// -----------------------------------------------------------------------------

private const val TabularFiguresV2 = "tnum, lnum"

private val InterWeightsV2 = intArrayOf(100, 200, 300, 400, 500, 600, 700)

private fun interV2(opsz: Float): FontFamily = try {
    FontFamily(
        InterWeightsV2.map { w ->
            Font(
                R.font.inter_var,
                weight = FontWeight(w),
                variationSettings = FontVariation.Settings(
                    FontVariation.weight(w),
                    FontVariation.Setting("opsz", opsz),
                ),
            )
        },
    )
} catch (th: Throwable) {
    android.util.Log.w("DesignV2", "Inter variable fallback", th)
    FontFamily(Font(R.font.inter_var))
}

private val InterDisplayV2 = interV2(32f)
private val InterTextV2 = interV2(18f)

object TypographyV2 {
    /** Only the home glucose hero may use this size. */
    val heroGlucose: TextStyle = TextStyle(
        fontFamily = InterDisplayV2,
        fontWeight = FontWeight.SemiBold,
        fontSize = 60.sp,
        lineHeight = (60f * 1.1f).sp,
        letterSpacing = (-1.2).sp, // ≈ -2% of 60sp
        fontFeatureSettings = TabularFiguresV2,
    )

    val display: TextStyle = TextStyle(
        fontFamily = InterDisplayV2,
        fontWeight = FontWeight.Medium,
        fontSize = 34.sp,
        lineHeight = (34f * 1.15f).sp,
        letterSpacing = (-0.4).sp,
        fontFeatureSettings = TabularFiguresV2,
    )

    val title: TextStyle = TextStyle(
        fontFamily = AppUiFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 20.sp,
        lineHeight = (20f * 1.25f).sp,
        letterSpacing = 0.sp,
    )

    val body: TextStyle = TextStyle(
        fontFamily = AppUiFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = (15f * 1.45f).sp,
        letterSpacing = 0.sp,
    )

    /** English-only captions: all caps + tracking. Do not uppercase CJK. */
    val caption: TextStyle = TextStyle(
        fontFamily = InterTextV2,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = (12f * 1.35f).sp,
        letterSpacing = (12f * 0.04f).sp,
        fontFeatureSettings = TabularFiguresV2,
    )

    val material: Typography = Typography(
        displayLarge = heroGlucose,
        displayMedium = display,
        displaySmall = display.copy(fontSize = 28.sp, lineHeight = (28f * 1.15f).sp),
        headlineLarge = title.copy(fontSize = 22.sp, lineHeight = (22f * 1.25f).sp),
        headlineMedium = title,
        headlineSmall = title.copy(fontSize = 18.sp, lineHeight = (18f * 1.25f).sp),
        titleLarge = title,
        titleMedium = body.copy(fontWeight = FontWeight.Medium, fontSize = 15.sp),
        titleSmall = body.copy(fontWeight = FontWeight.Medium, fontSize = 14.sp, lineHeight = (14f * 1.35f).sp),
        bodyLarge = body.copy(fontSize = 16.sp, lineHeight = (16f * 1.45f).sp),
        bodyMedium = body,
        bodySmall = caption.copy(letterSpacing = 0.sp, fontFamily = AppUiFontFamily, fontWeight = FontWeight.Normal),
        labelLarge = body.copy(fontWeight = FontWeight.Medium, fontSize = 14.sp),
        labelMedium = caption.copy(letterSpacing = (12f * 0.02f).sp),
        labelSmall = caption,
    )
}

// -----------------------------------------------------------------------------
// ShapesV2 — only three radii
// -----------------------------------------------------------------------------

object ShapesV2 {
    val control = 10.dp
    val card = 16.dp
    val sheet = 28.dp

    val controlShape = RoundedCornerShape(control)
    val cardShape = RoundedCornerShape(card)
    val sheetShape = RoundedCornerShape(sheet)

    val material: Shapes = Shapes(
        extraSmall = controlShape,
        small = controlShape,
        medium = cardShape,
        large = cardShape,
        extraLarge = sheetShape,
    )
}

// -----------------------------------------------------------------------------
// SpaceV2 — only four steps
// -----------------------------------------------------------------------------

object SpaceV2 {
    val xs = 4.dp
    val sm = 8.dp
    /** Page / group gutter. */
    val gutter = 20.dp
    /** Section break between groups. */
    val section = 32.dp

    val page = gutter
    val row = sm
    val tile = sm
}

object ElevationV2 {
    val none: Dp = 0.dp
    val card: Dp = 0.dp
    /** Sheets: 8dp lift with [AppTokensV2.scrimSheet] ambient (wired in phase 2+). */
    val sheet: Dp = 8.dp
}

// -----------------------------------------------------------------------------
// MotionV2
// -----------------------------------------------------------------------------

object MotionV2 {
    val enterMs = 200
    val layoutMs = 260
    val pressMs = 60
    val heroDigitMs = 400
    val chartCrossfadeMs = 260

    val easing = FastOutSlowInEasing

    fun <T> enter() = tween<T>(durationMillis = enterMs, easing = easing)
    fun <T> layout() = tween<T>(durationMillis = layoutMs, easing = easing)
    fun <T> press() = tween<T>(durationMillis = pressMs, easing = easing)
    fun <T> heroDigit() = tween<T>(durationMillis = heroDigitMs, easing = easing)
    fun <T> chartCrossfade() = tween<T>(durationMillis = chartCrossfadeMs, easing = easing)
}

/** Chart chrome tokens for phase 3 (defined early so pages share one source). */
object ChartV2 {
    val lineWidth = 1.5.dp
    val gridAlpha = 0.08f
    val fillTopAlpha = 0.08f
    val fillBottomAlpha = 0f
    /** Chart tooltip only — the sole intentional exception to the 10/16/28 radius set. */
    val tooltipRadius = 12.dp
}

/** Resolve which Material tokens the active [LocalAppStyle] should feed. */
object DesignV2 {
    fun colorScheme(darkTheme: Boolean, style: AppStyle = AppStyle.V2): ColorScheme = when (style) {
        AppStyle.V2 -> ColorSchemeV2.scheme(darkTheme)
        AppStyle.V1 -> if (darkTheme) ClinicDarkColorScheme else ClinicLightColorScheme
    }

    fun typography(style: AppStyle = AppStyle.V2): Typography = when (style) {
        AppStyle.V2 -> TypographyV2.material
        AppStyle.V1 -> AppTypography
    }

    fun shapes(style: AppStyle = AppStyle.V2): Shapes = when (style) {
        AppStyle.V2 -> ShapesV2.material
        AppStyle.V1 -> AppShapes
    }
}
