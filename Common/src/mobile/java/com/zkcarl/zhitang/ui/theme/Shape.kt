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
 * Paper-instrument spacing. Hierarchy is the gap, not a border:
 * [gutter] insets the page, [section] separates groups, [tile] packs a group,
 * [row] spaces inline elements.
 */
object AppSpace {
    val grid = 8.dp
    /** Page left/right inset. */
    val gutter = 16.dp
    /** Space between section groups. */
    val section = 24.dp
    /** Space within a group — chips, stacked tiles, in-card clusters. */
    val tile = 8.dp
    /** Inline gap between elements in a row. */
    val row = 12.dp

    /** Alias of [gutter]. Older call sites stay on the page inset. */
    val page = gutter
    val cardGap = 16.dp
    val cardPad = 18.dp
    val metricPad = 14.dp
    /** Kept for screens outside the paper pass; wider than [section]. */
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
