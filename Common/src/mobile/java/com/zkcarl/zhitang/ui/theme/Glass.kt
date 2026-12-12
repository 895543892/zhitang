package com.zkcarl.zhitang.ui.theme

import android.os.Build
import android.view.View
import android.view.Window
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogWindowProvider
import com.zkcarl.zhitang.ui.isAppInDarkTheme

/**
 * iOS-style materials — ultraThinMaterial for tab bar / sheets / menus.
 * Blur when API ≥ 31; otherwise a frosted translucent fill.
 */
object GlassTokens {
    data class Recipe(
        val fill: Color,
        val sheenTop: Color,
        val sheenMid: Color,
        val sheenBottom: Color,
        val rim: Color,
        val rimInner: Color,
        val blurRadiusPx: Int,
        val dimAmount: Float,
    )

    @Composable
    @ReadOnlyComposable
    fun recipe(dark: Boolean = isAppInDarkTheme()): Recipe =
        if (dark) {
            Recipe(
                // systemChromeMaterial dark-ish
                fill = Color(0xCC1C1C1E),
                sheenTop = Color(0x22FFFFFF),
                sheenMid = Color(0x00FFFFFF),
                sheenBottom = Color(0x00FFFFFF),
                rim = Color(0x33545458),
                rimInner = Color(0x14FFFFFF),
                blurRadiusPx = 48,
                dimAmount = 0.45f,
            )
        } else {
            Recipe(
                fill = Color(0xF2F9F9F9),
                sheenTop = Color(0x66FFFFFF),
                sheenMid = Color(0x00FFFFFF),
                sheenBottom = Color(0x00FFFFFF),
                rim = Color(0x293C3C43),
                rimInner = Color(0x14FFFFFF),
                blurRadiusPx = 56,
                dimAmount = 0.28f,
            )
        }
}

fun Modifier.glassPanel(
    shape: Shape = RoundedCornerShape(AppRadii.sheet),
    recipe: GlassTokens.Recipe? = null,
): Modifier = composed {
    val tones = recipe ?: GlassTokens.recipe()
    this
        .clip(shape)
        .background(tones.fill, shape)
        .drawWithContent {
            drawContent()
            drawRect(
                brush = Brush.verticalGradient(
                    colorStops = arrayOf(
                        0f to tones.sheenTop,
                        0.35f to tones.sheenMid,
                        1f to tones.sheenBottom,
                    ),
                ),
            )
        }
        .border(width = 0.5.dp, color = tones.rim, shape = shape)
}

/**
 * Page field = systemGroupedBackground. Flat on purpose — iOS does not paint
 * decorative light pools behind grouped lists.
 */
fun Modifier.atelierAtmosphere(
    dark: Boolean? = null,
): Modifier = composed {
    val isDark = dark ?: isAppInDarkTheme()
    val field = if (isDark) AppTokensV2.bgDark else AppTokensV2.bgLight
    drawBehind { drawRect(field) }
}

@Composable
fun GlassSurface(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(AppRadii.sheet),
    content: @Composable BoxScope.() -> Unit,
) {
    Box(
        modifier = modifier.glassPanel(shape = shape),
        content = content,
    )
}

@Composable
@ReadOnlyComposable
fun glassContainerColor(): Color = GlassTokens.recipe().fill

@Composable
@ReadOnlyComposable
fun glassScrimColor(): Color =
    if (isAppInDarkTheme()) Color(0x99000000) else Color(0x33000000)

@Composable
fun rememberDialogGlassBlur(enabled: Boolean = true) {
    val view = LocalView.current
    val recipe = GlassTokens.recipe()
    DisposableEffect(enabled, recipe.blurRadiusPx, view) {
        if (!enabled || Build.VERSION.SDK_INT < Build.VERSION_CODES.S) {
            return@DisposableEffect onDispose { }
        }
        val window = findDialogWindow(view) ?: return@DisposableEffect onDispose { }
        try {
            window.setBackgroundBlurRadius(recipe.blurRadiusPx)
            window.setDimAmount(recipe.dimAmount)
        } catch (_: Throwable) {
        }
        onDispose {
            try {
                window.setBackgroundBlurRadius(0)
            } catch (_: Throwable) {
            }
        }
    }
}

private fun findDialogWindow(view: View): Window? {
    var current: Any? = view.parent
    while (current != null) {
        when (current) {
            is DialogWindowProvider -> return current.window
            is View -> current = current.parent
            else -> break
        }
    }
    return null
}
