package com.zkcarl.zhitang.ui.components

import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp

/**
 * Shapes for two or more buttons that sit edge to edge as one control (Reconnect | Disconnect,
 * Reset | Undo, a split button's halves): paper 12 dp on the outside, 4 dp where the halves
 * meet. Pressed, the outer ends squeeze to 8 dp; pass both through `paperButtonShapes`.
 */
object ConnectedButtonShapes {
    private val Outer = CornerSize(12.dp)
    private val Inner = CornerSize(4.dp)
    private val OuterPressed = CornerSize(8.dp)

    val Leading = RoundedCornerShape(topStart = Outer, bottomStart = Outer, topEnd = Inner, bottomEnd = Inner)
    val Middle = RoundedCornerShape(Inner)
    val Trailing = RoundedCornerShape(topStart = Inner, bottomStart = Inner, topEnd = Outer, bottomEnd = Outer)

    val LeadingPressed = RoundedCornerShape(topStart = OuterPressed, bottomStart = OuterPressed, topEnd = Inner, bottomEnd = Inner)
    val TrailingPressed = RoundedCornerShape(topStart = Inner, bottomStart = Inner, topEnd = OuterPressed, bottomEnd = OuterPressed)
}
