package com.zkcarl.zhitang.logic

import com.zkcarl.zhitang.GlucosePoint
import com.zkcarl.zhitang.TrendVelocityProvider

/**
 * Hands the shared code the very estimator the UI draws its arrow from, so the notification arrow
 * and the outgoing broadcast rate cannot drift apart from the dashboard. Registered once in
 * Specific.start(); see [com.zkcarl.zhitang.TrendAccess] for why this is not looked up reflectively.
 */
object TrendEngineVelocityProvider : TrendVelocityProvider {
    override fun velocity(points: List<GlucosePoint>, useRaw: Boolean, isMmol: Boolean): Float =
        TrendEngine.calculateTrend(points, useRaw, isMmol).velocity
}
