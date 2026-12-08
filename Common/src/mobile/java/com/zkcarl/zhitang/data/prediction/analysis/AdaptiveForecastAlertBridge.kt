package com.zkcarl.zhitang.data.prediction.analysis

import com.zkcarl.zhitang.Applic
import com.zkcarl.zhitang.ForecastProjectionProvider

/** Phone-side adaptive projection for PRE_LOW / PRE_HIGH. */
object AdaptiveForecastAlertBridge : ForecastProjectionProvider {
    override fun projectedDisplayValue(forecastMinutes: Int, isMmol: Boolean): Float {
        val context = Applic.app ?: return Float.NaN
        return AdaptivePredictionStore.projectedDisplayValue(context, forecastMinutes, isMmol)
            ?: Float.NaN
    }
}
