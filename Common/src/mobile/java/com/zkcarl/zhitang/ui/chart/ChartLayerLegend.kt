package com.zkcarl.zhitang.ui.chart

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.zkcarl.zhitang.ui.isAppInDarkTheme
import com.zkcarl.zhitang.ui.theme.AppSpace

@Composable
fun ChartLayerLegend(
    visible: Set<ChartLayerKind>,
    modifier: Modifier = Modifier,
) {
    if (visible.isEmpty()) return
    val dark = isAppInDarkTheme()
    val density = LocalDensity.current.density
    Row(
        modifier = modifier
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = AppSpace.page, vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(AppSpace.controlGap),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        ChartLayerStyles.all.filter { it.kind in visible }.forEach { style ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                // Dash pattern + color — never color alone (HIG charts.md).
                Canvas(Modifier.size(24.dp, 10.dp)) {
                    drawLine(
                        color = style.color(dark),
                        start = Offset(0f, size.height / 2f),
                        end = Offset(size.width, size.height / 2f),
                        strokeWidth = style.strokeWidth.toPx(),
                        cap = StrokeCap.Round,
                        pathEffect = style.pathEffect(density),
                    )
                }
                Text(
                    text = style.labelZh,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}
