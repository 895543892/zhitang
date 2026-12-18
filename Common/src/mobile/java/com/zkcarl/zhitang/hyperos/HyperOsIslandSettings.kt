package com.zkcarl.zhitang.hyperos

import android.content.Context
import android.content.SharedPreferences
import com.zkcarl.zhitang.Applic
import com.zkcarl.zhitang.Notify

/**
 * Toggle for posting the latest glucose frame onto HyperOS Super Island /
 * Focus Notification via [HyperOsIslandPush] — built into 知糖, no HyperBridge.
 *
 * Default **off**. Hide-shade / Focus bypass needs Shizuku authorized
 * (settings → System enhancement).
 */
object HyperOsIslandSettings {
    const val PREFS = "com.zkcarl.zhitang_preferences"
    const val KEY_ENABLED = "hyperos_island_enabled"
    /** Hide the island notification from the shade (Focus `isShowNotification=false`). */
    const val KEY_HIDE_SHADE = "hyperos_island_hide_shade"

    private fun prefs(context: Context): SharedPreferences =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    @JvmStatic
    fun isEnabled(context: Context? = Applic.app): Boolean {
        val ctx = context ?: return false
        return prefs(ctx).getBoolean(KEY_ENABLED, false)
    }

    @JvmStatic
    fun setEnabled(context: Context, enabled: Boolean) {
        prefs(context).edit().putBoolean(KEY_ENABLED, enabled).commit()
        if (enabled) {
            HyperOsIslandPush.onEnabled(context)
        } else {
            HyperOsIslandPush.onDisabled(context)
        }
        Notify.showoldglucose()
    }

    /** Default false: keep the island notification visible in the shade. */
    @JvmStatic
    fun hideShade(context: Context? = Applic.app): Boolean {
        val ctx = context ?: return false
        return prefs(ctx).getBoolean(KEY_HIDE_SHADE, false)
    }

    @JvmStatic
    fun setHideShade(context: Context, hide: Boolean) {
        prefs(context).edit().putBoolean(KEY_HIDE_SHADE, hide).commit()
        if (isEnabled(context)) HyperOsIslandPush.forceRepublish(context)
    }
}
