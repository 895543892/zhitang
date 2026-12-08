package com.zkcarl.zhitang.license

import android.content.Context
import android.provider.Settings
import java.util.UUID

/**
 * Stable per-install device id for license binding.
 *
 * Prefers ANDROID_ID; falls back to a persisted UUID when ANDROID_ID is missing
 * (emulator / privacy-restricted builds).
 */
object InstallDeviceId {
    private const val PREFS = "zhitang_license"
    private const val KEY_FALLBACK = "install_uuid"

    @JvmStatic
    fun get(context: Context): String {
        val androidId = runCatching {
            Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
        }.getOrNull()?.trim().orEmpty()
        if (androidId.isNotEmpty() && androidId != "9774d56d682e549c") {
            return androidId
        }
        val prefs = context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val existing = prefs.getString(KEY_FALLBACK, null)
        if (!existing.isNullOrBlank()) return existing
        val created = UUID.randomUUID().toString().replace("-", "")
        prefs.edit().putString(KEY_FALLBACK, created).apply()
        return created
    }

    /** Short display form for the license screen / support tickets. */
    @JvmStatic
    fun display(context: Context): String {
        val id = get(context)
        return if (id.length <= 12) id else id.take(4) + "…" + id.takeLast(4)
    }
}
