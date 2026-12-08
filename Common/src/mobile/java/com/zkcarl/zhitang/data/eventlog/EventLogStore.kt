package com.zkcarl.zhitang.data.eventlog

import android.content.Context
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import com.zkcarl.zhitang.EventLogAccess

/**
 * Caps each log at [KEEP_ROWS] newest rows and writes off the calling thread.
 */
object EventLogStore : EventLogAccess.Bridge {
    private const val KEEP_ROWS = 500
    private const val UI_LIMIT = 200
    private const val SUMMARY_MAX = 180

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    @Volatile
    private var appContext: Context? = null

    fun init(context: Context) {
        appContext = context.applicationContext
    }

    private fun dao(): EventLogDao? {
        val ctx = appContext ?: return null
        return EventLogDatabase.getInstance(ctx).eventLogDao()
    }

    fun observeNightscoutSends(): Flow<List<NightscoutSendLogEntity>>? =
        dao()?.observeNightscoutSends(UI_LIMIT)

    fun observeAlertEvents(): Flow<List<AlertEventLogEntity>>? =
        dao()?.observeAlertEvents(UI_LIMIT)

    fun clearNightscoutSends() {
        scope.launch {
            runCatching { dao()?.clearNightscoutSends() }
        }
    }

    fun clearAlertEvents() {
        scope.launch {
            runCatching { dao()?.clearAlertEvents() }
        }
    }

    override fun recordNightscoutSend(channel: String, httpCode: Int, summary: String?) {
        val ctx = appContext ?: return
        val ok = httpCode in 200..299
        val row = NightscoutSendLogEntity(
            atMs = System.currentTimeMillis(),
            channel = channel.ifBlank { "upload" },
            httpCode = httpCode,
            ok = ok,
            summary = clip(summary),
        )
        scope.launch {
            runCatching {
                val dao = EventLogDatabase.getInstance(ctx).eventLogDao()
                dao.insertNightscoutSend(row)
                dao.pruneNightscoutSends(KEEP_ROWS)
            }
        }
    }

    override fun recordAlertEvent(alertTypeId: Int, action: String, detail: String?) {
        val ctx = appContext ?: return
        val row = AlertEventLogEntity(
            atMs = System.currentTimeMillis(),
            alertTypeId = alertTypeId,
            action = action.ifBlank { "event" },
            detail = clip(detail),
        )
        scope.launch {
            runCatching {
                val dao = EventLogDatabase.getInstance(ctx).eventLogDao()
                dao.insertAlertEvent(row)
                dao.pruneAlertEvents(KEEP_ROWS)
            }
        }
    }

    private fun clip(raw: String?): String {
        if (raw.isNullOrBlank()) return ""
        val oneLine = raw.replace('\n', ' ').replace('\r', ' ').trim()
        return if (oneLine.length <= SUMMARY_MAX) oneLine else oneLine.take(SUMMARY_MAX - 1) + "…"
    }
}
