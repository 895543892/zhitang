package com.zkcarl.zhitang.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.zkcarl.zhitang.R
import com.zkcarl.zhitang.alerts.SensorHandoverRuntime
import com.zkcarl.zhitang.ui.components.AppScaffold
import com.zkcarl.zhitang.ui.components.AppTopBar
import com.zkcarl.zhitang.ui.components.scrollsUnderTopBar
import com.zkcarl.zhitang.ui.components.CardPosition
import com.zkcarl.zhitang.ui.components.RevealSettingsSearchAnchor
import com.zkcarl.zhitang.ui.components.SectionLabel
import com.zkcarl.zhitang.ui.components.SettingsItem
import com.zkcarl.zhitang.ui.components.SettingsSwitchItem
import com.zkcarl.zhitang.ui.symbols.Symbols

/**
 * Two modules on one screen: sensor policy (handover, ignore expiry) and the BLE link
 * (turbo scan priority, auto-connect). Both are advanced and rarely changed.
 */
@Composable
fun SensorConnectionSettingsScreen(navController: NavController) {
    val context = LocalContext.current
    var handoverEnabled by remember { mutableStateOf(SensorConnectionSettings.handoverEnabled(context)) }
    var handoverAction by remember { mutableStateOf(SensorConnectionSettings.handoverOldAction(context)) }
    var showHandoverActionDialog by remember { mutableStateOf(false) }
    var highPriority by remember { mutableStateOf(SensorConnectionSettings.highPriority) }
    var autoConnect by remember { mutableStateOf(SensorConnectionSettings.autoConnect) }
    var ignoreExpiry by remember { mutableStateOf(com.zkcarl.zhitang.SensorExpirySettings.ignoreSensorExpiry(context)) }

    AppScaffold(
        contentWindowInsets = WindowInsets(0.dp),
        topBar = {
            AppTopBar(
                title = stringResource(R.string.settings_sensor_connection_title),
                onNavigateBack = { navController.popBackStack() },
            )
        }
    ) { padding ->
        val listState = rememberLazyListState().scrollsUnderTopBar()
        // With large text the Bluetooth group can start below the built rows.
        RevealSettingsSearchAnchor(
            listState,
            setOf(
                SettingsSearchAnchors.HANDOVER,
                SettingsSearchAnchors.IGNORE_EXPIRY,
                SettingsSearchAnchors.TURBO,
                SettingsSearchAnchors.AUTOCONNECT,
            )
        )
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 32.dp)
        ) {
            item(key = "sensor_policy_label") {
                SectionLabel(stringResource(R.string.settings_sensor_policy_section))
            }
            item(key = "handover") {
                val handoverColor = MaterialTheme.colorScheme.primary
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    SettingsSwitchItem(
                        title = stringResource(R.string.sensor_handover_title),
                        subtitle = stringResource(R.string.sensor_handover_desc),
                        checked = handoverEnabled,
                        icon = Symbols.SwapHorizFilled,
                        iconTint = handoverColor,
                        position = if (handoverEnabled) CardPosition.TOP else CardPosition.SINGLE,
                        animatePosition = true,
                        searchAnchor = SettingsSearchAnchors.HANDOVER,
                        onCheckedChange = {
                            SensorConnectionSettings.setHandoverEnabled(context, it)
                            handoverEnabled = it
                        }
                    )
                    if (handoverEnabled) {
                        SettingsItem(
                            title = stringResource(R.string.sensor_handover_old_action_title),
                            subtitle = stringResource(
                                if (handoverAction == SensorHandoverRuntime.OLD_ACTION_REMOVE) {
                                    R.string.sensor_handover_action_remove
                                } else {
                                    R.string.sensor_handover_action_deactivate
                                }
                            ),
                            icon = Symbols.DeleteSweepFilled,
                            iconTint = handoverColor,
                            position = CardPosition.BOTTOM,
                            onClick = { showHandoverActionDialog = true }
                        )
                    }
                }
            }

            item(key = "ignore_expiry") {
                SettingsSwitchItem(
                    title = stringResource(R.string.ignore_sensor_expiry_title),
                    subtitle = stringResource(R.string.ignore_sensor_expiry_desc),
                    checked = ignoreExpiry,
                    icon = Symbols.Science,
                    iconTint = MaterialTheme.colorScheme.tertiary,
                    position = CardPosition.SINGLE,
                    searchAnchor = SettingsSearchAnchors.IGNORE_EXPIRY,
                    onCheckedChange = {
                        com.zkcarl.zhitang.SensorExpirySettings.setIgnoreSensorExpiry(context, it)
                        ignoreExpiry = it
                        com.zkcarl.zhitang.UiRefreshBus.requestStatusRefresh()
                    }
                )
            }

            item(key = "bluetooth_label") {
                SectionLabel(stringResource(R.string.settings_bluetooth_section))
            }
            item(key = "bluetooth") {
                val bluetoothColor = MaterialTheme.colorScheme.onSurfaceVariant
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    SettingsSwitchItem(
                        title = stringResource(R.string.settings_turbo_title),
                        subtitle = stringResource(R.string.settings_turbo_desc),
                        checked = highPriority,
                        icon = Symbols.SpeedFilled,
                        iconTint = bluetoothColor,
                        position = CardPosition.TOP,
                        searchAnchor = SettingsSearchAnchors.TURBO,
                        onCheckedChange = { SensorConnectionSettings.highPriority = it; highPriority = it }
                    )
                    SettingsSwitchItem(
                        title = stringResource(R.string.settings_autoconnect_title),
                        subtitle = stringResource(R.string.settings_autoconnect_desc),
                        checked = autoConnect,
                        icon = Symbols.AutorenewFilled,
                        iconTint = bluetoothColor,
                        position = CardPosition.BOTTOM,
                        searchAnchor = SettingsSearchAnchors.AUTOCONNECT,
                        onCheckedChange = { SensorConnectionSettings.autoConnect = it; autoConnect = it }
                    )
                }
            }
        }
    }

    if (showHandoverActionDialog) {
        SensorHandoverActionPickerDialog(
            currentAction = handoverAction,
            onSelect = {
                SensorConnectionSettings.setHandoverOldAction(context, it)
                handoverAction = it
                showHandoverActionDialog = false
            },
            onDismiss = { showHandoverActionDialog = false }
        )
    }
}
