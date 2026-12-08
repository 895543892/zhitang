package com.zkcarl.zhitang.alerts

import com.zkcarl.zhitang.GlucoseUnits

object AlertGlucoseMath {
    private const val MIN_FORECAST_MINUTES = 1
    private const val MAX_FORECAST_MINUTES = 60
    private const val DEFAULT_FORECAST_LOOK_AHEAD_MINUTES = 20

    fun projectedDisplayValue(
        glucoseValue: Float,
        rateMgdlPerMinute: Float,
        forecastMinutes: Int?,
        isMmol: Boolean
    ): Float {
        if (!glucoseValue.isFinite() || !rateMgdlPerMinute.isFinite()) {
            return Float.NaN
        }
        val minutes = normalizedForecastMinutes(forecastMinutes)
        val glucoseMgdl = GlucoseUnits.toMgdl(glucoseValue, isMmol)
        val projectedMgdl = glucoseMgdl + rateMgdlPerMinute * minutes
        return GlucoseUnits.toDisplay(projectedMgdl, isMmol)
    }

    fun normalizedForecastMinutes(forecastMinutes: Int?): Int {
        return (forecastMinutes ?: DEFAULT_FORECAST_LOOK_AHEAD_MINUTES)
            .coerceIn(MIN_FORECAST_MINUTES, MAX_FORECAST_MINUTES)
    }
}
