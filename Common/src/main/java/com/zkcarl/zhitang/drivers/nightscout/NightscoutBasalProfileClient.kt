package com.zkcarl.zhitang.drivers.nightscout

import android.content.Context
import java.net.HttpURLConnection
import java.net.URL

/**
 * One-shot GET of Nightscout `/api/v1/profile` using the follower credentials.
 * Returns the raw JSON body (store document or array) for [com.zkcarl.zhitang.data.prediction.BasalProfileImport].
 */
object NightscoutBasalProfileClient {
    private const val CONNECT_TIMEOUT_MS = 15_000
    private const val READ_TIMEOUT_MS = 30_000

    fun fetchProfileJson(context: Context): String? {
        val config = NightscoutFollowerRegistry.loadConfig(context)
        if (!config.isUsable) return null
        val base = NightscoutFollowerRegistry.normalizeUrl(config.url)
        if (base.isEmpty()) return null
        // Profile is a v1 document even when entries/treatments use v3.
        val endpoint = "$base/api/v1/profile.json"
        return httpGet(endpoint, config)
    }

    private fun httpGet(endpoint: String, config: NightscoutFollowerRegistry.Config): String? {
        val connection = (URL(endpoint).openConnection() as HttpURLConnection).apply {
            connectTimeout = CONNECT_TIMEOUT_MS
            readTimeout = READ_TIMEOUT_MS
            requestMethod = "GET"
            setRequestProperty("Accept", "application/json")
            setRequestProperty("User-Agent", "Zhitang Nightscout basal profile")
            val bearer = if (config.useV3) {
                NightscoutFollowerV3.authorizationHeader(
                    NightscoutFollowerRegistry.normalizeUrl(config.url),
                    config.secret,
                    System.currentTimeMillis(),
                )
            } else {
                null
            }
            if (bearer != null) {
                setRequestProperty("Authorization", bearer)
            } else {
                NightscoutFollowerRegistry.applyAuth(this, config.secret)
            }
        }
        return try {
            val code = connection.responseCode
            val stream = if (code in 200..299) connection.inputStream else connection.errorStream
            val body = stream?.bufferedReader()?.use { it.readText() }.orEmpty()
            if (code !in 200..299) return null
            body.takeIf { it.isNotBlank() }
        } catch (_: Throwable) {
            null
        } finally {
            connection.disconnect()
        }
    }
}
