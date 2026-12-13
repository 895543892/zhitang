package com.zkcarl.zhitang.ui.components

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AlertDialogDefaults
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
