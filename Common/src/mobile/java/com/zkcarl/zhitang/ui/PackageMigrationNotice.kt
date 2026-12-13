package com.zkcarl.zhitang.ui

import com.zkcarl.zhitang.ui.components.AppAlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import com.zkcarl.zhitang.R
import com.zkcarl.zhitang.migration.LegacyPackageMigrator

@Composable
fun PackageMigrationNotice() {
    val needsNotice = LegacyPackageMigrator.lastResult == LegacyPackageMigrator.Result.ProviderMissing
    var visible by rememberSaveable { mutableStateOf(needsNotice) }
    if (!visible) return
    AppAlertDialog(
        onDismissRequest = { visible = false },
        title = { Text(stringResource(R.string.package_migration_title)) },
        text = { Text(stringResource(R.string.package_migration_provider_missing)) },
        confirmButton = {
            TextButton(onClick = { visible = false }) {
                Text(stringResource(R.string.package_migration_ok))
            }
        }
    )
}
