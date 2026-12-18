package com.zkcarl.zhitang.hyperos

import android.content.Context
import android.content.SharedPreferences
import com.zkcarl.zhitang.Applic

/**
 * Toggle for posting the latest glucose frame onto HyperOS Super Island /
 * Focus Notification via [HyperOsIslandPush] — built into 知糖, no HyperBridge.
 *
 * Default **off**. Global/EEA HyperOS 3+ often works directly; CN ROMs that
 * whitelist Focus apps may need Shizuku authorized (settings → System enhancement).
 */
object HyperOsIslandSettings {
    const val PREFS = "com.zkcarl.zhitang_preferences"
    const val KEY_ENABLED = "hyperos_island_enabled"

    private fun prefs(context: Context): SharedPreferences =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    @JvmStatic
    fun isEnabled(context: Context? = Applic.app): Boolean {
        val ctx = context ?: return false
        return prefs(ctx).getBoolean(KEY_ENABLED, false)
    }

    @JvmStatic
    fun setEnabled(context: Context, enabled: Boolean) {
        prefs(context).edit().putBoolean(KEY_ENABLED, enabled).apply()
        if (enabled) {
            HyperOsIslandPush.onEnabled(context)
        } else {
            HyperOsIslandPush.onDisabled(context)
        }
    }
}
