@file:OptIn(ExperimentalMaterial3Api::class)

package com.zkcarl.zhitang.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.zkcarl.zhitang.R
import com.zkcarl.zhitang.ui.components.AppScaffold
import com.zkcarl.zhitang.ui.components.settingsRowGroupArrangement
import com.zkcarl.zhitang.ui.components.AppTopBar
import com.zkcarl.zhitang.ui.components.CardPosition
import com.zkcarl.zhitang.ui.components.MasterSwitchCard
import com.zkcarl.zhitang.ui.components.RevealSettingsSearchAnchor
import com.zkcarl.zhitang.ui.components.SettingsItem
import com.zkcarl.zhitang.ui.components.SettingsSwitchItem
import com.zkcarl.zhitang.ui.components.SliderHeader
import com.zkcarl.zhitang.ui.components.SliderHeaderGap
import com.zkcarl.zhitang.ui.components.cardShape
import com.zkcarl.zhitang.ui.components.scrollsUnderTopBar
import com.zkcarl.zhitang.ui.components.settingsSearchAnchor
import com.zkcarl.zhitang.ui.symbols.Symbols
import com.zkcarl.zhitang.ui.theme.AppSpace
import com.zkcarl.zhitang.ui.viewmodel.DashboardViewModel
import com.zkcarl.zhitang.ui.viewmodel.PredictionAnalysisViewModel
import kotlin.math.roundToInt
@Composable
fun PredictiveSimulationSettingsScreen(
    navController: NavController,
    viewModel: DashboardViewModel
) {
    val journalEnabled by viewModel.journalEnabled.collectAsStateWithLifecycle()
    val predictiveSimulationEnabled by viewModel.predictiveSimulationEnabled.collectAsStateWithLifecycle()
    val notificationChartPredictionEnabled by viewModel.predictiveSimulationNotificationChartEnabled.collectAsStateWithLifecycle()
    val trendMomentumEnabled by viewModel.predictionTrendMomentumEnabled.collectAsStateWithLifecycle()
    val modelProfile by viewModel.predictionModelProfile.collectAsStateWithLifecycle()
    val basalProfile by viewModel.basalProfile.collectAsStateWithLifecycle()
    val basalProfileSaved by viewModel.basalProfileSaved.collectAsStateWithLifecycle()
    val horizonMinutes by viewModel.predictionHorizonMinutes.collectAsStateWithLifecycle()
    val analysisEnabled by viewModel.predictionAnalysisEnabled.collectAsStateWithLifecycle()
    val adaptiveEnabled by viewModel.predictionAdaptiveEnabled.collectAsStateWithLifecycle()
    val analysisViewModel: PredictionAnalysisViewModel = viewModel()
    val analysisSnapshot by analysisViewModel.snapshot.collectAsStateWithLifecycle()
    val context = LocalContext.current
    // The model's state is read once per visit; it changes at most once a day.
    val adaptiveStatus = remember(adaptiveEnabled) {
        com.zkcarl.zhitang.data.prediction.analysis.AdaptivePredictionStore.status(context)
    }
    LaunchedEffect(Unit) { analysisViewModel.refresh() }

    AppScaffold(
        contentWindowInsets = WindowInsets(0.dp),
        topBar = {
            AppTopBar(
                title = stringResource(R.string.predictive_simulation_title),
                onNavigateBack = { navController.popBackStack() },
            )
        }
    ) { padding ->
        val listState = rememberLazyListState().scrollsUnderTopBar()
        RevealSettingsSearchAnchor(
            listState,
            setOf(
                SettingsSearchAnchors.PREDICTION_MOMENTUM,
                SettingsSearchAnchors.PREDICTION_NOTIFICATION_CHART,
                SettingsSearchAnchors.PREDICTION_HORIZON,
                SettingsSearchAnchors.PREDICTION_RECORD,
                SettingsSearchAnchors.PREDICTION_ADAPTIVE,
            )
        )
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(start = AppSpace.gutter, end = AppSpace.gutter, top = AppSpace.tile, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(AppSpace.section)
        ) {
            item(key = "master") {
                MasterSwitchCard(
                    title = stringResource(R.string.predictive_simulation_title),
                    subtitle = stringResource(R.string.predictive_simulation_summary),
                    checked = predictiveSimulationEnabled,
                    onCheckedChange = { viewModel.setPredictiveSimulationEnabled(it) },
                    icon = Symbols.ShowChart,
                    iconTint = MaterialTheme.colorScheme.primary,
                    bordered = false,
                )
            }

            item(key = "behavior") {
                Column(verticalArrangement = settingsRowGroupArrangement()) {
                    SettingsSwitchItem(
                        title = stringResource(R.string.predictive_trend_momentum),
                        checked = trendMomentumEnabled,
                        onCheckedChange = { viewModel.setPredictionTrendMomentumEnabled(it) },
                        position = CardPosition.TOP,
                        enabled = predictiveSimulationEnabled,
                        searchAnchor = SettingsSearchAnchors.PREDICTION_MOMENTUM
                    )
                    SettingsSwitchItem(
                        title = stringResource(R.string.predictive_notification_chart),
                        subtitle = stringResource(R.string.predictive_notification_chart_summary),
                        checked = notificationChartPredictionEnabled,
                        onCheckedChange = { viewModel.setPredictiveSimulationNotificationChartEnabled(it) },
                        position = CardPosition.BOTTOM,
                        enabled = predictiveSimulationEnabled,
                        searchAnchor = SettingsSearchAnchors.PREDICTION_NOTIFICATION_CHART
                    )
                }
            }

            item(key = "horizon") {
                PredictiveSimulationSettingsCard(
                    enabled = predictiveSimulationEnabled,
                    searchAnchor = SettingsSearchAnchors.PREDICTION_HORIZON,
                ) {
                    PredictiveSimulationParameterRow(
                        title = stringResource(R.string.predictive_forecast_horizon),
                        valueLabel = stringResource(R.string.predictive_horizon_value, horizonMinutes),
                        value = horizonMinutes.toFloat(),
                        valueRange = 30f..360f,
                        enabled = predictiveSimulationEnabled,
                        onValueChange = { viewModel.setPredictionHorizonMinutes(it.roundToInt()) }
                    )
                }
            }

            if (journalEnabled) {
                item(key = "model") {
                    SettingsItem(
                        title = stringResource(R.string.predictive_model_tuning),
                        subtitle = if (modelProfile.blocks.size == 1) {
                            stringResource(R.string.predictive_model_profile_summary_single)
                        } else {
                            stringResource(
                                R.string.predictive_model_profile_summary_count,
                                modelProfile.blocks.size
                            )
                        },
                        onClick = {
                            navController.navigate(SettingsRoutes.PREDICTIVE_MODEL_PROFILE)
                        },
                        icon = Symbols.ScheduleFilled,
                        iconTint = MaterialTheme.colorScheme.secondary
                    )
                }
                item(key = "basal") {
                    SettingsItem(
                        title = stringResource(R.string.basal_profile_title),
                        subtitle = if (!basalProfileSaved) {
                            stringResource(R.string.basal_profile_summary_unsaved)
                        } else {
                            stringResource(
                                R.string.basal_profile_summary_daily,
                                String.format(java.util.Locale.US, "%.2f", basalProfile.dailyTotalUnits())
                            )
                        },
                        onClick = {
                            navController.navigate(SettingsRoutes.BASAL_PROFILE)
                        },
                        icon = Symbols.Vaccines,
                        iconTint = MaterialTheme.colorScheme.secondary
                    )
                }
            }

            item(key = "analysis") {
                PredictionAnalysisSettingsGroup(
                    analysisEnabled = analysisEnabled,
                    onAnalysisEnabledChange = { viewModel.setPredictionAnalysisEnabled(it) },
                    accuracySummary = predictionAccuracySummary(analysisSnapshot, adaptiveEnabled),
                    onOpenAccuracy = { navController.navigate(SettingsRoutes.PREDICTIVE_ANALYSIS) },
                    adaptiveEnabled = adaptiveEnabled,
                    adaptiveStatus = adaptiveStatus,
                    onAdaptiveEnabledChange = { viewModel.setPredictionAdaptiveEnabled(it) },
                    predictionEnabled = predictiveSimulationEnabled,
                )
            }
        }
    }
}

/**
 * Recording, its results, and the experimental adaptive forecast: one group, because the
 * accuracy screen is where the adaptive forecast earns its switch.
 */
@Composable
internal fun PredictionAnalysisSettingsGroup(
    analysisEnabled: Boolean,
    onAnalysisEnabledChange: (Boolean) -> Unit,
    accuracySummary: String,
    onOpenAccuracy: () -> Unit,
    adaptiveEnabled: Boolean,
    adaptiveStatus: com.zkcarl.zhitang.data.prediction.analysis.AdaptivePredictionStore.Status,
    onAdaptiveEnabledChange: (Boolean) -> Unit,
    predictionEnabled: Boolean,
) {
    Column {
        PaperSectionLabel(stringResource(R.string.prediction_analysis_section), topPadding = 0.dp)
        Column(verticalArrangement = settingsRowGroupArrangement()) {
            SettingsSwitchItem(
                title = stringResource(R.string.prediction_analysis_record),
                subtitle = stringResource(R.string.prediction_analysis_record_summary),
                checked = analysisEnabled,
                onCheckedChange = onAnalysisEnabledChange,
                icon = Symbols.History,
                iconTint = MaterialTheme.colorScheme.secondary,
                position = CardPosition.TOP,
                searchAnchor = SettingsSearchAnchors.PREDICTION_RECORD,
            )
            SettingsItem(
                title = stringResource(R.string.prediction_analysis_accuracy),
                subtitle = accuracySummary,
                onClick = onOpenAccuracy,
                icon = Symbols.InsightsFilled,
                iconTint = MaterialTheme.colorScheme.secondary,
                position = CardPosition.MIDDLE,
            )
            SettingsSwitchItem(
                title = stringResource(R.string.prediction_adaptive_title),
                subtitle = when (adaptiveStatus) {
                    // Nothing learns while it is off, so "learning" would not be true yet.
                    is com.zkcarl.zhitang.data.prediction.analysis.AdaptivePredictionStore.Status.Learning ->
                        stringResource(if (adaptiveEnabled) R.string.prediction_adaptive_learning else R.string.prediction_adaptive_summary)
                    is com.zkcarl.zhitang.data.prediction.analysis.AdaptivePredictionStore.Status.NotBetter ->
                        stringResource(R.string.prediction_adaptive_not_better)
                    is com.zkcarl.zhitang.data.prediction.analysis.AdaptivePredictionStore.Status.Ready -> {
                        val days = adaptiveStatus.trainingDays.roundToInt().coerceAtLeast(1)
                        pluralStringResource(R.plurals.prediction_adaptive_ready, days, days)
                    }
                },
                checked = adaptiveEnabled,
                onCheckedChange = onAdaptiveEnabledChange,
                icon = Symbols.AutoAwesomeFilled,
                iconTint = MaterialTheme.colorScheme.tertiary,
                position = CardPosition.BOTTOM,
                enabled = predictionEnabled,
                searchAnchor = SettingsSearchAnchors.PREDICTION_ADAPTIVE,
            )
        }
        Text(
            text = stringResource(R.string.prediction_adaptive_caption),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(start = AppSpace.gutter, end = AppSpace.gutter, top = AppSpace.tile)
        )
    }
}

/** The accuracy row's subtitle: the 30-minute figure of the forecast on the chart, or why there is none. */
@Composable
private fun predictionAccuracySummary(
    snapshot: com.zkcarl.zhitang.data.prediction.analysis.PredictionAnalysisSnapshot?,
    adaptiveShown: Boolean,
): String {
    val shown = if (adaptiveShown) com.zkcarl.zhitang.data.prediction.analysis.ForecastModel.ADAPTIVE
    else com.zkcarl.zhitang.data.prediction.analysis.ForecastModel.STANDARD
    val horizon = snapshot?.report?.model(shown)?.horizons?.firstOrNull { it.horizonMinutes == 30 }
    if (horizon == null || horizon.count < com.zkcarl.zhitang.data.prediction.analysis.PredictionAccuracy.MIN_RELIABLE_COUNT) {
        return stringResource(R.string.prediction_analysis_accuracy_waiting)
    }
    val isMmol = com.zkcarl.zhitang.ui.util.GlucoseFormatter.isMmolApp()
    val value = com.zkcarl.zhitang.ui.util.GlucoseFormatter.formatFromMgDl(horizon.meanAbsoluteError, isMmol) + " " +
        stringResource(if (isMmol) R.string.unit_mmol else R.string.unit_mg)
    return stringResource(R.string.prediction_analysis_accuracy_summary, value)
}

@Composable
private fun PredictiveSimulationSettingsCard(
    enabled: Boolean,
    searchAnchor: String? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .settingsSearchAnchor(searchAnchor, cardShape(CardPosition.SINGLE))
            .alpha(if (enabled) 1f else 0.66f),
        shape = cardShape(CardPosition.SINGLE),
        color = MaterialTheme.colorScheme.surfaceContainerHigh
    ) {
        Column(
            modifier = Modifier.padding(horizontal = AppSpace.gutter, vertical = AppSpace.tile),
            content = content
        )
    }
}

@Composable
internal fun PredictiveSimulationParameterRow(
    title: String,
    valueLabel: String,
    value: Float,
    valueRange: ClosedFloatingPointRange<Float>,
    enabled: Boolean,
    onValueChange: (Float) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(SliderHeaderGap)
    ) {
        SliderHeader(label = title, value = valueLabel, enabled = enabled)
        Slider(
            value = value.coerceIn(valueRange.start, valueRange.endInclusive),
            onValueChange = onValueChange,
            valueRange = valueRange,
            enabled = enabled
        )
    }
}
