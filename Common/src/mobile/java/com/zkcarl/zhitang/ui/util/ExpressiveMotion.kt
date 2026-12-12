package com.zkcarl.zhitang.ui.util

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.SpringSpec
import androidx.compose.animation.core.spring

/**
 * Paper motion: spatial springs (position, size, corners) may overshoot;
 * effects springs (alpha, colour) never do — see docs/ui-style-guide.md §8.
 *
 * Tuned loud enough to feel on finger and eye — under-damped, long travel.
 * Fast = press / toggle / chip / FAB item.
 * Default = sheet chrome, chart expand, value swap.
 * Slow = page enter, wizard hero arrival.
 * Playful = celebratory one-shots (success badge, status-card settle, FAB fan).
 */
object ExpressiveMotion {
    /** Soft under-damp so size/position visibly overshoots then settles. */
    private const val PaperDamping = 0.42f
    /** Extra bounce for one-shots — readable pop without cartoon chaos. */
    private const val PlayfulDamping = 0.28f

    fun <T> fastSpatial(): SpringSpec<T> =
        spring(dampingRatio = 0.52f, stiffness = 1_100f)

    fun <T> defaultSpatial(): SpringSpec<T> =
        spring(dampingRatio = PaperDamping, stiffness = 480f)

    fun <T> slowSpatial(): SpringSpec<T> =
        spring(dampingRatio = PaperDamping, stiffness = 180f)

    /** Extra overshoot for FAB menus, success pops, status-card 落版. */
    fun <T> playfulSpatial(): SpringSpec<T> =
        spring(dampingRatio = PlayfulDamping, stiffness = 340f)

    fun <T> fastEffects(): SpringSpec<T> =
        spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = 3_200f)

    fun <T> defaultEffects(): SpringSpec<T> =
        spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = 1_400f)

    fun <T> slowEffects(): SpringSpec<T> =
        spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = 720f)
}
