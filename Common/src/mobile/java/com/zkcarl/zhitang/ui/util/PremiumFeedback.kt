package com.zkcarl.zhitang.ui.util

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Shared enter/exit for sheets, popovers, and content swaps — short fade + tiny scale,
 * no bounce. Replaces raw Material tweens that feel abrupt or theatrical.
 */
object PremiumTransitions {
    fun fadeScaleIn() = fadeIn(ExpressiveMotion.defaultEffects()) +
        scaleIn(
            animationSpec = ExpressiveMotion.defaultSpatial(),
            initialScale = 0.98f,
        )

    fun fadeScaleOut() = fadeOut(ExpressiveMotion.fastEffects()) +
        scaleOut(
            animationSpec = ExpressiveMotion.fastSpatial(),
            targetScale = 0.98f,
        )

    fun pageFadeIn() = fadeIn(animationSpec = tween(240))
    fun pageFadeOut() = fadeOut(animationSpec = tween(180))
}

/**
 * Soft press: 2% settle, critically damped — tactile without rubber-band toys.
 */
fun Modifier.softPress(
    enabled: Boolean = true,
    interactionSource: MutableInteractionSource? = null,
): Modifier = composed {
    if (!enabled) return@composed this
    val source = interactionSource ?: remember { MutableInteractionSource() }
    val pressed by source.collectIsPressedAsState()
    val scale = remember { Animatable(1f) }
    LaunchedEffect(pressed) {
        scale.animateTo(
            targetValue = if (pressed) 0.98f else 1f,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioNoBouncy,
                stiffness = 1400f,
            ),
        )
    }
    graphicsLayer {
        scaleX = scale.value
        scaleY = scale.value
    }
}

/** Quiet indeterminate loader — thin stroke, muted ink, no loud primary wash. */
@Composable
fun QuietProgressIndicator(
    modifier: Modifier = Modifier,
    strokeWidth: Dp = 2.dp,
) {
    CircularProgressIndicator(
        modifier = modifier,
        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.55f),
        trackColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.06f),
        strokeWidth = strokeWidth,
        strokeCap = StrokeCap.Round,
    )
}
