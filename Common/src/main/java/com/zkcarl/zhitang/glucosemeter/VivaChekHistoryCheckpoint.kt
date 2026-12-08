package com.zkcarl.zhitang.glucosemeter

import android.content.Context
import com.zkcarl.zhitang.Applic
import com.zkcarl.zhitang.Natives

/**
 * VivaChek FETCH_ALL always returns the whole meter archive. Native persist
 * only accepts timestamps newer than [Natives.GlucoseMeterGetLastTime], so the
 * first successful newest-record save blocked the rest of history.
 *
 * One full import per meter address: reset that watermark, persist oldest
 * first, then keep lastTime as the incremental cursor. Forget-meter clears
 * the flag so a later pairing can dump again. Journal upsert and the 90s
 * native near-duplicate check absorb the one record already stored.
 */
object VivaChekHistoryCheckpoint {
    private const val PREFS = "com.zkcarl.zhitang_preferences"
    private const val KEY_PREFIX = "vgm_full_history_"

    @JvmStatic
    fun prepareImport(meterIndex: Int, address: String?) {
        if (hasCompletedFullImport(address)) return
        Natives.GlucoseMeterSetLastTime(meterIndex, 0L)
    }

    @JvmStatic
    fun markFullImportDone(address: String?) {
        val key = key(address) ?: return
        prefs()?.edit()?.putBoolean(key, true)?.apply()
    }

    @JvmStatic
    fun clear(meterIndex: Int, address: String?) {
        Natives.GlucoseMeterSetLastTime(meterIndex, 0L)
        val key = key(address) ?: return
        prefs()?.edit()?.remove(key)?.apply()
    }

    internal fun hasCompletedFullImport(address: String?): Boolean {
        val key = key(address) ?: return false
        return prefs()?.getBoolean(key, false) == true
    }

    internal fun key(address: String?): String? =
        address?.trim()?.takeIf { it.isNotEmpty() }?.let { KEY_PREFIX + it.uppercase() }

    private fun prefs() =
        Applic.app?.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
}
