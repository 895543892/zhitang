package com.zkcarl.zhitang.hyperos

import android.content.Context
import android.os.IBinder
import com.zkcarl.zhitang.Log
import com.zkcarl.zhitang.shizuku.ShizukuAccess
import com.zkcarl.zhitang.shizuku.ShizukuShell
import kotlinx.coroutines.delay
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import rikka.shizuku.ShizukuBinderWrapper
import rikka.shizuku.SystemServiceHelper
import java.util.concurrent.ConcurrentHashMap

/**
 * CN HyperOS Focus / MiPush auth bypass:
 * 1. Prefer Shizuku-wrapped firewall (HyperBridge path).
 * 2. On API 36+ many ROMs dropped `setFirewallChainEnabled` from the binder
 *    proxy — fall through to uid-rule-only, then shell `am force-stop` on XMSF.
 *
 * Soft-fails; caller still posts the notification (AOSP shortCriticalText path).
 */
object HyperOsIslandCnBypass {
    private const val LOG_ID = "HyperOsIslandCn"
    private const val XMSF_PACKAGE = "com.xiaomi.xmsf"
    private val FIREWALL_CHAINS = intArrayOf(9, 1, 2, 3)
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
            }.getOrElse { binderError ->
                Log.w(LOG_ID, "binder gate failed: ${binderError.message}")
                runCatching {
                    shellGateXmsf()
                    GateResult(true, "shell-force-stop-xmsf")
                }.getOrElse { shellError ->
                    GateResult(
                        false,
                        "gate-fail:binder=${binderError.message};shell=${shellError.message}",
                    )
                }
            }
            try {
                if (gate.gated) {
                    // Shell force-stop needs a bit longer for XMSF to actually die.
                    val settle = if (gate.detail.startsWith("shell-")) 200L else GATE_SETTLE_MS
                    delay(settle)
                }
                val value = block()
                value to gate
            } finally {
                if (gate.gated && !gate.detail.startsWith("shell-")) {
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

    /**
     * Briefly stop MiPush so Focus auth cannot complete. XMSF restarts itself;
     * we do not need an explicit restore for this path.
     */
    private fun shellGateXmsf(): GateResult {
        val stop = ShizukuShell.exec("am force-stop $XMSF_PACKAGE")
        if (!stop.ok) {
            throw IllegalStateException("force-stop exit=${stop.exitCode} ${stop.combined}")
        }
        Log.i(LOG_ID, "XMSF force-stopped via shell")
        return GateResult(true, "shell-force-stop-xmsf")
    }

    private fun setUidNetworking(uid: Int, enabled: Boolean): GateResult {
        val rule = if (enabled) RULE_ALLOW else RULE_DENY
        val errors = ArrayList<String>(4)

        val backends = listOf(
            Context.CONNECTIVITY_SERVICE to "android.net.IConnectivityManager\$Stub",
            "network_management" to "android.os.INetworkManagementService\$Stub",
        )
        for ((service, stub) in backends) {
            runCatching {
                val svc = hookedService(service, stub)
                val used = applyUidRule(svc, uid, rule, enableChain = !enabled)
                Log.i(
                    LOG_ID,
                    "XMSF uid=$uid networking=${if (enabled) "on" else "off"} via $service ($used)",
                )
                return GateResult(true, "$service:$used")
            }.onFailure { errors += "${service.substringBefore('.')}:${it.message}" }
        }

        // Last binder attempt: log available firewall methods once for field diagnosis.
        runCatching {
            val cm = hookedService(
                Context.CONNECTIVITY_SERVICE,
                "android.net.IConnectivityManager\$Stub",
            )
            val names = cm.javaClass.methods
                .filter { it.name.contains("Firewall", ignoreCase = true) }
                .joinToString(";") { "${it.name}/${it.parameterCount}" }
            Log.w(LOG_ID, "firewall methods on Connectivity: $names")
        }

        throw IllegalStateException(errors.joinToString(" | "))
    }

    /**
     * `setFirewallChainEnabled` vanished on some API 36/37 binders — treat it as
     * optional and prefer uid rule methods that still exist.
     */
    private fun applyUidRule(svc: Any, uid: Int, rule: Int, enableChain: Boolean): String {
        val attempts = ArrayList<String>()
        if (enableChain) {
            for (chain in FIREWALL_CHAINS) {
                runCatching {
                    invokeFlexible(svc, listOf("setFirewallChainEnabled"), chain, true)
                    attempts += "chainEnabled($chain)"
                }
            }
        }
        for (chain in FIREWALL_CHAINS) {
            runCatching {
                invokeFlexible(
                    svc,
                    listOf("setUidFirewallRule", "setFirewallUidRule"),
                    chain,
                    uid,
                    rule,
                )
                return (attempts + "uidRule($chain)").joinToString("+")
            }.onFailure { attempts += "uidRule($chain):${it.message}" }
        }
        // Some builds expose a 2-arg deny-uid helper.
        runCatching {
            invokeFlexible(svc, listOf("setUidFirewallRule", "setFirewallUidRule"), uid, rule)
            return (attempts + "uidRule2").joinToString("+")
        }.onFailure { attempts += "uidRule2:${it.message}" }

        throw IllegalStateException(attempts.joinToString(" | "))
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

    private fun invokeFlexible(target: Any, names: List<String>, vararg args: Any): String {
        val candidates = target.javaClass.methods.filter {
            it.name in names && it.parameterCount == args.size
        }
        if (candidates.isEmpty()) {
            throw NoSuchMethodException(
                "${names.joinToString("|")}/${args.size} on ${target.javaClass.name}",
            )
        }
        var last: Throwable? = null
        for (method in candidates) {
            try {
                method.isAccessible = true
                val adapted = Array(args.size) { i ->
                    adaptArg(method.parameterTypes[i], args[i])
                }
                method.invoke(target, *adapted)
                return method.name
            } catch (t: Throwable) {
                last = t.cause ?: t
            }
        }
        throw last ?: NoSuchMethodException(names.joinToString("|"))
    }

    private fun adaptArg(expected: Class<*>, arg: Any): Any = when {
        expected == Int::class.javaPrimitiveType && arg is Int -> arg
        expected == Boolean::class.javaPrimitiveType && arg is Boolean -> arg
        expected == Boolean::class.javaPrimitiveType && arg is Number -> arg.toInt() != 0
        expected == Int::class.javaPrimitiveType && arg is Boolean -> if (arg) 1 else 0
        expected == Integer::class.java && arg is Int -> arg
        else -> arg
    }
}
