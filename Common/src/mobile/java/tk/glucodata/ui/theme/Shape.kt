@file:OptIn(ExperimentalMaterial3ExpressiveApi::class)

package tk.glucodata.ui.theme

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
    // Locked: chip 10 / card 16 / sheet 20 — one radius ladder, no mixed 12/16/24.
    extraSmall = RoundedCornerShape(10.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(20.dp),
)

object AppRadii {
    val icon = 10.dp
    val chip = 10.dp
    val tile = 16.dp
    val card = 16.dp
    val hero = 16.dp
    val sheet = 20.dp
    val module = 16.dp
    val capsule = 20.dp
}

/**
 * 8 pt grid (HIG layout.md › Visual hierarchy). Page gutter matches tab headers;
 * cardGap > cardPad so modules read as separate groups.
 */
object AppSpace {
    val grid = 8.dp
    val page = 16.dp
    val cardGap = 12.dp
    val cardPad = 16.dp
    val metricPad = 12.dp
    val sectionGap = 24.dp
    val stroke = 1.dp
    /** Minimum comfortable tap spacing between bezelless controls. */
    val controlGap = 12.dp
}

val AppButtonShape = RoundedCornerShape(10.dp)
val AppButtonPressedShape = RoundedCornerShape(10.dp)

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

/** Shared FilterChip colours — selected uses primary; unselected stays readable (AA). */
@Composable
fun paperFilterChipColors() = FilterChipDefaults.filterChipColors(
    containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
    labelColor = MaterialTheme.colorScheme.onSurface,
    iconColor = MaterialTheme.colorScheme.onSurfaceVariant,
    selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
    selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer,
    selectedLeadingIconColor = MaterialTheme.colorScheme.onSecondaryContainer,
)
