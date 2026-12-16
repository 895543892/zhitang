package com.zkcarl.zhitang.data.journal

import android.content.BroadcastReceiver
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import com.zkcarl.zhitang.Log
import java.security.MessageDigest

/**
 * Trusted packages that may inject AAPS journal treatments into 知糖.
 *
 * Broadcasts stay exported so AAPS can deliver `info.nightscout.client.*`, but the
 * payload is insulin / carbs — untrusted senders must be dropped.
 *
 * Trust requires **exact** package id (no prefixes) **and** a matching signing-certificate
 * SHA-256 digest. Built-in pins cover known official release keys; self-built AAPS must be
 * pinned via [addUserTrusted] / [trustInstalledExactPackages] (called when the user enables
 * AAPS journal import).
 */
object AapsSenderAllowlist {
    private const val TAG = "AapsSenderAllowlist"
    private const val PREFS_NAME = "com.zkcarl.zhitang_preferences"
    private const val PREF_USER_TRUSTED = "journal_aaps_trusted_senders_v1"

    /**
     * Official / common AAPS and NSClient package ids we recognise.
     * Forks must be added explicitly by the user (package + cert digest).
     */
    val exactPackages: Set<String> = setOf(
        "info.nightscout.androidaps",
        "info.nightscout.androidaps.pumpcontrol",
        "info.nightscout.androidaps.nsclient",
        "info.nightscout.client",
        "info.nightscout.aaps",
        "org.nightscout.insulin",
    )

    /**
     * SHA-256 digests (lowercase hex, no colons) of known official release signing certs.
     * Full AAPS is almost always user-signed, so pins live in user prefs after the import
     * toggle snapshots the installed package. Add GitHub-release AAPSClient digests here
     * when a stable project signing key is published.
     */
    private val builtinPins: Map<String, Set<String>> = emptyMap()

    /** Exact package id only — no prefix matching. */
    fun isAllowedPackage(packageName: String?): Boolean {
        val pkg = packageName?.trim().orEmpty()
        if (pkg.isEmpty()) return false
        return pkg in exactPackages
    }

    /**
     * Resolve the broadcast sender and check exact package + cert digest.
     * Returns false when the sender cannot be identified or is not trusted.
     */
    fun isTrustedSender(receiver: BroadcastReceiver, context: Context): Boolean {
        val uid = resolveSenderUid(receiver)
        val pkg = resolveSenderPackage(receiver, context, uid)
        if (pkg.isNullOrEmpty()) {
            Log.w(TAG, "Rejected AAPS journal broadcast: sender package unknown")
            return false
        }
        if (uid != null && uid > 0) {
            val uidPackages = runCatching {
                context.packageManager.getPackagesForUid(uid)?.toList().orEmpty()
            }.getOrDefault(emptyList())
            if (uidPackages.isNotEmpty() && pkg !in uidPackages) {
                Log.w(TAG, "Rejected AAPS journal broadcast: package=$pkg not owned by uid=$uid")
                return false
            }
        }
        val digests = signingCertSha256Hexes(context, pkg)
        val trusted = isTrustedPackageAndCert(context, pkg, digests)
        if (!trusted) {
            Log.w(
                TAG,
                "Rejected AAPS journal broadcast from package=$pkg certs=${digests.joinToString(",")}"
            )
        }
        return trusted
    }

    fun isTrustedPackageAndCert(
        context: Context,
        packageName: String?,
        certSha256Hexes: Collection<String>
    ): Boolean {
        val pkg = packageName?.trim().orEmpty()
        if (pkg.isEmpty() || certSha256Hexes.isEmpty()) return false
        val normalized = certSha256Hexes.map { normalizeHex(it) }.filter { it.length == 64 }.toSet()
        if (normalized.isEmpty()) return false
        val accepted = acceptedDigestsFor(context, pkg)
        return normalized.any { it in accepted }
    }

    /** Digests accepted for [packageName]: builtin pins ∪ user pins. */
    fun acceptedDigestsFor(context: Context, packageName: String): Set<String> {
        val pkg = packageName.trim()
        val out = linkedSetOf<String>()
        builtinPins[pkg]?.let { out.addAll(it) }
        for (entry in userTrustedEntries(context)) {
            if (entry.packageName == pkg) out.add(entry.certSha256Hex)
        }
        return out
    }

    data class TrustedEntry(val packageName: String, val certSha256Hex: String)

    fun userTrustedEntries(context: Context): List<TrustedEntry> {
        val raw = context
            .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getStringSet(PREF_USER_TRUSTED, emptySet())
            .orEmpty()
        return raw.mapNotNull { line ->
            val sep = line.indexOf('|')
            if (sep <= 0 || sep >= line.length - 1) return@mapNotNull null
            val pkg = line.substring(0, sep).trim()
            val hex = normalizeHex(line.substring(sep + 1))
            if (pkg.isEmpty() || hex.length != 64) null else TrustedEntry(pkg, hex)
        }
    }

    /** @return true when a new entry was stored. */
    fun addUserTrusted(context: Context, packageName: String, certSha256Hex: String): Boolean {
        val pkg = packageName.trim()
        val hex = normalizeHex(certSha256Hex)
        if (pkg.isEmpty() || hex.length != 64) return false
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val key = "$pkg|$hex"
        val next = prefs.getStringSet(PREF_USER_TRUSTED, emptySet()).orEmpty().toMutableSet()
        if (!next.add(key)) return false
        prefs.edit().putStringSet(PREF_USER_TRUSTED, next).apply()
        return true
    }

    fun removeUserTrusted(context: Context, packageName: String, certSha256Hex: String? = null) {
        val pkg = packageName.trim()
        val hex = certSha256Hex?.let(::normalizeHex)
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val cur = prefs.getStringSet(PREF_USER_TRUSTED, emptySet()).orEmpty()
        val next = if (hex == null) {
            cur.filterNot { it.startsWith("$pkg|") }.toSet()
        } else {
            cur - "$pkg|$hex"
        }
        prefs.edit().putStringSet(PREF_USER_TRUSTED, next).apply()
    }

    /**
     * Snapshot signing certs of installed packages that are on the exact allowlist
     * (or an already user-trusted package name). Call when the user explicitly enables
     * AAPS journal import — that is the trust grant; no UI beyond the existing toggle.
     */
    fun trustInstalledExactPackages(context: Context): Int {
        var added = 0
        val candidates = exactPackages + userTrustedEntries(context).map { it.packageName }.toSet()
        for (pkg in candidates) {
            if (!isPackageInstalled(context, pkg)) continue
            for (hex in signingCertSha256Hexes(context, pkg)) {
                if (addUserTrusted(context, pkg, hex)) added++
            }
        }
        if (added > 0) {
            Log.i(TAG, "Pinned $added AAPS signing certificate(s) from installed packages")
        }
        return added
    }

    fun resolveSenderPackage(receiver: BroadcastReceiver, context: Context): String? =
        resolveSenderPackage(receiver, context, resolveSenderUid(receiver))

    private fun resolveSenderPackage(
        receiver: BroadcastReceiver,
        context: Context,
        uid: Int?
    ): String? {
        if (Build.VERSION.SDK_INT >= 34) {
            receiver.sentFromPackage?.trim()?.takeIf { it.isNotEmpty() }?.let { return it }
        }
        if (uid != null && uid > 0) {
            packageForUid(context, uid)?.let { return it }
        }
        return null
    }

    private fun resolveSenderUid(receiver: BroadcastReceiver): Int? {
        if (Build.VERSION.SDK_INT >= 34) {
            val uid = receiver.sentFromUid
            if (uid > 0) return uid
        }
        return sendingUidReflect(receiver)?.takeIf { it > 0 }
    }

    private fun packageForUid(context: Context, uid: Int): String? {
        return try {
            val packages = context.packageManager.getPackagesForUid(uid) ?: return null
            packages.firstOrNull {
                isAllowedPackage(it) || userTrustedEntries(context).any { e -> e.packageName == it }
            } ?: packages.firstOrNull()
        } catch (_: PackageManager.NameNotFoundException) {
            null
        } catch (_: Throwable) {
            null
        }
    }

    /**
     * Best-effort pre-API-34 sender uid. PendingResult.getSendingUid is not public on
     * older SDKs; reflection keeps medical imports from accepting anonymous broadcasts.
     */
    private fun sendingUidReflect(receiver: BroadcastReceiver): Int? {
        return try {
            val pendingField = BroadcastReceiver::class.java.getDeclaredField("mPendingResult").apply {
                isAccessible = true
            }
            val pending = pendingField.get(receiver) ?: return null
            val method = pending.javaClass.methods.firstOrNull {
                it.name == "getSendingUid" && it.parameterCount == 0
            } ?: return null
            (method.invoke(pending) as? Int)?.takeIf { it > 0 }
        } catch (_: Throwable) {
            null
        }
    }

    fun signingCertSha256Hexes(context: Context, packageName: String): List<String> {
        val certs = signingCertificates(context, packageName)
        if (certs.isEmpty()) return emptyList()
        val md = MessageDigest.getInstance("SHA-256")
        return certs.map { cert ->
            md.reset()
            normalizeHex(md.digest(cert).joinToString("") { "%02x".format(it) })
        }
    }

    @Suppress("DEPRECATION")
    private fun signingCertificates(context: Context, packageName: String): List<ByteArray> {
        val pm = context.packageManager
        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                val info = pm.getPackageInfo(packageName, PackageManager.GET_SIGNING_CERTIFICATES)
                val signing = info.signingInfo ?: return emptyList()
                val signers = if (signing.hasMultipleSigners()) {
                    signing.apkContentsSigners
                } else {
                    signing.signingCertificateHistory
                }
                signers?.map { it.toByteArray() }.orEmpty()
            } else {
                val info = pm.getPackageInfo(packageName, PackageManager.GET_SIGNATURES)
                info.signatures?.map { it.toByteArray() }.orEmpty()
            }
        } catch (_: PackageManager.NameNotFoundException) {
            emptyList()
        } catch (_: Throwable) {
            emptyList()
        }
    }

    private fun isPackageInstalled(context: Context, packageName: String): Boolean =
        runCatching {
            context.packageManager.getPackageInfo(packageName, 0)
            true
        }.getOrDefault(false)

    private fun normalizeHex(hex: String): String =
        hex.trim().replace(":", "").lowercase()
}
