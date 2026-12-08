package com.zkcarl.zhitang

import android.content.Context

/**
 * The mg/dL a live exchange send would have carried for stored history rows.
 *
 * Dexcom Share backfill uses this so a disconnect still uploads the number the chart showed.
 * The primary lane is smoothed when exchange smoothing is on, then calibrated. Stored rows are
 * already mg/dL; [NightscoutCalibration] does the display-unit conversion the model needs.
 */
object ExchangeHistoryDisplay {
    private const val RAW_ONLY_VIEW_MODE = 1
    private const val RAW_PRIMARY_VIEW_MODE = 3
    private const val MIN_SMOOTHING_POINTS = 3
    private const val MAX_RATE_LOOKBACK_MS = 60L * 60L * 1000L
    private const val MATCH_TOLERANCE_MS = 30_000L

    /** [storedAtMs]: when the row first reached Room, or 0 when unknown. */
    data class Row(
        val timeMs: Long,
        val value: Float,
        val rawValue: Float,
        val rate: Float?,
        val storedAtMs: Long = 0L,
    )

    /** One stored reading with the mg/dL a live send would carry for it. */
    data class DisplayedRow(val timeMs: Long, val mgdl: Int)

    data class Candidate(val timeMs: Long, val mgdl: Double, val rate: Float, val storedAtMs: Long)

    /** The mg/dL each of [rows] would carry on an exchange send. Rows without a usable value are left out. */
    @JvmStatic
    fun displayedRows(sensorSerial: String, rows: List<Row>): List<DisplayedRow> {
        if (rows.isEmpty() || sensorSerial.isEmpty()) return emptyList()
        return try {
            val app = Applic.app ?: return emptyList()
            displayedRows(
                sensorSerial, rows, viewMode(sensorSerial),
                DataSmoothing.exchangeSmoothingMinutes(app),
                causalHistoryFor(app, sensorSerial, rows),
            )
        } catch (error: Throwable) {
            Log.stack("ExchangeHistoryDisplay", "displayedRows", error)
            emptyList()
        }
    }

    /** [displayedRows] with everything it reads from the phone already resolved. */
    internal fun displayedRows(
        sensorSerial: String,
        rows: List<Row>,
        viewMode: Int,
        smoothingMinutes: Int,
        causalHistory: List<GlucosePoint>?,
    ): List<DisplayedRow> =
        candidates(sensorSerial, rows, viewMode, smoothingMinutes, causalHistory)
            .map { DisplayedRow(it.timeMs, Math.round(it.mgdl).toInt()) }

    /**
     * The lane value the live path would have sent for each of [rowTimes], given the stored
     * [history] (ascending, mg/dL). A row with no stored point within [MATCH_TOLERANCE_MS] is left out.
     */
    internal fun causalLaneValues(
        history: List<GlucosePoint>,
        rowTimes: Collection<Long>,
        rawLane: Boolean,
    ): Map<Long, Float> {
        if (history.isEmpty() || rowTimes.isEmpty()) return emptyMap()
        val lane = CausalGlucoseFilter.filterLane(
            history, { it.timestamp }, { if (rawLane) it.rawValue else it.value }, mgdlPerUnit = 1f,
            sameSource = DataSmoothing::sameCausalSource,
        )
        val indexByTime = java.util.TreeMap<Long, Int>()
        history.forEachIndexed { index, point -> indexByTime[point.timestamp] = index }
        val result = HashMap<Long, Float>()
        for (rowTime in rowTimes) {
            val nearest = listOfNotNull(indexByTime.floorEntry(rowTime), indexByTime.ceilingEntry(rowTime))
                .minByOrNull { kotlin.math.abs(it.key - rowTime) } ?: continue
            if (kotlin.math.abs(nearest.key - rowTime) > MATCH_TOLERANCE_MS) continue
            val value = lane[nearest.value]
            if (value.isFinite() && value > 0f) result[rowTime] = value
        }
        return result
    }

    internal fun candidates(
        sensorSerial: String,
        rows: List<Row>,
        viewMode: Int,
        smoothingMinutes: Int,
        causalHistory: List<GlucosePoint>? = null,
    ): List<Candidate> {
        val rawPrimary = viewMode == RAW_ONLY_VIEW_MODE || viewMode == RAW_PRIMARY_VIEW_MODE
        fun usesRaw(row: Row) = rawPrimary && row.rawValue.isFinite() && row.rawValue > 0f
        fun base(row: Row) = if (usesRaw(row)) row.rawValue else row.value
        val valid = rows.sortedBy(Row::timeMs).filter { base(it).isFinite() && base(it) > 0f }
        val smoothed = when {
            smoothingMinutes <= 0 -> valid.map(::base)
            causalHistory != null -> {
                val times = valid.map(Row::timeMs)
                val auto = causalLaneValues(causalHistory, times, rawLane = false)
                val raw = if (rawPrimary) causalLaneValues(causalHistory, times, rawLane = true) else emptyMap()
                valid.map { row -> (if (usesRaw(row)) raw[row.timeMs] else auto[row.timeMs]) ?: base(row) }
            }
            valid.size >= MIN_SMOOTHING_POINTS ->
                GlucoseSmoothing.smoothLane(valid, smoothingMinutes * 30_000L, Row::timeMs, ::base).toList()
            else -> valid.map(::base)
        }
        val shown = valid.mapIndexed { index, row ->
            val primary = smoothed[index]
            val calibrated = NightscoutCalibration.getCalibratedValueForViewMode(
                sensorSerial, viewMode,
                if (usesRaw(row)) row.value else primary,
                if (usesRaw(row)) primary else row.rawValue,
                row.timeMs,
            )
            if (calibrated.isFinite() && calibrated > 0f) calibrated else primary
        }
        return valid.mapIndexed { index, row ->
            val rate = row.rate?.takeIf { it.isFinite() && it != 0f }
                ?: derivedRate(valid, shown, index)
            Candidate(row.timeMs, shown[index].toDouble(), rate, row.storedAtMs)
        }
    }

    private fun causalHistoryFor(app: Context, sensorSerial: String, rows: List<Row>): List<GlucosePoint>? {
        if (rows.isEmpty() || !DataSmoothing.useCausalFilter(app)) return null
        if (!DataSmoothing.shouldSmoothExchangeOutputs(app)) return null
        val start = rows.minOf { it.timeMs } - CausalGlucoseFilter.WINDOW_MS
        return NotificationHistorySource.getRawHistory(start, sensorSerial)
    }

    private fun derivedRate(rows: List<Row>, mgdl: List<Float>, index: Int): Float {
        val row = rows[index]
        for (earlier in index - 1 downTo 0) {
            if (row.timeMs - rows[earlier].timeMs > MAX_RATE_LOOKBACK_MS) break
            val rate = ExchangeTrend.deriveRate(
                Math.round(mgdl[earlier]), rows[earlier].timeMs, Math.round(mgdl[index]), row.timeMs,
            )
            if (!rate.isNaN()) return rate
        }
        return Float.NaN
    }

    private fun viewMode(sensorSerial: String): Int =
        runCatching { Natives.getSensorUiSnapshot(sensorSerial)?.takeIf { it.size >= 2 }?.get(1)?.toInt() }
            .getOrNull() ?: 0
}
