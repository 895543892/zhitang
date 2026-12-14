package com.zkcarl.zhitang.drivers.icanhealth

import android.content.SharedPreferences
import com.zkcarl.zhitang.security.SecurePreferenceStrings

/**
 * Keystore-backed helpers for iCan cloud secrets and per-sensor AES session keys.
 * Pref keys stay the same; values migrate to `ks1:` on first successful read/write.
 */
internal object ICanHealthSecurePrefs {
    const val ALIAS_CLOUD_APP_SECRET = "zhitang_ican_cloud_app_secret"
    const val ALIAS_AES_KEY = "zhitang_ican_aes_key"

    fun getCloudAppSecret(prefs: SharedPreferences): String =
        SecurePreferenceStrings.get(
            prefs,
            ICanHealthConstants.PREF_CLOUD_APP_SECRET,
            ALIAS_CLOUD_APP_SECRET,
        )

    fun getAesKey(prefs: SharedPreferences, prefKey: String): String? =
        SecurePreferenceStrings.getOrNull(prefs, prefKey, ALIAS_AES_KEY)

    fun putAesKey(prefs: SharedPreferences, prefKey: String, value: String?) {
        SecurePreferenceStrings.put(prefs, prefKey, ALIAS_AES_KEY, value)
    }

    fun putAesKey(
        editor: SharedPreferences.Editor,
        prefKey: String,
        value: String?,
    ): SharedPreferences.Editor =
        SecurePreferenceStrings.putBlocking(editor, prefKey, ALIAS_AES_KEY, value)
}
