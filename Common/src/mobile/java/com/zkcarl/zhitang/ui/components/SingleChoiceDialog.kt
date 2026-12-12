package com.zkcarl.zhitang.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.zkcarl.zhitang.R
import com.zkcarl.zhitang.ui.symbols.Symbols
import com.zkcarl.zhitang.ui.theme.ShapesV3
import com.zkcarl.zhitang.ui.theme.isAppStyleV3
import com.zkcarl.zhitang.ui.theme.paperButtonShapes
import com.zkcarl.zhitang.ui.theme.rememberV3WindowBackdropBlur
import com.zkcarl.zhitang.ui.theme.v3SheetContainerColor
import com.zkcarl.zhitang.ui.util.paperReveal

/** How the selected option is marked in [SingleChoiceDialog]. */
internal enum class SingleChoiceMark { RADIO, CHECK }

/**
 * Shared single-select settings dialog (theme, unit, language, handover, preview window…).
 * Options are label → value; tapping a row selects and usually dismisses via [onSelect].
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun <T> SingleChoiceDialog(
    title: String,
    options: List<Pair<String, T>>,
    selected: T?,
    onSelect: (T) -> Unit,
    onDismiss: () -> Unit,
    description: String? = null,
    mark: SingleChoiceMark = SingleChoiceMark.RADIO,
    scrollable: Boolean = false,
    selectedEquals: (T, T?) -> Boolean = { a, b -> a == b },
) {
    val v3 = isAppStyleV3()
    val shape = if (v3) RoundedCornerShape(ShapesV3.sheet) else MaterialTheme.shapes.extraLarge
    BasicAlertDialog(onDismissRequest = onDismiss) {
        if (v3) rememberV3WindowBackdropBlur()
        Surface(
            modifier = if (v3) Modifier.paperReveal() else Modifier,
            shape = shape,
            tonalElevation = if (v3) 0.dp else 6.dp,
            color = if (v3) v3SheetContainerColor() else MaterialTheme.colorScheme.surfaceContainerHigh,
            shadowElevation = 0.dp,
        ) {
            Column(modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp),
                )
                if (description != null) {
                    Text(
                        text = description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 4.dp),
                    )
                }
                val listModifier = if (scrollable) {
                    Modifier
                        .heightIn(max = 400.dp)
                        .verticalScroll(rememberScrollState())
                } else {
                    Modifier
                }
                Column(modifier = listModifier) {
                    options.forEach { (label, value) ->
                        val isSelected = selectedEquals(value, selected)
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .heightIn(min = 56.dp)
                                .clickable { onSelect(value) }
                                .padding(horizontal = 24.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            when (mark) {
                                SingleChoiceMark.RADIO -> {
                                    RadioButton(selected = isSelected, onClick = null)
                                    Spacer(Modifier.width(16.dp))
                                    Text(label, style = MaterialTheme.typography.bodyLarge)
                                }
                                SingleChoiceMark.CHECK -> {
                                    Text(
                                        label,
                                        style = MaterialTheme.typography.bodyLarge,
                                        modifier = Modifier.weight(1f),
                                    )
                                    if (isSelected) {
                                        Icon(
                                            Symbols.CheckFilled,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary,
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.End,
                ) {
                    TextButton(
                        onClick = onDismiss,
                        shapes = paperButtonShapes(),
                        contentPadding = ButtonDefaults.TextButtonContentPadding,
                    ) {
                        Text(stringResource(R.string.cancel))
                    }
                }
            }
        }
    }
}
