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
 * Design V2 — iOS-inspired Atelier.
 *
 * Language tracks Apple HIG: systemGroupedBackground field, secondary
 * grouped cells, ultra-thin materials on chrome, systemBlue accent.
 * Glucose band colours stay in [com.zkcarl.zhitang.GlucoseRangeColors]
 * — never paint hypo/hyper with brand blue.
 *
 * 1. Hierarchy from fill steps + type (not Material elevation mud).
 * 2. Inset grouped cards; floating chrome uses [GlassTokens] materials.
 * 3. Springs stay fluid ([ExpressiveMotion]); effects stay critically damped.
 */

enum class AppStyle { V1, V2 }

val LocalAppStyle = staticCompositionLocalOf { AppStyle.V2 }

val LocalAppStyleCurrent: AppStyle
    @Composable
    @ReadOnlyComposable
    get() = LocalAppStyle.current

// -----------------------------------------------------------------------------
// Palette — iOS system grouped + systemBlue (not Material purple / cream)
// -----------------------------------------------------------------------------

object AppTokensV2 {
    // Dark — systemBackground / secondarySystemGroupedBackground
    val bgDark = Color(0xFF000000)
    val surface1Dark = Color(0xFF1C1C1E)
    val surface2Dark = Color(0xFF2C2C2E)
    val overlayDark = Color(0xFF3A3A3C)
    val glassDark = Color(0x991C1C1E)
    val hairlineDark = Color(0x99545458) // separator
    val textPrimaryDark = Color(0xFFFFFFFF)
    val textSecondaryDark = Color(0x99EBEBF5) // secondaryLabel
    val textTertiaryDark = Color(0x4DEBEBF5) // tertiaryLabel
    val accentDark = Color(0xFF0A84FF) // systemBlue dark
    val onAccentDark = Color(0xFFFFFFFF)
    val accentWashDark = Color(0xFF0A2540)
    val accentFillLight = Color(0xFF007AFF) // systemBlue light

    // Light — systemGroupedBackground / secondarySystemGroupedBackground
    val bgLight = Color(0xFFF2F2F7)
    val surface1Light = Color(0xFFFFFFFF)
    val surface2Light = Color(0xFFE5E5EA)
    val overlayLight = Color(0xFFFFFFFF)
    val glassLight = Color(0xF2F9F9F9)
    val hairlineLight = Color(0x4A3C3C43) // separator
    val textPrimaryLight = Color(0xFF000000)
    val textSecondaryLight = Color(0x993C3C43)
    val textTertiaryLight = Color(0x4C3C3C43)
    val accentLight = Color(0xFF007AFF)
    val onAccentLight = Color(0xFFFFFFFF)
    val accentWashLight = Color(0xFFE5F1FF)

    // systemGreen — success chrome (not glucose digits)
    val luxTeal = Color(0xFF34C759)
    val luxTealDark = Color(0xFF30D158)
    val luxTealWash = Color(0xFFE8F8ED)
    val luxTealWashDark = Color(0xFF0C2A16)

    // Clinical status ≈ systemBlue / systemRed / systemGreen
    val statusLow = Color(0xFF007AFF)
    val statusLowDark = Color(0xFF0A84FF)
    val statusHigh = Color(0xFFFF3B30)
    val statusHighDark = Color(0xFFFF453A)
    val statusTarget = Color(0xFF34C759)
    val statusTargetDark = Color(0xFF30D158)

    val scrimSheet = Color(0x66000000)
    val scrimSheetLight = Color(0x33000000)
}

object StatusColorsV2 {
    val low: Color get() = AppTokensV2.statusLow
    val high: Color get() = AppTokensV2.statusHigh
    val target: Color get() = AppTokensV2.statusTarget
}

// -----------------------------------------------------------------------------
// ColorScheme — richer ladder so glass / paper can stack
// -----------------------------------------------------------------------------

object ColorSchemeV2 {
    val dark: ColorScheme = darkColorScheme(
        primary = AppTokensV2.accentDark,
        onPrimary = AppTokensV2.onAccentDark,
        primaryContainer = AppTokensV2.accentWashDark,
        onPrimaryContainer = AppTokensV2.accentDark,
        inversePrimary = AppTokensV2.accentFillLight,
        secondary = AppTokensV2.textSecondaryDark,
        onSecondary = AppTokensV2.bgDark,
        secondaryContainer = AppTokensV2.surface2Dark,
        onSecondaryContainer = AppTokensV2.textPrimaryDark,
        tertiary = AppTokensV2.luxTealDark,
        onTertiary = AppTokensV2.onAccentDark,
        tertiaryContainer = AppTokensV2.luxTealWashDark,
        onTertiaryContainer = AppTokensV2.luxTealDark,
        background = AppTokensV2.bgDark,
        onBackground = AppTokensV2.textPrimaryDark,
        surface = AppTokensV2.bgDark,
        onSurface = AppTokensV2.textPrimaryDark,
        surfaceVariant = AppTokensV2.surface2Dark,
        onSurfaceVariant = AppTokensV2.textSecondaryDark,
        surfaceTint = Color.Transparent,
        inverseSurface = AppTokensV2.textPrimaryDark,
        inverseOnSurface = AppTokensV2.bgDark,
        error = AppTokensV2.statusHighDark,
        onError = AppTokensV2.onAccentDark,
        errorContainer = Color(0xFF3A1C20),
        onErrorContainer = AppTokensV2.statusHighDark,
        outline = AppTokensV2.hairlineDark,
        outlineVariant = Color(0x33FFFFFF),
        scrim = Color(0xFF000000),
        surfaceBright = AppTokensV2.overlayDark,
        surfaceDim = AppTokensV2.bgDark,
        surfaceContainerLowest = AppTokensV2.surface1Dark,
        surfaceContainerLow = AppTokensV2.surface1Dark,
        surfaceContainer = AppTokensV2.surface2Dark,
        surfaceContainerHigh = AppTokensV2.overlayDark,
        surfaceContainerHighest = Color(0xFF48484A),
    )

    val light: ColorScheme = lightColorScheme(
        primary = AppTokensV2.accentFillLight,
        onPrimary = AppTokensV2.onAccentLight,
        primaryContainer = AppTokensV2.accentWashLight,
        onPrimaryContainer = AppTokensV2.accentLight,
        inversePrimary = AppTokensV2.accentDark,
        secondary = AppTokensV2.textSecondaryLight,
        onSecondary = AppTokensV2.bgLight,
        secondaryContainer = AppTokensV2.surface2Light,
        onSecondaryContainer = AppTokensV2.textPrimaryLight,
        tertiary = AppTokensV2.luxTeal,
        onTertiary = Color(0xFFFFFFFF),
        tertiaryContainer = AppTokensV2.luxTealWash,
        onTertiaryContainer = Color(0xFF0A3D32),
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
        errorContainer = Color(0xFFFFEBEA),
        onErrorContainer = Color(0xFF5C1A1E),
        outline = AppTokensV2.hairlineLight,
        outlineVariant = Color(0x293C3C43),
        scrim = Color(0xFF000000),
        surfaceBright = AppTokensV2.surface1Light,
        surfaceDim = AppTokensV2.surface2Light,
        surfaceContainerLowest = AppTokensV2.overlayLight,
        surfaceContainerLow = AppTokensV2.surface1Light,
        surfaceContainer = AppTokensV2.surface1Light,
        surfaceContainerHigh = AppTokensV2.surface2Light,
        surfaceContainerHighest = Color(0xFFD1D1D6),
    )

    fun scheme(darkTheme: Boolean): ColorScheme = if (darkTheme) dark else light
}

// -----------------------------------------------------------------------------
// Typography — larger hero, tighter display tracking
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

private val InterDisplayV2 = interV2(36f)
private val InterTextV2 = interV2(18f)

object TypographyV2 {
    /** Home glucose — Health-style vitals figure (SF Rounded / Display feel). */
    val heroGlucose: TextStyle = TextStyle(
        fontFamily = InterDisplayV2,
        fontWeight = FontWeight.SemiBold,
        fontSize = 64.sp,
        lineHeight = (64f * 1.05f).sp,
        letterSpacing = (-0.8).sp,
        fontFeatureSettings = TabularFiguresV2,
    )

    /** Large Title ≈ 34pt Bold. */
    val display: TextStyle = TextStyle(
        fontFamily = InterDisplayV2,
        fontWeight = FontWeight.Bold,
        fontSize = 34.sp,
        lineHeight = (34f * 1.12f).sp,
        letterSpacing = 0.4.sp,
        fontFeatureSettings = TabularFiguresV2,
    )

    val title: TextStyle = TextStyle(
        fontFamily = AppUiFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 17.sp,
        lineHeight = (17f * 1.29f).sp,
        letterSpacing = (-0.4).sp,
    )

    val body: TextStyle = TextStyle(
        fontFamily = AppUiFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 17.sp,
        lineHeight = (17f * 1.29f).sp,
        letterSpacing = (-0.4).sp,
    )

    val caption: TextStyle = TextStyle(
        fontFamily = InterTextV2,
        fontWeight = FontWeight.Normal,
        fontSize = 13.sp,
        lineHeight = (13f * 1.38f).sp,
        letterSpacing = (-0.08).sp,
        fontFeatureSettings = TabularFiguresV2,
    )

    val material: Typography = Typography(
        displayLarge = heroGlucose,
        displayMedium = display,
        displaySmall = display.copy(fontSize = 28.sp, lineHeight = (28f * 1.14f).sp, fontWeight = FontWeight.Bold),
        headlineLarge = title.copy(fontSize = 22.sp, lineHeight = (22f * 1.27f).sp, fontWeight = FontWeight.Bold),
        headlineMedium = title.copy(fontSize = 20.sp, fontWeight = FontWeight.SemiBold),
        headlineSmall = title,
        titleLarge = title.copy(fontSize = 20.sp, fontWeight = FontWeight.SemiBold),
        titleMedium = title,
        titleSmall = body.copy(fontWeight = FontWeight.SemiBold, fontSize = 15.sp, lineHeight = (15f * 1.33f).sp),
        bodyLarge = body,
        bodyMedium = body.copy(fontSize = 15.sp, lineHeight = (15f * 1.33f).sp),
        bodySmall = caption,
        labelLarge = body.copy(fontWeight = FontWeight.SemiBold, fontSize = 15.sp),
        labelMedium = caption.copy(fontWeight = FontWeight.Medium),
        labelSmall = caption.copy(fontSize = 11.sp, lineHeight = 13.sp),
    )
}

// -----------------------------------------------------------------------------
// Shapes — iOS continuous-ish radii (inset group ~10–12, sheet ~28)
// -----------------------------------------------------------------------------

object ShapesV2 {
    val control = 10.dp
    val card = 12.dp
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

object SpaceV2 {
    val xs = 4.dp
    val sm = 8.dp
    /** iOS standard margin. */
    val gutter = 16.dp
    val section = 32.dp

    val page = gutter
    val row = sm
    val tile = sm
}

object ElevationV2 {
    val none: Dp = 0.dp
    /** iOS prefers fill hierarchy over Material shadows. */
    val card: Dp = 0.dp
    val sheet: Dp = 0.dp
}

object MotionV2 {
    val enterMs = 320
    val layoutMs = 350
    val pressMs = 80
    val heroDigitMs = 400
    val chartCrossfadeMs = 300

    val easing = FastOutSlowInEasing

    fun <T> enter() = tween<T>(durationMillis = enterMs, easing = easing)
    fun <T> layout() = tween<T>(durationMillis = layoutMs, easing = easing)
    fun <T> press() = tween<T>(durationMillis = pressMs, easing = easing)
    fun <T> heroDigit() = tween<T>(durationMillis = heroDigitMs, easing = easing)
    fun <T> chartCrossfade() = tween<T>(durationMillis = chartCrossfadeMs, easing = easing)
}

object ChartV2 {
    val lineWidth = 2.dp
    val gridAlpha = 0.06f
    val fillTopAlpha = 0.14f
    val fillBottomAlpha = 0f
    val tooltipRadius = 12.dp
}

/**
 * Active theme resolver. V1 is retired into the same Atelier tokens so
 * leftover `AppStyle.V1` call sites still look premium.
 */
object DesignV2 {
    fun colorScheme(darkTheme: Boolean, style: AppStyle = AppStyle.V2): ColorScheme =
        ColorSchemeV2.scheme(darkTheme)

    fun typography(style: AppStyle = AppStyle.V2): Typography = TypographyV2.material

    fun shapes(style: AppStyle = AppStyle.V2): Shapes = ShapesV2.material
}
