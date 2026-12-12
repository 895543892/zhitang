package com.zkcarl.zhitang.ui.settings

import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import androidx.navigation.NavController
import com.zkcarl.zhitang.R
import com.zkcarl.zhitang.shizuku.OemBackgroundProbe
import com.zkcarl.zhitang.shizuku.ShizukuAccess
import com.zkcarl.zhitang.shizuku.ShizukuDiagnostics
import com.zkcarl.zhitang.shizuku.ShizukuReadinessFixer
import com.zkcarl.zhitang.ui.components.AppScaffold
import com.zkcarl.zhitang.ui.components.settingsRowGroupArrangement
import com.zkcarl.zhitang.ui.components.AppTopBar
import com.zkcarl.zhitang.ui.components.CardPosition
import com.zkcarl.zhitang.ui.components.PaperSurface
import com.zkcarl.zhitang.ui.components.SettingsItem
import com.zkcarl.zhitang.ui.components.scrollsUnderTopBar
import com.zkcarl.zhitang.ui.symbols.Symbols
import com.zkcarl.zhitang.ui.theme.AppSpace
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import rikka.shizuku.Shizuku

@Composable
fun ShizukuSettingsScreen(navController: NavController) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var state by remember { mutableStateOf(ShizukuAccess.resolveState(context)) }
    var busy by remember { mutableStateOf(false) }
    var lastMessage by remember { mutableStateOf<String?>(null) }
    val oem = remember { OemBackgroundProbe.probe(context) }

    val permissionListener = remember {
        Shizuku.OnRequestPermissionResultListener { _, _ ->
            state = ShizukuAccess.resolveState(context)
        }
    }
    DisposableEffect(Unit) {
        ShizukuAccess.addPermissionListener(permissionListener)
        onDispose { ShizukuAccess.removePermissionListener(permissionListener) }
    }

    fun refresh() {
        state = ShizukuAccess.resolveState(context)
    }

    AppScaffold(
        contentWindowInsets = WindowInsets(0.dp),
        topBar = {
            AppTopBar(
                title = stringResource(R.string.shizuku_settings_title),
                onNavigateBack = { navController.popBackStack() },
            )
        },
    ) { padding ->
        LazyColumn(
            state = rememberLazyListState().scrollsUnderTopBar(),
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(
                start = AppSpace.page,
                end = AppSpace.page,
                top = 12.dp,
                bottom = 32.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item(key = "boundary") {
                PaperSurface {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            stringResource(R.string.shizuku_boundary_title),
                            style = MaterialTheme.typography.titleMedium,
                        )
                        Text(
                            stringResource(R.string.shizuku_boundary_body),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }

            item(key = "status") {
                PaperSurface {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            stringResource(R.string.shizuku_status_title),
                            style = MaterialTheme.typography.titleMedium,
                        )
                        Text(
                            text = when (state) {
                                ShizukuAccess.State.NotInstalled ->
                                    stringResource(R.string.shizuku_status_not_installed)
                                ShizukuAccess.State.NotRunning ->
                                    stringResource(R.string.shizuku_status_not_running)
                                ShizukuAccess.State.NeedPermission ->
                                    stringResource(R.string.shizuku_status_need_permission)
                                ShizukuAccess.State.Ready ->
                                    stringResource(R.string.shizuku_status_ready)
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        lastMessage?.let {
                            Text(
                                it,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.primary,
                            )
                        }
                    }
                }
            }

            item(key = "actions") {
                Column(verticalArrangement = settingsRowGroupArrangement(), modifier = Modifier.fillMaxWidth()) {
                    when (state) {
                        ShizukuAccess.State.NotInstalled -> {
                            SettingsItem(
                                title = stringResource(R.string.shizuku_install_action),
                                subtitle = stringResource(R.string.shizuku_install_desc),
                                icon = Symbols.OpenInNewFilled,
                                position = CardPosition.SINGLE,
                                onClick = {
                                    if (!ShizukuAccess.openShizukuStoreListing(context)) {
                                        Toast.makeText(
                                            context,
                                            context.getString(R.string.shizuku_open_failed),
                                            Toast.LENGTH_LONG,
                                        ).show()
                                    }
                                },
                            )
                        }
                        ShizukuAccess.State.NotRunning -> {
                            SettingsItem(
                                title = stringResource(R.string.shizuku_open_action),
                                subtitle = stringResource(R.string.shizuku_open_desc),
                                icon = Symbols.OpenInNewFilled,
                                position = CardPosition.SINGLE,
                                onClick = {
                                    if (!ShizukuAccess.openShizukuApp(context)) {
                                        ShizukuAccess.openShizukuStoreListing(context)
                                    }
                                    refresh()
                                },
                            )
                        }
                        ShizukuAccess.State.NeedPermission -> {
                            SettingsItem(
                                title = stringResource(R.string.shizuku_grant_action),
                                subtitle = stringResource(R.string.shizuku_grant_desc),
                                icon = Symbols.Security,
                                position = CardPosition.SINGLE,
                                onClick = {
                                    ShizukuAccess.requestPermission()
                                    refresh()
                                },
                            )
                        }
                        ShizukuAccess.State.Ready -> {
                            SettingsItem(
                                title = stringResource(R.string.shizuku_fix_all_title),
                                subtitle = stringResource(R.string.shizuku_fix_all_desc),
                                icon = Symbols.Security,
                                position = CardPosition.TOP,
                                onClick = {
                                    if (busy) return@SettingsItem
                                    busy = true
                                    scope.launch {
                                        val batch = withContext(Dispatchers.IO) {
                                            ShizukuReadinessFixer.fixAll(context)
                                        }
                                        lastMessage = context.getString(
                                            R.string.shizuku_fix_result,
                                            batch.fixedCount,
                                            batch.failedCount,
                                        )
                                        busy = false
                                    }
                                },
                            )
                            SettingsItem(
                                title = stringResource(R.string.shizuku_export_diag_title),
                                subtitle = stringResource(R.string.shizuku_export_diag_desc),
                                icon = Symbols.BugReport,
                                position = CardPosition.MIDDLE,
                                onClick = {
                                    if (busy) return@SettingsItem
                                    busy = true
                                    scope.launch {
                                        val bundle = withContext(Dispatchers.IO) {
                                            ShizukuDiagnostics.exportDiagnosticBundle(context)
                                        }
                                        busy = false
                                        if (bundle == null) {
                                            lastMessage = context.getString(R.string.shizuku_export_failed)
                                            return@launch
                                        }
                                        lastMessage = bundle.summary
                                        val uri = FileProvider.getUriForFile(
                                            context,
                                            "${context.packageName}.fileprovider",
                                            bundle.file,
                                        )
                                        runCatching {
                                            context.startActivity(
                                                Intent.createChooser(
                                                    Intent(Intent.ACTION_SEND).apply {
                                                        type = "text/plain"
                                                        putExtra(Intent.EXTRA_STREAM, uri)
                                                        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                                    },
                                                    context.getString(R.string.shizuku_export_diag_title),
                                                )
                                            )
                                        }
                                    }
                                },
                            )
                            SettingsItem(
                                title = stringResource(R.string.shizuku_bt_restart_title),
                                subtitle = stringResource(R.string.shizuku_bt_restart_desc),
                                icon = Symbols.Bluetooth,
                                position = CardPosition.BOTTOM,
                                onClick = {
                                    if (busy) return@SettingsItem
                                    busy = true
                                    scope.launch {
                                        val result = withContext(Dispatchers.IO) {
                                            ShizukuDiagnostics.restartBluetoothAdapter()
                                        }
                                        lastMessage = if (result.ok) {
                                            context.getString(R.string.shizuku_bt_restart_done)
                                        } else {
                                            result.combined.ifBlank {
                                                context.getString(R.string.shizuku_bt_restart_failed)
                                            }
                                        }
                                        busy = false
                                    }
                                },
                            )
                        }
                    }
                }
            }

            item(key = "oem") {
                PaperSurface {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            stringResource(R.string.shizuku_oem_title),
                            style = MaterialTheme.typography.titleMedium,
                        )
                        Text(
                            stringResource(
                                R.string.shizuku_oem_body,
                                oem.manufacturer,
                                oem.brand,
                                oem.detail,
                            ),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }

            item(key = "oem_action") {
                SettingsItem(
                    title = stringResource(R.string.shizuku_oem_open_title),
                    subtitle = stringResource(R.string.shizuku_oem_open_desc),
                    icon = Symbols.SettingsFilled,
                    position = CardPosition.SINGLE,
                    onClick = {
                        if (!OemBackgroundProbe.openVendorPage(context)) {
                            Toast.makeText(
                                context,
                                context.getString(R.string.shizuku_open_failed),
                                Toast.LENGTH_LONG,
                            ).show()
                        }
                    },
                )
            }
        }
    }
}
