package com.zkcarl.zhitang

/**
 * Injectable wall-clock for UI age / freshness paths.
 *
 * Composables should tick via a remembered snapshot and pass [nowMillis] into
 * pure helpers ([GlucoseReadingFreshness], [DisplayDataState], reading-age)
 * instead of calling [System.currentTimeMillis] inside those helpers' call sites.
 */
fun interface WallClock {
    fun nowMillis(): Long

    companion object {
        @JvmField
        val SYSTEM: WallClock = WallClock { System.currentTimeMillis() }
    }
}
