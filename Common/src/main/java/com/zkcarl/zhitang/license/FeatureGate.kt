package com.zkcarl.zhitang.license

/**
 * Paid-feature gate only. Glucose readings, threshold alarms, ongoing notification,
 * AOD / widget surfaces, and the full-screen [com.zkcarl.zhitang.ui.AlarmActivity]
 * stay available without a license.
 *
 * Enforcement is currently off via [LicenseManager.isEnforcementEnabled]; flip that
 * constant when commercial gating should return. Core ingest / alarm / 息屏 display
 * paths must not re-check entitlement independently of this gate — only the paid
 * extras below.
 */
object FeatureGate {
    @JvmStatic
    fun isEntitled(): Boolean = LicenseManager.isEntitled()

    @JvmStatic
    fun allowNightscoutUpload(): Boolean = isEntitled()

    /** Home-screen floating bubble only; AOD / notification / widget are free. */
    @JvmStatic
    fun allowFloatingGlucose(): Boolean = isEntitled()

    @JvmStatic
    fun allowAdvancedSharing(): Boolean = isEntitled()
}
