package com.zkcarl.zhitang.chart

/** Minute bucketing shared by the chart model and ownership record. */
object ChartTime {
    const val MINUTE_MS = 60_000L

    /** The minute a timestamp belongs to. */
    fun minuteOf(timestampMs: Long): Long = (timestampMs / MINUTE_MS) * MINUTE_MS
}
