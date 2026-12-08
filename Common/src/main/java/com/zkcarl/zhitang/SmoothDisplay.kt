package com.zkcarl.zhitang

import android.app.Activity
import android.content.Context
import android.os.Build
import android.os.PowerManager
import android.view.View
import java.lang.reflect.Method

/**
 * HyperOS / high-refresh display helpers — mainline, not a separate APK flavor.
 *
 * 澎湃 OS 4 first-party apps use a private Rust+Flutter runtime third-party
 * apps cannot join. On the same phones we still pin the window to the panel's
 * peak refresh rate (and hint View.setFrameRate via reflection when present)
 * so Compose stays on the high-Hz vsync path — unless system power-save /
 * severe thermal asks us to stay conservative.
 */
object SmoothDisplay {
    private const val LOG_ID = "SmoothDisplay"

    @Volatile
    private var lastAppliedModeId: Int = -1

    @Volatile
    private var lastFrameRateHint: Float = -1f

    private val setFrameRateMethod: Method? by lazy {
        runCatching {
            View::class.java.getMethod(
                "setFrameRate",
                Float::class.javaPrimitiveType,
                Int::class.javaPrimitiveType,
            )
        }.getOrNull()
    }

    /** Prefer the highest refresh mode that matches the current resolution. */
    @JvmStatic
    fun applyPreferredHighRefreshRate(activity: Activity?) {
        if (activity == null) return
        val window = activity.window ?: return
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.M) return
        try {
            if (isPowerConstrained(activity)) {
                clearPreferredMode(window)
                clearFrameRateHint(window)
                return
            }
            val display = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                activity.display
            } else {
                @Suppress("DEPRECATION")
                window.windowManager.defaultDisplay
            } ?: return
            val modes = display.supportedModes ?: return
            val current = display.mode
            val best = modes
                .filter {
                    it.physicalWidth == current.physicalWidth &&
                        it.physicalHeight == current.physicalHeight
                }
                .maxByOrNull { it.refreshRate }
                ?: return
            if (best.modeId != lastAppliedModeId) {
                if (best.modeId == current.modeId && best.refreshRate <= current.refreshRate + 0.5f) {
                    lastAppliedModeId = best.modeId
                    Log.i(LOG_ID, "already @${current.refreshRate}Hz")
                } else {
                    val attrs = window.attributes
                    attrs.preferredDisplayModeId = best.modeId
                    window.attributes = attrs
                    lastAppliedModeId = best.modeId
                    Log.i(LOG_ID, "preferredDisplayModeId=${best.modeId} @${best.refreshRate}Hz")
                }
            }
            hintSurfaceFrameRate(window, best.refreshRate)
        } catch (t: Throwable) {
            Log.stack(LOG_ID, "applyPreferredHighRefreshRate", t)
        }
    }

    private fun clearPreferredMode(window: android.view.Window) {
        if (lastAppliedModeId == 0) return
        val attrs = window.attributes
        attrs.preferredDisplayModeId = 0
        window.attributes = attrs
        lastAppliedModeId = 0
        Log.i(LOG_ID, "power-save: clear preferredDisplayModeId")
    }

    private fun clearFrameRateHint(window: android.view.Window) {
        if (lastFrameRateHint == 0f) return
        if (invokeSetFrameRate(window.decorView, 0f)) {
            lastFrameRateHint = 0f
            Log.i(LOG_ID, "power-save: clear setFrameRate")
        }
    }

    private fun hintSurfaceFrameRate(window: android.view.Window, refreshHz: Float) {
        if (kotlin.math.abs(refreshHz - lastFrameRateHint) < 0.5f) return
        // FRAME_RATE_COMPATIBILITY_DEFAULT == 0 — system may drop under thermal pressure.
        if (invokeSetFrameRate(window.decorView, refreshHz)) {
            lastFrameRateHint = refreshHz
            Log.i(LOG_ID, "setFrameRate=$refreshHz")
        }
    }

    private fun invokeSetFrameRate(view: View, refreshHz: Float): Boolean {
        val method = setFrameRateMethod ?: return false
        return try {
            method.invoke(view, refreshHz, 0)
            true
        } catch (_: Throwable) {
            false
        }
    }

    private fun isPowerConstrained(context: Context): Boolean {
        val pm = context.getSystemService(Context.POWER_SERVICE) as? PowerManager ?: return false
        return try {
            pm.isPowerSaveMode ||
                (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P &&
                    pm.currentThermalStatus >= PowerManager.THERMAL_STATUS_SEVERE)
        } catch (_: Throwable) {
            false
        }
    }
}
