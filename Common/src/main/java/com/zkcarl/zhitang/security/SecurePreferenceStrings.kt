package com.zkcarl.zhitang.security

import android.content.SharedPreferences
import com.zkcarl.zhitang.Log

/**
 * Read/write plain strings in SharedPreferences, encrypting at rest with
 * [KeystoreStringCipher] under a `ks1:` prefix. Plain legacy values are
 * accepted on read and rewritten encrypted on the next save.
 */
object SecurePreferenceStrings {
    private const val TAG = "SecurePrefs"
    const val CIPHER_PREFIX = "ks1:"

    fun get(
        prefs: SharedPreferences,
        key: String,
        keystoreAlias: String,
        migrate: Boolean = true,
    ): String {
        val stored = prefs.getString(key, null)?.trim().orEmpty()
        if (stored.isEmpty()) return ""
        if (!stored.startsWith(CIPHER_PREFIX)) {
            if (migrate && stored.isNotEmpty()) {
                put(prefs, key, keystoreAlias, stored)
            }
            return stored
        }
        val payload = stored.removePrefix(CIPHER_PREFIX)
        return KeystoreStringCipher.decrypt(keystoreAlias, payload) ?: run {
            Log.w(TAG, "Decrypt failed for $key; treating as empty")
            ""
        }
    }

    fun getOrNull(
        prefs: SharedPreferences,
        key: String,
        keystoreAlias: String,
        migrate: Boolean = true,
    ): String? = get(prefs, key, keystoreAlias, migrate).takeIf { it.isNotEmpty() }

    fun put(
        prefs: SharedPreferences,
        key: String,
        keystoreAlias: String,
        value: String?,
    ) {
        val plain = value?.trim().orEmpty()
        val editor = prefs.edit()
        if (plain.isEmpty()) {
            editor.remove(key).apply()
            return
        }
        val encrypted = KeystoreStringCipher.encrypt(keystoreAlias, plain)
        if (encrypted == null) {
            Log.w(TAG, "Encrypt failed for $key; storing plaintext fallback")
            editor.putString(key, plain).apply()
            return
        }
        editor.putString(key, CIPHER_PREFIX + encrypted).apply()
    }

    fun putBlocking(
        editor: SharedPreferences.Editor,
        key: String,
        keystoreAlias: String,
        value: String?,
    ): SharedPreferences.Editor {
        val plain = value?.trim().orEmpty()
        if (plain.isEmpty()) {
            editor.remove(key)
            return editor
        }
        val encrypted = KeystoreStringCipher.encrypt(keystoreAlias, plain)
        if (encrypted == null) {
            Log.w(TAG, "Encrypt failed for $key; storing plaintext fallback")
            editor.putString(key, plain)
            return editor
        }
        editor.putString(key, CIPHER_PREFIX + encrypted)
        return editor
    }

    fun readMaybeEncrypted(
        raw: String?,
        keystoreAlias: String,
    ): String {
        val stored = raw?.trim().orEmpty()
        if (stored.isEmpty()) return ""
        if (!stored.startsWith(CIPHER_PREFIX)) return stored
        return KeystoreStringCipher.decrypt(keystoreAlias, stored.removePrefix(CIPHER_PREFIX))
            ?: ""
    }
}
