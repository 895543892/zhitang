package com.zkcarl.zhitang.ui.sensor

import androidx.annotation.StringRes
import com.zkcarl.zhitang.R
import com.zkcarl.zhitang.SensorVendor
import com.zkcarl.zhitang.ui.viewmodel.SensorInfo

/**
 * One-line expiry behaviour copy per brand after [SensorExpirySettings] was removed.
 */
object SensorExpiryBehaviour {
    @StringRes
    fun resIdFor(sensor: SensorInfo): Int = when {
        sensor.isMedtrum || sensor.isAidex || sensor.isMq -> R.string.sensor_expiry_behaviour_stops
        sensor.vendor == SensorVendor.OTTAI -> R.string.sensor_expiry_behaviour_firmware
        else -> R.string.sensor_expiry_behaviour_warns
    }
}
