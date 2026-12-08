package com.zkcarl.zhitang

fun interface TrendNoiseProvider {
    fun noise(points: List<GlucosePoint>, useRaw: Boolean, isMmol: Boolean): NoiseEstimate?
}
