package com.zkcarl.zhitang

import com.zkcarl.zhitang.data.GlucoseUiSnapshotStore
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow

object UiRefreshBus {
    sealed interface Event {
        data object DataChanged : Event
        data object StatusOnly : Event
    }

    private val _events = MutableSharedFlow<Event>(
        replay = 0,
        extraBufferCapacity = 1,
        onBufferOverflow = BufferOverflow.DROP_OLDEST
    )
    private val _revision = MutableStateFlow(0L)

    val events = _events.asSharedFlow()
    val revision = _revision.asStateFlow()

    private fun bumpRevision() {
        _revision.value = _revision.value + 1L
    }

    @JvmStatic
    fun requestDataRefresh() {
        bumpRevision()
        // Keep the coherent glucose UI snapshot ahead of consumers that still
        // listen to this bus — unit / thresholds / reading land in one revision.
        GlucoseUiSnapshotStore.refresh()
        HistoryRepositoryAccess.invalidateNotifyHistoryCache()
        _events.tryEmit(Event.DataChanged)
        Notify.scheduleDataChangedRefresh()
        GlucoseUpdateBroadcaster.send(Applic.app)
        refreshWatchFaceSurfaces()
    }

    /** Complication updates arriving faster than this are dropped. */
    private const val COMPLICATION_MIN_INTERVAL_MS = 20_000L
    @Volatile private var lastComplicationUpdateMs = 0L

    /**
     * Watch face and complications only refreshed when the watch itself took a
     * BLE reading, so on a companion watch — where readings arrive over the Data
     * Layer instead — the face sat frozen at whatever it last saw.
     *
     * Throttled: a backfill delivers dozens of chunks, and each would otherwise
     * ask six data sources to redraw.
     */
    private fun refreshWatchFaceSurfaces() {
        if (!Applic.isWearable) return
        val now = System.currentTimeMillis()
        if (now - lastComplicationUpdateMs < COMPLICATION_MIN_INTERVAL_MS) return
        lastComplicationUpdateMs = now
        runCatching { com.zkcarl.zhitang.GlucoseValueRefreshAccess.get()?.updateAll() }
    }

    @JvmStatic
    fun requestStatusRefresh() {
        // Connection / alive only — do not re-resolve current via Room history.
        GlucoseUiSnapshotStore.refreshConnectionOnly()
        _events.tryEmit(Event.StatusOnly)
        runCatching { Floating.invalidatefloat() }
        // The phone ongoing notification reconciles through the same coalesced visual
        // path as data changes (bounded debounce in Notify); status-only work never
        // broadcasts, alarms, or retriggers alertwatch delivery.
        runCatching { Notify.scheduleStatusChangedRefresh() }
    }
}
