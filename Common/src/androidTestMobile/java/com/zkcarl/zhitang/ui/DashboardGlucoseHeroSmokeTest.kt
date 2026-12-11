package com.zkcarl.zhitang.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.zkcarl.zhitang.ui.util.GlucoseFormatter
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Minimal device smoke: Compose loads and a glucose reading renders.
 *
 * Avoids MainActivity / Natives / BLE so a missing R8 keep on Compose UI still
 * fails here without needing a paired sensor. Full Activity launch belongs in
 * the startup macrobenchmark (`:benchmark`).
 */
@RunWith(AndroidJUnit4::class)
class DashboardGlucoseHeroSmokeTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun heroRendersFormattedReading() {
        val mgdl = 105f
        val expected = GlucoseFormatter.formatFromMgDl(mgdl, isMmol = true)

        composeRule.setContent {
            ZhitangTheme(themeMode = ThemeMode.LIGHT) {
                DashboardGlucoseHeroPreviewContent(mgdl = mgdl, isMmol = true)
            }
        }

        composeRule.onNodeWithTag(DASHBOARD_GLUCOSE_HERO_TAG).assertIsDisplayed()
        composeRule.onNodeWithText(expected).assertIsDisplayed()
        composeRule.onNodeWithText("mmol/L").assertIsDisplayed()
    }
}
