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
import androidx.compose.ui.unit.dp
import com.zkcarl.zhitang.data.journal.IobRiskHint
import com.zkcarl.zhitang.ui.components.PaperSurface
import com.zkcarl.zhitang.ui.symbols.Symbols
import com.zkcarl.zhitang.ui.theme.AppSpace

private const val PREFS = "com.zkcarl.zhitang_preferences"
/** Same key as [com.zkcarl.zhitang.SensorExpirySettings] so the lab panel and drivers stay in sync. */
const val LAB_IGNORE_SENSOR_EXPIRY = com.zkcarl.zhitang.SensorExpirySettings.PREF_IGNORE_SENSOR_EXPIRY
const val LAB_BIPHASIC_MEAL_ASSIST = "lab_biphasic_meal_assist"
const val LAB_CALIBRATION_ADVISOR = "lab_calibration_advisor"
const val LAB_PHONE_BROADCAST_ADVANCED = "lab_phone_broadcast_advanced"

fun labFlag(context: Context, key: String, default: Boolean = false): Boolean =
    context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getBoolean(key, default)

fun setLabFlag(context: Context, key: String, value: Boolean) {
    if (key == LAB_IGNORE_SENSOR_EXPIRY) {
        com.zkcarl.zhitang.SensorExpirySettings.setIgnoreSensorExpiry(context, value)
        return
    }
    context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putBoolean(key, value).apply()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LabSwitchesScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    var ignoreExpiry by remember { mutableStateOf(labFlag(context, LAB_IGNORE_SENSOR_EXPIRY)) }
    var biphasic by remember { mutableStateOf(labFlag(context, LAB_BIPHASIC_MEAL_ASSIST, true)) }
    var calibAdvisor by remember { mutableStateOf(labFlag(context, LAB_CALIBRATION_ADVISOR, true)) }
    var phoneBroadcastAdvanced by remember { mutableStateOf(labFlag(context, LAB_PHONE_BROADCAST_ADVANCED)) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("实验开关") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Symbols.ArrowBackFilled, contentDescription = "返回")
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
                text = IobRiskHint.MEDICAL_DISCLAIMER_ZH,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error,
            )
            LabSwitchCard(
                title = "忽略探头到期时间",
                risk = "可能导致使用已失效探头数据，血糖偏差风险升高。仅用于调试或明确知情后的自用。",
                checked = ignoreExpiry,
                onCheckedChange = {
                    ignoreExpiry = it
                    setLabFlag(context, LAB_IGNORE_SENSOR_EXPIRY, it)
                },
            )
            LabSwitchCard(
                title = "Meal Assist 双相吸收",
                risk = "淀粉快升 + 脂肪蛋白慢拖尾。关闭则回退到单段吸收估算。",
                checked = biphasic,
                onCheckedChange = {
                    biphasic = it
                    setLabFlag(context, LAB_BIPHASIC_MEAL_ASSIST, it)
                },
            )
            LabSwitchCard(
                title = "校准时机智能建议",
                risk = "餐后/快速波动期抑制校准推荐弹窗；不阻止手动校准。",
                checked = calibAdvisor,
                onCheckedChange = {
                    calibAdvisor = it
                    setLabFlag(context, LAB_CALIBRATION_ADVISOR, it)
                },
            )
            LabSwitchCard(
                title = "手机广播高级（Libre 伪装）",
                risk = "patched LibreLink 广播与“伪装为 Libre 2”仅供实验；误用可能导致第三方 App 识别错误。",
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
                text = "风险提示：$risk",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
