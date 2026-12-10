package com.zkcarl.zhitang.ui.settings

import android.content.Context
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.zkcarl.zhitang.R
import com.zkcarl.zhitang.ui.components.PaperSurface
import com.zkcarl.zhitang.ui.symbols.Symbols
import com.zkcarl.zhitang.ui.theme.AppSpace

private const val PREFS = "com.zkcarl.zhitang_preferences"
const val LAB_BIPHASIC_MEAL_ASSIST = "lab_biphasic_meal_assist"
const val LAB_CALIBRATION_ADVISOR = "lab_calibration_advisor"
const val LAB_PHONE_BROADCAST_ADVANCED = "lab_phone_broadcast_advanced"

fun labFlag(context: Context, key: String, default: Boolean = false): Boolean =
    context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getBoolean(key, default)

fun setLabFlag(context: Context, key: String, value: Boolean) {
    context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putBoolean(key, value).apply()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LabSwitchesScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    var biphasic by remember { mutableStateOf(labFlag(context, LAB_BIPHASIC_MEAL_ASSIST, true)) }
    var calibAdvisor by remember { mutableStateOf(labFlag(context, LAB_CALIBRATION_ADVISOR, true)) }
    var phoneBroadcastAdvanced by remember { mutableStateOf(labFlag(context, LAB_PHONE_BROADCAST_ADVANCED)) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.lab_switches_title)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Symbols.ArrowBackFilled,
                            contentDescription = stringResource(R.string.navigate_back),
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(AppSpace.page),
            verticalArrangement = Arrangement.spacedBy(AppSpace.cardGap),
        ) {
            Text(
                text = stringResource(R.string.medical_disclaimer_short),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error,
            )
            LabSwitchCard(
                title = stringResource(R.string.lab_biphasic_title),
                risk = stringResource(R.string.lab_biphasic_risk),
                checked = biphasic,
                onCheckedChange = {
                    biphasic = it
                    setLabFlag(context, LAB_BIPHASIC_MEAL_ASSIST, it)
                },
            )
            LabSwitchCard(
                title = stringResource(R.string.lab_calibration_advisor_title),
                risk = stringResource(R.string.lab_calibration_advisor_risk),
                checked = calibAdvisor,
                onCheckedChange = {
                    calibAdvisor = it
                    setLabFlag(context, LAB_CALIBRATION_ADVISOR, it)
                },
            )
            LabSwitchCard(
                title = stringResource(R.string.lab_phone_broadcast_title),
                risk = stringResource(R.string.lab_phone_broadcast_risk),
                checked = phoneBroadcastAdvanced,
                onCheckedChange = {
                    phoneBroadcastAdvanced = it
                    setLabFlag(context, LAB_PHONE_BROADCAST_ADVANCED, it)
                },
            )
        }
    }
}

@Composable
private fun LabSwitchCard(
    title: String,
    risk: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    PaperSurface {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(title, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                Switch(checked = checked, onCheckedChange = onCheckedChange)
            }
            Text(
                text = stringResource(R.string.lab_risk_prefix, risk),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
