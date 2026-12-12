package com.zkcarl.zhitang.ui

import androidx.compose.runtime.Composable

/**
 * Full-screen sensor setup wizards hosted by [DashboardScreen].
 *
 * Returns `true` when a wizard is covering the dashboard so the caller can
 * early-return and skip the main scaffold.
 */
@Composable
internal fun DashboardSensorWizards(
    showSibionicsWizard: Boolean,
    onDismissSibionics: () -> Unit,
    showLibreWizard: Boolean,
    onDismissLibre: () -> Unit,
    showDexcomWizard: Boolean,
    onDismissDexcom: () -> Unit,
    showAccuChekWizard: Boolean,
    onDismissAccuChek: () -> Unit,
    showCareSensAirWizard: Boolean,
    onDismissCareSensAir: () -> Unit,
    showMedtrumWizard: Boolean,
    onDismissMedtrum: () -> Unit,
    showAiDexWizard: Boolean,
    onDismissAiDex: () -> Unit,
    showICanHealthWizard: Boolean,
    onDismissICanHealth: () -> Unit,
    showMQWizard: Boolean,
    onDismissMQ: () -> Unit,
    showAnytimeWizard: Boolean,
    onDismissAnytime: () -> Unit,
    showOttaiWizard: Boolean,
    onDismissOttai: () -> Unit,
    onNavigateToReadiness: () -> Unit,
    onRefreshData: () -> Unit,
): Boolean {
    if (showSibionicsWizard) {
        com.zkcarl.zhitang.ui.setup.SibionicsSetupWizard(
            onDismiss = onDismissSibionics,
            onNavigateToReadiness = onNavigateToReadiness,
            onComplete = {
                onDismissSibionics()
                onRefreshData()
            },
        )
        return true
    }

    if (showLibreWizard) {
        com.zkcarl.zhitang.ui.setup.LibreSetupWizard(
            onDismiss = onDismissLibre,
            onNavigateToReadiness = onNavigateToReadiness,
            onScanNfc = {
                onDismissLibre()
                com.zkcarl.zhitang.MainActivity.launchLibreNfcScan()
            },
        )
        return true
    }

    if (showDexcomWizard) {
        com.zkcarl.zhitang.ui.setup.DexcomSetupWizard(
            onDismiss = onDismissDexcom,
            onNavigateToReadiness = onNavigateToReadiness,
            onScanResult = { raw ->
                com.zkcarl.zhitang.MainActivity.handleInlineQrScan(
                    raw,
                    com.zkcarl.zhitang.MainActivity.REQUEST_BARCODE,
                )
                onDismissDexcom()
            },
        )
        return true
    }

    if (showAccuChekWizard) {
        com.zkcarl.zhitang.ui.setup.AccuChekSetupWizard(
            onDismiss = onDismissAccuChek,
            onNavigateToReadiness = onNavigateToReadiness,
            onScanResult = { raw ->
                com.zkcarl.zhitang.MainActivity.handleInlineQrScan(
                    raw,
                    com.zkcarl.zhitang.MainActivity.REQUEST_BARCODE,
                )
                onDismissAccuChek()
            },
        )
        return true
    }

    if (showCareSensAirWizard) {
        com.zkcarl.zhitang.ui.setup.CareSensAirSetupWizard(
            onDismiss = onDismissCareSensAir,
            onNavigateToReadiness = onNavigateToReadiness,
            onScanResult = { raw ->
                com.zkcarl.zhitang.MainActivity.handleInlineQrScan(
                    raw,
                    com.zkcarl.zhitang.MainActivity.REQUEST_BARCODE,
                )
                onDismissCareSensAir()
            },
        )
        return true
    }

    if (showMedtrumWizard) {
        com.zkcarl.zhitang.ui.setup.MedtrumSetupWizard(
            onDismiss = onDismissMedtrum,
            onNavigateToReadiness = onNavigateToReadiness,
            onComplete = {
                onDismissMedtrum()
                onRefreshData()
            },
        )
        return true
    }

    if (showAiDexWizard) {
        com.zkcarl.zhitang.ui.setup.AiDexSetupWizard(
            onDismiss = onDismissAiDex,
            onNavigateToReadiness = onNavigateToReadiness,
            onComplete = {
                onDismissAiDex()
                onRefreshData()
            },
        )
        return true
    }

    if (showICanHealthWizard) {
        com.zkcarl.zhitang.ui.setup.ICanHealthSetupWizard(
            onDismiss = onDismissICanHealth,
            onNavigateToReadiness = onNavigateToReadiness,
            onComplete = {
                onDismissICanHealth()
                onRefreshData()
            },
        )
        return true
    }

    if (showMQWizard) {
        com.zkcarl.zhitang.ui.setup.MQSetupWizard(
            onDismiss = onDismissMQ,
            onNavigateToReadiness = onNavigateToReadiness,
            onComplete = {
                onDismissMQ()
                onRefreshData()
            },
        )
        return true
    }

    if (showAnytimeWizard) {
        com.zkcarl.zhitang.ui.setup.AnytimeSetupWizard(
            onDismiss = onDismissAnytime,
            onNavigateToReadiness = onNavigateToReadiness,
            onComplete = {
                onDismissAnytime()
                onRefreshData()
            },
        )
        return true
    }

    if (showOttaiWizard) {
        com.zkcarl.zhitang.ui.setup.OttaiSetupWizard(
            onDismiss = onDismissOttai,
            onComplete = {
                onDismissOttai()
                onRefreshData()
            },
        )
        return true
    }

    return false
}
