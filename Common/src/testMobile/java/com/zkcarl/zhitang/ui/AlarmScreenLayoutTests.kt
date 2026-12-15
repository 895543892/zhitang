package com.zkcarl.zhitang.ui

import android.app.Application
import android.content.Context
import android.graphics.Bitmap
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performSemanticsAction
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Density
import androidx.test.core.app.ApplicationProvider
import java.io.File
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import com.zkcarl.zhitang.logic.TrendEngine
import com.zkcarl.zhitang.ui.theme.AppTypography

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [33], application = Application::class, qualifiers = "en-w360dp-h640dp-mdpi")
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class AlarmScreenLayoutTests {
    @get:Rule val compose = createComposeRule()

    private val prefs get() = ApplicationProvider.getApplicationContext<Context>()
        .getSharedPreferences("com.zkcarl.zhitang_preferences", Context.MODE_PRIVATE)

    @Before
    @After
    fun clearNotificationFontPreferences() {
        prefs.edit().clear().commit()
    }

    private var textSize by mutableFloatStateOf(1f)

    private fun showAlarm(
        fontScale: Float,
        alarmLabel: String = "Glucose low",
        glucose: String = "3.1",
        quietUntilManual: Boolean = true,
    ) {
        textSize = fontScale
        compose.setContent {
            CompositionLocalProvider(LocalDensity provides Density(1f, textSize)) {
                AlarmScreen(
                    primaryGlucose = glucose,
                    secondaryGlucose = null,
                    alarmLabel = alarmLabel,
                    supportingText = "Falling for 20 minutes",
                    severity = AlarmSeverity.LOW,
                    // Unknown: no arrow; the arrow box keeps its size.
                    trendResult = TrendEngine.TrendResult(TrendEngine.TrendState.Unknown, Float.NaN, 0f, 0f),
                    timeText = "12:00",
                    onSnooze = {},
                    onDismiss = {},
                    onSnoozeMinutes = {},
                    onQuietUntilManual = if (quietUntilManual) ({}) else null,
                )
            }
        }
    }

    private fun textLayout(text: String): TextLayoutResult {
        val layouts = mutableListOf<TextLayoutResult>()
        compose.onNodeWithText(text).performSemanticsAction(SemanticsActions.GetTextLayoutResult) { it(layouts) }
        return layouts.single()
    }

    private fun assertTypography(text: String, expected: TextStyle) {
        val actual = textLayout(text).layoutInput.style
        assertEquals("$text family", expected.fontFamily, actual.fontFamily)
        assertEquals("$text weight", expected.fontWeight, actual.fontWeight)
    }

    private fun assertAppTypographyWithNotificationFont(family: Int) {
        // Both notification families and a lighter notification weight must leave in-app text alone.
        prefs.edit().putInt("notification_font_family", family)
            .putInt("notification_font_weight", 300).commit()
        showAlarm(fontScale = 1f, alarmLabel = "Very low")
        val output = File("build/outputs/layout-regressions/alarm-notification-font-$family.png")
        output.parentFile?.mkdirs()
        output.outputStream().use {
            compose.onRoot().captureToImage().asAndroidBitmap().compress(Bitmap.CompressFormat.PNG, 100, it)
        }
        assertTypography("Very\nlow", AppTypography.headlineLarge)
        assertTypography("Falling for 20 minutes", AppTypography.titleMedium)
        assertTypography("3.1", AppTypography.displayLarge)
        assertTypography("Snooze", AppTypography.titleMedium)
        assertTypography("Stop", AppTypography.headlineSmall)
    }

    @Test
    fun systemNotificationFontDoesNotOverrideAlarmTypography() {
        assertAppTypographyWithNotificationFont(1)
    }

    @Test
    fun plexNotificationWeightDoesNotOverrideAlarmTypography() {
        assertAppTypographyWithNotificationFont(0)
    }

    private fun bounds(text: String): Rect = compose.onNodeWithText(text).fetchSemanticsNode().boundsInRoot

    private fun assertDockWhole(screenHeight: Float) {
        val stop = bounds("Stop")
        val snooze = bounds("Snooze")
        val preset15 = bounds("15 min")
        assertTrue("Stop $stop", stop.bottom <= screenHeight && stop.height >= 82f)
        assertTrue("Snooze $snooze", snooze.bottom <= stop.top && snooze.height >= 58f)
        assertTrue("15 min $preset15", preset15.bottom <= snooze.top && preset15.height >= 44f)
    }

    @Test
    fun snoozePresetChipsSitAboveStop() {
        showAlarm(fontScale = 1f)
        compose.onNodeWithText("15 min").assertIsDisplayed()
        compose.onNodeWithText("30 min").assertIsDisplayed()
        compose.onNodeWithText("60 min").assertIsDisplayed()
        compose.onNodeWithText("Until I end it").assertIsDisplayed()
        val stop = bounds("Stop")
        val quiet = bounds("Until I end it")
        assertTrue("quiet above stop: $quiet / $stop", quiet.bottom <= stop.top)
    }

    @Test
    fun treated15gSitsAboveSnoozePresetsWhenProvided() {
        textSize = 1f
        compose.setContent {
            CompositionLocalProvider(LocalDensity provides Density(1f, textSize)) {
                AlarmScreen(
                    primaryGlucose = "3.1",
                    secondaryGlucose = null,
                    alarmLabel = "Glucose low",
                    supportingText = "Falling for 20 minutes",
                    severity = AlarmSeverity.LOW,
                    trendResult = TrendEngine.TrendResult(TrendEngine.TrendState.Unknown, Float.NaN, 0f, 0f),
                    timeText = "12:00",
                    onSnooze = {},
                    onDismiss = {},
                    onSnoozeMinutes = {},
                    onQuietUntilManual = {},
                    onTreated15g = {},
                )
            }
        }
        compose.onNodeWithText("Treated (15g)").assertIsDisplayed()
        val treated = bounds("Treated (15g)")
        val preset15 = bounds("15 min")
        assertTrue("treated above presets: $treated / $preset15", treated.bottom <= preset15.top)
    }

    // Before the dock was measured first, Stop was squeezed to 13dp here.
    @Test
    @Config(qualifiers = "en-w360dp-h520dp-mdpi")
    fun stopAndSnoozeStayWholeOnAShortScreenAtLargeText() {
        showAlarm(fontScale = 2f)
        assertDockWhole(520f)
        compose.onNodeWithText("3.1").performScrollTo().assertIsDisplayed()
    }

    @Test
    @Config(qualifiers = "en-w640dp-h360dp-mdpi")
    fun stopAndSnoozeStayWholeInLandscape() {
        showAlarm(fontScale = 1f)
        assertDockWhole(360f)
        compose.onNodeWithText("3.1").performScrollTo().assertIsDisplayed()
    }

    @Test
    fun theDockSitsAtTheBottomWhenEverythingFits() {
        showAlarm(fontScale = 2f)
        // 16dp under the dock, 16dp inside it.
        assertEquals(608f, bounds("Stop").bottom, 0.5f)
    }

    private fun valueSizeAt(fontScale: Float, value: String): Float {
        compose.runOnIdle { textSize = fontScale }
        compose.waitForIdle()
        val layout = textLayout(value)
        assertTrue("$value is cut at $fontScale", layout.getLineRight(0) <= layout.size.width)
        return layout.layoutInput.style.fontSize.value
    }

    // The arrow gives its spare size to the value, as it did while large text meant Compact.
    @Test
    @Config(qualifiers = "en-w360dp-h780dp-mdpi")
    fun largerTextEnlargesTheValueBesideTheArrow() {
        showAlarm(fontScale = 1f, glucose = "350")
        // Regular arrow + dock presets: "350" settles on 76sp at default text size.
        assertEquals(76f, valueSizeAt(1f, "350"))
        // Compact drew it at 104.
        for (scale in listOf(1.15f, 1.3f, 2f)) {
            val size = valueSizeAt(scale, "350")
            assertTrue("350 at $scale is $size", size >= 104f)
        }
    }

    // A value short enough for its largest size beside the arrow leaves the arrow alone.
    @Test
    @Config(qualifiers = "en-w600dp-h960dp-mdpi")
    fun theArrowStaysWhereTheValueNeedsNothing() {
        showAlarm(fontScale = 1f, glucose = "3.1")
        val default = valueSizeAt(1f, "3.1")
        val widthAtDefault = textLayout("3.1").size.width
        assertEquals(default, valueSizeAt(1.3f, "3.1"))
        assertEquals(widthAtDefault, textLayout("3.1").size.width)
    }
}
