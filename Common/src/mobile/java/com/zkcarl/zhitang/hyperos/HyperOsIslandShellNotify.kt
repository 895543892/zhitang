package com.zkcarl.zhitang.hyperos

import android.os.IBinder
import android.os.Process
import com.zkcarl.zhitang.Log
import com.zkcarl.zhitang.shizuku.ShizukuAccess
import rikka.shizuku.ShizukuBinderWrapper
import rikka.shizuku.SystemServiceHelper

/**
 * Clears a leftover Super Island notification that an earlier build posted as
 * `com.android.shell`. Current posts come from the app itself.
 */
class HyperOsIslandShellNotify private constructor() {
    companion object {
    private const val LOG_ID = "HyperOsIslandShell"
    private const val SHELL_PACKAGE = "com.android.shell"

    @Volatile private var inm: Any? = null

    fun cancel(id: Int) {
        if (!ShizukuAccess.isReady()) return
        runCatching {
            val service = notificationManager()
            val userId = Process.myUid() / 100000
            invokeCancel(service, id, userId)
        }.onFailure {
            inm = null
            Log.w(LOG_ID, "shell cancel failed: ${rootMessage(it)}")
        }
    }

    private fun notificationManager(): Any {
        inm?.let { return it }
        val original: IBinder = SystemServiceHelper.getSystemService("notification")
            ?: throw IllegalStateException("notification binder null")
        val wrapper: IBinder = ShizukuBinderWrapper(original)
        val stub = Class.forName("android.app.INotificationManager\$Stub")
        val service = stub.getMethod("asInterface", IBinder::class.java).invoke(null, wrapper)
            ?: throw IllegalStateException("INotificationManager null")
        inm = service
        return service
    }

    private fun invokeCancel(service: Any, id: Int, userId: Int) {
        val methods = service.javaClass.methods.filter {
            it.name == "cancelNotificationWithTag" || it.name == "cancelNotificationFromListener"
        }
        val cancel = methods.firstOrNull {
            it.name == "cancelNotificationWithTag" && it.parameterCount == 5
        }
        if (cancel != null) {
            cancel.invoke(service, SHELL_PACKAGE, SHELL_PACKAGE, null, id, userId)
            return
        }
        val plain = methods.firstOrNull {
            it.name == "cancelNotificationWithTag" && it.parameterCount == 4
        } ?: return
        plain.invoke(service, SHELL_PACKAGE, null, id, userId)
    }

    private fun rootMessage(error: Throwable): String {
        val root = generateSequence(error) { it.cause }.last()
        return root.message ?: root.javaClass.simpleName
    }
    }
}
