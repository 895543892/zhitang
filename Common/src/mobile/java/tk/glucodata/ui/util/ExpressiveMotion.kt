package tk.glucodata.ui.util

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.SpringSpec
import androidx.compose.animation.core.spring

/**
 * Paper motion: the standard (no-bounce) scheme, as plain springs.
 *
 * Spatial and effects are both critically damped. The old Expressive under-damped
 * spatial channel is what made cards and buttons overshoot like a toy. Name kept so
 * call sites stay stable; values follow `MotionScheme.standard()`, which the theme
 * installs for stock components.
 */
object ExpressiveMotion {
    // Slightly stiffer than stock: motion settles before the eye treats it as theatre.
    fun <T> fastSpatial(): SpringSpec<T> =
        spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = 1600f)

    fun <T> defaultSpatial(): SpringSpec<T> =
        spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = 900f)

    fun <T> slowSpatial(): SpringSpec<T> =
        spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = 420f)

    fun <T> fastEffects(): SpringSpec<T> =
        spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = 4200f)

    fun <T> defaultEffects(): SpringSpec<T> =
        spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = 2000f)

    fun <T> slowEffects(): SpringSpec<T> =
        spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = 1000f)
}
