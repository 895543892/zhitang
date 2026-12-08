@file:OptIn(ExperimentalMaterial3Api::class)

package com.zkcarl.zhitang.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.zkcarl.zhitang.Natives
import com.zkcarl.zhitang.R
import com.zkcarl.zhitang.share.DexcomShareSettings
import com.zkcarl.zhitang.ui.components.AppScaffold
import com.zkcarl.zhitang.ui.components.AppTopBar
import com.zkcarl.zhitang.ui.components.CardPosition
import com.zkcarl.zhitang.ui.components.SettingsItem
import com.zkcarl.zhitang.ui.components.scrollsUnderTopBar
import com.zkcarl.zhitang.ui.symbols.Symbols

private data class HubNavEntry(
    @StringRes val titleRes: Int,
    @StringRes val subtitleRes: Int,
    val icon: ImageVector,
    val route: String,
)

/**
 * Hub for outbound uploads and follower sources. Individual screens keep their
 * own routes for search and deep links.
 */
@Composable
fun ShareAndFollowSettingsScreen(navController: NavController) {
    val context = LocalContext.current
    val sensorStatusRevision by com.zkcarl.zhitang.UiRefreshBus.revision.collectAsStateWithLifecycle()
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }

    val showMqAccount = remember(context, sensorStatusRevision) {
        com.zkcarl.zhitang.drivers.mq.MQRegistry.persistedRecords(context).isNotEmpty()
    }
    val showLibreView = remember(context, sensorStatusRevision) {
        hasActiveLibreSensorForLibreView() ||
            runCatching { Natives.getuselibreview() }.getOrDefault(false) ||
            runCatching { Natives.getlibreAccountIDnumber() }.getOrDefault(0L) > 0L
    }
    val showDexcomShare = remember(context, sensorStatusRevision) {
        runCatching { DexcomShareSettings.isSetUp(context) }.getOrDefault(false) ||
            hasActiveDexcomSensor()
    }

    val outboundEntries = remember(showDexcomShare, showMqAccount, showLibreView) {
        buildList {
            add(
                HubNavEntry(
                    R.string.nightscout_settings_title,
                    R.string.nightscout_desc,
                    Symbols.CloudUpload,
                    "settings/nightscout",
                )
            )
            if (showDexcomShare) {
                add(
                    HubNavEntry(
                        R.string.dexcom_share_title,
                        R.string.dexcom_share_desc,
                        Symbols.CloudUpload,
                        "settings/dexcom-share",
                    )
                )
            }
            if (showMqAccount) {
                add(
                    HubNavEntry(
                        R.string.mq_account_title,
                        R.string.settings_mq_account_desc,
                        Symbols.AccountCircleFilled,
                        "settings/mq-account",
                    )
                )
            }
            add(
                HubNavEntry(
                    R.string.outbound_api_title,
                    R.string.outbound_api_desc,
                    Symbols.WebhookFilled,
                    "settings/outbound-api",
                )
            )
            add(
                HubNavEntry(
                    R.string.webserver,
                    R.string.settings_webserver_desc,
                    Symbols.Dns,
                    "settings/webserver",
                )
            )
            if (showLibreView) {
                add(
                    HubNavEntry(
                        R.string.libreview_config,
                        R.string.libreview_hub_desc,
                        Symbols.Cloud,
                        "settings/libreview",
                    )
                )
            }
        }
    }

    val followEntries = remember {
        listOf(
            HubNavEntry(
                R.string.mirror,
                R.string.settings_mirror_desc,
                Symbols.Devices,
                "settings/mirror",
            ),
            HubNavEntry(
                R.string.mq_follower_settings_title,
                R.string.mq_follower_settings_subtitle,
                Symbols.PersonAddFilled,
                "settings/mq-follower",
            ),
            HubNavEntry(
                R.string.nightscout_settings_title,
                R.string.nightscout_desc,
                Symbols.CloudDownloadFilled,
                "settings/nightscout",
            ),
        )
    }

    val entries = if (selectedTab == 0) outboundEntries else followEntries

    AppScaffold(
        contentWindowInsets = WindowInsets(0.dp),
        topBar = {
            Column {
                AppTopBar(
                    title = stringResource(R.string.share_and_follow_title),
                    onNavigateBack = { navController.popBackStack() },
                )
                PrimaryTabRow(selectedTabIndex = selectedTab) {
                    Tab(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        text = { Text(stringResource(R.string.share_and_follow_outbound_tab)) },
                    )
                    Tab(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        text = { Text(stringResource(R.string.share_and_follow_follow_tab)) },
                    )
                }
            }
        },
    ) { padding ->
        val listState = rememberLazyListState().scrollsUnderTopBar()
        val sharingColor = MaterialTheme.colorScheme.tertiary
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            itemsIndexed(entries, key = { _, entry -> entry.route + entry.titleRes }) { index, entry ->
                val position = when {
                    entries.size == 1 -> CardPosition.SINGLE
                    index == 0 -> CardPosition.TOP
                    index == entries.lastIndex -> CardPosition.BOTTOM
                    else -> CardPosition.MIDDLE
                }
                SettingsItem(
                    title = stringResource(entry.titleRes),
                    subtitle = stringResource(entry.subtitleRes),
                    icon = entry.icon,
                    iconTint = sharingColor,
                    position = position,
                    onClick = { navController.navigate(entry.route) },
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }
}