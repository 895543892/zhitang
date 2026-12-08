package com.zkcarl.zhitang.ui.journal

import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import com.zkcarl.zhitang.OutboundApiJournalSnapshot
import com.zkcarl.zhitang.UiRefreshBus
import com.zkcarl.zhitang.data.journal.JournalEntry

/** Uses the notification's source selection and absorption calculation, off the UI thread. */
@Composable
internal fun rememberJournalCob(nowMillis: Long, entries: List<JournalEntry>): Float? {
    val revision by UiRefreshBus.revision.collectAsStateWithLifecycle(initialValue = 0L)
    val cob by produceState<Float?>(null, nowMillis, entries, revision) {
        value = withContext(Dispatchers.IO) {
            OutboundApiJournalSnapshot.broadcastIobSnapshot(nowMillis)
                // Both displays use one decimal below 1 g; hide amounts that render as zero.
                ?.getOrNull(2)?.takeIf { it.isFinite() && it >= 0.05f }
        }
    }
    return cob
}
