package com.zkcarl.zhitang.license

import android.content.Context
import com.zkcarl.zhitang.Applic

/** JNI bridge into `license_guard.cpp`. Names stay stable for RegisterNatives. */
internal object LicenseNative {
    @Volatile
    var available: Boolean = false
        private set

    init {
        available = runCatching {
            if (!Applic.nativesLoaded()) {
                System.loadLibrary("g")
            }
            true
        }.getOrDefault(false)
    }

    @JvmStatic
    external fun hmacSha256(data: ByteArray): ByteArray?

    @JvmStatic
    external fun apkIntact(context: Context): Boolean

    @JvmStatic
    external fun runtimeHostile(): Boolean

    fun hmacOrNull(data: ByteArray): ByteArray? {
        if (!available && Applic.nativesLoaded()) available = true
        if (!available) return null
        return runCatching { hmacSha256(data) }.getOrNull()
    }
}
