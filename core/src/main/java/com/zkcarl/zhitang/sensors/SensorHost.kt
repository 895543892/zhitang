package com.zkcarl.zhitang.sensors

import android.content.Context

/**
 * App services a BLE / protocol driver may call without importing Applic/Notify.
 *
 * Drivers stay in `:Common` until they take this host instead of static app
 * types; `:drivers` only receives managers after that cut.
 */
interface SensorHost {
    fun appContext(): Context

    fun requestDataRefresh()

    fun requestStatusRefresh()

    fun publishBleDown(sensorSerial: String?, lastReadingMillis: Long, detail: String?)

    fun clearDegraded(sensorSerial: String?)

    fun mainSensorSerial(): String?
}
