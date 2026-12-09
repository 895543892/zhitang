package com.zkcarl.zhitang.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Color
import com.zkcarl.zhitang.ui.theme.AppTokens
import com.zkcarl.zhitang.ui.theme.StatusColorsV2

/**
 * Status colours the M3 scheme has no role for. Failure is `colorScheme.error`; glucose is
 * GlucoseRangeColors. Success and warning come as light/dark pairs, so text drawn in them
 * stays readable on either surface.
 */
object StatusPalette {
    /** Done, connected, stable. */
    @Composable
    @ReadOnlyComposable
    fun success(): Color = StatusColorsV2.target

    /** Not wrong, but wait or look: an unstable trend, a reading that needs time. */
    @Composable
    @ReadOnlyComposable
    fun warning(): Color = if (isAppInDarkTheme()) AppTokens.warnDark else AppTokens.warn

    /** The sensor-life progress stroke while most of the sensor's life is left. */
    val sensorLifeFill = StatusColorsV2.target

    // Signal-quality glyph scale at 70% opacity — maps onto V2 status hues.
    val noiseClean = StatusColorsV2.target.copy(alpha = 0.7f)
    val noiseLight = StatusColorsV2.target.copy(alpha = 0.55f)
    val noiseMedium = AppTokens.warnDark.copy(alpha = 0.7f)
    val noiseHeavy = StatusColorsV2.high.copy(alpha = 0.7f)
}
