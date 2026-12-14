@file:OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)

package com.zkcarl.zhitang.ui.journal

import android.Manifest
import android.content.pm.PackageManager
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import com.zkcarl.zhitang.ui.components.StableModalBottomSheet
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import com.zkcarl.zhitang.R
import com.zkcarl.zhitang.data.food.MealPhotoDraft
import com.zkcarl.zhitang.data.food.MealPhotoDraftMath
import com.zkcarl.zhitang.data.food.MealPhotoImage
import com.zkcarl.zhitang.data.food.MealPhotoItem
import com.zkcarl.zhitang.data.food.MealPhotoRecognizers
import com.zkcarl.zhitang.data.food.MealPhotoResult
import com.zkcarl.zhitang.data.food.MealPhotoSource
import com.zkcarl.zhitang.data.journal.JournalFood
import com.zkcarl.zhitang.ui.symbols.Symbols
import com.zkcarl.zhitang.ui.theme.paperButtonShapes
import com.zkcarl.zhitang.ui.theme.paperIconButtonShapes
import java.io.File
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

private enum class MealPhotoPhase {
    PICK,
    LOADING,
    CONFIRM,
    FAILED,
}

/**
 * Try-out sheet: pick / take a meal photo (or run the local demo), confirm multiple
 * dishes, then hand [JournalDraftFoodItem]s back to the carbs entry draft.
 */
@Composable
fun MealPhotoSheet(
    library: List<JournalFood>,
    endpointUrl: String?,
    onDismiss: () -> Unit,
    onConfirm: (List<JournalDraftFoodItem>) -> Unit,
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var phase by remember { mutableStateOf(MealPhotoPhase.PICK) }
    var draft by remember { mutableStateOf(MealPhotoDraft()) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var pendingCameraUri by remember { mutableStateOf<Uri?>(null) }

    fun runRecognition(bytes: ByteArray, append: Boolean) {
        phase = MealPhotoPhase.LOADING
        errorMessage = null
        scope.launch {
            val result = withContext(Dispatchers.IO) {
                MealPhotoRecognizers.forEndpoint(endpointUrl)
                    .recognize(bytes, locale = java.util.Locale.getDefault().toLanguageTag())
            }
            when (result) {
                is MealPhotoResult.Ok -> {
                    draft = if (append && draft.items.isNotEmpty()) {
                        MealPhotoDraftMath.merge(draft, result.draft)
                    } else {
                        result.draft
                    }
                    phase = MealPhotoPhase.CONFIRM
                }
                is MealPhotoResult.Failed -> {
                    errorMessage = result.message
                    phase = MealPhotoPhase.FAILED
                }
            }
        }
    }

    fun recognizeUri(uri: Uri, append: Boolean) {
        phase = MealPhotoPhase.LOADING
        scope.launch {
            val bytes = withContext(Dispatchers.IO) { MealPhotoImage.compress(context, uri) }
            if (bytes == null) {
                errorMessage = context.getString(R.string.meal_photo_image_failed)
                phase = MealPhotoPhase.FAILED
            } else {
                runRecognition(bytes, append)
            }
        }
    }

    val galleryLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia(),
    ) { uri ->
        if (uri != null) recognizeUri(uri, append = draft.items.isNotEmpty() && phase == MealPhotoPhase.CONFIRM)
    }

    val takePictureLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicture(),
    ) { ok ->
        val uri = pendingCameraUri
        pendingCameraUri = null
        if (ok && uri != null) {
            recognizeUri(uri, append = draft.items.isNotEmpty() && phase == MealPhotoPhase.CONFIRM)
        }
    }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { granted ->
        if (granted) launchCamera(context, takePictureLauncher) { pendingCameraUri = it }
    }

    StableModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        adaptiveHeight = true,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 8.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = stringResource(R.string.meal_photo_title),
                style = MaterialTheme.typography.titleLarge,
            )
            Text(
                text = stringResource(R.string.meal_photo_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            when (phase) {
                MealPhotoPhase.PICK -> {
                    MealPhotoPickActions(
                        onCamera = {
                            val granted = ContextCompat.checkSelfPermission(
                                context,
                                Manifest.permission.CAMERA,
                            ) == PackageManager.PERMISSION_GRANTED
                            if (granted) {
                                launchCamera(context, takePictureLauncher) { pendingCameraUri = it }
                            } else {
                                cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                            }
                        },
                        onGallery = {
                            galleryLauncher.launch(
                                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly),
                            )
                        },
                        onDemo = {
                            runRecognition(ByteArray(32 + (System.currentTimeMillis() % 7).toInt()), append = false)
                        },
                    )
                }

                MealPhotoPhase.LOADING -> {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 160.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
                    ) {
                        LoadingIndicator()
                        Text(
                            text = stringResource(R.string.meal_photo_recognizing),
                            style = MaterialTheme.typography.bodyMedium,
                        )
                    }
                }

                MealPhotoPhase.FAILED -> {
                    Text(
                        text = errorMessage?.takeIf { it.isNotBlank() }
                            ?: stringResource(R.string.meal_photo_failed),
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                    OutlinedButton(
                        onClick = { phase = MealPhotoPhase.PICK },
                        modifier = Modifier.fillMaxWidth(),
                        shapes = paperButtonShapes(),
                        contentPadding = ButtonDefaults.ContentPadding,
                    ) {
                        Text(stringResource(R.string.meal_photo_retry))
                    }
                }

                MealPhotoPhase.CONFIRM -> {
                    draft.mealHint?.let {
                        Text(
                            text = it,
                            style = MaterialTheme.typography.titleMedium,
                        )
                    }
                    if (draft.source == MealPhotoSource.DEMO) {
                        Text(
                            text = stringResource(R.string.meal_photo_demo_banner),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.tertiary,
                        )
                    }
                    draft.items.forEach { item ->
                        MealPhotoConfirmRow(
                            item = item,
                            onToggle = {
                                draft = draft.copy(items = MealPhotoDraftMath.toggle(draft.items, item.id))
                            },
                            onNameChange = { name ->
                                draft = draft.copy(items = MealPhotoDraftMath.updateName(draft.items, item.id, name))
                            },
                            onGramsChange = { gramsText ->
                                val grams = com.zkcarl.zhitang.GlucoseValueParser.parseLocalizedFloat(gramsText)
                                    ?: return@MealPhotoConfirmRow
                                draft = draft.copy(items = MealPhotoDraftMath.updateGrams(draft.items, item.id, grams))
                            },
                            onRemove = {
                                draft = draft.copy(items = MealPhotoDraftMath.remove(draft.items, item.id))
                            },
                        )
                    }
                    Text(
                        text = stringResource(
                            R.string.meal_photo_total,
                            formatOneDecimal(MealPhotoDraftMath.totalCarbs(draft.items)),
                            MealPhotoDraftMath.selectedCount(draft.items),
                        ),
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        OutlinedButton(
                            onClick = {
                                galleryLauncher.launch(
                                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly),
                                )
                            },
                            modifier = Modifier.weight(1f),
                            shapes = paperButtonShapes(),
                            contentPadding = ButtonDefaults.ContentPadding,
                        ) {
                            Text(stringResource(R.string.meal_photo_add_photo))
                        }
                        OutlinedButton(
                            onClick = {
                                val granted = ContextCompat.checkSelfPermission(
                                    context,
                                    Manifest.permission.CAMERA,
                                ) == PackageManager.PERMISSION_GRANTED
                                if (granted) {
                                    launchCamera(context, takePictureLauncher) { pendingCameraUri = it }
                                } else {
                                    cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                                }
                            },
                            modifier = Modifier.weight(1f),
                            shapes = paperButtonShapes(),
                            contentPadding = ButtonDefaults.ContentPadding,
                        ) {
                            Text(stringResource(R.string.meal_photo_camera))
                        }
                    }
                    Button(
                        onClick = {
                            val foods = MealPhotoDraftMath.toFoodItems(draft.items, library).map { (food, amount) ->
                                JournalDraftFoodItem(food, amount)
                            }
                            if (foods.isNotEmpty()) onConfirm(foods)
                        },
                        enabled = MealPhotoDraftMath.selectedCount(draft.items) > 0,
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 56.dp),
                        shapes = paperButtonShapes(),
                        contentPadding = ButtonDefaults.ContentPadding,
                    ) {
                        Text(stringResource(R.string.meal_photo_apply))
                    }
                    Text(
                        text = stringResource(R.string.meal_photo_disclaimer),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            TextButton(onClick = onDismiss, modifier = Modifier.align(Alignment.End)) {
                Text(stringResource(R.string.cancel))
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun MealPhotoPickActions(
    onCamera: () -> Unit,
    onGallery: () -> Unit,
    onDemo: () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(
            onClick = onCamera,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 56.dp),
            shapes = paperButtonShapes(),
            contentPadding = ButtonDefaults.ContentPadding,
        ) {
            Icon(Symbols.PhotoCameraFilled, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
            Text(stringResource(R.string.meal_photo_camera))
        }
        FilledTonalButton(
            onClick = onGallery,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 56.dp),
            shapes = paperButtonShapes(),
            contentPadding = ButtonDefaults.ContentPadding,
        ) {
            Icon(Symbols.ImageFilled, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(stringResource(R.string.meal_photo_gallery))
        }
        OutlinedButton(
            onClick = onDemo,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 56.dp),
            shapes = paperButtonShapes(),
            contentPadding = ButtonDefaults.ContentPadding,
        ) {
            Text(stringResource(R.string.meal_photo_demo))
        }
    }
}

@Composable
private fun MealPhotoConfirmRow(
    item: MealPhotoItem,
    onToggle: () -> Unit,
    onNameChange: (String) -> Unit,
    onGramsChange: (String) -> Unit,
    onRemove: () -> Unit,
) {
    var gramsText by remember(item.id, item.grams) {
        mutableStateOf(formatOneDecimal(item.grams))
    }
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
    ) {
        Checkbox(checked = item.selected, onCheckedChange = { onToggle() })
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            OutlinedTextField(
                value = item.name,
                onValueChange = onNameChange,
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                label = { Text(stringResource(R.string.meal_photo_dish_name)) },
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = gramsText,
                    onValueChange = {
                        gramsText = it
                        onGramsChange(it)
                    },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    label = { Text(stringResource(R.string.meal_photo_grams)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                )
                Text(
                    text = stringResource(
                        R.string.meal_photo_item_carbs,
                        formatOneDecimal(item.carbsGrams),
                        (item.confidence * 100).toInt(),
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier
                        .align(Alignment.CenterVertically)
                        .weight(1f),
                )
            }
        }
        IconButton(onClick = onRemove, shapes = paperIconButtonShapes()) {
            Icon(Symbols.Delete, contentDescription = stringResource(R.string.delete))
        }
    }
}

private fun launchCamera(
    context: android.content.Context,
    launcher: androidx.activity.result.ActivityResultLauncher<Uri>,
    onUri: (Uri) -> Unit,
) {
    val dir = File(context.cacheDir, "exports").apply { mkdirs() }
    val file = File(dir, "meal-photo-${System.currentTimeMillis()}.jpg")
    val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
    onUri(uri)
    launcher.launch(uri)
}

private fun formatOneDecimal(value: Float): String {
    val format = DecimalFormat("0.#", DecimalFormatSymbols(Locale.US))
    return format.format(value.toDouble())
}
