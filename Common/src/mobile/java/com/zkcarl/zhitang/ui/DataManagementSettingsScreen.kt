@file:OptIn(ExperimentalMaterial3Api::class)

package com.zkcarl.zhitang.ui

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.zkcarl.zhitang.R
import com.zkcarl.zhitang.data.ScheduledBackupSettings
import com.zkcarl.zhitang.data.ScheduledBackupWorker
import com.zkcarl.zhitang.ui.components.AppScaffold
import com.zkcarl.zhitang.ui.components.settingsRowGroupArrangement
import com.zkcarl.zhitang.ui.components.AppTopBar
import com.zkcarl.zhitang.ui.components.CardPosition
import com.zkcarl.zhitang.ui.components.DangerItem
import com.zkcarl.zhitang.ui.components.DangerSeverity
import com.zkcarl.zhitang.ui.components.RevealSettingsSearchAnchor
import com.zkcarl.zhitang.ui.components.SettingsItem
import com.zkcarl.zhitang.ui.components.SettingsNavSwitchItem
import com.zkcarl.zhitang.ui.components.scrollsUnderTopBar
import com.zkcarl.zhitang.ui.symbols.Symbols
import com.zkcarl.zhitang.ui.util.findActivity
import com.zkcarl.zhitang.ui.util.fullRestart
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * Secondary settings surface for infrequent / high-stakes rows: security, backup,
 * developer tools, and the danger zone. Keeps the Settings tab first screen lean.
 */
@Composable
fun DataManagementSettingsScreen(navController: NavController) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val licenseStatus by com.zkcarl.zhitang.license.LicenseManager.status.collectAsStateWithLifecycle()
    val restrictedMode by com.zkcarl.zhitang.RestrictedMode.state.collectAsStateWithLifecycle()

    var scheduledBackupConfig by remember { mutableStateOf(ScheduledBackupSettings.load(context)) }
    LaunchedEffect(Unit) { ScheduledBackupWorker.initialize(context) }

    var showScheduledBackupDialog by remember { mutableStateOf(false) }
    var showExportDialog by remember { mutableStateOf(false) }
    var showClearHistoryDialog by remember { mutableStateOf(false) }
    var showFactoryResetDialog by remember { mutableStateOf(false) }
    var pendingSettingsImportUri by remember { mutableStateOf<Uri?>(null) }
    var pendingExportPackageImportUri by remember { mutableStateOf<Uri?>(null) }

    val importLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument(),
        onResult = { uri ->
            if (uri != null) {
                scope.launch {
                    when (com.zkcarl.zhitang.data.ExportPackageExporter.detectImportFileType(context, uri)) {
                        com.zkcarl.zhitang.data.ExportPackageExporter.ImportFileType.SETTINGS -> {
                            withContext(Dispatchers.Main) { pendingSettingsImportUri = uri }
                        }
                        com.zkcarl.zhitang.data.ExportPackageExporter.ImportFileType.EXPORT_PACKAGE -> {
                            withContext(Dispatchers.Main) { pendingExportPackageImportUri = uri }
                        }
                        com.zkcarl.zhitang.data.ExportPackageExporter.ImportFileType.OTHER -> {
                            val result = com.zkcarl.zhitang.data.HistoryExporter.importFromCsv(context, uri)
                            withContext(Dispatchers.Main) {
                                val msg = if (result.success) {
                                    context.getString(R.string.imported_readings_count, result.successCount)
                                } else {
                                    context.getString(
                                        R.string.import_failed_with_error,
                                        result.errorMessage ?: context.getString(R.string.unknown_error),
                                    )
                                }
                                Toast.makeText(context, msg, Toast.LENGTH_LONG).show()
                            }
                        }
                    }
                }
            }
        },
    )

    AppScaffold(
        contentWindowInsets = WindowInsets(0.dp),
        topBar = {
            AppTopBar(
                title = stringResource(R.string.settings_data_management_title),
                onNavigateBack = { navController.popBackStack() },
            )
        },
    ) { padding ->
        val listState = rememberLazyListState().scrollsUnderTopBar()
        RevealSettingsSearchAnchor(
            listState,
            setOf(
                SettingsSearchAnchors.forRow(R.string.restricted_mode_title),
                SettingsSearchAnchors.forRow(R.string.license_title),
                SettingsSearchAnchors.forRow(R.string.scheduled_backup_title),
                SettingsSearchAnchors.forRow(R.string.settings_export_title),
                SettingsSearchAnchors.forRow(R.string.settings_import_title),
                SettingsSearchAnchors.forRow(R.string.debug_logs),
                SettingsSearchAnchors.forRow(R.string.lab_switches_title),
                SettingsSearchAnchors.forRow(R.string.shizuku_settings_title),
                SettingsSearchAnchors.forRow(R.string.restart_app),
                SettingsSearchAnchors.forRow(R.string.clear_history),
                SettingsSearchAnchors.forRow(R.string.factory_reset),
            ),
        )
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 32.dp),
        ) {
            item(key = "security_label") {
                PaperSectionLabel(stringResource(R.string.settings_section_security))
            }
            item(key = "security_group") {
                val securityColor = MaterialTheme.colorScheme.onSurfaceVariant
                Column(verticalArrangement = settingsRowGroupArrangement()) {
                    SettingsNavSwitchItem(
                        title = stringResource(R.string.restricted_mode_title),
                        subtitle = stringResource(R.string.restricted_mode_desc),
                        checked = restrictedMode.config.enabled,
                        onCheckedChange = { on ->
                            com.zkcarl.zhitang.RestrictedMode.update(context) { it.copy(enabled = on) }
                        },
                        onClick = { navController.navigate(SettingsRoutes.RESTRICTED_MODE) },
                        icon = Symbols.ChildCare,
                        iconTint = securityColor,
                        position = if (licenseStatus.entitled) CardPosition.TOP else CardPosition.SINGLE,
                        searchAnchor = SettingsSearchAnchors.forRow(R.string.restricted_mode_title),
                    )
                    if (licenseStatus.entitled) {
                        val statusSubtitle = buildString {
                            append(stringResource(R.string.license_status_licensed))
                            licenseStatus.plan?.let { append(" · ").append(it) }
                        }
                        SettingsItem(
                            title = stringResource(R.string.license_title),
                            subtitle = statusSubtitle,
                            icon = Symbols.KeyFilled,
                            iconTint = MaterialTheme.colorScheme.primary,
                            position = CardPosition.BOTTOM,
                            searchAnchor = SettingsSearchAnchors.forRow(R.string.license_title),
                            onClick = { navController.navigate(SettingsRoutes.LICENSE) },
                        )
                    }
                }
            }

            item(key = "backup_label") {
                PaperSectionLabel(stringResource(R.string.settings_section_backup))
            }
            item(key = "backup_group") {
                val backupColor = MaterialTheme.colorScheme.secondary
                Column(verticalArrangement = settingsRowGroupArrangement()) {
                    SettingsItem(
                        title = stringResource(R.string.scheduled_backup_title),
                        subtitle = scheduledBackupSummary(scheduledBackupConfig),
                        icon = Symbols.Backup,
                        iconTint = backupColor,
                        position = CardPosition.TOP,
                        searchAnchor = SettingsSearchAnchors.forRow(R.string.scheduled_backup_title),
                        onClick = { showScheduledBackupDialog = true },
                    )
                    SettingsItem(
                        title = stringResource(R.string.settings_export_title),
                        subtitle = stringResource(R.string.export_data_settings_desc),
                        icon = Symbols.Upload,
                        iconTint = backupColor,
                        position = CardPosition.MIDDLE,
                        searchAnchor = SettingsSearchAnchors.forRow(R.string.settings_export_title),
                        onClick = { showExportDialog = true },
                    )
                    SettingsItem(
                        title = stringResource(R.string.settings_import_title),
                        subtitle = stringResource(R.string.import_data_settings_desc),
                        icon = Symbols.FolderOpen,
                        iconTint = backupColor,
                        position = CardPosition.BOTTOM,
                        searchAnchor = SettingsSearchAnchors.forRow(R.string.settings_import_title),
                        onClick = { importLauncher.launch(importMimeTypes) },
                    )
                }
            }

            item(key = "developer_label") {
                PaperSectionLabel(stringResource(R.string.settings_section_developer))
            }
            item(key = "developer_group") {
                val developerColor = MaterialTheme.colorScheme.onSurfaceVariant
                Column(verticalArrangement = settingsRowGroupArrangement()) {
                    SettingsItem(
                        title = stringResource(R.string.debug_logs),
                        subtitle = stringResource(R.string.debug_logs_desc),
                        icon = Symbols.BugReport,
                        iconTint = developerColor,
                        position = CardPosition.TOP,
                        searchAnchor = SettingsSearchAnchors.forRow(R.string.debug_logs),
                        onClick = { navController.navigate(SettingsRoutes.DEBUG) },
                    )
                    SettingsItem(
                        title = stringResource(R.string.lab_switches_title),
                        subtitle = stringResource(R.string.lab_switches_desc),
                        icon = Symbols.Science,
                        iconTint = developerColor,
                        position = CardPosition.MIDDLE,
                        searchAnchor = SettingsSearchAnchors.forRow(R.string.lab_switches_title),
                        onClick = { navController.navigate(SettingsRoutes.LAB_SWITCHES) },
                    )
                    SettingsItem(
                        title = stringResource(R.string.shizuku_settings_title),
                        subtitle = stringResource(R.string.shizuku_settings_desc),
                        icon = Symbols.Security,
                        iconTint = developerColor,
                        position = CardPosition.BOTTOM,
                        searchAnchor = SettingsSearchAnchors.forRow(R.string.shizuku_settings_title),
                        onClick = { navController.navigate(SettingsRoutes.SHIZUKU) },
                    )
                }
            }

            item(key = "updates") {
                AppUpdatesSettingsItem(
                    iconTint = MaterialTheme.colorScheme.onSurfaceVariant,
                    position = CardPosition.SINGLE,
                    onOpen = { navController.navigate(SettingsRoutes.APP_UPDATES) },
                )
            }

            item(key = "danger_label") {
                PaperSectionLabel(stringResource(R.string.danger_zone), isError = true)
            }
            item(key = "danger_group") {
                Column(verticalArrangement = settingsRowGroupArrangement()) {
                    DangerItem(
                        title = stringResource(R.string.restart_app),
                        subtitle = stringResource(R.string.restart_app_desc),
                        icon = Symbols.Refresh,
                        position = CardPosition.TOP,
                        severity = DangerSeverity.LOW,
                        searchAnchor = SettingsSearchAnchors.forRow(R.string.restart_app),
                        onClick = { context.findActivity()?.fullRestart() },
                    )
                    DangerItem(
                        title = stringResource(R.string.clear_history),
                        subtitle = stringResource(R.string.clear_history_desc),
                        icon = Symbols.History,
                        position = CardPosition.MIDDLE,
                        severity = DangerSeverity.MEDIUM,
                        searchAnchor = SettingsSearchAnchors.forRow(R.string.clear_history),
                        onClick = { showClearHistoryDialog = true },
                    )
                    DangerItem(
                        title = stringResource(R.string.factory_reset),
                        subtitle = stringResource(R.string.factory_reset_desc),
                        icon = Symbols.Warning,
                        position = CardPosition.BOTTOM,
                        severity = DangerSeverity.HIGH,
                        searchAnchor = SettingsSearchAnchors.forRow(R.string.factory_reset),
                        onClick = { showFactoryResetDialog = true },
                    )
                }
            }
        }
    }

    if (showClearHistoryDialog) {
        ClearHistoryDialog(
            onConfirm = { clearScope ->
                showClearHistoryDialog = false
                scope.launch {
                    val cleared = com.zkcarl.zhitang.data.DataManagement.clearHistory(clearScope)
                    Toast.makeText(
                        context,
                        if (cleared) R.string.clear_history_done else R.string.clear_history_failed,
                        Toast.LENGTH_LONG,
                    ).show()
                }
            },
            onDismiss = { showClearHistoryDialog = false },
        )
    }
    if (showFactoryResetDialog) {
        ConfirmActionDialog(
            stringResource(R.string.factory_reset_confirm),
            stringResource(R.string.factory_reset_message),
            Symbols.Warning,
            {
                showFactoryResetDialog = false
                scope.launch {
                    if (!com.zkcarl.zhitang.data.DataManagement.factoryReset()) {
                        Toast.makeText(context, R.string.factory_reset_failed, Toast.LENGTH_LONG).show()
                    }
                }
            },
            { showFactoryResetDialog = false },
            isDestructive = true,
            confirmLabel = stringResource(R.string.factory_reset_action),
        )
    }
    if (showExportDialog) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ExportDataSettingsSheet(
            onDismiss = { showExportDialog = false },
            sheetState = sheetState,
        )
    }
    if (showScheduledBackupDialog) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ScheduledBackupSettingsSheet(
            onDismiss = { showScheduledBackupDialog = false },
            sheetState = sheetState,
            onConfigurationChanged = { scheduledBackupConfig = it },
        )
    }
    pendingSettingsImportUri?.let { uri ->
        ConfirmActionDialog(
            title = stringResource(R.string.settings_import_confirm_title),
            message = stringResource(R.string.settings_import_confirm_message),
            icon = Symbols.SettingsFilled,
            onConfirm = {
                pendingSettingsImportUri = null
                scope.launch {
                    val result = com.zkcarl.zhitang.data.SettingsExporter.importFromJson(context, uri)
                    withContext(Dispatchers.Main) {
                        if (result.isSuccess) {
                            Toast.makeText(
                                context,
                                context.getString(R.string.settings_import_successful),
                                Toast.LENGTH_LONG,
                            ).show()
                            context.findActivity()?.fullRestart()
                        } else {
                            Toast.makeText(
                                context,
                                context.getString(
                                    R.string.import_failed_with_error,
                                    result.exceptionOrNull()?.localizedMessage
                                        ?: context.getString(R.string.unknown_error),
                                ),
                                Toast.LENGTH_LONG,
                            ).show()
                        }
                    }
                }
            },
            onDismiss = { pendingSettingsImportUri = null },
        )
    }
    pendingExportPackageImportUri?.let { uri ->
        ConfirmActionDialog(
            title = stringResource(R.string.import_data_settings),
            message = stringResource(R.string.settings_import_confirm_message),
            icon = Symbols.FolderOpen,
            onConfirm = {
                pendingExportPackageImportUri = null
                scope.launch {
                    val result = com.zkcarl.zhitang.data.ExportPackageExporter.importFromJson(context, uri)
                    withContext(Dispatchers.Main) {
                        if (result.isSuccess) {
                            val summary = result.getOrThrow()
                            Toast.makeText(
                                context,
                                if (summary.restartRequired) {
                                    context.getString(R.string.settings_import_successful)
                                } else {
                                    context.getString(
                                        R.string.imported_readings_count,
                                        summary.historyReadings,
                                    )
                                },
                                Toast.LENGTH_LONG,
                            ).show()
                            if (summary.restartRequired) {
                                context.findActivity()?.fullRestart()
                            }
                        } else {
                            Toast.makeText(
                                context,
                                context.getString(
                                    R.string.import_failed_with_error,
                                    result.exceptionOrNull()?.localizedMessage
                                        ?: context.getString(R.string.unknown_error),
                                ),
                                Toast.LENGTH_LONG,
                            ).show()
                        }
                    }
                }
            },
            onDismiss = { pendingExportPackageImportUri = null },
        )
    }
}
