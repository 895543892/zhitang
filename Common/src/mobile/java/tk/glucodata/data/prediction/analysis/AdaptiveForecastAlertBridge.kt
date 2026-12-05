package tk.glucodata.data.prediction.analysis

import tk.glucodata.Applic
import tk.glucodata.ForecastProjectionProvider

/** Phone-side adaptive projection for PRE_LOW / PRE_HIGH. */
object AdaptiveForecastAlertBridge : ForecastProjectionProvider {
    override fun projectedDisplayValue(forecastMinutes: Int, isMmol: Boolean): Float {
        val context = Applic.app ?: return Float.NaN
        return AdaptivePredictionStore.projectedDisplayValue(context, forecastMinutes, isMmol)
            ?: Float.NaN
    }
}
