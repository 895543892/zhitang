package com.zkcarl.zhitang.ui.util

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.SpringSpec
import androidx.compose.animation.core.spring

/**
 * Paper motion: spatial springs (position, size, corners) may overshoot;
 * effects springs (alpha, colour) never do — see docs/ui-style-guide.md §8.
 *
 * Fast = press / toggle / chip / FAB item.
 * Default = sheet chrome, chart expand, value swap.
 * Slow = page enter, wizard hero arrival.
 * Playful = celebratory one-shots (success badge, status-card settle).
 */
object ExpressiveMotion {
    /** Style-guide hero spring: damping 0.55, stiffness ~260 — used for slow spatial. */
    private const val PaperDamping = 0.55f
    private const val PlayfulDamping = 0.48f

    fun <T> fastSpatial(): SpringSpec<T> =
        spring(dampingRatio = 0.65f, stiffness = 1_400f)

    fun <T> defaultSpatial(): SpringSpec<T> =
        spring(dampingRatio = PaperDamping, stiffness = 720f)

    fun <T> slowSpatial(): SpringSpec<T> =
        spring(dampingRatio = PaperDamping, stiffness = 260f)

    /** Extra overshoot for FAB menus, success pops, status-card 落版. */
    fun <T> playfulSpatial(): SpringSpec<T> =
        spring(dampingRatio = PlayfulDamping, stiffness = 520f)

    fun <T> fastEffects(): SpringSpec<T> =
        spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = 3_600f)

    fun <T> defaultEffects(): SpringSpec<T> =
        spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = 1_600f)

    fun <T> slowEffects(): SpringSpec<T> =
        spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = 900f)
}
