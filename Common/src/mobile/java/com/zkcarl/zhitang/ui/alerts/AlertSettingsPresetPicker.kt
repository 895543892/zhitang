package com.zkcarl.zhitang.ui.alerts

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.zkcarl.zhitang.R
import com.zkcarl.zhitang.alerts.AlertSettingsPreset
import com.zkcarl.zhitang.ui.symbols.Symbols
import com.zkcarl.zhitang.ui.theme.ShapesV3
import com.zkcarl.zhitang.ui.theme.v3GlassChrome
import com.zkcarl.zhitang.ui.util.ConnectedButtonGroup
import androidx.compose.foundation.shape.RoundedCornerShape

@Composable
internal fun AlertSettingsPresetPicker(
    selected: AlertSettingsPreset?,
    onSelect: (AlertSettingsPreset) -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val options = AlertSettingsPreset.entries
    Column(
        modifier = modifier.fillMaxWidth().padding(bottom = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(
            text = stringResource(R.string.alert_preset_section_title),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(horizontal = 16.dp),
        )
        Text(
            text = stringResource(R.string.alert_preset_section_desc),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 16.dp),
        )
        ConnectedButtonGroup(
            options = options,
            selectedOption = selected,
            onOptionSelected = onSelect,
            label = {},
            labelText = { preset -> context.getString(presetTitleRes(preset)) },
            modifier = Modifier.fillMaxWidth(),
            itemHeight = 48.dp,
            selectedContainerColor = MaterialTheme.colorScheme.primary,
            selectedContentColor = MaterialTheme.colorScheme.onPrimary,
            unselectedContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            unselectedContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        val descRes = when (selected) {
            AlertSettingsPreset.STANDARD -> R.string.alert_preset_standard_desc
            AlertSettingsPreset.NIGHT_SENSITIVE -> R.string.alert_preset_night_desc
            AlertSettingsPreset.QUIET -> R.string.alert_preset_quiet_desc
            null -> null
        }
        AnimatedVisibility(visible = descRes != null) {
            if (descRes != null) {
                Text(
                    text = stringResource(descRes),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
                )
            }
        }
        if (selected == null) {
            Text(
                text = stringResource(R.string.alert_preset_custom),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 16.dp),
            )
        }
    }
}

@Composable
internal fun AlertSettingsAdvancedToggle(
    expanded: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val rotation by animateFloatAsState(
        targetValue = if (expanded) 180f else 0f,
        label = "alertDetailsChevron",
    )
    val shape = RoundedCornerShape(ShapesV3.card)
    val container by animateColorAsState(
        targetValue = if (expanded) {
            MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)
        } else {
            MaterialTheme.colorScheme.surfaceContainerHigh
        },
        label = "alertDetailsContainer",
    )
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .v3GlassChrome(shape),
        colors = CardDefaults.cardColors(containerColor = container),
        shape = shape,
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 72.dp)
                .clickable(onClick = onToggle)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                Symbols.TuneFilled,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.size(24.dp),
            )
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(R.string.alert_preset_advanced),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = stringResource(R.string.alert_preset_advanced_desc),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Icon(
                Symbols.ExpandMoreFilled,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.graphicsLayer { rotationZ = rotation },
            )
        }
    }
}

internal fun presetTitleRes(preset: AlertSettingsPreset): Int = when (preset) {
    AlertSettingsPreset.STANDARD -> R.string.alert_preset_standard
    AlertSettingsPreset.NIGHT_SENSITIVE -> R.string.alert_preset_night
    AlertSettingsPreset.QUIET -> R.string.alert_preset_quiet
}
