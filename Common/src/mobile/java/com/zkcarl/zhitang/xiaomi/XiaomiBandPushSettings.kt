package com.zkcarl.zhitang.xiaomi

import android.content.Context
import android.content.SharedPreferences
import com.zkcarl.zhitang.Applic

/**
 * Toggles for pushing the latest glucose frame to a Xiaomi Vela band RPK
 * (`com.zkcarl.zhitang`) through xms-wearable interconnect.
 *
 * - Push default **on**: new readings go out when Mi Fitness is paired.
 * - [isLaunchWearAppEnabled] default **on**: Vela RPK has no interconnect
 *   background mode and no silent file-write path, so auto face updates need
 *   a brief `launchWearApp` (WatchDrip / band10-cgm). Turn off only if you
 *   prefer silent `sendMessage` and will open 知糖 by hand to sync.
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

    /**
     * When true, new-reading pushes may briefly open the band RPK so it can
     * write `cgm.txt` for the Lua face. Default **on** (face-first).
     */
    @JvmStatic
    fun isLaunchWearAppEnabled(context: Context? = Applic.app): Boolean {
        val ctx = context ?: return true
        return prefs(ctx).getBoolean(KEY_LAUNCH_WEAR_APP, true)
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
