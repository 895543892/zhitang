package com.zkcarl.zhitang.xiaomi

import android.content.Context
import com.zkcarl.zhitang.Applic
import com.zkcarl.zhitang.Log
import com.zkcarl.zhitang.data.GlucoseUiSnapshot
import com.zkcarl.zhitang.data.GlucoseUiSnapshotStore
import com.zkcarl.zhitang.data.HistoryRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.distinctUntilChangedBy
import kotlinx.coroutines.launch
import java.util.concurrent.atomic.AtomicBoolean

/**
 * Pushes the latest [GlucoseUiSnapshot] (plus recent history for the band
 * sparkline) to the Xiaomi Band 9 Pro RPK whenever the coherent UI frame's
 * reading content changes.
 */
object XiaomiBandGlucosePush {
    private const val LOG_ID = "XiaomiBandPush"
    private const val RECENT_WINDOW_MS = 4L * 60 * 60 * 1000

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val started = AtomicBoolean(false)
    private var collectJob: Job? = null

    @Volatile private var lastSentKey: String = ""
    @Volatile private var launchOnce: Boolean = true

    @JvmStatic
    fun start(context: Context) {
        val app = context.applicationContext
        XiaomiBandInterconnect.init(app)
        if (!started.compareAndSet(false, true)) return
        collectJob = scope.launch {
            GlucoseUiSnapshotStore.snapshot
                .distinctUntilChangedBy { contentKey(it) }
                .collectLatest { snap ->
                    pushSnapshot(snap, fromUserToggle = false)
                }
        }
        Log.i(LOG_ID, "started (enabled=${XiaomiBandPushSettings.isEnabled(app)})")
    }

    /** Settings toggle turned on — rediscover node and push once, launching the band app. */
    fun onEnabled(context: Context) {
        XiaomiBandInterconnect.init(context.applicationContext)
        launchOnce = true
        lastSentKey = ""
        scope.launch {
            GlucoseUiSnapshotStore.awaitRefresh()
            pushSnapshot(GlucoseUiSnapshotStore.current(), fromUserToggle = true)
        }
    }

    /** Content that should trigger a band redraw (ignore revision-only churn). */
    private fun contentKey(snap: GlucoseUiSnapshot): String {
        val c = snap.current
        return listOf(
            c?.sharedMgdl ?: 0,
            c?.timeMillis ?: 0L,
            c?.rate ?: 0f,
            snap.isMmol,
            snap.sensorName,
            snap.targetLow,
            snap.targetHigh,
        ).joinToString("|")
    }

    private suspend fun pushSnapshot(snap: GlucoseUiSnapshot, fromUserToggle: Boolean) {
        val ctx = Applic.app ?: return
        if (!XiaomiBandPushSettings.isEnabled(ctx)) return
        if (!XiaomiBandInterconnect.isReady()) {
            XiaomiBandInterconnect.init(ctx)
        }
        val recent = loadRecentMgdl(snap)
        val json = XiaomiBandProtocol.glucoseJsonFromSnapshot(snap, recent) ?: return
        val key = contentKey(snap)
        if (!fromUserToggle && key == lastSentKey) return
        lastSentKey = key
        val launch = fromUserToggle || launchOnce
        launchOnce = false
        Log.i(LOG_ID, "push pts=${recent.size} ${json.take(140)}")
        XiaomiBandInterconnect.sendJson(json, launchApp = launch)
    }

    private suspend fun loadRecentMgdl(snap: GlucoseUiSnapshot): List<Int> {
        return try {
            val end = System.currentTimeMillis()
            val start = end - RECENT_WINDOW_MS
            val points = HistoryRepository().getDisplayHistory(snap.preferredSensorId, start)
            XiaomiBandProtocol.recentMgdlFromPoints(points)
        } catch (e: Exception) {
            Log.w(LOG_ID, "recent history unavailable: ${e.message}")
            emptyList()
        }
    }
}
