package com.zkcarl.zhitang.ui.chart

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.zkcarl.zhitang.ui.theme.AppTokens
import com.zkcarl.zhitang.ui.theme.ChartV2

/**
 * Independent stroke recipes for the home chart. Colorblind-friendly: hue +
 * dash pattern both differ, so IOB/COB/prediction never rely on colour alone.
 */
enum class ChartLayerKind {
    RAW_CGM,
    CALIBRATED_CGM,
    MEAL_ASSIST,
    IOB,
    COB,
}

data class ChartLayerStyle(
    val kind: ChartLayerKind,
    val labelZh: String,
    val colorLight: Color,
    val colorDark: Color,
    val strokeWidth: Dp,
    val dashIntervals: FloatArray? = null,
) {
    fun color(dark: Boolean): Color = if (dark) colorDark else colorLight

    fun pathEffect(density: Float): PathEffect? {
        val intervals = dashIntervals ?: return null
        return PathEffect.dashPathEffect(
            floatArrayOf(intervals[0] * density, intervals[1] * density),
            0f
        )
    }
}

object ChartLayerStyles {
    val all: List<ChartLayerStyle> = listOf(
        ChartLayerStyle(
            kind = ChartLayerKind.RAW_CGM,
            labelZh = "原始CGM",
            colorLight = AppTokens.rawCgm,
            colorDark = AppTokens.rawCgmDark,
            strokeWidth = 1.5.dp,
            dashIntervals = floatArrayOf(2f, 3f),
        ),
        ChartLayerStyle(
            kind = ChartLayerKind.CALIBRATED_CGM,
            labelZh = "校准曲线",
            colorLight = AppTokens.calibratedCgm,
            colorDark = AppTokens.cgmLineDark,
            strokeWidth = ChartV2.lineWidth,
        ),
        ChartLayerStyle(
            kind = ChartLayerKind.MEAL_ASSIST,
            labelZh = "餐后预测",
            colorLight = AppTokens.prediction,
            colorDark = AppTokens.predictionDark,
            strokeWidth = 1.75.dp,
            dashIntervals = floatArrayOf(6f, 4f),
        ),
        ChartLayerStyle(
            kind = ChartLayerKind.IOB,
            labelZh = "IOB",
            colorLight = AppTokens.iobLine,
            colorDark = AppTokens.iobLineDark,
            strokeWidth = 1.5.dp,
            dashIntervals = floatArrayOf(1f, 3f),
        ),
        ChartLayerStyle(
            kind = ChartLayerKind.COB,
            labelZh = "COB",
            colorLight = AppTokens.cobLine,
            colorDark = AppTokens.cobLineDark,
            strokeWidth = 1.5.dp,
            dashIntervals = floatArrayOf(4f, 3f),
        ),
    )

    fun of(kind: ChartLayerKind): ChartLayerStyle = all.first { it.kind == kind }
}
