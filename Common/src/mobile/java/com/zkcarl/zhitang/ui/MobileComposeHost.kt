package com.zkcarl.zhitang.ui

import android.content.Context
import android.view.View
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

/**
 * Mobile Compose entry point (plan P1/Q1, category R). Registered from the
 * mobile `Specific.registerBridges`; MainActivity calls it through [ComposeHost]
 * instead of resolving `ComposeHostKt` by name.
 */
object MobileComposeHost : ComposeHost {
    override fun setComposeContent(activity: AppCompatActivity, legacyView: View?) {
        // Hide the native legacy view (histogram/nanovg) to prevent double-rendering,
        // GPU overdraw, and visual glitches (bleeding through navbar).
        legacyView?.visibility = View.GONE
        activity.window.decorView.optOutOfForceDark()

        // Starts reading the saved sensor drawings off the main thread before the first frame.
        com.zkcarl.zhitang.ui.components.SensorImages.attach(activity.applicationContext)
        activity.setContent {
            val prefs = activity.getSharedPreferences(activity.packageName + "_preferences", Context.MODE_PRIVATE)
            val savedTheme = prefs.getString("theme_mode", "LIGHT") ?: "LIGHT"
            var themeMode by remember { mutableStateOf(ThemeMode.valueOf(savedTheme)) }
            val savedStyle = prefs.getString("app_style", "V2") ?: "V2"
            var appStyle by remember {
                mutableStateOf(
                    runCatching { com.zkcarl.zhitang.ui.theme.AppStyle.valueOf(savedStyle) }
                        .getOrDefault(com.zkcarl.zhitang.ui.theme.AppStyle.V2)
                        .let { if (it == com.zkcarl.zhitang.ui.theme.AppStyle.V1) com.zkcarl.zhitang.ui.theme.AppStyle.V2 else it },
                )
            }

            ZhitangTheme(themeMode = themeMode, appStyle = appStyle) {
                MainApp(
                    themeMode = themeMode,
                    onThemeChanged = { newMode ->
                        themeMode = newMode
                        prefs.edit().putString("theme_mode", newMode.name).apply()
                    },
                    appStyle = appStyle,
                    onAppStyleChanged = { newStyle ->
                        appStyle = newStyle
                        prefs.edit().putString("app_style", newStyle.name).apply()
                    },
                )
            }
        }
    }
}
