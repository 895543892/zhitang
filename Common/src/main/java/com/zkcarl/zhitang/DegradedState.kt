package com.zkcarl.zhitang

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Unified "readings / link are not healthy" state for the home UI and notifications.
 *
 * Stale age, BLE loss, and driver failures used to update Notify strings and local
 * DisplayDataState independently. Surfaces that only watched one path could look
 * fine while another already knew the stream was dead. One bus, one clear on recovery.
 */
sealed class DegradedState {
    data object Ok : DegradedState()

    /** Last accepted reading is older than the freshness window. */
    data class ReadingStale(
        val lastReadingMillis: Long,
        val ageMillis: Long,
    ) : DegradedState()

    /** Link stopped delivering packets (status-only outage, may precede the audible alarm). */
    data class BleDown(
        val sensorSerial: String?,
        val lastReadingMillis: Long,
        val detail: String? = null,
        val gattStatus: Int? = null,
    ) : DegradedState()

    /** A glucose/BLE main-path failure that is not yet a full signal-loss latch. */
    data class DriverError(
        val sensorSerial: String?,
        val detail: String,
    ) : DegradedState()
}

/**
 * Publishes [DegradedState] for Compose and Java call sites.
 *
 * Priority while degraded: BleDown wins over ReadingStale / DriverError so a live
 * outage is never painted as mere age. Recovery (new reading / clearLoss) returns Ok.
 */
object DegradedStateBus {
    private val lock = Any()
    private val _state = MutableStateFlow<DegradedState>(DegradedState.Ok)

    @JvmStatic
    val state: StateFlow<DegradedState> = _state.asStateFlow()

    @JvmStatic
    fun current(): DegradedState = _state.value

    @JvmStatic
    fun clear() {
        synchronized(lock) {
            _state.value = DegradedState.Ok
        }
        UiRefreshBus.requestStatusRefresh()
    }

    /** Clear only when the bus still describes this sensor's outage. */
    @JvmStatic
    @JvmOverloads
    fun clearForSensor(sensorSerial: String?) {
        synchronized(lock) {
            val cur = _state.value
            val matches = when (cur) {
                is DegradedState.BleDown -> serialMatches(cur.sensorSerial, sensorSerial)
                is DegradedState.DriverError -> serialMatches(cur.sensorSerial, sensorSerial)
                else -> cur !is DegradedState.Ok
            }
            if (matches) _state.value = DegradedState.Ok
        }
        UiRefreshBus.requestStatusRefresh()
    }

    @JvmStatic
    @JvmOverloads
    fun publishReadingStale(lastReadingMillis: Long, nowMillis: Long = System.currentTimeMillis()) {
        val age = if (lastReadingMillis > 0L) (nowMillis - lastReadingMillis).coerceAtLeast(0L) else Long.MAX_VALUE
        publish(DegradedState.ReadingStale(lastReadingMillis, age))
    }

    @JvmStatic
    @JvmOverloads
    fun publishBleDown(
        sensorSerial: String?,
        lastReadingMillis: Long,
        detail: String? = null,
        gattStatus: Int? = null,
    ) {
        publish(DegradedState.BleDown(sensorSerial, lastReadingMillis, detail, gattStatus))
    }

    @JvmStatic
    @JvmOverloads
    fun publishDriverError(sensorSerial: String?, detail: String) {
        publish(DegradedState.DriverError(sensorSerial, detail))
    }

    @JvmStatic
    fun publish(next: DegradedState) {
        synchronized(lock) {
            val cur = _state.value
            if (cur == next) return
            // A live BLE outage must not be overwritten by a later stale-age tick.
            if (cur is DegradedState.BleDown && next is DegradedState.ReadingStale) return
            if (cur is DegradedState.BleDown && next is DegradedState.DriverError) return
            _state.value = next
        }
        UiRefreshBus.requestStatusRefresh()
    }

    private fun serialMatches(a: String?, b: String?): Boolean {
        val left = a?.trim().orEmpty()
        val right = b?.trim().orEmpty()
        if (left.isEmpty() || right.isEmpty()) return true
        return SensorIdentity.matches(left, right)
    }
}
