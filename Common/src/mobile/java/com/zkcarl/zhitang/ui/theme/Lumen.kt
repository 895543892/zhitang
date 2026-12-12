package com.zkcarl.zhitang.ui.theme

import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import com.zkcarl.zhitang.ui.isAppInDarkTheme

/**
 * iOS inset grouped cell — secondarySystemGroupedBackground fill.
 * Optional [glow] draws a 2pt clinical leading indicator (Health-style), not a neon bloom.
 */
object LumenTokens {
    data class Recipe(
        val fill: Color,
        val rim: Color,
    )

    @Composable
    @ReadOnlyComposable
    fun recipe(dark: Boolean = isAppInDarkTheme()): Recipe =
        if (dark) {
            Recipe(
                fill = Color(0xFF1C1C1E),
                rim = Color(0x33545458),
            )
        } else {
            Recipe(
                fill = Color(0xFFFFFFFF),
                rim = Color(0x143C3C43),
            )
        }

    @Composable
    @ReadOnlyComposable
    fun paperFill(dark: Boolean = isAppInDarkTheme()): Color = recipe(dark).fill
}

fun Modifier.lumenPaper(
    shape: Shape = RoundedCornerShape(AppRadii.card),
    glow: Color = Color.Transparent,
): Modifier = composed {
    val tones = LumenTokens.recipe()
    this
        .clip(shape)
        .drawBehind {
            drawRect(tones.fill)
            if (glow.alpha > 0.01f) {
                // iOS list / Health: thin leading status bar, not a wide wash.
                drawRect(
                    color = glow.copy(alpha = 0.95f),
                    size = Size(2.5.dp.toPx(), size.height),
                )
            }
        }
        .border(width = 0.5.dp, color = tones.rim, shape = shape)
}

/** Inset grouped well for metric tiles. */
@Composable
@ReadOnlyComposable
fun lumenWellColor(): Color = LumenTokens.paperFill()
