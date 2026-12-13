package com.zkcarl.zhitang.ui.settings

import android.content.Context
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.zkcarl.zhitang.R
import com.zkcarl.zhitang.ui.SettingsSearchAnchors
import com.zkcarl.zhitang.ui.components.AppScaffold
import com.zkcarl.zhitang.ui.components.AppTopBar
import com.zkcarl.zhitang.ui.components.CardPosition
import com.zkcarl.zhitang.ui.components.RevealSettingsSearchAnchor
import com.zkcarl.zhitang.ui.components.SettingsSwitchItem
import com.zkcarl.zhitang.ui.components.scrollsUnderTopBar
import com.zkcarl.zhitang.ui.components.settingsRowGroupArrangement
import com.zkcarl.zhitang.ui.symbols.Symbols

private const val PREFS = "com.zkcarl.zhitang_preferences"
const val LAB_BIPHASIC_MEAL_ASSIST = "lab_biphasic_meal_assist"
const val LAB_CALIBRATION_ADVISOR = "lab_calibration_advisor"
const val LAB_PHONE_BROADCAST_ADVANCED = "lab_phone_broadcast_advanced"

fun labFlag(context: Context, key: String, default: Boolean = false): Boolean =
    context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getBoolean(key, default)

fun setLabFlag(context: Context, key: String, value: Boolean) {
    context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putBoolean(key, value).apply()
}

@Composable
fun LabSwitchesScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    var biphasic by remember { mutableStateOf(labFlag(context, LAB_BIPHASIC_MEAL_ASSIST, true)) }
    var calibAdvisor by remember { mutableStateOf(labFlag(context, LAB_CALIBRATION_ADVISOR, true)) }
    var phoneBroadcastAdvanced by remember { mutableStateOf(labFlag(context, LAB_PHONE_BROADCAST_ADVANCED)) }
    val accent = MaterialTheme.colorScheme.onSurfaceVariant

    AppScaffold(
        contentWindowInsets = WindowInsets(0.dp),
        topBar = {
            AppTopBar(
                title = stringResource(R.string.lab_switches_title),
                onNavigateBack = onBack,
            )
        },
    ) { padding ->
        val listState = rememberLazyListState().scrollsUnderTopBar()
        RevealSettingsSearchAnchor(
            listState,
            setOf(
                SettingsSearchAnchors.forRow(R.string.lab_biphasic_title),
                SettingsSearchAnchors.forRow(R.string.lab_calibration_advisor_title),
                SettingsSearchAnchors.forRow(R.string.lab_phone_broadcast_title),
            ),
        )
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 32.dp),
            verticalArrangement = settingsRowGroupArrangement(),
        ) {
            item(key = "disclaimer") {
                Text(
                    text = stringResource(R.string.medical_disclaimer_short),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(bottom = 10.dp),
                )
            }
            item(key = "biphasic") {
                SettingsSwitchItem(
                    title = stringResource(R.string.lab_biphasic_title),
                    subtitle = stringResource(R.string.lab_risk_prefix, stringResource(R.string.lab_biphasic_risk)),
                    checked = biphasic,
                    icon = Symbols.Science,
                    iconTint = accent,
                    position = CardPosition.TOP,
                    searchAnchor = SettingsSearchAnchors.forRow(R.string.lab_biphasic_title),
                    onCheckedChange = {
                        biphasic = it
                        setLabFlag(context, LAB_BIPHASIC_MEAL_ASSIST, it)
                    },
                )
            }
            item(key = "calib") {
                SettingsSwitchItem(
                    title = stringResource(R.string.lab_calibration_advisor_title),
                    subtitle = stringResource(
                        R.string.lab_risk_prefix,
                        stringResource(R.string.lab_calibration_advisor_risk),
                    ),
                    checked = calibAdvisor,
                    icon = Symbols.Science,
                    iconTint = accent,
                    position = CardPosition.MIDDLE,
                    searchAnchor = SettingsSearchAnchors.forRow(R.string.lab_calibration_advisor_title),
                    onCheckedChange = {
                        calibAdvisor = it
                        setLabFlag(context, LAB_CALIBRATION_ADVISOR, it)
                    },
                )
            }
            item(key = "broadcast") {
                SettingsSwitchItem(
                    title = stringResource(R.string.lab_phone_broadcast_title),
                    subtitle = stringResource(
                        R.string.lab_risk_prefix,
                        stringResource(R.string.lab_phone_broadcast_risk),
                    ),
                    checked = phoneBroadcastAdvanced,
                    icon = Symbols.Science,
                    iconTint = accent,
                    position = CardPosition.BOTTOM,
                    searchAnchor = SettingsSearchAnchors.forRow(R.string.lab_phone_broadcast_title),
                    onCheckedChange = {
                        phoneBroadcastAdvanced = it
                        setLabFlag(context, LAB_PHONE_BROADCAST_ADVANCED, it)
                    },
                )
            }
        }
    }
}
