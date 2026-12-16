// 知糖 — Medtrum EasySense setup wizard.
// Medtrum patches have no QR onboarding: the user types the serial printed on the patch,
// entered as a decimal number (the advert carries it little-endian in manufacturer 0x4781).

package com.zkcarl.zhitang.ui.setup

import com.zkcarl.zhitang.ui.theme.paperButtonShapes

import com.zkcarl.zhitang.ui.components.SensorWizardHero
import com.zkcarl.zhitang.ui.components.rememberSensorHeroCompact
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import com.zkcarl.zhitang.Log
import com.zkcarl.zhitang.R
import com.zkcarl.zhitang.ui.components.SensorType
import com.zkcarl.zhitang.ui.components.AppScaffold
import com.zkcarl.zhitang.ui.components.AppTopBar
import com.zkcarl.zhitang.ui.components.scrollsUnderTopBar
import com.zkcarl.zhitang.drivers.medtrum.MedtrumPersistence
import com.zkcarl.zhitang.drivers.medtrum.MedtrumRegistry

private const val TAG = "MedtrumSetupWizard"

private enum class MedtrumSetupStep { ENTRY, CONNECTING, SUCCESS, SAVED }

private const val REJECT_AUTH = "auth"
private const val REJECT_DEVICE = "device"

internal class MedtrumSetupBrandHooks(
    private val context: android.content.Context,
    private val serial: Long,
    private val failureCopy: (SensorSetupLinkResult) -> String?,
) : SensorSetupBrandHooks {
    override suspend fun begin(): SensorSetupBeginResult {
        val sensorId = MedtrumRegistry.addSensor(context, serial)
            ?: return SensorSetupBeginResult.Failed(code = "add")
        return SensorSetupBeginResult.Ready(
            sensorId = sensorId,
            label = MedtrumPersistence.formatSerialHex(serial),
        )
    }

    override suspend fun awaitLink(sensorId: String): SensorSetupLinkResult {
        val result = SensorSetupFlow.pollUntil {
            val driver = MedtrumRegistry.findDriver(sensorId)
            when {
                // A device without the Medtrum service has stopped reconnecting on its own, so
                // waiting for the timeout would promise a connection that cannot come.
                driver?.isDeviceRejected() == true -> SensorSetupLinkResult.Rejected(REJECT_DEVICE)
                driver?.isAuthRejected() == true -> SensorSetupLinkResult.Rejected(REJECT_AUTH)
                driver?.isConnected() == true -> SensorSetupLinkResult.Linked
                else -> null
            }
        }
        return result ?: SensorSetupLinkResult.TimedOut
    }

    override fun describeFailure(result: SensorSetupLinkResult): String? = failureCopy(result)
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun MedtrumSetupWizard(
    onDismiss: () -> Unit,
    onNavigateToReadiness: () -> Unit = {},
    onComplete: () -> Unit,
) {
    val ui = rememberWizardUiMetrics()
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val steps = remember { SensorSetupStepStack(MedtrumSetupStep.ENTRY) }
    var step by remember { mutableStateOf(steps.current) }
    var serialInput by remember { mutableStateOf("") }
    var attachedSerial by remember { mutableStateOf("") }
    var pendingSerial by remember { mutableStateOf<Long?>(null) }
    var rejection by remember { mutableStateOf<SensorSetupLinkResult.Rejected?>(null) }
    var attachJob by remember { mutableStateOf<Job?>(null) }
    var attachAttempt by remember { mutableStateOf(0) }

    val normalized = serialInput.trim()
    val serialNumber = MedtrumPersistence.parseSerialNumber(normalized)
    val isValid = serialNumber != null

    fun go(next: MedtrumSetupStep) {
        when (next) {
            MedtrumSetupStep.ENTRY -> steps.reset(next)
            MedtrumSetupStep.CONNECTING -> {
                steps.reset(MedtrumSetupStep.ENTRY)
                steps.push(next)
            }
            MedtrumSetupStep.SUCCESS, MedtrumSetupStep.SAVED -> steps.replace(next)
        }
        step = steps.current
    }

    fun startAttach(serial: Long) {
        attachedSerial = MedtrumPersistence.formatSerialHex(serial)
        rejection = null
        go(MedtrumSetupStep.CONNECTING)
        // A replaced attempt must not touch the wizard any more: its timeout would otherwise
        // interrupt the new serial under the new label.
        val attempt = ++attachAttempt
        attachJob?.cancel()
        val hooks = MedtrumSetupBrandHooks(
            context = context,
            serial = serial,
            failureCopy = { result ->
                when ((result as? SensorSetupLinkResult.Rejected)?.code) {
                    REJECT_DEVICE -> context.getString(R.string.medtrum_setup_device_rejected)
                    REJECT_AUTH -> context.getString(R.string.medtrum_setup_auth_failed)
                    else -> null
                }
            },
        )
        attachJob = scope.launch {
            val outcome = SensorSetupFlow.runAttach(
                hooks = hooks,
                attemptToken = attempt,
                isCurrentAttempt = { it == attachAttempt },
            )
            Log.i(TAG, "Medtrum setup $attachedSerial: ${outcome.phase} / ${outcome.linkResult}")
            if (attempt != attachAttempt) return@launch
            when (outcome.phase) {
                SensorSetupPhase.SUCCESS -> go(MedtrumSetupStep.SUCCESS)
                SensorSetupPhase.DEGRADED -> go(MedtrumSetupStep.SAVED)
                SensorSetupPhase.FAILED -> {
                    rejection = outcome.linkResult as? SensorSetupLinkResult.Rejected
                    go(MedtrumSetupStep.ENTRY)
                }
                SensorSetupPhase.INPUT, SensorSetupPhase.CONNECTING -> Unit
            }
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) {
        val pending = pendingSerial
        pendingSerial = null
        if (pending != null && hasBleScanPermissions(context)) startAttach(pending)
    }

    fun requestPermissionsAndAttach(serial: Long) {
        if (!hasBleScanPermissions(context)) {
            val required = requiredBleScanPermissions()
            if (required.isNotEmpty()) {
                pendingSerial = serial
                permissionLauncher.launch(required)
                return
            }
        }
        startAttach(serial)
    }

    BackHandler {
        val previous = steps.backOrNull()
        if (previous == null) {
            onDismiss()
        } else {
            // Stop waiting on the old patch: its timeout must not interrupt the next attempt.
            attachJob?.cancel()
            attachJob = null
            attachAttempt++
            step = previous
        }
    }

    LaunchedEffect(step) {
        if (step == MedtrumSetupStep.SUCCESS) {
            delay(SENSOR_SETUP_SUCCESS_AUTO_ADVANCE_MS)
            onComplete()
        }
    }

    AppScaffold(
        topBar = {
            AppTopBar(
                title = stringResource(R.string.medtrum_sensor),
                onNavigateBack = onDismiss,
                navigationContentDescription = stringResource(R.string.cancel),
            )
        }
    ) { padding ->
        AnimatedContent(
            targetState = step,
            modifier = Modifier.padding(padding),
            label = "MedtrumWizard",
        ) { current ->
            when (current) {
                MedtrumSetupStep.ENTRY -> Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState().scrollsUnderTopBar())
                        .padding(horizontal = ui.horizontalPadding),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Top,
                ) {
                    Spacer(Modifier.height(ui.spacerMedium))

                    com.zkcarl.zhitang.ui.CgmReadinessSetupBanner(onOpenReadiness = onNavigateToReadiness)

                    Spacer(Modifier.height(ui.spacerMedium))

                    SensorWizardHero(
                        SensorType.MEDTRUM,
                        title = stringResource(R.string.medtrum_sensor_desc),
                        compact = rememberSensorHeroCompact(sharesScreen = false),
                    )

                    Spacer(Modifier.height(ui.spacerMedium))

                    OutlinedTextField(
                        value = serialInput,
                        onValueChange = { input ->
                            rejection = null
                            serialInput = input.filter {
                                it.isDigit() || it in 'a'..'f' || it in 'A'..'F'
                            }.take(8).uppercase()
                        },
                        label = { Text(stringResource(R.string.serial_number_label)) },
                        placeholder = { Text(stringResource(R.string.medtrum_serial_hint)) },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Ascii),
                        isError = (normalized.isNotEmpty() && !isValid) || rejection != null,
                        supportingText = when {
                            rejection?.code == REJECT_DEVICE -> {
                                { Text(stringResource(R.string.medtrum_setup_device_rejected)) }
                            }
                            rejection?.code == REJECT_AUTH -> {
                                { Text(stringResource(R.string.medtrum_setup_auth_failed)) }
                            }
                            serialNumber != null -> {
                                val echoSerial = serialNumber
                                { Text(stringResource(R.string.medtrum_serial_echo, normalized, echoSerial)) }
                            }
                            else -> null
                        },
                        modifier = Modifier.fillMaxWidth(),
                    )

                    Spacer(Modifier.height(ui.spacerMedium))

                    OutlinedButton(
                        onClick = { serialNumber?.let { requestPermissionsAndAttach(it) } },
                        enabled = isValid,
                        shapes = paperButtonShapes(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = ui.buttonHeight),
                    ) {
                        Text(stringResource(R.string.confirm))
                    }
                }

                MedtrumSetupStep.CONNECTING -> Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center,
                ) {
                    SensorSetupConnectingScreen(ui = ui, sensor = SensorType.MEDTRUM, sensorLabel = attachedSerial.ifBlank { null })
                }

                MedtrumSetupStep.SUCCESS -> Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center,
                ) {
                    SensorSetupSuccessScreen(ui = ui, sensor = SensorType.MEDTRUM, sensorLabel = attachedSerial.ifBlank { null })
                }

                MedtrumSetupStep.SAVED -> Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = ui.horizontalPadding),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                        SensorSetupConnectingScreen(
                            ui = ui,
                            sensor = SensorType.MEDTRUM,
                            sensorLabel = attachedSerial.ifBlank { null },
                            title = stringResource(R.string.medtrum_setup_saved_title),
                            supportingText = stringResource(R.string.medtrum_setup_searching),
                        )
                    }
                    OutlinedButton(
                        onClick = onComplete,
                        shapes = paperButtonShapes(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = ui.buttonHeight),
                    ) {
                        Text(stringResource(R.string.ok))
                    }
                    Spacer(Modifier.height(ui.spacerLarge))
                }
            }
        }
    }
}
