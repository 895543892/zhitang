package com.zkcarl.zhitang.ui.util

import androidx.compose.animation.core.Animatable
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
import com.zkcarl.zhitang.ui.theme.rememberDialogGlassBlur
import kotlinx.coroutines.delay

/**
 * Shared enter/exit for sheets, popovers, and content swaps.
 * Spatial may overshoot; alpha stays critically damped.
 */
object PremiumTransitions {
    fun fadeScaleIn() = fadeIn(ExpressiveMotion.defaultEffects()) +
        scaleIn(
            animationSpec = ExpressiveMotion.playfulSpatial(),
            initialScale = 0.78f,
        )

    fun fadeScaleOut() = fadeOut(ExpressiveMotion.fastEffects()) +
        scaleOut(
            animationSpec = ExpressiveMotion.fastSpatial(),
            targetScale = 0.90f,
        )

    /** Sheet / dialog: rise with overshoot + paper squeeze. */
    fun paperSheetIn() = fadeIn(ExpressiveMotion.defaultEffects()) +
        slideInVertically(ExpressiveMotion.playfulSpatial()) { it / 4 } +
        scaleIn(
            animationSpec = ExpressiveMotion.playfulSpatial(),
            initialScale = 0.84f,
        )

    fun pageFadeIn() = fadeIn(animationSpec = ExpressiveMotion.defaultEffects())
    fun pageFadeOut() = fadeOut(animationSpec = ExpressiveMotion.fastEffects())
}

/**
 * Soft press with a readable squash + overshoot on release — tactile paper.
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
        if (pressed) {
            scale.animateTo(0.90f, ExpressiveMotion.fastSpatial())
        } else {
            // Playful spring overshoots past 1 before settling — that is the "feel".
            scale.animateTo(1f, ExpressiveMotion.playfulSpatial())
        }
    }
    graphicsLayer {
        scaleX = scale.value
        scaleY = scale.value
    }
}

/**
 * First-composition paper squeeze: starts small, springs in with visible overshoot.
 * Keep translation alone — Material sheets already slide; stacking both fights.
 */
fun Modifier.paperReveal(): Modifier = composed {
    val progress = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        progress.snapTo(0f)
        progress.animateTo(1f, ExpressiveMotion.playfulSpatial())
    }
    val t = progress.value
    graphicsLayer {
        // Overshoot past 1 on scale for the squeeze settle.
        val s = 0.82f + 0.18f * t
        scaleX = s
        scaleY = s
        translationY = (1f - t.coerceIn(0f, 1f)) * 36f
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
        delay(560)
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
                .padding(horizontal = 24.dp)
                .graphicsLayer {
                    val s = 0.68f + 0.32f * t
                    scaleX = s
                    scaleY = s
                    translationY = (1f - t.coerceIn(0f, 1f)) * 120f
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
                        fontSize = 72.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = (-1.4).sp,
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
