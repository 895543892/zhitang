package com.zkcarl.zhitang.ui.util

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.SpringSpec
import androidx.compose.animation.core.spring

/**
 * Quiet premium motion: critically damped springs — settle cleanly, no bounce theatre.
 *
 * Fast channel = press / toggle / chip select.
 * Default = sheet chrome, tab cross-fade, value swap.
 * Slow = page enter, loading reveal.
 */
object ExpressiveMotion {
    fun <T> fastSpatial(): SpringSpec<T> =
        spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = 1400f)

    fun <T> defaultSpatial(): SpringSpec<T> =
        spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = 720f)

    fun <T> slowSpatial(): SpringSpec<T> =
        spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = 380f)

    fun <T> fastEffects(): SpringSpec<T> =
        spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = 3600f)

    fun <T> defaultEffects(): SpringSpec<T> =
        spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = 1600f)

    fun <T> slowEffects(): SpringSpec<T> =
        spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = 900f)
}
