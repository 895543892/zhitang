package com.zkcarl.zhitang.license

import android.content.Context
import com.zkcarl.zhitang.Applic
import com.zkcarl.zhitang.GlucoseUpdateBroadcaster
import com.zkcarl.zhitang.SensorOwnershipRuntime

/**
 * Starts the glucose pipeline. Readings and threshold alarms are not license-gated;
 * paid extras go through [FeatureGate].
 */
object LicenseRuntime {
    @JvmStatic
    fun entitled(): Boolean = FeatureGate.isEntitled()

    @JvmStatic
    fun startLicensedPipeline(context: Context) {
        SensorOwnershipRuntime.start()
        if (!Applic.isWearable) {
            runCatching { GlucoseUpdateBroadcaster.send(context) }
        }
    }

    @JvmStatic
    fun onActivated(context: Context) {
        LicenseManager.refresh(context)
        val app = Applic.app ?: context.applicationContext
        startLicensedPipeline(app)
        runCatching { Applic.possiblybluetooth(app) }
    }
}
