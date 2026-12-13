@file:OptIn(ExperimentalMaterial3Api::class)

package com.zkcarl.zhitang.ui

import com.zkcarl.zhitang.ui.theme.AppRadii
import com.zkcarl.zhitang.ui.theme.paperButtonShapes
import com.zkcarl.zhitang.ui.theme.paperIconButtonShapes

import androidx.compose.material3.TimePickerDefaults
import com.zkcarl.zhitang.ui.components.IconButtonTooltip
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.ButtonDefaults
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import com.zkcarl.zhitang.ui.components.AppAlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.zkcarl.zhitang.R
import com.zkcarl.zhitang.data.prediction.DoseTarget
import com.zkcarl.zhitang.data.prediction.PredictionModelBlock
import com.zkcarl.zhitang.data.prediction.PredictionModelEstimator
import com.zkcarl.zhitang.data.prediction.PredictionModelProfile
import com.zkcarl.zhitang.ui.components.AppScaffold
import com.zkcarl.zhitang.ui.components.AppTopBar
import com.zkcarl.zhitang.ui.components.scrollsUnderTopBar
import com.zkcarl.zhitang.ui.util.GlucoseFormatter
import com.zkcarl.zhitang.ui.viewmodel.DashboardViewModel
import com.zkcarl.zhitang.ui.symbols.Symbols

private data class ProfileTimePickerRequest(
    val existingStartMinute: Int?,
    val initialMinute: Int
)

@Composable
fun PredictionModelProfileScreen(
    navController: NavController,
    viewModel: DashboardViewModel
) {
    val profile by viewModel.predictionModelProfile.collectAsStateWithLifecycle()
    val unit by viewModel.unit.collectAsStateWithLifecycle()
    val doseTargetMgDl by viewModel.predictionDoseTargetMgDl.collectAsStateWithLifecycle()
    val estimate by viewModel.predictionModelEstimate.collectAsStateWithLifecycle()
    val isMmol = GlucoseFormatter.isMmol(unit)
    var timePickerRequest by remember { mutableStateOf<ProfileTimePickerRequest?>(null) }
    var pendingDeleteStart by remember { mutableStateOf<Int?>(null) }

    AppScaffold(
        contentWindowInsets = androidx.compose.foundation.layout.WindowInsets(0.dp),
        topBar = {
            AppTopBar(
                title = stringResource(R.string.predictive_model_tuning),
                onNavigateBack = { navController.popBackStack() },
                actions = {
                    IconButtonTooltip(stringResource(R.string.predictive_estimate_from_journal)) {
                        IconButton(
                            onClick = { viewModel.estimatePredictionModelFromJournal() },
                            shapes = paperIconButtonShapes()
                        ) {
                            Icon(
                                imageVector = Symbols.CalculateFilled,
                                contentDescription = stringResource(R.string.predictive_estimate_from_journal)
                            )
                        }
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            state = rememberLazyListState().scrollsUnderTopBar(),
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(key = "dose_target") {
                DoseTargetCard(
                    targetMgDl = doseTargetMgDl,
                    isMmol = isMmol,
                    onTargetChange = { displayValue ->
                        viewModel.setPredictionDoseTargetMgDl(
                            if (isMmol) GlucoseFormatter.mmolToMg(displayValue) else displayValue
                        )
                    }
                )
            }

            item(key = "explanation") {
                Surface(
                    shape = RoundedCornerShape(AppRadii.control),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.56f)
                ) {
                    Text(
                        text = stringResource(R.string.predictive_model_profile_explanation),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                    )
                }
            }

            itemsIndexed(
                items = profile.blocks,
                key = { _, block -> block.startMinuteOfDay }
            ) { index, block ->
                PredictionModelBlockCard(
                    block = block,
                    endMinute = profile.endMinuteFor(index),
                    isMmol = isMmol,
                    canEditStart = block.startMinuteOfDay != 0,
                    canDelete = block.startMinuteOfDay != 0,
                    onEditStart = {
                        timePickerRequest = ProfileTimePickerRequest(
                            existingStartMinute = block.startMinuteOfDay,
                            initialMinute = block.startMinuteOfDay
                        )
                    },
                    onDelete = { pendingDeleteStart = block.startMinuteOfDay },
                    onCarbRatioChange = { value ->
                        viewModel.updatePredictionModelBlock(
                            startMinuteOfDay = block.startMinuteOfDay,
                            carbRatioGramsPerUnit = value
                        )
                    },
                    onSensitivityChange = { value ->
                        viewModel.updatePredictionModelBlock(
                            startMinuteOfDay = block.startMinuteOfDay,
                            insulinSensitivityMgDlPerUnit = value
                        )
                    },
                    onCarbAbsorptionChange = { value ->
                        viewModel.updatePredictionModelBlock(
                            startMinuteOfDay = block.startMinuteOfDay,
                            carbAbsorptionGramsPerHour = value
                        )
                    }
                )
            }

            item(key = "estimate") {
                FilledTonalButton(
                    onClick = { viewModel.estimatePredictionModelFromJournal() },
                    modifier = Modifier.fillMaxWidth(),
                    shapes = paperButtonShapes(),
                    contentPadding = ButtonDefaults.ContentPadding
                ) {
                    Icon(imageVector = Symbols.CalculateFilled, contentDescription = null)
                    Text(
                        text = stringResource(R.string.predictive_estimate_from_journal),
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }

            if (profile.blocks.size < PredictionModelProfile.MAX_BLOCKS) {
                item(key = "add_period") {
                    FilledTonalButton(
                        onClick = {
                            timePickerRequest = ProfileTimePickerRequest(
                                existingStartMinute = null,
                                initialMinute = profile.suggestedSplitMinute()
                            )
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shapes = paperButtonShapes(),
                        contentPadding = ButtonDefaults.ContentPadding
                    ) {
                        Icon(imageVector = Symbols.Add, contentDescription = null)
                        Text(
                            text = stringResource(R.string.predictive_add_time_period),
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                }
            }
        }
    }

    timePickerRequest?.let { request ->
        ProfileTimePickerDialog(
            request = request,
            occupiedStarts = profile.blocks.mapTo(mutableSetOf()) { it.startMinuteOfDay },
            onDismiss = { timePickerRequest = null },
            onConfirm = { selectedMinute ->
                if (request.existingStartMinute == null) {
                    viewModel.addPredictionModelBlock(selectedMinute)
                } else {
                    viewModel.movePredictionModelBlock(request.existingStartMinute, selectedMinute)
                }
                timePickerRequest = null
            }
        )
    }

    when (val shown = estimate) {
        is PredictionModelEstimator.Result.Ready -> {
            EstimateConfirmDialog(
                estimate = shown,
                isMmol = isMmol,
                onDismiss = { viewModel.dismissPredictionModelEstimate() },
                onApply = { viewModel.applyEstimatedPredictionModel() }
            )
        }
        PredictionModelEstimator.Result.NotEnoughInsulin -> {
            AppAlertDialog(
                onDismissRequest = { viewModel.dismissPredictionModelEstimate() },
                title = { Text(stringResource(R.string.predictive_estimate_from_journal_title)) },
                text = { Text(stringResource(R.string.predictive_estimate_not_enough)) },
                confirmButton = {
                    TextButton(
                        onClick = { viewModel.dismissPredictionModelEstimate() },
                        shapes = paperButtonShapes(),
                        contentPadding = ButtonDefaults.TextButtonContentPadding
                    ) {
                        Text(stringResource(R.string.ok))
                    }
                }
            )
        }
        null -> Unit
    }

    pendingDeleteStart?.let { startMinute ->
        AppAlertDialog(
            onDismissRequest = { pendingDeleteStart = null },
            title = { Text(stringResource(R.string.predictive_delete_time_period_title)) },
            text = { Text(stringResource(R.string.predictive_delete_time_period_message)) },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.removePredictionModelBlock(startMinute)
                        pendingDeleteStart = null
                    },
                    shapes = paperButtonShapes(),
                    contentPadding = ButtonDefaults.TextButtonContentPadding
                ) {
                    Text(stringResource(R.string.delete))
                }
            },
            dismissButton = {
                TextButton(onClick = { pendingDeleteStart = null }, shapes = paperButtonShapes(), contentPadding = ButtonDefaults.TextButtonContentPadding) {
                    Text(stringResource(R.string.cancel))
                }
            }
        )
    }
}

/**
 * One target for the whole day, above the per-period carb ratio and sensitivity cards:
 * it is what both dose suggestions correct toward, so it belongs with them rather than
 * with the in-range band, which is a display range.
 */
@Composable
private fun DoseTargetCard(
    targetMgDl: Float,
    isMmol: Boolean,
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
    // Same bounds the setter coerces to, so the slider cannot reach a value it would snap back from.
    val targetRange = remember(isMmol) {
        if (isMmol) {
            GlucoseFormatter.mgToMmol(DoseTarget.MIN_MGDL)..GlucoseFormatter.mgToMmol(DoseTarget.MAX_MGDL)
        } else {
            DoseTarget.MIN_MGDL..DoseTarget.MAX_MGDL
        }
    }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(AppRadii.control),
        color = MaterialTheme.colorScheme.surfaceContainerHigh
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
            PredictiveSimulationParameterRow(
                title = stringResource(R.string.predictive_dose_target),
                valueLabel = targetValue,
                value = targetDisplay,
                valueRange = targetRange,
                enabled = true,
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

@Composable
private fun PredictionModelBlockCard(
    block: PredictionModelBlock,
    endMinute: Int,
    isMmol: Boolean,
    canEditStart: Boolean,
    canDelete: Boolean,
    onEditStart: () -> Unit,
    onDelete: () -> Unit,
    onCarbRatioChange: (Float) -> Unit,
    onSensitivityChange: (Float) -> Unit,
    onCarbAbsorptionChange: (Float) -> Unit
) {
    val sensitivityDisplay = remember(block.insulinSensitivityMgDlPerUnit, isMmol) {
        GlucoseFormatter.displayFromMgDl(block.insulinSensitivityMgDlPerUnit, isMmol)
    }
    val sensitivityValue = if (isMmol) {
        stringResource(R.string.predictive_sensitivity_value_mmol, sensitivityDisplay)
    } else {
        stringResource(R.string.predictive_sensitivity_value_mgdl, block.insulinSensitivityMgDlPerUnit)
    }
    val sensitivityRange = if (isMmol) 0.6f..10f else 10f..180f

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(AppRadii.control),
        color = MaterialTheme.colorScheme.surfaceContainerHigh
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${formatMinuteOfDay(block.startMinuteOfDay)} – ${formatMinuteOfDay(endMinute)}",
                    style = MaterialTheme.typography.titleMediumEmphasized,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1f)
                )
                if (canEditStart) {
                    IconButtonTooltip(stringResource(R.string.predictive_edit_period_start)) {
                        IconButton(onClick = onEditStart, shapes = paperIconButtonShapes()) {
                            Icon(
                                imageVector = Symbols.EditFilled,
                                contentDescription = stringResource(R.string.predictive_edit_period_start)
                            )
                        }
                    }
                }
                if (canDelete) {
                    IconButtonTooltip(stringResource(R.string.delete)) {
                        IconButton(onClick = onDelete, shapes = paperIconButtonShapes()) {
                            Icon(
                                imageVector = Symbols.Delete,
                                contentDescription = stringResource(R.string.delete),
                                tint = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            }
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.42f))
            PredictiveSimulationParameterRow(
                title = stringResource(R.string.predictive_carb_ratio),
                valueLabel = stringResource(R.string.predictive_carb_ratio_value, formatCarbRatio(block.carbRatioGramsPerUnit)),
                value = block.carbRatioGramsPerUnit,
                valueRange = PredictionModelProfile.CARB_RATIO_MIN..PredictionModelProfile.CARB_RATIO_MAX,
                enabled = true,
                onValueChange = onCarbRatioChange
            )
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.42f))
            PredictiveSimulationParameterRow(
                title = stringResource(R.string.predictive_insulin_sensitivity),
                valueLabel = sensitivityValue,
                value = sensitivityDisplay,
                valueRange = sensitivityRange,
                enabled = true,
                onValueChange = { displayValue ->
                    onSensitivityChange(
                        if (isMmol) GlucoseFormatter.mmolToMg(displayValue) else displayValue
                    )
                }
            )
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.42f))
            PredictiveSimulationParameterRow(
                title = stringResource(R.string.predictive_carb_absorption),
                valueLabel = stringResource(
                    R.string.predictive_absorption_value,
                    block.carbAbsorptionGramsPerHour
                ),
                value = block.carbAbsorptionGramsPerHour,
                valueRange = PredictionModelProfile.CARB_ABSORPTION_MIN..PredictionModelProfile.CARB_ABSORPTION_MAX,
                enabled = true,
                onValueChange = onCarbAbsorptionChange
            )
        }
    }
}

@Composable
private fun ProfileTimePickerDialog(
    request: ProfileTimePickerRequest,
    occupiedStarts: Set<Int>,
    onDismiss: () -> Unit,
    onConfirm: (Int) -> Unit
) {
    val state = rememberTimePickerState(
        initialHour = request.initialMinute / PredictionModelProfile.MINUTES_PER_HOUR,
        initialMinute = request.initialMinute % PredictionModelProfile.MINUTES_PER_HOUR,
        is24Hour = true
    )
    val selectedMinute = state.hour * PredictionModelProfile.MINUTES_PER_HOUR + state.minute
    val selectionAvailable = selectedMinute != 0 &&
        (selectedMinute == request.existingStartMinute || selectedMinute !in occupiedStarts)

    AppAlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                stringResource(
                    if (request.existingStartMinute == null) {
                        R.string.predictive_add_time_period_title
                    } else {
                        R.string.predictive_edit_time_period_title
                    }
                )
            )
        },
        text = {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                TimePicker(state = state, shapes = TimePickerDefaults.shapes(), colors = TimePickerDefaults.colors())
            }
        },
        confirmButton = {
            TextButton(
                enabled = selectionAvailable,
                onClick = { onConfirm(selectedMinute) },
                shapes = paperButtonShapes(),
                contentPadding = ButtonDefaults.TextButtonContentPadding
            ) {
                Text(stringResource(R.string.ok))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss, shapes = paperButtonShapes(), contentPadding = ButtonDefaults.TextButtonContentPadding) {
                Text(stringResource(R.string.cancel))
            }
        }
    )
}

@Composable
private fun EstimateConfirmDialog(
    estimate: PredictionModelEstimator.Result.Ready,
    isMmol: Boolean,
    onDismiss: () -> Unit,
    onApply: () -> Unit
) {
    val context = LocalContext.current
    val tdd = remember(estimate.tddUnits) {
        java.text.NumberFormat.getNumberInstance().apply {
            maximumFractionDigits = 1
            isGroupingUsed = false
        }.format(estimate.tddUnits)
    }
    val blockLines = estimate.blocks.joinToString("\n\n") { block ->
        val range = "${formatMinuteOfDay(block.startMinuteOfDay)} – ${formatMinuteOfDay(block.endMinuteOfDay)}"
        val ratio = when {
            block.carbRatioFromGlucose -> context.getString(
                R.string.predictive_estimate_carb_ratio_glucose,
                formatCarbRatio(block.carbRatioGramsPerUnit)
            )
            block.carbRatioFromMeals -> context.getString(
                R.string.predictive_estimate_carb_ratio_meals,
                formatCarbRatio(block.carbRatioGramsPerUnit),
                block.mealPairCount
            )
            else -> context.getString(
                R.string.predictive_estimate_carb_ratio_rule,
                formatCarbRatio(block.carbRatioGramsPerUnit)
            )
        }
        val sensitivity = when {
            block.sensitivityFromGlucose && isMmol -> context.getString(
                R.string.predictive_estimate_sensitivity_mmol_glucose,
                GlucoseFormatter.displayFromMgDl(block.insulinSensitivityMgDlPerUnit, true)
            )
            block.sensitivityFromGlucose -> context.getString(
                R.string.predictive_estimate_sensitivity_mgdl_glucose,
                block.insulinSensitivityMgDlPerUnit
            )
            isMmol -> context.getString(
                R.string.predictive_estimate_sensitivity_mmol,
                GlucoseFormatter.displayFromMgDl(block.insulinSensitivityMgDlPerUnit, true)
            )
            else -> context.getString(
                R.string.predictive_estimate_sensitivity_mgdl,
                block.insulinSensitivityMgDlPerUnit
            )
        }
        val absorption = block.carbAbsorptionGramsPerHour?.let { gramsPerHour ->
            context.getString(R.string.predictive_estimate_absorption, gramsPerHour)
        } ?: context.getString(R.string.predictive_estimate_absorption_kept)
        "$range\n$ratio\n$sensitivity\n$absorption"
    }
    val bolusTdd = remember(estimate.bolusTddUnits) {
        java.text.NumberFormat.getNumberInstance().apply {
            maximumFractionDigits = 1
            isGroupingUsed = false
        }.format(estimate.bolusTddUnits)
    }
    val basalTdd = remember(estimate.basalTddUnits) {
        java.text.NumberFormat.getNumberInstance().apply {
            maximumFractionDigits = 1
            isGroupingUsed = false
        }.format(estimate.basalTddUnits)
    }
    val body = buildString {
        if (estimate.daysUsed > 0) {
            append(context.getString(R.string.predictive_estimate_summary, estimate.daysUsed, tdd))
            if (estimate.basalTddUnits > 0.05f || estimate.bolusTddUnits + 0.05f < estimate.tddUnits) {
                append(' ')
                append(context.getString(R.string.predictive_estimate_tdd_split, bolusTdd, basalTdd))
            }
        } else {
            append(context.getString(R.string.predictive_estimate_summary_glucose))
        }
        append("\n\n")
        append(blockLines)
        append("\n\n")
        append(context.getString(R.string.predictive_estimate_dose_target_unchanged))
        append("\n\n")
        append(context.getString(R.string.predictive_estimate_disclaimer))
    }
    AppAlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.predictive_estimate_from_journal_title)) },
        text = { Text(body) },
        confirmButton = {
            TextButton(
                onClick = onApply,
                shapes = paperButtonShapes(),
                contentPadding = ButtonDefaults.TextButtonContentPadding
            ) {
                Text(stringResource(R.string.predictive_estimate_apply))
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                shapes = paperButtonShapes(),
                contentPadding = ButtonDefaults.TextButtonContentPadding
            ) {
                Text(stringResource(R.string.cancel))
            }
        }
    )
}

/** A carb ratio as written on a prescription: "10", or "6.5" for a half step. */
internal fun formatCarbRatio(gramsPerUnit: Float): String =
    java.text.NumberFormat.getNumberInstance().apply {
        maximumFractionDigits = 1
        isGroupingUsed = false
    }.format(gramsPerUnit)

private fun formatMinuteOfDay(minuteOfDay: Int): String {
    val minute = minuteOfDay.coerceIn(0, PredictionModelProfile.LAST_MINUTE_OF_DAY)
    return "%02d:%02d".format(
        java.util.Locale.ROOT,
        minute / PredictionModelProfile.MINUTES_PER_HOUR,
        minute % PredictionModelProfile.MINUTES_PER_HOUR
    )
}
