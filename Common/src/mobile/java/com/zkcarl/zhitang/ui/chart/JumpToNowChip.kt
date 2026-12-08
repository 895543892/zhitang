package com.zkcarl.zhitang.ui.chart

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.zkcarl.zhitang.R
import com.zkcarl.zhitang.ui.theme.paperButtonShapes

@Composable
fun JumpToNowChip(
    visible: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    if (!visible) return
    FilledTonalButton(
        onClick = onClick,
        modifier = modifier.height(32.dp),
        shapes = paperButtonShapes(),
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
        colors = ButtonDefaults.filledTonalButtonColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
        ),
    ) {
        Text(
            text = stringResource(R.string.chart_back_to_now),
            style = MaterialTheme.typography.labelMedium,
        )
    }
}

enum class ChartReviewPreset(val labelZh: String, val windowHours: Int) {
    LIVE("实时", 3),
    POST_MEAL("餐后复盘", 5),
    OVERNIGHT("夜间", 8),
    DAY("全天", 24),
}
