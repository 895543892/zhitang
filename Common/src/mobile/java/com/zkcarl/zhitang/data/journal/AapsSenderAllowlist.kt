package com.zkcarl.zhitang.data.journal

import android.content.BroadcastReceiver
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import com.zkcarl.zhitang.Log

/**
 * Trusted packages that may inject AAPS journal treatments into 知糖.
 *
 * Broadcasts stay exported so AAPS can deliver `info.nightscout.client.*`, but the
 * payload is insulin / carbs — untrusted senders must be dropped.
 */
object AapsSenderAllowlist {
    private const val TAG = "AapsSenderAllowlist"

    /** Official / common AAPS and NSClient package ids and forks we accept. */
    private val exactPackages = setOf(
        "info.nightscout.androidaps",
        "info.nightscout.androidaps.pumpcontrol",
        "info.nightscout.androidaps.nsclient",
        "info.nightscout.client",
        "info.nightscout.aaps",
        "org.nightscout.insulin",
    )

    private val packagePrefixes = listOf(
        "info.nightscout.",
        "org.nightscout.",
    )

    fun isAllowedPackage(packageName: String?): Boolean {
        val pkg = packageName?.trim().orEmpty()
        if (pkg.isEmpty()) return false
        if (pkg in exactPackages) return true
        return packagePrefixes.any { pkg.startsWith(it) }
    }

    /**
     * Resolve the broadcast sender and check the allowlist.
     * Returns false when the sender cannot be identified or is not trusted.
     */
    fun isTrustedSender(receiver: BroadcastReceiver, context: Context): Boolean {
        val pkg = resolveSenderPackage(receiver, context)
        val trusted = isAllowedPackage(pkg)
        if (!trusted) {
            Log.w(TAG, "Rejected AAPS journal broadcast from package=${pkg ?: "<unknown>"}")
        }
        return trusted
    }

    fun resolveSenderPackage(receiver: BroadcastReceiver, context: Context): String? {
        if (Build.VERSION.SDK_INT >= 34) {
            receiver.sentFromPackage?.trim()?.takeIf { it.isNotEmpty() }?.let { return it }
            val uid = receiver.sentFromUid
            if (uid > 0) {
                packageForUid(context, uid)?.let { return it }
            }
        }
        sendingUidReflect(receiver)?.takeIf { it > 0 }?.let { uid ->
            packageForUid(context, uid)?.let { return it }
        }
        return null
    }

    private fun packageForUid(context: Context, uid: Int): String? {
        return try {
            context.packageManager.getPackagesForUid(uid)
                ?.firstOrNull { isAllowedPackage(it) }
                ?: context.packageManager.getPackagesForUid(uid)?.firstOrNull()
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
            val method = pending.javaClass.methods.firstOrNull { it.name == "getSendingUid" && it.parameterCount == 0 }
                ?: return null
            (method.invoke(pending) as? Int)?.takeIf { it > 0 }
        } catch (_: Throwable) {
            null
        }
    }
}
