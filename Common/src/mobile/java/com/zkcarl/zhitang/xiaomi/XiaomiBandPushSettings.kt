package com.zkcarl.zhitang.xiaomi

import android.content.Context
import android.content.SharedPreferences
import com.zkcarl.zhitang.Applic

/**
 * Toggle for pushing the latest glucose frame to a Xiaomi Vela band RPK
 * (`com.zkcarl.zhitang`) through xms-wearable interconnect.
 *
 * Default **on**: if the user installed the band app and Mi Fitness is paired,
 * new readings go out without an extra switch. Turn off to stop.
 */
object XiaomiBandPushSettings {
    const val PREFS = "com.zkcarl.zhitang_preferences"
    const val KEY_ENABLED = "xiaomi_band_push_enabled"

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
}
