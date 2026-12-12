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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.zkcarl.zhitang.ui.theme.AppElevation
import com.zkcarl.zhitang.ui.theme.AppRadii
import com.zkcarl.zhitang.ui.theme.AppSpace
import com.zkcarl.zhitang.ui.theme.lumenPaper

/** iOS separator hairline. */
@Composable
fun paperEdgeBorder(): BorderStroke =
    BorderStroke(
        0.5.dp,
        MaterialTheme.colorScheme.outlineVariant,
    )

enum class PaperWeight {
    Hero,
    Trend,
    Metric,
    Log,
}

/**
 * Inset grouped module — secondarySystemGroupedBackground cell on the field.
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
        modifier = modifier
            .fillMaxWidth()
            .lumenPaper(shape = shape),
        shape = shape,
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        border = null,
        elevation = CardDefaults.cardElevation(defaultElevation = elevation),
    ) {
        Column(Modifier.padding(contentPadding), content = content)
    }
}

private fun PaperWeight.defaultShape(): Shape = RoundedCornerShape(AppRadii.card)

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
