package com.zkcarl.zhitang.benchmark

import androidx.benchmark.macro.BaselineProfileMode
import androidx.benchmark.macro.CompilationMode
import androidx.benchmark.macro.FrameTimingMetric
import androidx.benchmark.macro.StartupMode
import androidx.benchmark.macro.junit4.MacrobenchmarkRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import androidx.test.uiautomator.By
import androidx.test.uiautomator.Until
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Gesture swipe frame timing on the dashboard glucose chart.
 *
 * Measures ~5s of horizontal pans with [FrameTimingMetric] so Preview/Canvas
 * per-frame allocation regressions show up as p90 frame time.
 *
 * Requires a device/emulator and a session that reaches the home chart
 * (`glucose_chart_plot` testTag). Fresh installs that stop on onboarding /
 * login will time out waiting for the tag — that is an environment blocker,
 * not a chart-code failure. Run:
 *   ./gradlew :benchmark:connectedBenchmarkAndroidTest
 *   -Pandroid.testInstrumentationRunnerArguments.class=\
 *   com.zkcarl.zhitang.benchmark.ChartSwipeBenchmark
 * or the on-demand workflow `.github/workflows/startup-benchmark.yml`.
 */
@LargeTest
@RunWith(AndroidJUnit4::class)
class ChartSwipeBenchmark {

    @get:Rule
    val benchmarkRule = MacrobenchmarkRule()

    @Test
    fun chartSwipeFiveSeconds() = benchmarkRule.measureRepeated(
        packageName = PACKAGE,
        metrics = listOf(FrameTimingMetric()),
        iterations = 5,
        startupMode = StartupMode.WARM,
        compilationMode = CompilationMode.Partial(
            baselineProfileMode = BaselineProfileMode.UseIfAvailable,
        ),
    ) {
        startActivityAndWait()
        device.waitForIdle()

        val chart = device.wait(
            Until.findObject(By.res(PACKAGE, CHART_PLOT_TAG)),
            CHART_WAIT_MS,
        )
        checkNotNull(chart) {
            "Chart testTag '$CHART_PLOT_TAG' not found within ${CHART_WAIT_MS}ms. " +
                "Likely blocked by onboarding/login — unlock a session on the device, " +
                "then re-run. Code-side Path/Brush reuse is covered by PreviewCanvasReuseTests."
        }

        val bounds = chart.visibleBounds
        val midY = bounds.centerY()
        val left = (bounds.left + bounds.width() * 0.2f).toInt()
        val right = (bounds.left + bounds.width() * 0.8f).toInt()
        val swipeDeadline = System.currentTimeMillis() + SWIPE_DURATION_MS
        var goRight = true
        while (System.currentTimeMillis() < swipeDeadline) {
            if (goRight) {
                device.swipe(left, midY, right, midY, SWIPE_STEPS)
            } else {
                device.swipe(right, midY, left, midY, SWIPE_STEPS)
            }
            goRight = !goRight
        }
        device.waitForIdle()
    }

    private companion object {
        const val PACKAGE = "com.zkcarl.zhitang"
        const val CHART_PLOT_TAG = "glucose_chart_plot"
        const val CHART_WAIT_MS = 15_000L
        const val SWIPE_DURATION_MS = 5_000L
        const val SWIPE_STEPS = 20
    }
}
