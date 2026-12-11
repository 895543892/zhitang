package com.zkcarl.zhitang.arch

import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * `scripts/arch-metrics.sh` is report-only now (plan §2.3): nothing in CI depends on its exit
 * code or its numbers, so this is a smoke test, not a correctness gate. It exists only to catch
 * the script crashing or silently producing no output -- a wrong count in a report line is a
 * misleading log, not a build that should have failed and did not.
 */
class ArchMetricsReportScriptTest {

    private val moduleRoot = File("").absoluteFile.let { working ->
        generateSequence(working) { it.parentFile }
            .firstOrNull { File(it, "src/main/java/com/zkcarl/zhitang/MessageSender.kt").exists() }
            ?: working
    }

    private fun repoRoot(): File =
        generateSequence(moduleRoot) { it.parentFile }
            .firstOrNull { File(it, "scripts/arch-metrics.sh").isFile }
            ?: error("repository root with scripts/arch-metrics.sh not found from $moduleRoot")

    private fun bashCommand(): List<String> {
        val candidates = listOf(
            "bash",
            """C:\Program Files\Git\bin\bash.exe""",
            """C:\Program Files\Git\usr\bin\bash.exe""",
        )
        for (candidate in candidates) {
            try {
                val probe = ProcessBuilder(candidate, "-c", "exit 0").start()
                if (probe.waitFor() == 0) return listOf(candidate)
            } catch (_: Exception) {
                // try next
            }
        }
        error("bash not found (install Git for Windows or put bash on PATH)")
    }

    @Test
    fun theScriptRunsAndPrintsAReport() {
        val script = File(repoRoot(), "scripts/arch-metrics.sh")
        assertTrue("scripts/arch-metrics.sh not found", script.isFile)

        val process = ProcessBuilder(bashCommand() + script.absolutePath)
            .directory(repoRoot())
            .redirectErrorStream(true)
            .start()
        val output = process.inputStream.bufferedReader().readText()
        val exitCode = process.waitFor()

        assertEquals("arch-metrics.sh exited non-zero:\n$output", 0, exitCode)
        assertTrue("missing volatile-fields line:\n$output", output.contains("@Volatile / volatile fields:"))
        assertTrue("missing object-singletons line:\n$output", output.contains("object singletons:"))
        assertTrue("missing suppress line:\n$output", output.contains("@Suppress / Lint / Warnings:"))
        assertTrue("missing todo/fixme line:\n$output", output.contains("TODO / FIXME markers:"))
        assertTrue("missing access/bridge line:\n$output", output.contains("*Access.kt / *Bridge.kt files:"))
        assertTrue("missing per-package section:\n$output", output.contains("lines of code by top-level package"))
        assertTrue("missing oversized-files section:\n$output", output.contains("files over 2000 lines"))
    }
}
