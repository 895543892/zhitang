package com.zkcarl.zhitang.hyperos

import android.content.Context
import com.zkcarl.zhitang.Log
import com.zkcarl.zhitang.shizuku.ShizukuAccess
import com.zkcarl.zhitang.shizuku.ShizukuShell
import kotlinx.coroutines.delay
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

/**
 * CN HyperOS Focus gate, same commands as the Super Island glow app:
 * Shizuku `sh -c` runs
 * `cmd connectivity set-chain3-enabled true` then
 * `cmd connectivity set-package-networking-enabled false com.xiaomi.xmsf`.
 *
 * XMSF stays alive so Focus auth fails open. After the notification is posted,
 * wait [RESTORE_AFTER_MS] and restore XMSF networking.
 */
object HyperOsIslandCnBypass {
    private const val LOG_ID = "HyperOsIslandCn"
    private const val XMSF_PACKAGE = "com.xiaomi.xmsf"
    private const val GATE_ATTEMPTS = 3
    private const val GATE_RETRY_MS = 100L
    const val RESTORE_AFTER_MS = 500L

    private val mutex = Mutex()

    data class GateResult(val gated: Boolean, val detail: String)

    suspend fun <T> withBypass(context: Context, block: suspend () -> T): Pair<T, GateResult> {
        if (!ShizukuAccess.isReady()) {
            return block() to GateResult(false, "shizuku-not-ready")
        }
        return mutex.withLock {
            if (xmsfUid(context) == null) {
                return@withLock block() to GateResult(false, "xmsf-missing")
            }
            val gate = gateXmsf(enabled = false)
            try {
                val value = block()
                value to gate
            } finally {
                if (gate.gated) {
                    delay(RESTORE_AFTER_MS)
                    val restored = gateXmsf(enabled = true)
                    if (restored.gated) {
                        Log.i(LOG_ID, "XMSF networking restored")
                    } else {
                        Log.w(LOG_ID, "XMSF restore failed: ${restored.detail}")
                    }
                }
            }
        }
    }

    private fun xmsfUid(context: Context): Int? =
        runCatching {
            context.packageManager.getPackageUid(XMSF_PACKAGE, 0)
        }.getOrNull()

    private suspend fun gateXmsf(enabled: Boolean): GateResult {
        var last = "gate-fail"
        repeat(GATE_ATTEMPTS) { attempt ->
            val chain = ShizukuShell.exec("cmd connectivity set-chain3-enabled true")
            val net = ShizukuShell.exec(
                "cmd connectivity set-package-networking-enabled $enabled $XMSF_PACKAGE",
            )
            if (chain.ok && net.ok) {
                Log.i(LOG_ID, "XMSF network ${if (enabled) "restored" else "blocked"}")
                return GateResult(true, "shell-cmd-connectivity net=$enabled")
            }
            last = "chain=${chain.exitCode} net=${net.exitCode}"
            Log.w(LOG_ID, "XMSF gate attempt ${attempt + 1} failed: $last")
            if (attempt < GATE_ATTEMPTS - 1) delay(GATE_RETRY_MS)
        }
        return GateResult(false, last)
    }
}
