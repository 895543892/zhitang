package com.zkcarl.zhitang.shizuku

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import androidx.core.content.ContextCompat
import rikka.shizuku.Shizuku

/**
 * Optional Shizuku gate. Core CGM reading never depends on this — readiness and
 * diagnostics only use it when the user has already installed and authorized Shizuku.
 */
object ShizukuAccess {
    const val SHIZUKU_PACKAGE = "moe.shizuku.privileged.api"
    const val PERMISSION_REQUEST_CODE = 0x5A11

    enum class State {
        NotInstalled,
        NotRunning,
        NeedPermission,
        Ready,
    }

    fun state(): State {
        return try {
            if (!Shizuku.pingBinder()) {
                // Binder absent: either not installed or service not started.
                // Callers that need to distinguish install vs run should use [isPackageInstalled].
                State.NotRunning
            } else if (Shizuku.checkSelfPermission() != PackageManager.PERMISSION_GRANTED) {
                State.NeedPermission
            } else {
                State.Ready
            }
        } catch (_: Throwable) {
            State.NotRunning
        }
    }

    fun isReady(): Boolean = state() == State.Ready

    fun isPackageInstalled(context: Context): Boolean {
        return runCatching {
            context.packageManager.getPackageInfo(SHIZUKU_PACKAGE, 0)
            true
        }.getOrDefault(false)
    }

    fun resolveState(context: Context): State {
        if (!isPackageInstalled(context)) return State.NotInstalled
        return state()
    }

    fun requestPermission() {
        runCatching { Shizuku.requestPermission(PERMISSION_REQUEST_CODE) }
    }

    fun addPermissionListener(listener: Shizuku.OnRequestPermissionResultListener) {
        runCatching { Shizuku.addRequestPermissionResultListener(listener) }
    }

    fun removePermissionListener(listener: Shizuku.OnRequestPermissionResultListener) {
        runCatching { Shizuku.removeRequestPermissionResultListener(listener) }
    }

    fun openShizukuApp(context: Context): Boolean {
        val launch = context.packageManager.getLaunchIntentForPackage(SHIZUKU_PACKAGE)
        return if (launch != null) {
            context.startActivity(launch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
            true
        } else {
            false
        }
    }

    fun openShizukuStoreListing(context: Context): Boolean {
        val market = Intent(
            Intent.ACTION_VIEW,
            Uri.parse("market://details?id=$SHIZUKU_PACKAGE"),
        ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        val web = Intent(
            Intent.ACTION_VIEW,
            Uri.parse("https://shizuku.rikka.app/"),
        ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        return runCatching { context.startActivity(market) }.isSuccess ||
            runCatching { context.startActivity(web) }.isSuccess
    }

    fun hasRuntimePermission(context: Context, permission: String): Boolean =
        ContextCompat.checkSelfPermission(context, permission) == PackageManager.PERMISSION_GRANTED
}
