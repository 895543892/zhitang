package com.zkcarl.zhitang.ui

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.zkcarl.zhitang.R
import com.zkcarl.zhitang.license.LicenseManager
import com.zkcarl.zhitang.ui.components.AppScaffold
import com.zkcarl.zhitang.ui.components.settingsRowGroupArrangement
import com.zkcarl.zhitang.ui.components.AppTopBar
import com.zkcarl.zhitang.ui.components.CardPosition
import com.zkcarl.zhitang.ui.components.SettingsItem
import com.zkcarl.zhitang.ui.components.scrollsUnderTopBar
import com.zkcarl.zhitang.ui.symbols.Symbols
import com.zkcarl.zhitang.ui.theme.paperButtonShapes
import java.text.DateFormat
import java.util.Date

/** Standalone activation surface (kept for deep links / settings-style entry). */
@Composable
fun LicenseLockScreen() {
    LicenseActivationScaffold(allowNavigateBack = false)
}

@Composable
fun LicenseSettingsScreen(navController: NavController) {
    LicenseActivationScaffold(
        allowNavigateBack = true,
        onNavigateBack = { navController.popBackStack() },
    )
}

@Composable
private fun LicenseActivationScaffold(
    allowNavigateBack: Boolean,
    onNavigateBack: (() -> Unit)? = null,
) {
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    val status by LicenseManager.status.collectAsStateWithLifecycle()
    var keyText by rememberSaveable { mutableStateOf(LicenseManager.currentLicenseKey(context)) }
    var errorText by remember { mutableStateOf<String?>(null) }
    val listState = rememberLazyListState().scrollsUnderTopBar()

    LaunchedEffect(Unit) {
        LicenseManager.refresh(context)
        if (keyText.isBlank()) keyText = LicenseManager.currentLicenseKey(context)
    }

    val statusLabel = when (status.message) {
        "licensed" -> stringResource(R.string.license_status_licensed)
        "expired" -> stringResource(R.string.license_status_expired)
        else -> stringResource(R.string.license_status_locked)
    }
    val expiryLabel = status.expiresAtMs?.let {
        DateFormat.getDateInstance(DateFormat.MEDIUM).format(Date(it))
    } ?: stringResource(R.string.license_expiry_never)

    AppScaffold(
        contentWindowInsets = WindowInsets(0.dp),
        topBar = {
            AppTopBar(
                title = stringResource(
                    if (allowNavigateBack) R.string.license_title else R.string.license_gate_title
                ),
                onNavigateBack = if (allowNavigateBack) onNavigateBack else null,
            )
        },
    ) { padding ->
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 48.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            if (!allowNavigateBack) {
                item(key = "gate") {
                    Text(
                        text = stringResource(R.string.license_gate_desc),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            item(key = "status") {
                Column(verticalArrangement = settingsRowGroupArrangement()) {
                    SettingsItem(
                        title = stringResource(R.string.license_status_title),
                        subtitle = buildString {
                            append(statusLabel)
                            status.plan?.let { append(" · ").append(it) }
                            append('\n')
                            append(stringResource(R.string.license_expiry_label, expiryLabel))
                        },
                        icon = Symbols.KeyFilled,
                        iconTint = MaterialTheme.colorScheme.primary,
                        position = CardPosition.TOP,
                    )
                    SettingsItem(
                        title = stringResource(R.string.license_device_id_title),
                        subtitle = status.deviceId.ifBlank { "—" },
                        icon = Symbols.SmartphoneFilled,
                        iconTint = MaterialTheme.colorScheme.secondary,
                        position = CardPosition.BOTTOM,
                        onClick = {
                            val id = status.deviceId
                            if (id.isNotBlank()) {
                                clipboard.setText(AnnotatedString(id))
                                Toast.makeText(
                                    context,
                                    context.getString(R.string.license_device_id_copied),
                                    Toast.LENGTH_SHORT,
                                ).show()
                            }
                        },
                    )
                }
            }

            item(key = "activate") {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(
                        text = stringResource(R.string.license_activate_title),
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Text(
                        text = stringResource(R.string.license_activate_desc),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    OutlinedTextField(
                        value = keyText,
                        onValueChange = {
                            keyText = it
                            errorText = null
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text(stringResource(R.string.license_key_label)) },
                        placeholder = { Text("ZT1....") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Ascii),
                        minLines = 3,
                        maxLines = 5,
                    )
                    if (errorText != null) {
                        Text(
                            text = when (errorText) {
                                "empty" -> stringResource(R.string.license_error_empty)
                                "invalid" -> stringResource(R.string.license_error_invalid)
                                "expired" -> stringResource(R.string.license_error_expired)
                                else -> stringResource(R.string.license_error_invalid)
                            },
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall,
                        )
                    }
                    TextButton(
                        onClick = {
                            val err = LicenseManager.activate(context, keyText)
                            errorText = err
                            if (err == null) {
                                Toast.makeText(
                                    context,
                                    context.getString(R.string.license_activated),
                                    Toast.LENGTH_SHORT,
                                ).show()
                            }
                        },
                        shapes = paperButtonShapes(),
                    ) {
                        Text(stringResource(R.string.license_activate_action))
                    }
                    if (allowNavigateBack && (status.hasLicense || keyText.isNotBlank())) {
                        TextButton(
                            onClick = {
                                LicenseManager.clearLicense(context)
                                keyText = ""
                                errorText = null
                            },
                            shapes = paperButtonShapes(),
                        ) {
                            Text(stringResource(R.string.license_clear_action))
                        }
                    }
                }
            }

            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
