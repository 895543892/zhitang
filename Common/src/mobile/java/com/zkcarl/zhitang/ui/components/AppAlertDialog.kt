package com.zkcarl.zhitang.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import com.zkcarl.zhitang.ui.theme.ShapesV3
import com.zkcarl.zhitang.ui.theme.rememberV3WindowBackdropBlur
import com.zkcarl.zhitang.ui.theme.v3SheetContainerColor
import com.zkcarl.zhitang.ui.util.paperReveal

/**
 * Material [AlertDialog] with sheet frost: window backdrop blur and a translucent fill.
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
    rememberV3WindowBackdropBlur()
    AlertDialog(
        onDismissRequest = onDismissRequest,
        confirmButton = confirmButton,
        modifier = modifier.paperReveal(),
        dismissButton = dismissButton,
        icon = icon,
        title = title,
        text = text,
        shape = shape ?: RoundedCornerShape(ShapesV3.sheet),
        containerColor = containerColor ?: v3SheetContainerColor(),
        iconContentColor = iconContentColor,
        titleContentColor = titleContentColor,
        textContentColor = textContentColor,
        tonalElevation = tonalElevation ?: 0.dp,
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
    BasicAlertDialog(
        onDismissRequest = onDismissRequest,
        modifier = modifier,
        properties = properties,
    ) {
        rememberV3WindowBackdropBlur()
        content()
    }
}

/**
 * Frosted dialog panel used inside [AppBasicAlertDialog] (and equivalent hosts).
 * Translucent sheet fill plus a paper reveal.
 */
@Composable
fun AppDialogSurface(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    Surface(
        modifier = modifier.paperReveal(),
        shape = RoundedCornerShape(ShapesV3.sheet),
        tonalElevation = 0.dp,
        color = v3SheetContainerColor(),
        shadowElevation = 0.dp,
    ) {
        Column(content = content)
    }
}
