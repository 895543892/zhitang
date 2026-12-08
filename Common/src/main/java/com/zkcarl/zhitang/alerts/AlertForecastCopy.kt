package com.zkcarl.zhitang.alerts

import android.content.Context
import com.zkcarl.zhitang.R

/**
 * User-facing copy for PRE_LOW / PRE_HIGH. The label is 「可能偏低 / 可能偏高」
 * and the body carries the approximate arrival, never a model name.
 */
object AlertForecastCopy {
    @JvmStatic
    fun isForecast(type: AlertType?): Boolean =
        type == AlertType.PRE_LOW || type == AlertType.PRE_HIGH

    @JvmStatic
    fun minutes(config: AlertConfig?): Int =
        AlertGlucoseMath.normalizedForecastMinutes(config?.forecastMinutes)

    fun message(label: String, arrival: String): String = "$label · $arrival"

    @JvmStatic
    fun message(context: Context, type: AlertType, config: AlertConfig?): String {
        val label = context.getString(type.nameResId)
        val arrival = context.getString(R.string.alert_forecast_arrival, minutes(config))
        return message(label, arrival)
    }
}
