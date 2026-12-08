package com.zkcarl.zhitang

import android.content.Context

/**
 * Opt-in override for the app's own wear-duration clock.
 *
 * Default off. Turning it on keeps storing readings after the official wear
 * period and leaves the expired marker in place so the UI can warn. It does
 * not override a sensor that has stopped returning glucose, or a firmware
 * status that says the session has ended.
 */
object SensorExpirySettings {
    const val PREF_IGNORE_SENSOR_EXPIRY = "ignore_sensor_expiry"

    private const val PREFS = "com.zkcarl.zhitang_preferences"

    /**
     * True when a sample is past the local official wear window and the user
     * has not asked to keep collecting. Firmware-ended sessions are a separate
     * check and must not be passed in here.
     */
    fun dropLocallyExpiredSample(pastLocalEnd: Boolean, ignoreSensorExpiry: Boolean): Boolean =
        pastLocalEnd && !ignoreSensorExpiry

    fun supportsVendor(vendor: SensorVendor): Boolean = when (vendor) {
        SensorVendor.OTTAI,
        SensorVendor.SINOCARE,
        SensorVendor.SIBIONICS,
        SensorVendor.YUWELL -> true
        else -> false
    }

    fun ignoreSensorExpiry(context: Context?): Boolean {
        if (context == null) return false
        return context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getBoolean(PREF_IGNORE_SENSOR_EXPIRY, false)
    }

    fun setIgnoreSensorExpiry(context: Context, enabled: Boolean) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putBoolean(PREF_IGNORE_SENSOR_EXPIRY, enabled)
            .apply()
    }
}
