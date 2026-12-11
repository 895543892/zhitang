package com.zkcarl.zhitang.license

import android.content.Context
import android.util.Base64
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONObject
import com.zkcarl.zhitang.Applic
import com.zkcarl.zhitang.Log
import java.nio.charset.StandardCharsets
import java.security.MessageDigest
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec

/**
 * Offline commercial license / entitlement.
 *
 * Key format: `ZT1.<base64url(json)>.<base64url(hmac-sha256)>`
 * JSON fields:
 *   d — device id, `"*"` for any device, or exact match
 *   p — plan id (`pro`, …)
 *   e — expiry epoch millis; `0` = never
 *   i — issued-at epoch millis (optional)
 */
object LicenseManager {
    private const val LOG_ID = "LicenseManager"
    private const val PREFS = "zhitang_license"
    private const val KEY_PAYLOAD = "license_key"

    data class Status(
        val entitled: Boolean,
        val enforcementEnabled: Boolean,
        val hasLicense: Boolean,
        val plan: String?,
        val expiresAtMs: Long?,
        val deviceId: String,
        val message: String,
    )

    /**
     * Temporary kill-switch: when false, every FeatureGate / pipeline gate treats the
     * install as entitled. Flip back to true to restore commercial enforcement.
     */
    private const val ENFORCEMENT_ENABLED = false

    private val _status = MutableStateFlow(
        Status(
            entitled = !ENFORCEMENT_ENABLED,
            enforcementEnabled = ENFORCEMENT_ENABLED,
            hasLicense = false,
            plan = null,
            expiresAtMs = null,
            deviceId = "",
            message = if (ENFORCEMENT_ENABLED) "locked" else "unenforced",
        )
    )
    val status: StateFlow<Status> = _status.asStateFlow()

    @Volatile
    private var appContext: Context? = null

    @Volatile
    private var initialized = false

    @Volatile
    private var lastEvalElapsed = 0L

    @JvmStatic
    fun init(context: Context) {
        appContext = context.applicationContext
        initialized = true
        refresh(context.applicationContext)
    }

    @JvmStatic
    fun isEntitled(): Boolean {
        if (!isEnforcementEnabled()) return true
        if (!initialized) return true
        val ctx = appContext
        val now = android.os.SystemClock.elapsedRealtime()
        if (ctx != null && now - lastEvalElapsed > 1_500L) {
            refresh(ctx)
            lastEvalElapsed = now
        }
        return _status.value.entitled
    }

    @JvmStatic
    fun isEnforcementEnabled(): Boolean = ENFORCEMENT_ENABLED

    @JvmStatic
    fun currentLicenseKey(context: Context): String =
        prefs(context).getString(KEY_PAYLOAD, "").orEmpty()

    @JvmStatic
    fun activate(context: Context, rawKey: String): String? {
        val key = rawKey.trim().replace("\\s+".toRegex(), "")
        if (key.isEmpty()) return "empty"
        val deviceId = InstallDeviceId.get(context)
        val parsed = verifyKey(key, deviceId) ?: return "invalid"
        if (parsed.expiresAtMs > 0L && parsed.expiresAtMs < trustedNow(context)) {
            return "expired"
        }
        prefs(context).edit().putString(KEY_PAYLOAD, key).apply()
        refresh(context)
        if (_status.value.entitled) {
            LicenseRuntime.onActivated(context)
        }
        return if (_status.value.entitled) null else "invalid"
    }

    @JvmStatic
    fun clearLicense(context: Context) {
        prefs(context).edit().remove(KEY_PAYLOAD).apply()
        refresh(context)
    }

    @JvmStatic
    fun refresh(context: Context? = appContext) {
        val ctx = context ?: return
        val deviceId = InstallDeviceId.get(ctx)
        val envOk = LicenseIntegrity.environmentOk(ctx)
        val now = trustedNow(ctx)
        val clockOk = LicenseIntegrity.clockOk(ctx, now)
        val key = prefs(ctx).getString(KEY_PAYLOAD, "").orEmpty()
        val parsed = key.takeIf { it.isNotBlank() }?.let { verifyKey(it, deviceId) }
        val licenseValid = parsed != null && (parsed.expiresAtMs <= 0L || parsed.expiresAtMs >= now)
        val enforce = isEnforcementEnabled()
        val entitled = if (!enforce) true else (envOk && clockOk && licenseValid)
        val message = when {
            !enforce -> "unenforced"
            !envOk || !clockOk -> "locked"
            licenseValid -> "licensed"
            parsed != null -> "expired"
            else -> "locked"
        }
        lastEvalElapsed = android.os.SystemClock.elapsedRealtime()
        _status.value = Status(
            entitled = entitled,
            enforcementEnabled = enforce,
            hasLicense = licenseValid && envOk && clockOk,
            plan = parsed?.plan,
            expiresAtMs = parsed?.expiresAtMs?.takeIf { it > 0L },
            deviceId = deviceId,
            message = message,
        )
    }

    private data class ParsedLicense(
        val plan: String,
        val expiresAtMs: Long,
        val deviceBinding: String,
    )

    private fun verifyKey(key: String, deviceId: String): ParsedLicense? {
        val parts = key.split('.')
        if (parts.size != 3 || parts[0] != "ZT1") return null
        val payloadBytes = decodeBase64Url(parts[1]) ?: return null
        val sigBytes = decodeBase64Url(parts[2]) ?: return null
        val expected = hmac(payloadBytes) ?: return null
        if (!MessageDigest.isEqual(expected, sigBytes)) return null
        return try {
            val json = JSONObject(String(payloadBytes, StandardCharsets.UTF_8))
            val binding = json.optString("d", "*")
            if (!deviceMatches(binding, deviceId)) return null
            ParsedLicense(
                plan = json.optString("p", "pro").ifBlank { "pro" },
                expiresAtMs = json.optLong("e", 0L),
                deviceBinding = binding,
            )
        } catch (t: Throwable) {
            Log.stack(LOG_ID, "verifyKey parse", t)
            null
        }
    }

    private fun hmac(data: ByteArray): ByteArray? {
        val javaMac = hmacJava(data)
        if (Applic.nativesLoaded() || LicenseNative.available) {
            val nativeMac = LicenseNative.hmacOrNull(data) ?: return null
            if (!MessageDigest.isEqual(javaMac, nativeMac)) return null
            return nativeMac
        }
        return javaMac
    }

    private fun hmacJava(data: ByteArray): ByteArray {
        val mac = Mac.getInstance("HmacSHA256")
        mac.init(SecretKeySpec(LicenseSecrets.hmacSecret(), "HmacSHA256"))
        return mac.doFinal(data)
    }

    private fun deviceMatches(binding: String, deviceId: String): Boolean {
        if (binding == "*" || binding.isBlank()) return true
        return deviceId.equals(binding, ignoreCase = true)
    }

    private fun trustedNow(context: Context): Long {
        val now = System.currentTimeMillis()
        val last = prefs(context).getLong("last_seen_ms", 0L)
        return if (last > now) last else now
    }

    private fun prefs(context: Context) =
        context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    private fun decodeBase64Url(value: String): ByteArray? = try {
        Base64.decode(value, Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING)
    } catch (_: Throwable) {
        null
    }

    fun signForTests(payloadJson: String): String {
        val payload = payloadJson.toByteArray(StandardCharsets.UTF_8)
        val sig = hmacJava(payload)
        return "ZT1.${encodeBase64Url(payload)}.${encodeBase64Url(sig)}"
    }

    private fun encodeBase64Url(bytes: ByteArray): String =
        Base64.encodeToString(bytes, Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING)
}
