package com.zkcarl.zhitang.ui.overlay

import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.Rect
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class OverlayBackdropSamplerTests {

    @Test
    fun darkBitmapRegionIsDark() {
        val bmp = Bitmap.createBitmap(40, 20, Bitmap.Config.ARGB_8888)
        bmp.eraseColor(Color.rgb(20, 20, 20))
        assertTrue(OverlayBackdropSampler.averageRegionIsDark(bmp, Rect(0, 0, 40, 20)))
        bmp.recycle()
    }

    @Test
    fun lightBitmapRegionIsNotDark() {
        val bmp = Bitmap.createBitmap(40, 20, Bitmap.Config.ARGB_8888)
        bmp.eraseColor(Color.rgb(240, 240, 240))
        assertFalse(OverlayBackdropSampler.averageRegionIsDark(bmp, Rect(0, 0, 40, 20)))
        bmp.recycle()
    }
}
