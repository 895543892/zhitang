package com.zkcarl.zhitang.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.zkcarl.zhitang.ui.theme.displayLargeExpressive
import com.zkcarl.zhitang.ui.util.GlucoseFormatter

/**
 * Preview-only glucose hero chrome. Keeps [DashboardScreen] free of design-time
 * ViewModel / Natives coupling while still exercising unit formatting.
 */
@Composable
fun DashboardGlucoseHeroPreviewContent(
    mgdl: Float,
    isMmol: Boolean,
    modifier: Modifier = Modifier,
) {
    val display = GlucoseFormatter.formatFromMgDl(mgdl, isMmol)
    val unitLabel = if (isMmol) "mmol/L" else "mg/dL"
    Column(
        modifier = modifier.padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text(
            text = display,
            style = MaterialTheme.typography.displayLargeExpressive,
            color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
            text = unitLabel,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Preview(name = "Dashboard hero · mmol", showBackground = true, widthDp = 360)
@Composable
private fun DashboardHeroMmolPreview() {
    ZhitangTheme(themeMode = ThemeMode.LIGHT) {
        DashboardGlucoseHeroPreviewContent(mgdl = 105f, isMmol = true)
    }
}

@Preview(name = "Dashboard hero · mg/dL", showBackground = true, widthDp = 360)
@Composable
private fun DashboardHeroMgdlPreview() {
    ZhitangTheme(themeMode = ThemeMode.LIGHT) {
        DashboardGlucoseHeroPreviewContent(mgdl = 105f, isMmol = false)
    }
}
