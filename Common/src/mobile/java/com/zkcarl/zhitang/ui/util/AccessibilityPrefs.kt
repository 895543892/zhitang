package com.zkcarl.zhitang.ui.util

import android.provider.Settings
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext

/**
 * True when the person asked the system to reduce motion
 * (animator duration scale ≈ 0), matching HIG motion.md / accessibility.md.
 */
@Composable
fun prefersReducedMotion(): Boolean {
    val context = LocalContext.current
    return remember(context) {
        val resolver = context.contentResolver
        val duration = Settings.Global.getFloat(
            resolver,
            Settings.Global.ANIMATOR_DURATION_SCALE,
            1f
        )
        duration == 0f
    }
}
