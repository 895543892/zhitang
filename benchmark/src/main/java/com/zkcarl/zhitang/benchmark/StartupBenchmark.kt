package com.zkcarl.zhitang.benchmark

import androidx.benchmark.macro.BaselineProfileMode
import androidx.benchmark.macro.CompilationMode
import androidx.benchmark.macro.FrameTimingMetric
import androidx.benchmark.macro.StartupMode
import androidx.benchmark.macro.StartupTimingMetric
import androidx.benchmark.macro.junit4.MacrobenchmarkRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Cold-start timing for the phone launcher Activity.
 *
 * Catches R8 / Application-onCreate regressions that JVM unit tests never see.
 * Run on a device or emulator:
 *   ./gradlew :benchmark:connectedBenchmarkAndroidTest
 * or the on-demand workflow `.github/workflows/startup-benchmark.yml`.
 *
 * Targets the mobile **release** applicationId (no `.debug` suffix) because the
 * benchmark build type falls back to release on `:Common`.
 *
 * [FrameTimingMetric] covers the first frames after startActivityAndWait so
 * homepage jank shows up alongside raw startup ms. For a sustained pan sample
 * see [ChartSwipeBenchmark].
 */
@LargeTest
@RunWith(AndroidJUnit4::class)
class StartupBenchmark {

    @get:Rule
    val benchmarkRule = MacrobenchmarkRule()

    @Test
    fun coldStartup() = benchmarkRule.measureRepeated(
        packageName = "com.zkcarl.zhitang",
        metrics = listOf(StartupTimingMetric(), FrameTimingMetric()),
        iterations = 5,
        startupMode = StartupMode.COLD,
        compilationMode = CompilationMode.Partial(
            baselineProfileMode = BaselineProfileMode.UseIfAvailable,
        ),
    ) {
        pressHome()
        startActivityAndWait()
        // Settle the first home frames so FrameTimingMetric has samples.
        device.waitForIdle()
    }
}
