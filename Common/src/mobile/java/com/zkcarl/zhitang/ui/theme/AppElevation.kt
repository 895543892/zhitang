package com.zkcarl.zhitang.ui.theme

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Elevation budget (Atelier): soft card lift; sheets float higher over glass scrim.
 */
object AppElevation {
    val none: Dp = ElevationV2.none
    val log: Dp = ElevationV2.none
    val metric: Dp = ElevationV2.card
    val card: Dp = ElevationV2.card
    val hero: Dp = ElevationV2.none
    val heroFloating: Dp = ElevationV2.card
    val trend: Dp = ElevationV2.none
    val raised: Dp = ElevationV2.card
    val sheet: Dp = ElevationV2.sheet
}
