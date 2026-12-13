package com.zkcarl.zhitang.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import com.zkcarl.zhitang.ui.theme.ShapesV3
import com.zkcarl.zhitang.ui.theme.isAppStyleV3
import com.zkcarl.zhitang.ui.theme.rememberV3WindowBackdropBlur
import com.zkcarl.zhitang.ui.theme.v3SheetContainerColor
import com.zkcarl.zhitang.ui.util.paperReveal

/**
 * Material [AlertDialog] with V3 sheet frost (window backdrop blur + translucent fill)
 * when [isAppStyleV3]; otherwise identical to the platform dialog.
 */
@Composable
fun AppAlertDialog(
    onDismissRequest: () -> Unit,
    confirmButton: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    dismissButton: @Composable (() -> Unit)? = null,
    icon: @Composable (() -> Unit)? = null,
    title: @Composable (() -> Unit)? = null,
    text: @Composable (() -> Unit)? = null,
    shape: Shape? = null,
    containerColor: Color? = null,
    iconContentColor: Color = AlertDialogDefaults.iconContentColor,
    titleContentColor: Color = AlertDialogDefaults.titleContentColor,
    textContentColor: Color = AlertDialogDefaults.textContentColor,
    tonalElevation: Dp? = null,
    properties: DialogProperties = DialogProperties(),
) {
    val v3 = isAppStyleV3()
    if (v3) rememberV3WindowBackdropBlur()
    AlertDialog(
        onDismissRequest = onDismissRequest,
        confirmButton = confirmButton,
        modifier = if (v3) modifier.paperReveal() else modifier,
        dismissButton = dismissButton,
        icon = icon,
        title = title,
        text = text,
        shape = shape ?: if (v3) RoundedCornerShape(ShapesV3.sheet) else AlertDialogDefaults.shape,
        containerColor = containerColor
            ?: if (v3) v3SheetContainerColor() else AlertDialogDefaults.containerColor,
        iconContentColor = iconContentColor,
        titleContentColor = titleContentColor,
        textContentColor = textContentColor,
        tonalElevation = tonalElevation ?: if (v3) 0.dp else AlertDialogDefaults.TonalElevation,
        properties = properties,
    )
}

/**
 * Custom-content alert host with the same V3 frost as [AppAlertDialog].
 * Prefer this over raw [BasicAlertDialog] so pickers stay visually aligned.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppBasicAlertDialog(
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    properties: DialogProperties = DialogProperties(),
    content: @Composable () -> Unit,
) {
    val v3 = isAppStyleV3()
    BasicAlertDialog(
        onDismissRequest = onDismissRequest,
        modifier = modifier,
        properties = properties,
    ) {
        if (v3) rememberV3WindowBackdropBlur()
        content()
    }
}

/**
 * Frosted dialog panel used inside [AppBasicAlertDialog] (and equivalent hosts).
 * V3: translucent sheet fill + paper reveal. V2: elevated surface container.
 */
@Composable
fun AppDialogSurface(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    val v3 = isAppStyleV3()
    Surface(
        modifier = if (v3) modifier.paperReveal() else modifier,
        shape = if (v3) RoundedCornerShape(ShapesV3.sheet) else MaterialTheme.shapes.extraLarge,
        tonalElevation = if (v3) 0.dp else 6.dp,
        color = if (v3) v3SheetContainerColor() else MaterialTheme.colorScheme.surfaceContainerHigh,
        shadowElevation = 0.dp,
    ) {
        Column(content = content)
    }
}
