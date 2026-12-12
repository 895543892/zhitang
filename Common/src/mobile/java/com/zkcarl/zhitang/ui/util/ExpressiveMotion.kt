package com.zkcarl.zhitang.ui.util

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.SpringSpec
import androidx.compose.animation.core.spring

/**
 * iOS-like springs: fluid, lightly under-damped — closer to UIKit spring
 * than Material Expressive cartoon bounce.
 *
 * Spatial may overshoot a little; effects never do.
 */
object ExpressiveMotion {
    private const val PaperDamping = 0.82f
    private const val PlayfulDamping = 0.72f

    fun <T> fastSpatial(): SpringSpec<T> =
        spring(dampingRatio = 0.86f, stiffness = 1_200f)

    fun <T> defaultSpatial(): SpringSpec<T> =
        spring(dampingRatio = PaperDamping, stiffness = 380f)

    fun <T> slowSpatial(): SpringSpec<T> =
        spring(dampingRatio = PaperDamping, stiffness = 220f)

    fun <T> playfulSpatial(): SpringSpec<T> =
        spring(dampingRatio = PlayfulDamping, stiffness = 280f)

    fun <T> fastEffects(): SpringSpec<T> =
        spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = 2_800f)

    fun <T> defaultEffects(): SpringSpec<T> =
        spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = 1_200f)

    fun <T> slowEffects(): SpringSpec<T> =
        spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = 700f)
}
