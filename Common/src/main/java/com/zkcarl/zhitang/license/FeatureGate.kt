package com.zkcarl.zhitang.license

/**
 * Paid-feature gate only. Glucose readings, threshold alarms, and the
 * full-screen [com.zkcarl.zhitang.ui.AlarmActivity] stay available without a license.
 */
object FeatureGate {
    @JvmStatic
    fun isEntitled(): Boolean = LicenseManager.isEntitled()

    @JvmStatic
    fun allowNightscoutUpload(): Boolean = isEntitled()

    @JvmStatic
    fun allowFloatingGlucose(): Boolean = isEntitled()

    @JvmStatic
    fun allowAdvancedSharing(): Boolean = isEntitled()
}
