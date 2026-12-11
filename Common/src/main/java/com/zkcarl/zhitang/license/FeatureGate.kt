package com.zkcarl.zhitang.license

/**
 * Paid-feature gate only. Glucose readings, threshold alarms, and the
 * full-screen [com.zkcarl.zhitang.ui.AlarmActivity] stay available without a license.
 *
 * Enforcement is currently off via [LicenseManager.isEnforcementEnabled]; flip that
 * constant when commercial gating should return. Core ingest / alarm paths must not
 * re-check entitlement independently of this gate.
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
