package com.zkcarl.zhitang.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.zkcarl.zhitang.ui.theme.AppElevation
import com.zkcarl.zhitang.ui.theme.AppRadii
import com.zkcarl.zhitang.ui.theme.AppSpace
import com.zkcarl.zhitang.ui.theme.ShapesV3
import com.zkcarl.zhitang.ui.theme.SpaceV3
import com.zkcarl.zhitang.ui.theme.isAppStyleV3
import com.zkcarl.zhitang.ui.theme.v3GroupedCellColor

/** Quiet hairline — separates modules from the page without a hard Material outline. */
@Composable
fun paperEdgeBorder(): BorderStroke =
    BorderStroke(
        AppSpace.stroke,
        MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.42f),
    )

/** Visual weight for paper modules — hierarchy without stacking identical boxes. */
enum class PaperWeight {
    /** Current glucose / status — soft lift. */
    Hero,
    /** Chart / time-series — primary content frame. */
    Trend,
    /** IOB / COB / TIR / sensor chips — quieter. */
    Metric,
    /** Event / meal logs — flattest. */
    Log,
}

/**
 * Paper module: surface step only — no card stroke (Design V2).
 * Hero/Trend use surface-1; Metric/Log stay flat on the same step.
 * V3: [ShapesV3.card], zero elevation, grouped cell fill (sensor health / quiet chips).
 */
@Composable
fun PaperSurface(
    modifier: Modifier = Modifier,
    weight: PaperWeight = PaperWeight.Trend,
    shape: Shape? = null,
    elevation: Dp? = null,
    contentPadding: Dp? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val v3 = isAppStyleV3()
    val resolvedShape = shape ?: weight.defaultShape(v3)
    val resolvedElevation = elevation ?: if (v3) 0.dp else weight.defaultElevation()
    val resolvedPad = contentPadding ?: weight.defaultPadding(v3)
    val container = if (v3) v3GroupedCellColor() else MaterialTheme.colorScheme.surfaceContainerLow
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = resolvedShape,
        colors = CardDefaults.cardColors(containerColor = container),
        border = null,
        elevation = CardDefaults.cardElevation(defaultElevation = resolvedElevation),
    ) {
        Column(Modifier.padding(resolvedPad), content = content)
    }
}

private fun PaperWeight.defaultShape(v3: Boolean): Shape {
    val radius = if (v3) ShapesV3.card else AppRadii.card
    return RoundedCornerShape(radius)
}

private fun PaperWeight.defaultElevation(): Dp = when (this) {
    PaperWeight.Hero -> AppElevation.hero
    PaperWeight.Trend -> AppElevation.trend
    PaperWeight.Metric -> AppElevation.metric
    PaperWeight.Log -> AppElevation.log
}

private fun PaperWeight.defaultPadding(v3: Boolean): Dp = when (this) {
    PaperWeight.Metric -> if (v3) SpaceV3.cardPad else AppSpace.metricPad
    else -> if (v3) SpaceV3.cardPad else AppSpace.cardPad
}
