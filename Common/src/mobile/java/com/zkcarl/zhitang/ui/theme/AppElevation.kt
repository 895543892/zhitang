package com.zkcarl.zhitang.ui.theme

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Paper elevation budget: almost flat. Prefer spacing and hairline borders over shadow
 * (HIG layout.md › Visual hierarchy — group with negative space / container shapes).
 * Only the glucose hero carries a soft lift; sheets use a short raised step.
 */
object AppElevation {
    val none: Dp = 0.dp
    val log: Dp = 0.dp
    val metric: Dp = 0.dp
    val card: Dp = 0.dp
    val hero: Dp = 1.dp
    val trend: Dp = 0.dp
    val raised: Dp = 1.dp
    val sheet: Dp = 2.dp
}
