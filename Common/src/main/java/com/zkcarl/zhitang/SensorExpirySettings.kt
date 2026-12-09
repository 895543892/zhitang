package com.zkcarl.zhitang

import android.content.Context

/**
 * Opt-in override for the app's own wear-duration clock.
 *
 * Default off. Turning it on keeps storing readings after the official wear
 * period and leaves the expired marker in place so the UI can warn.
 *
 * Ottai is intentionally excluded: firmware-ended sessions (command status ≥ 4)
 * stop live glucose; use a new sensor instead of reading past expiry.
 */
object SensorExpirySettings {
    const val PREF_IGNORE_SENSOR_EXPIRY = "ignore_sensor_expiry"

    private const val PREFS = "com.zkcarl.zhitang_preferences"

    /**
     * True when a sample is past the local official wear window and the user
     * has not asked to keep collecting.
     */
    fun dropLocallyExpiredSample(pastLocalEnd: Boolean, ignoreSensorExpiry: Boolean): Boolean =
        pastLocalEnd && !ignoreSensorExpiry

    fun supportsVendor(vendor: SensorVendor): Boolean = when (vendor) {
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
