package com.zkcarl.zhitang.sensors

import android.content.Context
import com.zkcarl.zhitang.Applic
import com.zkcarl.zhitang.DegradedStateBus
import com.zkcarl.zhitang.SensorIdentity
import com.zkcarl.zhitang.UiRefreshBus

/** Default [SensorHost] wired to Applic / UiRefreshBus / DegradedStateBus. */
object ApplicSensorHost : SensorHost {
    override fun appContext(): Context =
        Applic.app ?: error("Applic.app is not ready")

    override fun requestDataRefresh() {
        UiRefreshBus.requestDataRefresh()
    }

    override fun requestStatusRefresh() {
        UiRefreshBus.requestStatusRefresh()
    }

    override fun publishBleDown(sensorSerial: String?, lastReadingMillis: Long, detail: String?) {
        DegradedStateBus.publishBleDown(sensorSerial, lastReadingMillis, detail)
    }

    override fun clearDegraded(sensorSerial: String?) {
        if (sensorSerial.isNullOrBlank()) DegradedStateBus.clear()
        else DegradedStateBus.clearForSensor(sensorSerial)
    }

    override fun mainSensorSerial(): String? = SensorIdentity.resolveMainSensor()
}
