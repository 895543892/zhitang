package com.zkcarl.zhitang.ui.util

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.zkcarl.zhitang.ui.theme.AppRadii
import com.zkcarl.zhitang.ui.theme.GlassSurface
import com.zkcarl.zhitang.ui.theme.MotionV3
import com.zkcarl.zhitang.ui.theme.isAppStyleV3
import com.zkcarl.zhitang.ui.theme.rememberDialogGlassBlur
import kotlinx.coroutines.delay

/**
 * Shared enter/exit for sheets, popovers, and content swaps.
 * Spatial may overshoot; alpha stays critically damped.
 */
object PremiumTransitions {
    fun fadeScaleIn() = fadeIn(ExpressiveMotion.defaultEffects()) +
        scaleIn(
            animationSpec = ExpressiveMotion.defaultSpatial(),
            initialScale = 0.92f,
        )

    fun fadeScaleOut() = fadeOut(ExpressiveMotion.fastEffects()) +
        scaleOut(
            animationSpec = ExpressiveMotion.fastSpatial(),
            targetScale = 0.96f,
        )

    /** Sheet / dialog: rise with overshoot + paper squeeze. */
    fun paperSheetIn() = fadeIn(ExpressiveMotion.defaultEffects()) +
        slideInVertically(ExpressiveMotion.defaultSpatial()) { it / 8 } +
        scaleIn(
            animationSpec = ExpressiveMotion.defaultSpatial(),
            initialScale = 0.94f,
        )

    fun pageFadeIn() = fadeIn(animationSpec = tween(240))
    fun pageFadeOut() = fadeOut(animationSpec = tween(180))

    /** V3 page enter: short fade + 0.97→1 spring. Mute with [prefersReducedMotion]. */
    fun pageEnterV3() = fadeIn(animationSpec = tween(320)) +
        scaleIn(animationSpec = MotionV3.spatial(), initialScale = 0.97f)

    fun pageExitV3() = fadeOut(animationSpec = tween(220)) +
        scaleOut(animationSpec = MotionV3.press(), targetScale = 0.97f)

    fun pageMuted() = fadeIn(animationSpec = tween(0))
    fun pageMutedOut() = fadeOut(animationSpec = tween(0))
}

/**
 * Soft press with a touch of overshoot on release — tactile paper.
 * V3 uses [MotionV3.pressScale] (0.96). Mute when [prefersReducedMotion].
 */
fun Modifier.softPress(
    enabled: Boolean = true,
    interactionSource: MutableInteractionSource? = null,
): Modifier = composed {
    if (!enabled || prefersReducedMotion()) return@composed this
    val source = interactionSource ?: remember { MutableInteractionSource() }
    val pressed by source.collectIsPressedAsState()
    val v3 = isAppStyleV3()
    val scale = remember { Animatable(1f) }
    LaunchedEffect(pressed, v3) {
        if (pressed) {
            scale.animateTo(
                if (v3) MotionV3.pressScale else 0.97f,
                if (v3) MotionV3.press() else ExpressiveMotion.fastSpatial(),
            )
        } else {
            scale.animateTo(
                1f,
                if (v3) MotionV3.playful() else ExpressiveMotion.playfulSpatial(),
            )
        }
    }
    graphicsLayer {
        scaleX = scale.value
        scaleY = scale.value
    }
}

/**
 * First-composition paper squeeze: scale overshoots into place.
 * Keep translation alone — Material sheets already slide; stacking both fights.
 * V3 sheet language: 0.94 → 1.0 via [MotionV3.sheetPresent]. Mute when reduced motion.
 */
fun Modifier.paperReveal(): Modifier = composed {
    if (prefersReducedMotion()) return@composed this
    val v3 = isAppStyleV3()
    val progress = remember { Animatable(0f) }
    LaunchedEffect(v3) {
        progress.snapTo(0f)
        progress.animateTo(
            1f,
            if (v3) MotionV3.sheetPresent() else ExpressiveMotion.defaultSpatial(),
        )
    }
    val t = progress.value
    // Spec: Sheet 0.94→1.0; keep V2's subtler 0.96 squeeze.
    // Alpha rises with scale so the paper doesn't pop opaque mid-squeeze.
    val start = if (v3) 0.94f else 0.96f
    graphicsLayer {
        val s = start + (1f - start) * t
        scaleX = s
        scaleY = s
        alpha = if (v3) (0.55f + 0.45f * t).coerceIn(0f, 1f) else 1f
        transformOrigin = androidx.compose.ui.graphics.TransformOrigin(0.5f, 1f)
    }
}

/** Quiet indeterminate loader — thin stroke, muted ink. */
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

/**
 * 「落版」preview before the WeChat share sheet: card drops in with overshoot,
 * holds a beat, then [onSettled] fires (typically [GlucoseStatusCardShare.share]).
 */
@Composable
fun StatusCardSettleDialog(
    primaryText: String,
    ageLabel: String,
    valueColor: androidx.compose.ui.graphics.Color,
    onSettled: () -> Unit,
    onDismiss: () -> Unit,
) {
    val settle = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        settle.animateTo(1f, ExpressiveMotion.playfulSpatial())
        delay(420)
        onSettled()
        onDismiss()
    }
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            dismissOnBackPress = true,
            dismissOnClickOutside = true,
            usePlatformDefaultWidth = false,
            decorFitsSystemWindows = false,
        ),
    ) {
        rememberDialogGlassBlur()
        val t = settle.value
        GlassSurface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 28.dp)
                .graphicsLayer {
                    val s = 0.88f + 0.12f * t
                    scaleX = s
                    scaleY = s
                    translationY = (1f - t.coerceIn(0f, 1f)) * 48f
                    alpha = t.coerceIn(0f, 1f)
                },
            shape = RoundedCornerShape(AppRadii.sheet),
        ) {
            Box(
                Modifier
                    .fillMaxWidth()
                    .height(420.dp)
                    .padding(28.dp),
                contentAlignment = Alignment.Center,
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = primaryText,
                        color = valueColor,
                        fontSize = 64.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = (-1).sp,
                    )
                    if (ageLabel.isNotBlank()) {
                        Text(
                            text = ageLabel,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 12.dp),
                        )
                    }
                }
            }
        }
    }
}
