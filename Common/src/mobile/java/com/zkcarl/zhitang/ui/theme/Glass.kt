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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogWindowProvider
import com.zkcarl.zhitang.ui.isAppInDarkTheme

/**
 * Atelier glass — floating overlays only (sheets, 落版, FAB menus, nav chrome).
 * Fill stays translucent so blur / sheen / rim actually read on device.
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
                fill = Color(0x99101822),
                sheenTop = Color(0x99FFFFFF),
                sheenMid = Color(0x28A8C4FF),
                sheenBottom = Color(0x00FFFFFF),
                rim = Color(0xA6FFFFFF),
                rimInner = Color(0x55FFFFFF),
                blurRadiusPx = 72,
                dimAmount = 0.58f,
            )
        } else {
            Recipe(
                fill = Color(0xB3F4F7FC),
                sheenTop = Color(0xE6FFFFFF),
                sheenMid = Color(0x66D6E4FF),
                sheenBottom = Color(0x33FFFFFF),
                rim = Color(0xFFFFFFFF),
                rimInner = Color(0x88FFFFFF),
                blurRadiusPx = 80,
                dimAmount = 0.40f,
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
                        0.22f to tones.sheenMid,
                        0.55f to tones.sheenBottom,
                        1f to Color.Transparent,
                    ),
                ),
            )
        }
        .border(width = 1.5.dp, color = tones.rim, shape = shape)
        .border(width = 0.5.dp, color = tones.rimInner, shape = shape)
}

/**
 * Page atmosphere: soft sapphire wash so flat ink/stone backgrounds stop reading as
 * a blank Material canvas. Safe on any full-bleed root (Scaffold / dashboard).
 */
fun Modifier.atelierAtmosphere(
    dark: Boolean? = null,
): Modifier = composed {
    val isDark = dark ?: isAppInDarkTheme()
    val top = if (isDark) Color(0xFF152038) else Color(0xFFD6E4FF)
    val mid = if (isDark) AppTokensV2.bgDark else AppTokensV2.bgLight
    val accent = if (isDark) Color(0x331A4DE0) else Color(0x221A4DE0)
    drawBehind {
        drawRect(
            brush = Brush.verticalGradient(
                colorStops = arrayOf(
                    0f to top.copy(alpha = if (isDark) 0.55f else 0.70f),
                    0.42f to mid,
                    1f to mid,
                ),
            ),
        )
        drawRect(
            brush = Brush.radialGradient(
                colors = listOf(accent, Color.Transparent),
                center = Offset(size.width * 0.82f, size.height * 0.08f),
                radius = size.minDimension * 0.95f,
            ),
        )
    }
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
    if (isAppInDarkTheme()) Color(0x99000000) else Color(0x590A1220)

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
