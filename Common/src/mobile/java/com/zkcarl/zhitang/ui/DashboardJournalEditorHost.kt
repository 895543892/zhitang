package com.zkcarl.zhitang.ui

import androidx.compose.foundation.layout.BoxScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.zkcarl.zhitang.R
import com.zkcarl.zhitang.data.journal.JournalEntry
import com.zkcarl.zhitang.data.journal.JournalEntryInput
import com.zkcarl.zhitang.data.journal.JournalEntryType
import com.zkcarl.zhitang.data.journal.JournalFood
import com.zkcarl.zhitang.data.journal.JournalInsulinPreset
import com.zkcarl.zhitang.data.prediction.PredictionModelProfile
import com.zkcarl.zhitang.data.prediction.StateDoseHint
import com.zkcarl.zhitang.ui.journal.JournalDoseProfile
import com.zkcarl.zhitang.ui.journal.JournalEntrySheet
import com.zkcarl.zhitang.ui.journal.JournalExpandableFab
import com.zkcarl.zhitang.ui.journal.journalQuickAddTimestamp
import com.zkcarl.zhitang.ui.restricted.RestrictedJournalGuard
import com.zkcarl.zhitang.ui.util.GlucoseFormatter

/** Build a quick-add [JournalEditorRequest] from an optional chart selection. */
internal fun dashboardJournalQuickAddRequest(
    type: JournalEntryType,
    selectedPoint: GlucosePoint?,
    unit: String,
    alwaysNow: Boolean,
    nowMillis: Long = System.currentTimeMillis(),
): JournalEditorRequest {
    val suggestedGlucoseMgDl = selectedPoint?.value
        ?.takeIf { type == JournalEntryType.FINGERSTICK && !alwaysNow }
        ?.let {
            if (GlucoseFormatter.isMmol(unit)) GlucoseFormatter.mmolToMg(it) else it
        }
    return JournalEditorRequest(
        type = type,
        timestamp = journalQuickAddTimestamp(selectedPoint?.timestamp, nowMillis, alwaysNow),
        suggestedGlucoseMgDl = suggestedGlucoseMgDl,
        suggestedChartAnchorGlucoseMgDl = suggestedGlucoseMgDl,
    )
}

/**
 * Dashboard host for [JournalEntrySheet]. No-ops when [request] is null or editing is locked.
 */
@Composable
internal fun DashboardJournalEditorHost(
    request: JournalEditorRequest?,
    journalEditable: Boolean,
    unit: String,
    suggestedDose: StateDoseHint?,
    insulinPresets: List<JournalInsulinPreset>,
    foods: List<JournalFood>,
    foodLibraryEnabled: Boolean,
    foodOnlineEnabled: Boolean,
    mealPhotoEnabled: Boolean,
    mealPhotoEndpointUrl: String,
    foodMacrosEnabled: Boolean,
    doseJournalEntries: List<JournalEntry>,
    journalEnabled: Boolean,
    journalDoseCalculatorEnabled: Boolean,
    carbRatioGramsPerUnit: Float,
    insulinSensitivityMgDlPerUnit: Float,
    modelProfile: PredictionModelProfile?,
    doseTargetMgDl: Float,
    glucoseHistory: List<GlucosePoint>,
    journalGuard: RestrictedJournalGuard,
    sensorName: String,
    onDismiss: () -> Unit,
    onSavedType: (JournalEntryType) -> Unit,
    onClearJournalAction: () -> Unit,
    onSaveEntry: (JournalEntryInput) -> Unit,
    onDeleteEntry: (Long) -> Unit,
) {
    val active = request?.takeIf { journalEditable } ?: return
    JournalEntrySheet(
        unit = unit,
        selectedTimestamp = active.timestamp,
        suggestedGlucoseMgDl = active.suggestedGlucoseMgDl,
        suggestedChartAnchorGlucoseMgDl = active.suggestedChartAnchorGlucoseMgDl,
        suggestedAmountFraction = active.suggestedAmountFraction,
        presetNote = active.presetNote,
        presetDurationMinutes = active.presetDurationMinutes,
        suggestedDose = suggestedDose,
        insulinPresets = insulinPresets,
        foods = foods,
        foodLibraryEnabled = foodLibraryEnabled,
        foodOnlineEnabled = foodOnlineEnabled,
        mealPhotoEnabled = mealPhotoEnabled,
        mealPhotoEndpointUrl = mealPhotoEndpointUrl.ifBlank { null },
        foodMacrosEnabled = foodMacrosEnabled,
        doseJournalEntries = doseJournalEntries,
        doseProfile = JournalDoseProfile(
            enabled = journalEnabled && journalDoseCalculatorEnabled,
            carbRatioGramsPerUnit = carbRatioGramsPerUnit,
            insulinSensitivityMgDlPerUnit = insulinSensitivityMgDlPerUnit,
            foodMacrosEnabled = foodMacrosEnabled,
            modelProfile = modelProfile,
            targetMgDl = doseTargetMgDl,
        ),
        initialType = active.type,
        existingEntry = active.existingEntry,
        glucoseHistory = glucoseHistory,
        onDismiss = onDismiss,
        onSave = { input ->
            journalGuard.save(active.existingEntry, listOf(input.type)) {
                onSaveEntry(input)
                onSavedType(input.type)
                onDismiss()
                onClearJournalAction()
            }
        },
        onSaveEntries = { inputs ->
            journalGuard.save(active.existingEntry, inputs.map { it.type }) {
                inputs.forEach(onSaveEntry)
                inputs.firstOrNull()?.let { onSavedType(it.type) }
                onDismiss()
                onClearJournalAction()
            }
        },
        onDelete = { entryId ->
            journalGuard.delete {
                onDeleteEntry(entryId)
                onDismiss()
                onClearJournalAction()
            }
        },
        sensorSerialProvider = { sensorName.ifBlank { null } },
    )
}

/**
 * Dashboard floating quick-add for journal types. Hidden when [visible] is false.
 * Must be called in a [BoxScope] (uses [Alignment.BottomEnd]).
 */
@Composable
internal fun BoxScope.DashboardJournalQuickAddFab(
    visible: Boolean,
    expanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    unit: String,
    journalQuickAddAlwaysNow: Boolean,
    selectedChartPoint: GlucosePoint?,
    onClearJournalAction: () -> Unit,
    onOpenEditor: (JournalEditorRequest) -> Unit,
    onRememberType: (JournalEntryType) -> Unit,
) {
    if (!visible) return
    val highFatMealLabel = stringResource(R.string.journal_high_fat_meal)
    JournalExpandableFab(
        expanded = expanded,
        onExpandedChange = { next ->
            onExpandedChange(next)
            if (next) onClearJournalAction()
        },
        onTypeSelected = { type ->
            onExpandedChange(false)
            onClearJournalAction()
            onRememberType(type)
            onOpenEditor(
                dashboardJournalQuickAddRequest(
                    type = type,
                    selectedPoint = selectedChartPoint,
                    unit = unit,
                    alwaysNow = journalQuickAddAlwaysNow,
                ),
            )
        },
        onHighFatMeal = {
            onExpandedChange(false)
            onClearJournalAction()
            onRememberType(JournalEntryType.CARBS)
            onOpenEditor(
                JournalEditorRequest(
                    type = JournalEntryType.CARBS,
                    timestamp = journalQuickAddTimestamp(
                        selectedChartPoint?.timestamp,
                        System.currentTimeMillis(),
                        journalQuickAddAlwaysNow,
                    ),
                    presetNote = highFatMealLabel,
                    presetDurationMinutes = 200,
                ),
            )
        },
        modifier = Modifier.align(Alignment.BottomEnd),
    )
}
