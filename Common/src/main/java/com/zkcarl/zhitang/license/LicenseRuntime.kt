package com.zkcarl.zhitang.license

import android.content.Context
import com.zkcarl.zhitang.Applic
import com.zkcarl.zhitang.GlucoseUpdateBroadcaster
import com.zkcarl.zhitang.SensorOwnershipRuntime

/** Starts or withholds the glucose pipeline from the current entitlement. */
object LicenseRuntime {
    @JvmStatic
    fun entitled(): Boolean = FeatureGate.isEntitled()

    @JvmStatic
    fun startLicensedPipeline(context: Context) {
        if (!entitled()) return
        SensorOwnershipRuntime.start()
        if (!Applic.isWearable) {
            runCatching { GlucoseUpdateBroadcaster.send(context) }
        }
    }

    @JvmStatic
    fun onActivated(context: Context) {
        LicenseManager.refresh(context)
        if (!entitled()) return
        val app = Applic.app ?: context.applicationContext
        startLicensedPipeline(app)
        runCatching { Applic.possiblybluetooth(app) }
    }
}
