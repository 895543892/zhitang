@file:OptIn(ExperimentalMaterial3Api::class)

package com.zkcarl.zhitang.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import com.zkcarl.zhitang.ui.components.AppAlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.TimePickerDefaults
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import android.widget.Toast
import com.zkcarl.zhitang.R
import com.zkcarl.zhitang.data.journal.JournalBuiltInCurveProfile
import com.zkcarl.zhitang.data.prediction.BasalPdCurve
import com.zkcarl.zhitang.data.prediction.BasalProfile
import com.zkcarl.zhitang.data.prediction.BasalProfileBlock
import com.zkcarl.zhitang.data.prediction.BasalProfileNightscoutAutoFollow
import com.zkcarl.zhitang.drivers.nightscout.NightscoutFollowerRegistry
import com.zkcarl.zhitang.ui.components.AppScaffold
import com.zkcarl.zhitang.ui.components.AppTopBar
import com.zkcarl.zhitang.ui.components.IconButtonTooltip
import com.zkcarl.zhitang.ui.components.StyledSwitch
import com.zkcarl.zhitang.ui.components.scrollsUnderTopBar
import com.zkcarl.zhitang.ui.symbols.Symbols
import com.zkcarl.zhitang.ui.theme.AppRadii
import com.zkcarl.zhitang.ui.theme.ShapesV3
import com.zkcarl.zhitang.ui.theme.paperButtonShapes
import com.zkcarl.zhitang.ui.theme.v3GlassChrome
import com.zkcarl.zhitang.ui.theme.paperIconButtonShapes
import com.zkcarl.zhitang.ui.viewmodel.DashboardViewModel
import java.util.Locale
import kotlin.math.roundToInt

private data class BasalPdOption(
    val profile: JournalBuiltInCurveProfile,
    val labelRes: Int,
)

private val BASAL_PD_OPTIONS = listOf(
    BasalPdOption(JournalBuiltInCurveProfile.RAPID_GENERIC, R.string.journal_preset_rapid_generic),
    BasalPdOption(JournalBuiltInCurveProfile.ASPART, R.string.journal_preset_aspart),
    BasalPdOption(JournalBuiltInCurveProfile.LISPRO, R.string.journal_preset_lispro),
    BasalPdOption(JournalBuiltInCurveProfile.GLULISINE, R.string.journal_preset_glulisine),
    BasalPdOption(JournalBuiltInCurveProfile.FIASP, R.string.journal_preset_fiasp),
    BasalPdOption(JournalBuiltInCurveProfile.URLI, R.string.journal_preset_lyumjev),
    BasalPdOption(JournalBuiltInCurveProfile.AFREZZA, R.string.journal_preset_afrezza),
    BasalPdOption(JournalBuiltInCurveProfile.HUMAN_REGULAR, R.string.journal_preset_regular_u100),
)

private data class BasalTimePickerRequest(
    val existingStartMinute: Int?,
    val initialMinute: Int
)

@Composable
fun BasalProfileScreen(
    navController: NavController,
    viewModel: DashboardViewModel
) {
    val profile by viewModel.basalProfile.collectAsStateWithLifecycle()
    val saved by viewModel.basalProfileSaved.collectAsStateWithLifecycle()
    var timePickerRequest by remember { mutableStateOf<BasalTimePickerRequest?>(null) }
    var pendingDeleteStart by remember { mutableStateOf<Int?>(null) }
    var showImportDialog by remember { mutableStateOf(false) }
    var importDraft by remember { mutableStateOf("") }
    var showPdDialog by remember { mutableStateOf(false) }
    var nsImportBusy by remember { mutableStateOf(false) }
    val dailyTotal = remember(profile) { profile.dailyTotalUnits() }
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    var pdProfileId by remember {
        mutableStateOf(
            context.getSharedPreferences("com.zkcarl.zhitang_preferences", android.content.Context.MODE_PRIVATE)
                .getString(BasalPdCurve.PROFILE_ID_KEY, BasalPdCurve.DEFAULT_PROFILE_ID)
                ?: BasalPdCurve.DEFAULT_PROFILE_ID
        )
    }
    val pdSelected = BASAL_PD_OPTIONS.firstOrNull {
        it.profile.storageValue == pdProfileId
    } ?: BASAL_PD_OPTIONS.first { it.profile == JournalBuiltInCurveProfile.ASPART }
    val nsFollowerConfigured = remember {
        NightscoutFollowerRegistry.loadConfig(context).isUsable
    }
    var nsAutoFollow by remember {
        mutableStateOf(BasalProfileNightscoutAutoFollow.isEnabled(context))
    }
    LaunchedEffect(Unit) {
        viewModel.reloadBasalProfileFromPrefs()
    }

    AppScaffold(
        contentWindowInsets = androidx.compose.foundation.layout.WindowInsets(0.dp),
        topBar = {
            AppTopBar(
                title = stringResource(R.string.basal_profile_title),
                onNavigateBack = { navController.popBackStack() },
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
            item(key = "explanation") {
                Surface(
                    shape = RoundedCornerShape(AppRadii.control),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.56f)
                ) {
                    Text(
                        text = stringResource(R.string.basal_profile_explanation),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                    )
                }
            }

            item(key = "daily") {
                Text(
                    text = stringResource(
                        R.string.basal_profile_daily_total,
                        String.format(Locale.US, "%.2f", dailyTotal)
                    ),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                if (!saved) {
                    Text(
                        text = stringResource(R.string.basal_profile_unsaved_hint),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }

            itemsIndexed(
                items = profile.blocks,
                key = { _, block -> block.startMinuteOfDay }
            ) { index, block ->
                BasalBlockCard(
                    block = block,
                    endMinute = profile.endMinuteFor(index),
                    canEditStart = block.startMinuteOfDay != 0,
                    canDelete = block.startMinuteOfDay != 0,
                    onEditStart = {
                        timePickerRequest = BasalTimePickerRequest(
                            existingStartMinute = block.startMinuteOfDay,
                            initialMinute = block.startMinuteOfDay
                        )
                    },
                    onDelete = { pendingDeleteStart = block.startMinuteOfDay },
                    onRateChange = { rate ->
                        viewModel.updateBasalProfileBlock(block.startMinuteOfDay, rate)
                    }
                )
            }

            if (profile.blocks.size < BasalProfile.MAX_BLOCKS) {
                item(key = "add_period") {
                    FilledTonalButton(
                        onClick = {
                            timePickerRequest = BasalTimePickerRequest(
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

            item(key = "import") {
                FilledTonalButton(
                    onClick = {
                        importDraft = clipboard.getText()?.text.orEmpty()
                        showImportDialog = true
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shapes = paperButtonShapes(),
                    contentPadding = ButtonDefaults.ContentPadding
                ) {
                    Icon(imageVector = Symbols.Upload, contentDescription = null)
                    Text(
                        text = stringResource(R.string.basal_profile_import),
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }

            item(key = "import_ns") {
                FilledTonalButton(
                    onClick = {
                        if (!nsFollowerConfigured) {
                            Toast.makeText(
                                context,
                                context.getString(R.string.basal_profile_import_nightscout_missing),
                                Toast.LENGTH_SHORT
                            ).show()
                            return@FilledTonalButton
                        }
                        if (nsImportBusy) return@FilledTonalButton
                        nsImportBusy = true
                        viewModel.importBasalProfileFromNightscoutFollower { ok ->
                            nsImportBusy = false
                            Toast.makeText(
                                context,
                                context.getString(
                                    if (ok) R.string.basal_profile_import_ok
                                    else R.string.basal_profile_import_failed
                                ),
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    },
                    enabled = !nsImportBusy,
                    modifier = Modifier.fillMaxWidth(),
                    shapes = paperButtonShapes(),
                    contentPadding = ButtonDefaults.ContentPadding
                ) {
                    Icon(imageVector = Symbols.DownloadFilled, contentDescription = null)
                    Text(
                        text = stringResource(R.string.basal_profile_import_nightscout),
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }

            item(key = "ns_auto_follow") {
                val followShape = RoundedCornerShape(ShapesV3.card)
                Surface(
                    modifier = Modifier.fillMaxWidth().v3GlassChrome(followShape),
                    shape = followShape,
                    color = Color.Transparent,
                    tonalElevation = 0.dp,
                    shadowElevation = 0.dp,
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = stringResource(R.string.basal_profile_ns_auto_follow),
                                style = MaterialTheme.typography.titleSmall,
                            )
                            Text(
                                text = stringResource(R.string.basal_profile_ns_auto_follow_desc),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        StyledSwitch(
                            checked = nsAutoFollow,
                            onCheckedChange = { enabled ->
                                if (enabled && !nsFollowerConfigured) {
                                    Toast.makeText(
                                        context,
                                        context.getString(R.string.basal_profile_import_nightscout_missing),
                                        Toast.LENGTH_SHORT
                                    ).show()
                                    return@StyledSwitch
                                }
                                BasalProfileNightscoutAutoFollow.setEnabled(context, enabled)
                                nsAutoFollow = enabled
                                if (enabled) {
                                    nsImportBusy = true
                                    viewModel.importBasalProfileFromNightscoutFollower { ok ->
                                        nsImportBusy = false
                                        Toast.makeText(
                                            context,
                                            context.getString(
                                                if (ok) R.string.basal_profile_import_ok
                                                else R.string.basal_profile_import_failed
                                            ),
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                                }
                            },
                            enabled = !nsImportBusy,
                        )
                    }
                }
            }

            item(key = "pd_curve") {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = stringResource(R.string.basal_profile_pd_curve_title),
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = stringResource(R.string.basal_profile_pd_curve_explanation),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    FilledTonalButton(
                        onClick = { showPdDialog = true },
                        modifier = Modifier.fillMaxWidth(),
                        shapes = paperButtonShapes(),
                        contentPadding = ButtonDefaults.ContentPadding
                    ) {
                        Text(text = stringResource(pdSelected.labelRes))
                    }
                }
            }
        }
    }

    if (showPdDialog) {
        AppAlertDialog(
            onDismissRequest = { showPdDialog = false },
            title = { Text(stringResource(R.string.basal_profile_pd_curve_title)) },
            text = {
                Column(Modifier.selectableGroup()) {
                    BASAL_PD_OPTIONS.forEach { option ->
                        val selected = option.profile.storageValue == pdProfileId
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .selectable(
                                    selected = selected,
                                    onClick = {
                                        pdProfileId = option.profile.storageValue
                                        viewModel.setBasalPdProfileId(option.profile.storageValue)
                                        showPdDialog = false
                                    },
                                    role = Role.RadioButton
                                )
                                .padding(vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(selected = selected, onClick = null)
                            Text(
                                text = stringResource(option.labelRes),
                                modifier = Modifier.padding(start = 12.dp)
                            )
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = { showPdDialog = false },
                    shapes = paperButtonShapes(),
                    contentPadding = ButtonDefaults.TextButtonContentPadding
                ) {
                    Text(stringResource(R.string.cancel))
                }
            }
        )
    }

    if (showImportDialog) {
        AppAlertDialog(
            onDismissRequest = { showImportDialog = false },
            title = { Text(stringResource(R.string.basal_profile_import_title)) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = stringResource(R.string.basal_profile_import_explanation),
                        style = MaterialTheme.typography.bodySmall
                    )
                    OutlinedTextField(
                        value = importDraft,
                        onValueChange = { importDraft = it },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 6,
                        label = { Text(stringResource(R.string.basal_profile_import_label)) }
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val ok = viewModel.importBasalProfileFromJson(importDraft)
                        Toast.makeText(
                            context,
                            context.getString(
                                if (ok) R.string.basal_profile_import_ok
                                else R.string.basal_profile_import_failed
                            ),
                            Toast.LENGTH_SHORT
                        ).show()
                        if (ok) showImportDialog = false
                    },
                    shapes = paperButtonShapes(),
                    contentPadding = ButtonDefaults.TextButtonContentPadding
                ) {
                    Text(stringResource(R.string.basal_profile_import_apply))
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showImportDialog = false },
                    shapes = paperButtonShapes(),
                    contentPadding = ButtonDefaults.TextButtonContentPadding
                ) {
                    Text(stringResource(R.string.cancel))
                }
            }
        )
    }

    timePickerRequest?.let { request ->
        BasalTimePickerDialog(
            request = request,
            occupiedStarts = profile.blocks.mapTo(mutableSetOf()) { it.startMinuteOfDay },
            onDismiss = { timePickerRequest = null },
            onConfirm = { selectedMinute ->
                if (request.existingStartMinute == null) {
                    viewModel.addBasalProfileBlock(selectedMinute)
                } else {
                    viewModel.moveBasalProfileBlock(request.existingStartMinute, selectedMinute)
                }
                timePickerRequest = null
            }
        )
    }

    pendingDeleteStart?.let { startMinute ->
        AppAlertDialog(
            onDismissRequest = { pendingDeleteStart = null },
            title = { Text(stringResource(R.string.predictive_delete_time_period_title)) },
            text = { Text(stringResource(R.string.predictive_delete_time_period_message)) },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.removeBasalProfileBlock(startMinute)
                        pendingDeleteStart = null
                    },
                    shapes = paperButtonShapes(),
                    contentPadding = ButtonDefaults.TextButtonContentPadding
                ) {
                    Text(stringResource(R.string.delete))
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { pendingDeleteStart = null },
                    shapes = paperButtonShapes(),
                    contentPadding = ButtonDefaults.TextButtonContentPadding
                ) {
                    Text(stringResource(R.string.cancel))
                }
            }
        )
    }
}

@Composable
private fun BasalBlockCard(
    block: BasalProfileBlock,
    endMinute: Int,
    canEditStart: Boolean,
    canDelete: Boolean,
    onEditStart: () -> Unit,
    onDelete: () -> Unit,
    onRateChange: (Float) -> Unit
) {
    val shape = RoundedCornerShape(ShapesV3.card)
    Surface(
        modifier = Modifier.fillMaxWidth().v3GlassChrome(shape),
        shape = shape,
        color = Color.Transparent
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = formatMinuteRange(block.startMinuteOfDay, endMinute),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f)
                )
                if (canEditStart) {
                    IconButtonTooltip(stringResource(R.string.predictive_edit_period_start)) {
                        IconButton(onClick = onEditStart, shapes = paperIconButtonShapes()) {
                            Icon(Symbols.ScheduleFilled, contentDescription = null)
                        }
                    }
                }
                if (canDelete) {
                    IconButtonTooltip(stringResource(R.string.delete)) {
                        IconButton(onClick = onDelete, shapes = paperIconButtonShapes()) {
                            Icon(Symbols.Delete, contentDescription = null)
                        }
                    }
                }
            }
            PredictiveSimulationParameterRow(
                title = stringResource(R.string.basal_profile_rate),
                valueLabel = stringResource(
                    R.string.basal_profile_rate_value,
                    String.format(Locale.US, "%.2f", block.unitsPerHour)
                ),
                value = block.unitsPerHour,
                valueRange = BasalProfile.RATE_MIN..BasalProfile.RATE_MAX,
                enabled = true,
                onValueChange = { raw ->
                    val steps = (raw / BasalProfile.RATE_STEP).roundToInt()
                    onRateChange((steps * BasalProfile.RATE_STEP).coerceIn(BasalProfile.RATE_MIN, BasalProfile.RATE_MAX))
                }
            )
        }
    }
}

@Composable
private fun BasalTimePickerDialog(
    request: BasalTimePickerRequest,
    occupiedStarts: Set<Int>,
    onDismiss: () -> Unit,
    onConfirm: (Int) -> Unit
) {
    val initialHour = request.initialMinute / 60
    val initialMinute = request.initialMinute % 60
    val state = rememberTimePickerState(
        initialHour = initialHour,
        initialMinute = initialMinute,
        is24Hour = true
    )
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
            TimePicker(
                state = state,
                colors = TimePickerDefaults.colors()
            )
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val minute = state.hour * 60 + state.minute
                    if (minute == 0 || minute in occupiedStarts) {
                        if (request.existingStartMinute != null && minute == request.existingStartMinute) {
                            onConfirm(minute)
                        } else {
                            onDismiss()
                        }
                    } else {
                        onConfirm(minute)
                    }
                },
                shapes = paperButtonShapes(),
                contentPadding = ButtonDefaults.TextButtonContentPadding
            ) {
                Text(stringResource(R.string.ok))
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

private fun formatMinuteRange(startMinute: Int, endMinute: Int): String {
    fun fmt(m: Int): String = String.format(Locale.US, "%02d:%02d", m / 60, m % 60)
    return "${fmt(startMinute)} – ${fmt(endMinute)}"
}
