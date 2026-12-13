package com.zkcarl.zhitang.ui.setup

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.zkcarl.zhitang.ui.symbols.Symbols
import com.zkcarl.zhitang.ui.theme.AppTokensV3
import com.zkcarl.zhitang.ui.theme.ShapesV3
import com.zkcarl.zhitang.ui.theme.isAppStyleV3
import com.zkcarl.zhitang.ui.theme.v3GroupedCellColor
import com.zkcarl.zhitang.ui.isAppInDarkTheme

/**
 * Shared type / option card for setup wizards.
 * V3: grouped-cell fill, hairline rim, [ShapesV3.card]. V2: expressive primaryContainer.
 */
@Composable
fun WizardChoiceCard(
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    compact: Boolean = false,
    contentPadding: Dp = if (compact) 14.dp else 18.dp,
    content: @Composable RowScope.() -> Unit,
) {
    val v3 = isAppStyleV3()
    val dark = isAppInDarkTheme()
    val containerColor by animateColorAsState(
        targetValue = when {
            selected && v3 -> MaterialTheme.colorScheme.primary.copy(alpha = if (dark) 0.22f else 0.12f)
            selected -> MaterialTheme.colorScheme.primaryContainer
            v3 -> v3GroupedCellColor()
            else -> MaterialTheme.colorScheme.surfaceContainerHigh
        },
        animationSpec = tween(250),
        label = "wizardChoiceContainer",
    )
    val borderColor by animateColorAsState(
        targetValue = when {
            selected && v3 -> MaterialTheme.colorScheme.primary.copy(alpha = 0.55f)
            selected -> MaterialTheme.colorScheme.primary
            v3 -> if (dark) AppTokensV3.hairlineDark else AppTokensV3.hairlineLight
            else -> Color.Transparent
        },
        animationSpec = tween(250),
        label = "wizardChoiceBorder",
    )
    val checkAlpha by animateFloatAsState(
        targetValue = if (selected) 1f else 0f,
        animationSpec = tween(180),
        label = "wizardChoiceCheck",
    )
    val shape = RoundedCornerShape(if (v3) ShapesV3.card else if (compact) 16.dp else 20.dp)
    val stroke = if (v3) 0.5.dp else 2.dp

    Surface(
        modifier = modifier.fillMaxWidth(),
        onClick = onClick,
        shape = shape,
        color = containerColor,
        border = BorderStroke(stroke, borderColor),
        tonalElevation = if (v3 || selected) 0.dp else 1.dp,
        shadowElevation = 0.dp,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(contentPadding),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            content()
            Box(
                modifier = Modifier.size(if (compact) 24.dp else 28.dp),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Symbols.CheckFilled,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary.copy(alpha = checkAlpha),
                    modifier = Modifier.size(if (compact) 20.dp else 24.dp),
                )
            }
        }
    }
}
