package com.zkcarl.zhitang.hyperos

import android.content.Context
import android.os.IBinder
import com.zkcarl.zhitang.Log
import com.zkcarl.zhitang.shizuku.ShizukuAccess
import kotlinx.coroutines.delay
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import rikka.shizuku.ShizukuBinderWrapper
import rikka.shizuku.SystemServiceHelper
import java.util.concurrent.ConcurrentHashMap

/**
 * CN HyperOS Focus / MiPush auth bypass (HyperBridge-compatible):
 * briefly deny networking for `com.xiaomi.xmsf` so Focus validation fails open,
 * post the notification, then restore after SystemUI has ingested it.
 *
 * Timing matches HyperBridge [ShizukuManager.notifyInPlace]: ~50ms gate,
 * ~1000ms restore. Soft-fails when Shizuku / firewall APIs are missing.
 */
object HyperOsIslandCnBypass {
    private const val LOG_ID = "HyperOsIslandCn"
    private const val XMSF_PACKAGE = "com.xiaomi.xmsf"
    private const val OEM_DENY_CHAIN = 9
    private const val RULE_ALLOW = 0
    private const val RULE_DENY = 2
    private const val GATE_SETTLE_MS = 50L
    private const val RESTORE_AFTER_MS = 1_000L

    private val mutex = Mutex()
    private val hooked = ConcurrentHashMap<String, Any>()

    data class GateResult(val gated: Boolean, val detail: String)

    suspend fun <T> withBypass(context: Context, block: suspend () -> T): Pair<T, GateResult> {
        if (!ShizukuAccess.isReady()) {
            return block() to GateResult(false, "shizuku-not-ready")
        }
        return mutex.withLock {
            val uid = xmsfUid(context)
            if (uid == null) {
                return@withLock block() to GateResult(false, "xmsf-missing")
            }
            val gate = runCatching {
                setUidNetworking(uid, enabled = false)
                GateResult(true, "xmsf-uid=$uid-denied")
            }.getOrElse {
                Log.w(LOG_ID, "XMSF gate failed: ${it.message}")
                GateResult(false, "gate-fail:${it.message}")
            }
            try {
                if (gate.gated) delay(GATE_SETTLE_MS)
                val value = block()
                value to gate
            } finally {
                if (gate.gated) {
                    delay(RESTORE_AFTER_MS)
                    runCatching { setUidNetworking(uid, enabled = true) }
                        .onFailure { Log.w(LOG_ID, "XMSF restore failed: ${it.message}") }
                        .onSuccess { Log.i(LOG_ID, "XMSF networking restored uid=$uid") }
                }
            }
        }
    }

    private fun xmsfUid(context: Context): Int? =
        runCatching {
            context.packageManager.getPackageUid(XMSF_PACKAGE, 0)
        }.getOrNull()

    private fun setUidNetworking(uid: Int, enabled: Boolean) {
        val rule = if (enabled) RULE_ALLOW else RULE_DENY
        val errors = ArrayList<String>(2)
        runCatching {
            val cm = hookedService(
                Context.CONNECTIVITY_SERVICE,
                "android.net.IConnectivityManager\$Stub",
            )
            if (!enabled) {
                invokeNamed(cm, "setFirewallChainEnabled", OEM_DENY_CHAIN, true)
            }
            invokeNamed(cm, "setUidFirewallRule", OEM_DENY_CHAIN, uid, rule)
            Log.i(LOG_ID, "XMSF uid=$uid networking=${if (enabled) "on" else "off"} via Connectivity")
            return
        }.onFailure { errors += "cm:${it.message}" }

        runCatching {
            val nm = hookedService(
                "network_management",
                "android.os.INetworkManagementService\$Stub",
            )
            if (!enabled) {
                invokeNamed(nm, "setFirewallChainEnabled", OEM_DENY_CHAIN, true)
            }
            runCatching {
                invokeNamed(nm, "setUidFirewallRule", OEM_DENY_CHAIN, uid, rule)
            }.getOrElse {
                invokeNamed(nm, "setFirewallUidRule", OEM_DENY_CHAIN, uid, rule)
            }
            Log.i(LOG_ID, "XMSF uid=$uid networking=${if (enabled) "on" else "off"} via NetMgmt")
            return
        }.onFailure { errors += "nm:${it.message}" }

        throw IllegalStateException(errors.joinToString(" | "))
    }

    private fun hookedService(serviceName: String, stubClassName: String): Any {
        hooked[stubClassName]?.let { return it }
        synchronized(this) {
            hooked[stubClassName]?.let { return it }
            val original: IBinder = SystemServiceHelper.getSystemService(serviceName)
                ?: throw IllegalStateException("$serviceName binder null")
            val wrapper: IBinder = ShizukuBinderWrapper(original)
            val stub = Class.forName(stubClassName)
            val asInterface = stub.getMethod("asInterface", IBinder::class.java)
            val hookedSvc = asInterface.invoke(null, wrapper)
                ?: throw IllegalStateException("$stubClassName.asInterface null")
            hooked[stubClassName] = hookedSvc
            return hookedSvc
        }
    }

    private fun invokeNamed(target: Any, name: String, vararg args: Any) {
        val method = target.javaClass.methods.firstOrNull {
            it.name == name && it.parameterCount == args.size
        } ?: throw NoSuchMethodException("$name/${args.size} on ${target.javaClass.name}")
        method.isAccessible = true
        val adapted = Array(args.size) { i ->
            val expected = method.parameterTypes[i]
            val arg = args[i]
            when {
                expected == Int::class.javaPrimitiveType && arg is Int -> arg
                expected == Boolean::class.javaPrimitiveType && arg is Boolean -> arg
                expected == Boolean::class.javaPrimitiveType && arg is Number -> arg.toInt() != 0
                expected == Int::class.javaPrimitiveType && arg is Boolean -> if (arg) 1 else 0
                else -> arg
            }
        }
        method.invoke(target, *adapted)
    }
}
