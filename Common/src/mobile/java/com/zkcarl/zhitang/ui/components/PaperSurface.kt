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
import com.zkcarl.zhitang.ui.theme.AppElevation
import com.zkcarl.zhitang.ui.theme.AppRadii
import com.zkcarl.zhitang.ui.theme.AppSpace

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
 */
@Composable
fun PaperSurface(
    modifier: Modifier = Modifier,
    weight: PaperWeight = PaperWeight.Trend,
    shape: Shape = weight.defaultShape(),
    elevation: Dp = weight.defaultElevation(),
    contentPadding: Dp = weight.defaultPadding(),
    content: @Composable ColumnScope.() -> Unit,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = shape,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        ),
        border = null,
        elevation = CardDefaults.cardElevation(defaultElevation = elevation),
    ) {
        Column(Modifier.padding(contentPadding), content = content)
    }
}

private fun PaperWeight.defaultShape(): Shape = RoundedCornerShape(
    when (this) {
        PaperWeight.Hero -> AppRadii.card
        PaperWeight.Trend -> AppRadii.card
        PaperWeight.Metric -> AppRadii.card
        PaperWeight.Log -> AppRadii.card
    }
)

private fun PaperWeight.defaultElevation(): Dp = when (this) {
    PaperWeight.Hero -> AppElevation.hero
    PaperWeight.Trend -> AppElevation.trend
    PaperWeight.Metric -> AppElevation.metric
    PaperWeight.Log -> AppElevation.log
}

private fun PaperWeight.defaultPadding(): Dp = when (this) {
    PaperWeight.Metric -> AppSpace.metricPad
    else -> AppSpace.cardPad
}
