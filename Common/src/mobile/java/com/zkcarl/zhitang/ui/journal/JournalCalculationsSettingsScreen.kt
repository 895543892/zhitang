package com.zkcarl.zhitang.ui.journal

import com.zkcarl.zhitang.ui.theme.paperButtonShapes

import com.zkcarl.zhitang.ui.components.settingsSearchAnchor
import com.zkcarl.zhitang.ui.components.settingsRowGroupArrangement
import com.zkcarl.zhitang.ui.components.RevealSettingsSearchAnchor
import androidx.compose.foundation.lazy.rememberLazyListState
import com.zkcarl.zhitang.ui.SettingsSearchAnchors
import androidx.compose.material3.ButtonDefaults
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.KeyboardOptions
import com.zkcarl.zhitang.ui.components.AppAlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.zkcarl.zhitang.R
import com.zkcarl.zhitang.data.journal.JournalHumanProfile
import com.zkcarl.zhitang.data.prediction.DoseTarget
import com.zkcarl.zhitang.data.prediction.StateDoseHintCalculator
import com.zkcarl.zhitang.ui.util.GlucoseFormatter
import com.zkcarl.zhitang.ui.PredictiveSimulationParameterRow
import com.zkcarl.zhitang.ui.components.AppScaffold
import com.zkcarl.zhitang.ui.components.AppTopBar
import com.zkcarl.zhitang.ui.components.scrollsUnderTopBar
import com.zkcarl.zhitang.ui.components.CardPosition
import com.zkcarl.zhitang.ui.components.SectionLabel
import com.zkcarl.zhitang.ui.components.SettingsItem
import com.zkcarl.zhitang.ui.components.SettingsSwitchItem
import com.zkcarl.zhitang.ui.components.cardShape
import com.zkcarl.zhitang.ui.viewmodel.DashboardViewModel
import kotlin.math.roundToInt
import com.zkcarl.zhitang.ui.symbols.Symbols

/**
 * Everything computed from the model profile: the profile itself (carb ratio, sensitivity,
 * absorption, dose target) is the source of parameters, and food absorption, IOB/eIOB and
 * the dose hints all read it. Journal setup keeps only the journal-facing switches and
 * links here for the rest.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JournalCalculationsSettingsScreen(
    navController: NavController,
    viewModel: DashboardViewModel
) {
    val journalEnabled by viewModel.journalEnabled.collectAsStateWithLifecycle()
    val predictionModelProfile by viewModel.predictionModelProfile.collectAsStateWithLifecycle()
    val unit by viewModel.unit.collectAsStateWithLifecycle()
    val doseTargetMgDl by viewModel.predictionDoseTargetMgDl.collectAsStateWithLifecycle()
    val isMmol = GlucoseFormatter.isMmol(unit)
    val journalFoodMacrosEnabled by viewModel.journalFoodMacrosEnabled.collectAsStateWithLifecycle()
    val journalEiobDisplayEnabled by viewModel.journalEiobDisplayEnabled.collectAsStateWithLifecycle()
    val journalBodyWeightKg by viewModel.journalBodyWeightKg.collectAsStateWithLifecycle()
    var showBodyWeightDialog by rememberSaveable { mutableStateOf(false) }
    var bodyWeightText by rememberSaveable(journalBodyWeightKg) {
        mutableStateOf(journalBodyWeightKg?.let { String.format(java.util.Locale.US, "%.1f", it) }.orEmpty())
    }
    val stateDoseHintEnabled by viewModel.stateDoseHintEnabled.collectAsStateWithLifecycle()
    val stateDoseHintCorrectInRange by viewModel.stateDoseHintCorrectInRange.collectAsStateWithLifecycle()
    val stateDoseHintHorizonMinutes by viewModel.stateDoseHintHorizonMinutes.collectAsStateWithLifecycle()

    AppScaffold(
        contentWindowInsets = WindowInsets(0.dp),
        topBar = {
            AppTopBar(
                title = stringResource(R.string.journal_calculations_title),
                onNavigateBack = { navController.popBackStack() },
            )
        }
    ) { padding ->
        val listState = rememberLazyListState().scrollsUnderTopBar()
        RevealSettingsSearchAnchor(
            listState,
            setOf(
                SettingsSearchAnchors.forRow(R.string.predictive_dose_target),
                SettingsSearchAnchors.forRow(R.string.journal_body_weight_title),
                SettingsSearchAnchors.forRow(R.string.journal_food_macros_title),
                SettingsSearchAnchors.forRow(R.string.journal_eiob_display_title),
                SettingsSearchAnchors.forRow(R.string.state_dose_hint_title),
                SettingsSearchAnchors.forRow(R.string.state_dose_hint_in_range_title),
                SettingsSearchAnchors.forRow(R.string.state_dose_hint_horizon),
            )
        )
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(key = "model") {
                Column(verticalArrangement = settingsRowGroupArrangement()) {
                    SettingsItem(
                        title = stringResource(R.string.predictive_model_tuning),
                        subtitle = if (predictionModelProfile.blocks.size == 1) {
                            stringResource(R.string.predictive_model_profile_summary_single)
                        } else {
                            stringResource(
                                R.string.predictive_model_profile_summary_count,
                                predictionModelProfile.blocks.size
                            )
                        },
                        onClick = if (journalEnabled) {
                            { navController.navigate("settings/predictive-simulation/model-profile") }
                        } else {
                            null
                        },
                        icon = Symbols.ScheduleFilled,
                        iconTint = MaterialTheme.colorScheme.primary,
                        position = CardPosition.TOP
                    )
                    DoseTargetSettingsCard(
                        targetMgDl = doseTargetMgDl,
                        isMmol = isMmol,
                        enabled = journalEnabled,
                        onTargetChange = { displayValue ->
                            viewModel.setPredictionDoseTargetMgDl(
                                if (isMmol) GlucoseFormatter.mmolToMg(displayValue) else displayValue
                            )
                        }
                    )
                    // Only consulted when a source curve is indexed in U/kg; each dose
                    // snapshots the weight it was resolved with, so editing it never
                    // rewrites history.
                    SettingsItem(
                        title = stringResource(R.string.journal_body_weight_title),
                        searchAnchor = SettingsSearchAnchors.forRow(R.string.journal_body_weight_title),
                        subtitle = journalBodyWeightKg?.let {
                            stringResource(R.string.journal_body_weight_value, it)
                        } ?: stringResource(R.string.journal_body_weight_not_set),
                        onClick = if (journalEnabled) {
                            {
                                bodyWeightText = journalBodyWeightKg?.let {
                                    String.format(java.util.Locale.US, "%.1f", it)
                                }.orEmpty()
                                showBodyWeightDialog = true
                            }
                        } else {
                            null
                        },
                        icon = Symbols.MonitorWeightFilled,
                        iconTint = MaterialTheme.colorScheme.tertiary,
                        position = CardPosition.MIDDLE
                    )
                    SettingsSwitchItem(
                        title = stringResource(R.string.journal_food_macros_title),
                        searchAnchor = SettingsSearchAnchors.forRow(R.string.journal_food_macros_title),
                        subtitle = stringResource(R.string.journal_food_macros_desc),
                        checked = journalFoodMacrosEnabled,
                        onCheckedChange = { viewModel.setJournalFoodMacrosEnabled(it) },
                        icon = Symbols.Restaurant,
                        iconTint = MaterialTheme.colorScheme.secondary,
                        position = CardPosition.MIDDLE,
                        enabled = journalEnabled
                    )
                    SettingsSwitchItem(
                        title = stringResource(R.string.journal_eiob_display_title),
                        searchAnchor = SettingsSearchAnchors.forRow(R.string.journal_eiob_display_title),
                        subtitle = stringResource(R.string.journal_eiob_display_desc),
                        checked = journalEiobDisplayEnabled,
                        onCheckedChange = { viewModel.setJournalEiobDisplayEnabled(it) },
                        icon = Symbols.Vaccines,
                        iconTint = MaterialTheme.colorScheme.tertiary,
                        position = CardPosition.BOTTOM,
                        enabled = journalEnabled
                    )
                }
            }

            item(key = "suggestions") {
                Column {
                    SectionLabel(text = stringResource(R.string.journal_calculations_suggestions_section), topPadding = 8.dp)
                    Column(verticalArrangement = settingsRowGroupArrangement()) {
                        SettingsSwitchItem(
                            title = stringResource(R.string.state_dose_hint_title),
                            searchAnchor = SettingsSearchAnchors.forRow(R.string.state_dose_hint_title),
                            subtitle = stringResource(R.string.state_dose_hint_desc),
                            checked = stateDoseHintEnabled,
                            onCheckedChange = { viewModel.setStateDoseHintEnabled(it) },
                            icon = Symbols.TipsAndUpdatesFilled,
                            iconTint = MaterialTheme.colorScheme.primary,
                            position = CardPosition.TOP,
                            enabled = journalEnabled
                        )
                        SettingsSwitchItem(
                            title = stringResource(R.string.state_dose_hint_in_range_title),
                            searchAnchor = SettingsSearchAnchors.forRow(R.string.state_dose_hint_in_range_title),
                            subtitle = stringResource(R.string.state_dose_hint_in_range_desc),
                            checked = stateDoseHintCorrectInRange,
                            onCheckedChange = { viewModel.setStateDoseHintCorrectInRange(it) },
                            icon = Symbols.CenterFocusStrongFilled,
                            iconTint = MaterialTheme.colorScheme.secondary,
                            position = if (stateDoseHintEnabled) CardPosition.MIDDLE else CardPosition.BOTTOM,
                            enabled = journalEnabled && stateDoseHintEnabled
                        )
                        // The horizon only steers the falling case, so it hides with the hint.
                        AnimatedVisibility(
                            visible = stateDoseHintEnabled,
                            enter = fadeIn() + expandVertically(),
                            exit = fadeOut() + shrinkVertically()
                        ) {
                            DoseHintHorizonItem(
                                horizonMinutes = stateDoseHintHorizonMinutes,
                                enabled = journalEnabled,
                                onHorizonChange = { viewModel.setStateDoseHintHorizonMinutes(it.roundToInt()) }
                            )
                        }
                    }
                }
            }
        }
    }
    if (showBodyWeightDialog) {
        val parsedWeight = bodyWeightText.replace(',', '.').toFloatOrNull()
        val validWeight = parsedWeight != null &&
            parsedWeight in JournalHumanProfile.MIN_BODY_WEIGHT_KG..JournalHumanProfile.MAX_BODY_WEIGHT_KG
        AppAlertDialog(
            onDismissRequest = { showBodyWeightDialog = false },
            title = { Text(stringResource(R.string.journal_body_weight_title)) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = stringResource(R.string.journal_body_weight_desc),
                        style = MaterialTheme.typography.bodyMedium
                    )
                    OutlinedTextField(
                        value = bodyWeightText,
                        onValueChange = { bodyWeightText = it },
                        label = { Text(stringResource(R.string.journal_body_weight_kg)) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true
                    )
                }
            },
            confirmButton = {
                TextButton(
                    enabled = validWeight,
                    onClick = {
                        viewModel.setJournalBodyWeightKg(parsedWeight)
                        showBodyWeightDialog = false
                    },
                    shapes = paperButtonShapes(),
                    contentPadding = ButtonDefaults.TextButtonContentPadding
                ) {
                    Text(stringResource(R.string.save))
                }
            },
            dismissButton = {
                Row {
                    if (journalBodyWeightKg != null) {
                        TextButton(
                            onClick = {
                                viewModel.setJournalBodyWeightKg(null)
                                bodyWeightText = ""
                                showBodyWeightDialog = false
                            },
                            shapes = paperButtonShapes(),
                            contentPadding = ButtonDefaults.TextButtonContentPadding
                        ) {
                            Text(stringResource(R.string.clear))
                        }
                    }
                    TextButton(onClick = { showBodyWeightDialog = false }, shapes = paperButtonShapes(), contentPadding = ButtonDefaults.TextButtonContentPadding) {
                        Text(stringResource(R.string.cancel))
                    }
                }
            }
        )
    }
}

/**
 * The correction the dose suggestions aim at, on this screen so it is not only inside
 * the model-profile editor.
 */
@Composable
private fun DoseTargetSettingsCard(
    targetMgDl: Float,
    isMmol: Boolean,
    enabled: Boolean,
    onTargetChange: (Float) -> Unit
) {
    val targetDisplay = remember(targetMgDl, isMmol) {
        GlucoseFormatter.displayFromMgDl(targetMgDl, isMmol)
    }
    val targetValue = if (isMmol) {
        stringResource(R.string.predictive_dose_target_value_mmol, targetDisplay)
    } else {
        stringResource(R.string.predictive_dose_target_value_mgdl, targetMgDl)
    }
    val targetRange = remember(isMmol) {
        if (isMmol) {
            GlucoseFormatter.mgToMmol(DoseTarget.MIN_MGDL)..GlucoseFormatter.mgToMmol(DoseTarget.MAX_MGDL)
        } else {
            DoseTarget.MIN_MGDL..DoseTarget.MAX_MGDL
        }
    }
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .settingsSearchAnchor(
                SettingsSearchAnchors.forRow(R.string.predictive_dose_target),
                cardShape(CardPosition.MIDDLE)
            ),
        shape = cardShape(CardPosition.MIDDLE),
        color = MaterialTheme.colorScheme.surfaceContainerHigh
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
            PredictiveSimulationParameterRow(
                title = stringResource(R.string.predictive_dose_target),
                valueLabel = targetValue,
                value = targetDisplay,
                valueRange = targetRange,
                enabled = enabled,
                onValueChange = onTargetChange
            )
            Text(
                text = stringResource(R.string.predictive_dose_target_explanation),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }
    }
}

/**
 * How far ahead the carb hint looks while the value is falling. Sits as the last row of the
 * suggestions group, same shape and colour as the switches above it.
 */
@Composable
private fun DoseHintHorizonItem(
    horizonMinutes: Int,
    enabled: Boolean,
    onHorizonChange: (Float) -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .settingsSearchAnchor(
                SettingsSearchAnchors.forRow(R.string.state_dose_hint_horizon),
                cardShape(CardPosition.BOTTOM)
            ),
        shape = cardShape(CardPosition.BOTTOM),
        color = MaterialTheme.colorScheme.surfaceContainerHigh
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
            PredictiveSimulationParameterRow(
                title = stringResource(R.string.state_dose_hint_horizon),
                valueLabel = stringResource(R.string.predictive_horizon_value, horizonMinutes),
                value = horizonMinutes.toFloat(),
                valueRange = StateDoseHintCalculator.HORIZON_MINUTES_MIN.toFloat()..
                    StateDoseHintCalculator.HORIZON_MINUTES_MAX.toFloat(),
                enabled = enabled,
                onValueChange = onHorizonChange
            )
            Text(
                text = stringResource(R.string.state_dose_hint_horizon_explanation),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }
    }
}
