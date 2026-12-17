package com.zkcarl.zhitang.data

import com.zkcarl.zhitang.CalibrationAccess
import com.zkcarl.zhitang.CurrentDisplaySource
import com.zkcarl.zhitang.Natives
import com.zkcarl.zhitang.Notify
import com.zkcarl.zhitang.SensorIdentity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext
import java.util.concurrent.atomic.AtomicBoolean

/**
 * One coherent UI-facing glucose frame: reading, arrow rate, thresholds, unit,
 * calibration revision and connection identity, published together so the hero,
 * six-tile home and later the chart cannot disagree after a unit or threshold change.
 *
 * Values that come from Natives are captured once per [revision]. Composables and
 * ViewModels should collect [GlucoseUiSnapshotStore.snapshot] instead of calling
 * those Natives getters themselves.
 */
data class GlucoseUiSnapshot(
    val revision: Long = 0L,
    /** Live display reading (already in the active unit / view mode). */
    val current: CurrentDisplaySource.Snapshot? = null,
    val isMmol: Boolean = false,
    val unitLabel: String = "mg/dL",
    /** Target and extreme thresholds in the active display unit (same as Natives). */
    val targetLow: Float = 70f,
    val targetHigh: Float = 180f,
    val veryLow: Float = 54f,
    val veryHigh: Float = 250f,
    val calibrationRevision: Long = 0L,
    val sensorId: String? = null,
    val sensorName: String = "",
    val activeSensorIds: List<String> = emptyList(),
    /** True when at least one sensor id is active or a current reading exists. */
    val connectionAlive: Boolean = false,
) {
    val primaryText: String get() = current?.primaryStr ?: "---"
    val rate: Float get() = current?.rate?.takeIf { it.isFinite() } ?: 0f
    val readingTimeMillis: Long get() = current?.timeMillis ?: 0L
    val preferredSensorId: String?
        get() = sensorId?.takeIf { it.isNotBlank() } ?: current?.sensorId?.takeIf { it.isNotBlank() }

    companion object {
        val EMPTY = GlucoseUiSnapshot()
    }
}

/**
 * Single publisher for [GlucoseUiSnapshot]. Native / repository reads happen on an
 * IO scope; callers on Main / Binder only schedule work and collect [snapshot].
 * Tests can [replaceForTest] without touching Natives.
 */
object GlucoseUiSnapshotStore {
    private val lock = Any()
    private val jobLock = Any()
    private val _snapshot = MutableStateFlow(GlucoseUiSnapshot.EMPTY)
    val snapshot: StateFlow<GlucoseUiSnapshot> = _snapshot.asStateFlow()

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val refreshDirty = AtomicBoolean(false)
    @Volatile private var pendingPreferredSensorId: String? = null
    @Volatile private var refreshJob: Job? = null

    @Volatile
    private var testOverride: GlucoseUiSnapshot? = null

    @JvmStatic
    fun current(): GlucoseUiSnapshot {
        val existing = _snapshot.value
        if (existing.revision == 0L && testOverride == null) {
            // Cold start: schedule IO build; never runBlocking on the caller thread.
            refresh()
        }
        return _snapshot.value
    }

    /**
     * Schedule a full rebuild on IO. Returns immediately — never [runBlocking] on
     * Main or Binder. Overlapping calls coalesce (latest preferred id wins).
     */
    @JvmStatic
    @JvmOverloads
    fun refresh(preferredSensorId: String? = null) {
        val override = testOverride
        if (override != null) {
            publishIfChanged(override.copy(sensorId = preferredSensorId ?: override.sensorId))
            return
        }
        scheduleFullRefresh(preferredSensorId)
    }

    /**
     * Await a full rebuild on IO. Prefer this from ViewModel coroutines that need
     * the published frame before mirroring into local StateFlows.
     */
    suspend fun awaitRefresh(preferredSensorId: String? = null): GlucoseUiSnapshot {
        val override = testOverride
        if (override != null) {
            publishIfChanged(override.copy(sensorId = preferredSensorId ?: override.sensorId))
            return _snapshot.value
        }
        return withContext(Dispatchers.IO) {
            val built = buildFromSources(preferredSensorId)
            publishIfChanged(built)
            _snapshot.value
        }
    }

    /**
     * Connection / alive fields only — no [CurrentDisplaySource.resolveCurrent]
     * and therefore no Room history load. Use for BLE status churn.
     */
    @JvmStatic
    fun refreshConnectionOnly() {
        val override = testOverride
        if (override != null) {
            val active = runCatching {
                Natives.activeSensors()?.filterNotNull()?.filter { it.isNotBlank() }.orEmpty()
            }.getOrDefault(override.activeSensorIds)
            publishIfChanged(
                override.copy(
                    activeSensorIds = active,
                    connectionAlive = active.isNotEmpty() || override.current != null,
                ),
            )
            return
        }
        val prev = _snapshot.value
        val active = runCatching {
            Natives.activeSensors()?.filterNotNull()?.filter { it.isNotBlank() }.orEmpty()
        }.getOrDefault(emptyList())
        val resolvedPreferred = SensorIdentity.resolveMainSensor()?.takeIf { it.isNotBlank() }
            ?: prev.sensorId
        val built = prev.copy(
            sensorId = resolvedPreferred,
            sensorName = resolvedPreferred.orEmpty(),
            activeSensorIds = active,
            connectionAlive = active.isNotEmpty() || prev.current != null,
        )
        publishIfChanged(built)
    }

    @JvmStatic fun notifyUnitChanged() = refresh()
    @JvmStatic fun notifyThresholdsChanged() = refresh()
    @JvmStatic fun notifyReadingChanged() = refresh()
    @JvmStatic fun notifyConnectionChanged() = refreshConnectionOnly()
    @JvmStatic fun notifyCalibrationChanged() = refresh()

    /** Test seam: publish an explicit snapshot and keep returning it until [clearTestOverride]. */
    fun replaceForTest(snapshot: GlucoseUiSnapshot) {
        testOverride = snapshot
        publishIfChanged(snapshot, forceRevision = true)
    }

    fun clearTestOverride() {
        testOverride = null
        _snapshot.value = GlucoseUiSnapshot.EMPTY
    }

    private fun scheduleFullRefresh(preferredSensorId: String?) {
        if (!preferredSensorId.isNullOrBlank()) {
            pendingPreferredSensorId = preferredSensorId
        }
        refreshDirty.set(true)
        synchronized(jobLock) {
            if (refreshJob?.isActive == true) return
            refreshJob = scope.launch {
                try {
                    while (refreshDirty.getAndSet(false)) {
                        val preferred = pendingPreferredSensorId
                        pendingPreferredSensorId = null
                        val built = runCatching { buildFromSources(preferred) }.getOrNull()
                            ?: continue
                        publishIfChanged(built)
                    }
                } finally {
                    synchronized(jobLock) {
                        refreshJob = null
                        if (refreshDirty.get()) {
                            scheduleFullRefresh(pendingPreferredSensorId)
                        }
                    }
                }
            }
        }
    }

    internal fun buildFromSources(preferredSensorId: String? = null): GlucoseUiSnapshot {
        val unitVal = runCatching { Natives.getunit() }.getOrDefault(0)
        val isMmol = unitVal == 1
        val resolvedPreferred = preferredSensorId?.takeIf { it.isNotBlank() }
            ?: SensorIdentity.resolveMainSensor()?.takeIf { it.isNotBlank() }
        val current = runCatching {
            CurrentDisplaySource.resolveCurrent(
                maxAgeMillis = Notify.glucosetimeout,
                preferredSensorId = resolvedPreferred,
            )
        }.getOrNull()
        val active = runCatching {
            Natives.activeSensors()?.filterNotNull()?.filter { it.isNotBlank() }.orEmpty()
        }.getOrDefault(emptyList())
        val sensorName = resolvedPreferred.orEmpty()
        return GlucoseUiSnapshot(
            current = current,
            isMmol = isMmol,
            unitLabel = if (isMmol) "mmol/L" else "mg/dL",
            targetLow = runCatching { Natives.targetlow() }.getOrDefault(if (isMmol) 3.9f else 70f),
            targetHigh = runCatching { Natives.targethigh() }.getOrDefault(if (isMmol) 10f else 180f),
            veryLow = runCatching { Natives.alarmverylow() }.getOrDefault(if (isMmol) 3.0f else 54f),
            veryHigh = runCatching { Natives.alarmveryhigh() }.getOrDefault(if (isMmol) 13.9f else 250f),
            calibrationRevision = runCatching { CalibrationAccess.getRevision() }.getOrDefault(0L),
            sensorId = resolvedPreferred,
            sensorName = sensorName,
            activeSensorIds = active,
            connectionAlive = active.isNotEmpty() || current != null,
        )
    }

    private fun publishIfChanged(built: GlucoseUiSnapshot, forceRevision: Boolean = false) {
        val shouldRedrawWidgets: Boolean
        synchronized(lock) {
            val prev = _snapshot.value
            if (!forceRevision && sameContent(prev, built)) return
            // Reading / unit / rate land in [current] and [isMmol]; when those move,
            // home-screen widgets must redraw after this snapshot is published —
            // UiRefreshBus broadcasts before the async rebuild finishes, which left
            // Glance holding the previous arrow for a full period.
            shouldRedrawWidgets = prev.current != built.current || prev.isMmol != built.isMmol
            _snapshot.value = built.copy(revision = prev.revision + 1L)
        }
        if (shouldRedrawWidgets) {
            runCatching { com.zkcarl.zhitang.GlucoseUpdateBroadcaster.sendNow() }
        }
    }

    /** Content equality ignoring [GlucoseUiSnapshot.revision]. */
    internal fun sameContent(a: GlucoseUiSnapshot, b: GlucoseUiSnapshot): Boolean {
        return a.isMmol == b.isMmol &&
            a.unitLabel == b.unitLabel &&
            a.targetLow == b.targetLow &&
            a.targetHigh == b.targetHigh &&
            a.veryLow == b.veryLow &&
            a.veryHigh == b.veryHigh &&
            a.calibrationRevision == b.calibrationRevision &&
            a.sensorId == b.sensorId &&
            a.sensorName == b.sensorName &&
            a.activeSensorIds == b.activeSensorIds &&
            a.connectionAlive == b.connectionAlive &&
            a.current == b.current
    }
}
