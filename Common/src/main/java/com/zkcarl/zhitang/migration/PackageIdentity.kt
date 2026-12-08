package com.zkcarl.zhitang.migration

import android.content.Context
import android.content.pm.PackageManager
import android.os.Build

/**
 * The Android applicationId after the 知糖 rebrand, plus the ids this install
 * may still have to pull private files from.
 *
 * Java/JNI stays `com.zkcarl.zhitang` (native `Java_com_zkcarl_zhitang_*`). Only the
 * install identity changes; a different applicationId is a new app as far as
 * Android is concerned, so overlay-update cannot move `/data/data/...`.
 */
object PackageIdentity {
    const val CANONICAL_APPLICATION_ID = "com.zkcarl.zhitang"

    /** Custom permission both the old and new ids declare, signature-protected. */
    const val READ_LEGACY_DATA = "$CANONICAL_APPLICATION_ID.permission.READ_LEGACY_DATA"

    const val LEGACY_APPLICATION_ID = "com.zkcarl.zhitang.ng"

    val LEGACY_APPLICATION_IDS: List<String> = listOf(
        "com.zkcarl.zhitang.ng",
        "com.zkcarl.zhitang.ng.dub",
        "com.zkcarl.zhitang.ng.dub2",
        "com.zkcarl.zhitang.ng.debug",
    )

    fun authorityFor(packageName: String): String = "$packageName.legacydata"

    fun legacyCandidates(currentPackage: String): List<String> =
        LEGACY_APPLICATION_IDS.filter { it != currentPackage }

    fun sameSigningIdentity(context: Context, otherPackage: String): Boolean {
        val self = signingCertificates(context, context.packageName)
        val other = signingCertificates(context, otherPackage)
        if (self.isEmpty() || other.isEmpty()) return false
        return self.any { left -> other.any { right -> left.contentEquals(right) } }
    }

    fun isPackageInstalled(context: Context, packageName: String): Boolean =
        runCatching {
            context.packageManager.getPackageInfo(packageName, 0)
            true
        }.getOrDefault(false)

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
                @Suppress("DEPRECATION")
                val info = pm.getPackageInfo(packageName, PackageManager.GET_SIGNATURES)
                @Suppress("DEPRECATION")
                info.signatures?.map { it.toByteArray() }.orEmpty()
            }
        } catch (_: PackageManager.NameNotFoundException) {
            emptyList()
        }
    }
}
