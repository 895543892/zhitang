package tk.glucodata.license

/**
 * Commercial feature gate. The whole app requires a valid offline license;
 * MainApp shows [tk.glucodata.ui.LicenseLockScreen] when not entitled.
 */
object FeatureGate {
    @JvmStatic
    fun isEntitled(): Boolean = LicenseManager.isEntitled()

    @JvmStatic
    fun allowNightscoutUpload(): Boolean = isEntitled()

    @JvmStatic
    fun allowAdvancedSharing(): Boolean = isEntitled()
}
