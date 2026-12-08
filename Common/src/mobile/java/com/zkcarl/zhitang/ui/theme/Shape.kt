@file:OptIn(ExperimentalMaterial3ExpressiveApi::class)

package com.zkcarl.zhitang.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(12.dp),
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

object AppRadii {
    val icon = 12.dp
    val chip = 14.dp
    val tile = 18.dp
    val card = 22.dp
    val hero = 22.dp
    val sheet = 26.dp
    val module = 22.dp
    val capsule = 28.dp
}

/**
 * 8 pt grid with extra breath: page gutter + section gaps pull modules apart so
 * hierarchy reads before decoration does.
 */
object AppSpace {
    val grid = 8.dp
    val page = 20.dp
    val cardGap = 16.dp
    val cardPad = 18.dp
    val metricPad = 14.dp
    val sectionGap = 28.dp
    val stroke = 1.dp
    /** Minimum comfortable tap spacing between bezelless controls. */
    val controlGap = 14.dp
}

val AppButtonShape = RoundedCornerShape(12.dp)
val AppButtonPressedShape = RoundedCornerShape(14.dp)

@Composable
fun paperButtonShapes(
    shape: Shape = AppButtonShape,
    pressedShape: Shape = AppButtonPressedShape,
) = ButtonDefaults.shapes(shape = shape, pressedShape = pressedShape)

@Composable
fun paperIconButtonShapes(
    shape: Shape = AppButtonShape,
    pressedShape: Shape = AppButtonPressedShape,
) = IconButtonDefaults.shapes(shape = shape, pressedShape = pressedShape)

@Composable
fun paperFilterChipShapes() = FilterChipDefaults.shapes(
    shape = AppButtonShape,
    pressedShape = AppButtonPressedShape,
    selectedShape = AppButtonShape,
)

/** Shared FilterChip colours — selected is a dark pill, unselected a light gray well. */
@Composable
fun paperFilterChipColors() = FilterChipDefaults.filterChipColors(
    containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
    labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
    iconColor = MaterialTheme.colorScheme.onSurfaceVariant,
    selectedContainerColor = MaterialTheme.colorScheme.primary,
    selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
    selectedLeadingIconColor = MaterialTheme.colorScheme.onPrimary,
)
