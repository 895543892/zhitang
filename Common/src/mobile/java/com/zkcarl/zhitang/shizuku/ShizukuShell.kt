package com.zkcarl.zhitang.shizuku

import android.util.Log
import rikka.shizuku.Shizuku
import java.io.InputStream

/**
 * Thin shell runner over Shizuku. Commands are intentional one-liners for readiness
 * and diagnostics — never used for medical decision paths.
 *
 * Shizuku 13 keeps newProcess private; we invoke it reflectively the same
 * way many client apps do, falling back to a clear error if the binder rejects it.
 */
object ShizukuShell {
    private const val TAG = "ShizukuShell"

    data class Result(
        val exitCode: Int,
        val stdout: String,
        val stderr: String,
    ) {
        val ok: Boolean get() = exitCode == 0
        val combined: String
            get() = buildString {
                if (stdout.isNotBlank()) append(stdout.trim())
                if (stderr.isNotBlank()) {
                    if (isNotEmpty()) append('\n')
                    append(stderr.trim())
                }
            }
    }

    fun exec(command: String): Result {
        if (!ShizukuAccess.isReady()) {
            return Result(-1, "", "Shizuku is not ready")
        }
        return try {
            val process = newProcess(arrayOf("sh", "-c", command))
                ?: return Result(-1, "", "Shizuku.newProcess unavailable")
            val stdout = readFully(process.inputStream)
            val stderr = readFully(process.errorStream)
            val code = process.waitFor()
            Result(code, stdout, stderr)
        } catch (t: Throwable) {
            Log.w(TAG, "exec failed: $command", t)
            Result(-1, "", t.message ?: t.javaClass.simpleName)
        }
    }

    fun execAll(commands: List<String>): List<Pair<String, Result>> =
        commands.map { cmd -> cmd to exec(cmd) }

    private fun newProcess(cmd: Array<String>): Process? {
        val method = Shizuku::class.java.getDeclaredMethod(
            "newProcess",
            Array<String>::class.java,
            Array<String>::class.java,
            String::class.java,
        )
        method.isAccessible = true
        val created = method.invoke(null, cmd, null, null) ?: return null
        return created as Process
    }

    private fun readFully(stream: InputStream): String =
        stream.bufferedReader().use { it.readText() }
}
