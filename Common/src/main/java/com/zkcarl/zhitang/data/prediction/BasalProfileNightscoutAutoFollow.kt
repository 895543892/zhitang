package com.zkcarl.zhitang.data.prediction

import android.content.Context
import com.zkcarl.zhitang.Log
import com.zkcarl.zhitang.drivers.nightscout.NightscoutBasalProfileClient
import com.zkcarl.zhitang.settings.SettingsRegistry

/**
 * When enabled, refreshes the local basal profile from the Nightscout follower
 * `/api/v1/profile` document. Intended to ride the follower's existing poll —
 * not a separate alarm.
 */
object BasalProfileNightscoutAutoFollow {
    private const val TAG = "BasalNsAutoFollow"

    fun isEnabled(context: Context): Boolean =
        SettingsRegistry.BASAL_NS_AUTO_FOLLOW.readBool(context)

    fun setEnabled(context: Context, enabled: Boolean) {
        val prefs = context.getSharedPreferences(SettingsRegistry.FILE, Context.MODE_PRIVATE)
        prefs.edit().putBoolean(SettingsRegistry.BASAL_NS_AUTO_FOLLOW.key, enabled).apply()
    }

    /**
     * Fetch + import when the toggle is on and the follower credentials work.
     * No-ops (and returns false) when disabled, misconfigured, or unchanged.
     */
    fun maybeSync(context: Context): Boolean {
        if (!isEnabled(context)) return false
        return runCatching {
            val json = NightscoutBasalProfileClient.fetchProfileJson(context) ?: return false
            val imported = BasalProfileImport.fromJsonText(json) ?: return false
            val prefs = context.getSharedPreferences(SettingsRegistry.FILE, Context.MODE_PRIVATE)
            val current = BasalProfileStore.load(prefs)
            if (current.encode() == imported.encode()) return false
            BasalProfileStore.save(prefs, imported)
            runCatching { com.zkcarl.zhitang.WearPrefsSync.push() }
            runCatching { com.zkcarl.zhitang.UiRefreshBus.requestDataRefresh() }
            Log.i(TAG, "Basal profile updated from Nightscout follower")
            true
        }.onFailure { t ->
            Log.w(TAG, "Basal auto-follow skipped: ${t.message}")
        }.getOrDefault(false)
    }
}
