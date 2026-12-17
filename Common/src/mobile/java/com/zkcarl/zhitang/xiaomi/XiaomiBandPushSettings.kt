package com.zkcarl.zhitang.xiaomi

import android.content.Context
import android.content.SharedPreferences
import com.zkcarl.zhitang.Applic

/**
 * Toggles for pushing the latest glucose frame to a Xiaomi Vela band RPK
 * (`com.zkcarl.zhitang`) through xms-wearable interconnect.
 *
 * - Push default **on**: new readings go out when Mi Fitness is paired.
 * - [isLaunchWearAppEnabled] default **off**: only `sendMessage`, no
 *   `launchWearApp` popup. Vela RPK has no interconnect background mode, so
 *   closed apps miss frames until the user opens 知糖 (band sends `sync`) or
 *   the user turns launch on.
 */
object XiaomiBandPushSettings {
    const val PREFS = "com.zkcarl.zhitang_preferences"
    const val KEY_ENABLED = "xiaomi_band_push_enabled"
    const val KEY_LAUNCH_WEAR_APP = "xiaomi_band_launch_wear_app"

    private fun prefs(context: Context): SharedPreferences =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    @JvmStatic
    fun isEnabled(context: Context? = Applic.app): Boolean {
        val ctx = context ?: return true
        return prefs(ctx).getBoolean(KEY_ENABLED, true)
    }

    @JvmStatic
    fun setEnabled(context: Context, enabled: Boolean) {
        prefs(context).edit().putBoolean(KEY_ENABLED, enabled).apply()
        if (enabled) {
            XiaomiBandGlucosePush.onEnabled(context)
        } else {
            XiaomiBandInterconnect.release()
        }
    }

    /** When true, each push may briefly open the band RPK (WatchDrip-style). Default off. */
    @JvmStatic
    fun isLaunchWearAppEnabled(context: Context? = Applic.app): Boolean {
        val ctx = context ?: return false
        return prefs(ctx).getBoolean(KEY_LAUNCH_WEAR_APP, false)
    }

    @JvmStatic
    fun setLaunchWearAppEnabled(context: Context, enabled: Boolean) {
        prefs(context).edit().putBoolean(KEY_LAUNCH_WEAR_APP, enabled).apply()
        if (enabled && isEnabled(context)) {
            // One catch-up with launch so cgm.txt refreshes immediately.
            XiaomiBandGlucosePush.flush("launch-setting-on")
        }
    }
}
