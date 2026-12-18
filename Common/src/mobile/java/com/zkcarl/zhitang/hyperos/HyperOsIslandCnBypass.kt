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
 * CN HyperOS Focus allowlist bypass — same idea as HyperBridge's Shizuku
 * workaround: briefly cut XMSF (`com.xiaomi.xmsf`) networking so MiPush cannot
 * reject a non-whitelisted Focus payload, post the notification, then restore.
 *
 * Uses Shizuku-wrapped Connectivity / NetworkManagement binders. Soft-fails
 * when Shizuku is missing or the OEM firewall API is absent.
 */
object HyperOsIslandCnBypass {
    private const val LOG_ID = "HyperOsIslandCn"
    private const val XMSF_PACKAGE = "com.xiaomi.xmsf"
    /** Common OEM deny / standby firewall chain id used by HyperBridge. */
    private const val OEM_DENY_CHAIN = 9
    private const val RULE_ALLOW = 0
    private const val RULE_DENY = 2

    private val mutex = Mutex()
    private val hooked = ConcurrentHashMap<String, Any>()

    /**
     * Run [block] while XMSF networking is denied (when Shizuku can do so).
     * Always restores networking afterwards when the deny step succeeded.
     */
    suspend fun <T> withBypass(context: Context, block: suspend () -> T): T {
        if (!ShizukuAccess.isReady()) return block()
        return mutex.withLock {
            val uid = xmsfUid(context) ?: return@withLock block()
            val gated = runCatching {
                setUidNetworking(uid, enabled = false)
                true
            }.getOrElse {
                Log.w(LOG_ID, "XMSF gate failed: ${it.message}")
                false
            }
            try {
                if (gated) delay(50)
                block()
            } finally {
                if (gated) {
                    delay(200)
                    runCatching { setUidNetworking(uid, enabled = true) }
                        .onFailure { Log.w(LOG_ID, "XMSF restore failed: ${it.message}") }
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
        // Prefer ConnectivityManager (HyperBridge primary path).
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
