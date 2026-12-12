package com.zkcarl.zhitang.ui.overlay

import android.accessibilityservice.AccessibilityService
import android.app.WallpaperColors
import android.app.WallpaperManager
import android.content.Context
import android.content.res.Configuration
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.Rect
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.view.Display
import com.zkcarl.zhitang.accessibility.AodPalette
import com.zkcarl.zhitang.accessibility.AODOverlayService
import java.util.concurrent.Executor
import java.util.concurrent.atomic.AtomicReference
import kotlin.math.max
import kotlin.math.min

/**
 * Estimates whether the screen behind the floating glucose is dark, so transparent
 * mode can flip to white text over Douyin / dark wallpaper and keep dark text on
 * light desktops.
 *
 * Prefers an Accessibility screenshot of the region (works over other apps) when
 * the lock-screen AOD service is on; otherwise falls back to wallpaper colours /
 * system night mode.
 */
internal object OverlayBackdropSampler {
    private val mainHandler = Handler(Looper.getMainLooper())
    private val mainExecutor = Executor { mainHandler.post(it) }

    /** True when the backdrop looks dark enough that light text is safer. */
    fun estimateDark(
        context: Context,
        region: Rect,
        onResult: (Boolean) -> Unit,
    ) {
        val aod = AODOverlayService.instanceOrNull()
        if (aod != null && Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            sampleViaAccessibility(aod, region, onResult)
            return
        }
        onResult(wallpaperOrNightSaysDark(context))
    }

    private fun wallpaperOrNightSaysDark(context: Context): Boolean {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O_MR1) {
            val colors = runCatching {
                val wm = context.getSystemService(WallpaperManager::class.java)
                wm?.getWallpaperColors(WallpaperManager.FLAG_SYSTEM)
            }.getOrNull()
            if (colors != null) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                    val supportsDarkText =
                        (colors.colorHints and WallpaperColors.HINT_SUPPORTS_DARK_TEXT) != 0
                    // supportsDarkText ⇒ light backdrop ⇒ not dark for our white-text flip
                    return !supportsDarkText
                }
                val primary = colors.primaryColor.toArgb()
                return AodPalette.relativeLuminance(primary) < 0.45f
            }
        }
        val night = context.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK
        return night == Configuration.UI_MODE_NIGHT_YES
    }

    private fun sampleViaAccessibility(
        service: AccessibilityService,
        region: Rect,
        onResult: (Boolean) -> Unit,
    ) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.R) {
            onResult(wallpaperOrNightSaysDark(service))
            return
        }
        val delivered = AtomicReference(false)
        try {
            service.takeScreenshot(
                Display.DEFAULT_DISPLAY,
                mainExecutor,
                object : AccessibilityService.TakeScreenshotCallback {
                    override fun onSuccess(screenshot: AccessibilityService.ScreenshotResult) {
                        if (!delivered.compareAndSet(false, true)) return
                        try {
                            val hardware = Bitmap.wrapHardwareBuffer(
                                screenshot.hardwareBuffer,
                                screenshot.colorSpace,
                            )
                            if (hardware == null) {
                                onResult(wallpaperOrNightSaysDark(service))
                                return
                            }
                            val software = hardware.copy(Bitmap.Config.ARGB_8888, false)
                            hardware.recycle()
                            val dark = averageRegionIsDark(software, region)
                            software.recycle()
                            onResult(dark)
                        } catch (_: Throwable) {
                            onResult(wallpaperOrNightSaysDark(service))
                        } finally {
                            runCatching { screenshot.hardwareBuffer.close() }
                        }
                    }

                    override fun onFailure(errorCode: Int) {
                        if (!delivered.compareAndSet(false, true)) return
                        onResult(wallpaperOrNightSaysDark(service))
                    }
                },
            )
        } catch (_: Throwable) {
            if (delivered.compareAndSet(false, true)) {
                onResult(wallpaperOrNightSaysDark(service))
            }
        }
    }

    /** Sample a coarse grid inside [region]; true when mean luminance is below threshold. */
    internal fun averageRegionIsDark(bitmap: Bitmap, region: Rect): Boolean {
        val left = max(0, region.left)
        val top = max(0, region.top)
        val right = min(bitmap.width, region.right)
        val bottom = min(bitmap.height, region.bottom)
        if (right - left < 2 || bottom - top < 2) {
            return AodPalette.relativeLuminance(Color.BLACK) < 0.45f
        }
        var sum = 0f
        var count = 0
        val stepsX = 4
        val stepsY = 3
        for (yi in 0 until stepsY) {
            for (xi in 0 until stepsX) {
                val x = left + (right - left - 1) * xi / (stepsX - 1).coerceAtLeast(1)
                val y = top + (bottom - top - 1) * yi / (stepsY - 1).coerceAtLeast(1)
                sum += AodPalette.relativeLuminance(bitmap.getPixel(x, y))
                count++
            }
        }
        return count > 0 && (sum / count) < 0.45f
    }
}
