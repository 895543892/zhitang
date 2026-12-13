package com.zkcarl.zhitang.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.zkcarl.zhitang.R
import com.zkcarl.zhitang.ui.symbols.Symbols
import com.zkcarl.zhitang.ui.theme.v3ChromeBlur

/**
 * The top bar of every pushed screen: a title and, when there is somewhere to go back to,
 * the back arrow.
 *
 * The container is transparent so the bar reads as part of the page. Once content has
 * scrolled under it (see [scrollsUnderTopBar]), Haze chrome blur engages when a
 * [com.zkcarl.zhitang.ui.theme.LocalChromeHaze] is present.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(
    title: String,
    onNavigateBack: (() -> Unit)?,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    navigationContentDescription: String = stringResource(R.string.navigate_back),
    actions: @Composable RowScope.() -> Unit = {},
    below: @Composable () -> Unit = {},
) {
    val titleContent: @Composable () -> Unit = {
        Text(
            text = title,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
    val navigationIcon: @Composable () -> Unit = {
        if (onNavigateBack != null) {
            IconButtonTooltip(navigationContentDescription) {
                IconButton(onClick = onNavigateBack, shapes = IconButtonDefaults.shapes()) {
                    Icon(
                        imageVector = Symbols.ArrowBackFilled,
                        contentDescription = navigationContentDescription,
                    )
                }
            }
        }
    }
    val raised = LocalTopBarScroll.current?.contentUnderBar == true
    val colors = TopAppBarDefaults.topAppBarColors(
        containerColor = Color.Transparent,
        scrolledContainerColor = Color.Transparent,
    )
    // V3-only: frosted chrome when content scrolls under; otherwise fully clear.
    val barModifier = if (raised) {
        modifier.v3ChromeBlur(shape = RoundedCornerShape(0.dp))
    } else {
        modifier
    }
    Column(barModifier) {
        if (subtitle == null) {
            TopAppBar(
                title = titleContent,
                navigationIcon = navigationIcon,
                actions = actions,
                colors = colors,
            )
        } else {
            TopAppBar(
                title = titleContent,
                subtitle = {
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                },
                navigationIcon = navigationIcon,
                actions = actions,
                colors = colors,
            )
        }
        below()
    }
}
