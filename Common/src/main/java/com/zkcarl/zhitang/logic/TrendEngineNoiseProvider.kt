package com.zkcarl.zhitang.logic

import com.zkcarl.zhitang.GlucosePoint
import com.zkcarl.zhitang.NoiseEstimate
import com.zkcarl.zhitang.TrendNoiseProvider

object TrendEngineNoiseProvider : TrendNoiseProvider {
    override fun noise(points: List<GlucosePoint>, useRaw: Boolean, isMmol: Boolean): NoiseEstimate? {
        val result = TrendEngine.calculateTrend(points, useRaw, isMmol)
        val samples = result.noiseSamples
        if (!result.noiseValid) return null
        // xDrip publishes SSE / (n - 3) for a quadratic fit; the engine keeps SSE / n for
        // the UI chip. Rebase so EXTRA_NOISE and the 10/60/200 levels mean what xDrip means.
        val variance = result.noiseLevel * samples / (samples - 3f)
        return runCatching { NoiseEstimate(variance) }.getOrNull()
    }
}
