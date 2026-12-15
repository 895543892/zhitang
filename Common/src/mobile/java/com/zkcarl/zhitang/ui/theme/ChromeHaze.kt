package com.zkcarl.zhitang.ui.theme

import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.zkcarl.zhitang.ui.isAppInDarkTheme
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.blur.HazeBlurStyle
import dev.chrisbanes.haze.blur.hazeBlur
import dev.chrisbanes.haze.blur.materials.HazeMaterials
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.rememberHazeState

/**
 * Shared Haze capture for V3 scroll-under chrome (main Tab + per-screen TopBar).
 * Null outside a [ProvideChromeHaze] / when style is not V3.
 */
val LocalChromeHaze = staticCompositionLocalOf<HazeState?> { null }

/** Bottom inset so list content clears the overlay Tab bar (0 when not overlaying). */
val LocalMainChromeBottomInset = staticCompositionLocalOf { 0.dp }

/**
 * True while inside an [com.zkcarl.zhitang.ui.components.AppScaffold] that already folded
 * [LocalMainChromeBottomInset] into its content [androidx.compose.foundation.layout.PaddingValues].
 * Floating toolbars should skip a second navigation-bar pad in that case.
 */
val LocalAppScaffoldAppliedChromeBottom = staticCompositionLocalOf { false }

@Composable
fun ProvideChromeHaze(
    enabled: Boolean,
    bottomInset: Dp = 0.dp,
    content: @Composable () -> Unit,
) {
    if (!enabled) {
        CompositionLocalProvider(
            LocalChromeHaze provides null,
            LocalMainChromeBottomInset provides 0.dp,
            content = content,
        )
        return
    }
    val state = rememberHazeState()
    CompositionLocalProvider(
        LocalChromeHaze provides state,
        LocalMainChromeBottomInset provides bottomInset,
        content = content,
    )
}

@Composable
fun rememberV3ChromeBlurStyle(): HazeBlurStyle {
    val dark = isAppInDarkTheme()
    val base = HazeMaterials.ultraThin(
        containerColor = if (dark) AppTokensV3.bgDark else AppTokensV3.bgLight,
    )
    return remember(dark, base) {
        base.then {
            blurRadius(if (dark) 24.dp else 28.dp)
            noiseFactor(if (dark) 0.08f else 0.05f)
        }
    }
}

/** Mark the scrolling page that chrome should sample. No-op when haze is absent. */
fun Modifier.v3ChromeSource(): Modifier = composed {
    val state = LocalChromeHaze.current ?: return@composed this
    this.hazeSource(state = state)
}

/**
 * True backdrop blur for Tab / TopBar. Falls back to thin fake frost when Haze
 * state is missing (non-V3 or outside provider).
 */
fun Modifier.v3ChromeBlur(
    shape: Shape = RoundedCornerShape(0.dp),
): Modifier = composed {
    val state = LocalChromeHaze.current
    if (state == null) {
        return@composed this.v3GlassChrome(shape)
    }
    val dark = isAppInDarkTheme()
    val style = rememberV3ChromeBlurStyle()
    val sheen = if (dark) Color(0x48FFFFFF) else Color(0x88FFFFFF)
    val rim = if (dark) AppTokensV3.hairlineDark else AppTokensV3.hairlineLight
    this
        .hazeBlur(
            input = HazeInput.Backdrop(state),
            style = style,
        )
        .drawWithContent {
            drawContent()
            drawRect(
                brush = Brush.verticalGradient(
                    colorStops = arrayOf(
                        0f to sheen,
                        0.16f to Color.Transparent,
                        1f to Color.Transparent,
                    ),
                ),
            )
        }
        .border(width = 0.5.dp, color = rim, shape = shape)
}
