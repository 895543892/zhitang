package com.zkcarl.zhitang

import com.zkcarl.zhitang.alerts.AlertGlucoseMath

/**
 * The phone's adaptive forecast, for PRE_LOW / PRE_HIGH.
 *
 * Shared alert code cannot import the mobile store. The phone registers a
 * [ForecastProjectionProvider] from [Specific.registerBridges]; the watch
 * registers nothing and the linear slope stays the projection.
 */
fun interface ForecastProjectionProvider {
    /** Display-unit glucose [forecastMinutes] ahead, or NaN when this provider cannot answer. */
    fun projectedDisplayValue(forecastMinutes: Int, isMmol: Boolean): Float
}

object ForecastProjectionAccess {
    private const val LOG_ID = "ForecastProjectionAccess"

    @Volatile
    private var provider: ForecastProjectionProvider? = null

    @JvmStatic
    fun register(provider: ForecastProjectionProvider) {
        this.provider = provider
    }

    /** Tests only: drop a provider installed with [register]. */
    internal fun unregisterForTests() {
        provider = null
    }

    @JvmStatic
    fun isRegistered(): Boolean = provider != null

    /** Adaptive display-unit projection, or NaN when the model cannot answer. */
    @JvmStatic
    fun adaptiveProjectedDisplayValue(forecastMinutes: Int, isMmol: Boolean): Float {
        return runCatching { provider?.projectedDisplayValue(forecastMinutes, isMmol) ?: Float.NaN }
            .onFailure { Log.stack(LOG_ID, "adaptiveProjectedDisplayValue", it) }
            .getOrDefault(Float.NaN)
    }

    /**
     * Adaptive when the model can answer; otherwise the linear rate × minutes
     * slope, so PRE_LOW / PRE_HIGH still fire while the model is learning.
     */
    @JvmStatic
    fun projectedDisplayValue(
        glucoseValue: Float,
        rateMgdlPerMinute: Float,
        forecastMinutes: Int?,
        isMmol: Boolean
    ): Float {
        val minutes = AlertGlucoseMath.normalizedForecastMinutes(forecastMinutes)
        val adaptive = adaptiveProjectedDisplayValue(minutes, isMmol)
        if (adaptive.isFinite()) return adaptive
        return AlertGlucoseMath.projectedDisplayValue(
            glucoseValue = glucoseValue,
            rateMgdlPerMinute = rateMgdlPerMinute,
            forecastMinutes = forecastMinutes,
            isMmol = isMmol
        )
    }
}
