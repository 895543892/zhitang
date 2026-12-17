package com.zkcarl.zhitang

object WidgetDisplaySource {
    const val CHART_WINDOW_MS = 6L * 60L * 60L * 1000L

    /**
     * Prefer the coherent [GlucoseUiSnapshot] / CDS rate when it describes the same
     * reading the widget frame is about to draw. The frame may have been resolved a
     * beat earlier than the published snapshot (UiRefreshBus refreshes asynchronously);
     * pinning the glyph to the snapshot rate keeps the launcher arrow on the same
     * side of the flat dead zone as the hero and floating overlay.
     */
    @JvmStatic
    fun mergeUiSnapshotRate(
        frame: CurrentDisplaySource.Snapshot?,
        uiCurrent: CurrentDisplaySource.Snapshot?,
    ): CurrentDisplaySource.Snapshot? {
        if (frame == null) return uiCurrent
        if (uiCurrent == null) return frame
        if (frame.timeMillis != uiCurrent.timeMillis) return frame
        if (!SensorIdentity.matches(frame.sensorId, uiCurrent.sensorId) &&
            !frame.sensorId.isNullOrBlank() &&
            !uiCurrent.sensorId.isNullOrBlank()
        ) {
            return frame
        }
        val rate = uiCurrent.rate.takeIf { it.isFinite() } ?: return frame
        return if (frame.rate == rate) frame else frame.copy(rate = rate)
    }

    @JvmStatic
    fun resolveActiveSensorSerial(preferredSerial: String? = null): String? {
        return NotificationHistorySource.resolveSensorSerial(preferredSerial ?: SensorIdentity.resolveMainSensor())
    }

    @JvmStatic
    @JvmOverloads
    fun resolveWidgetSnapshot(
        maxAgeMillis: Long = Notify.glucosetimeout,
        preferredSensorId: String? = null
    ): CurrentDisplaySource.Snapshot? {
        val activeSensorSerial = resolveActiveSensorSerial(preferredSensorId)
        return try {
            CurrentDisplaySource.resolveCurrent(maxAgeMillis, activeSensorSerial)
        } catch (_: Throwable) {
            null
        }
    }

    data class Frame(val snapshot: CurrentDisplaySource.Snapshot?, val deltaText: String)

    /** One worker-side history load supplies both the current value and its measured delta. */
    @JvmStatic
    fun resolveWidgetFrame(maxAgeMillis: Long, deltaEnabled: Boolean, intervalMinutes: Int): Frame = try {
        resolveWidgetFrame(deltaEnabled, intervalMinutes, System::currentTimeMillis, maxAgeMillis) {
            CurrentDisplaySource.resolveCurrentReading(maxAgeMillis, resolveActiveSensorSerial())
        }
    } catch (error: Throwable) {
        Log.stack("WidgetDisplaySource", "load frame", error)
        Frame(null, "")
    }

    internal fun resolveWidgetFrame(
        deltaEnabled: Boolean,
        intervalMinutes: Int,
        clock: () -> Long,
        maxAgeMillis: Long,
        load: () -> CurrentDisplaySource.ResolvedReading?
    ): Frame {
        val reading = load() ?: return Frame(null, "")
        val shown = reading.snapshot
        // Arrow must regress over measured points, same as Notify — never the
        // visually-smoothed series. Smoothing flattens a fresh rise so Δ (+0.2)
        // can climb while the glyph stays → / tip-down on Ottai's rate=0.
        val historyForArrow = reading.measuredPoints.ifEmpty { reading.points }
        val trendPoints = DisplayTrendSource.resolveTrendPoints(
            DisplayTrendSource.endingAtShown(historyForArrow, shown),
            shown,
            shown.sensorId,
        )
        val arrowRate = DisplayTrendSource.resolveArrowRate(
            trendPoints,
            shown,
            shown.viewMode,
            shown.isMmol,
            shown.rate,
        )
        val forWidget = if (arrowRate.isFinite()) {
            shown.copy(rate = arrowRate)
        } else {
            shown
        }
        val delta = DisplayDeltaSource.format(deltaEnabled, reading.measuredPoints, forWidget.sensorId,
            forWidget.timeMillis, forWidget.viewMode, forWidget.isMmol, intervalMinutes, clock(), maxAgeMillis)
        return Frame(forWidget, delta)
    }

    @JvmStatic
    fun resolveViewMode(sensorName: String?): Int {
        if (sensorName.isNullOrEmpty()) {
            return 0
        }
        com.zkcarl.zhitang.drivers.ManagedSensorRuntime.resolveUiSnapshot(sensorName, sensorName)
            ?.let { return it.viewMode }
        if (!SensorIdentity.hasNativeSensorBacking(sensorName)) {
            return 0
        }
        return try {
            val snapshot = Natives.getSensorUiSnapshot(sensorName)
            if (snapshot != null && snapshot.size >= 2) snapshot[1].toInt() else 0
        } catch (_: Throwable) {
            0
        }
    }

    @JvmStatic
    @JvmOverloads
    fun resolveChartHistory(
        current: CurrentDisplaySource.Snapshot? = null,
        historyWindowMs: Long = CHART_WINDOW_MS
    ): List<GlucosePoint> {
        val activeSensorSerial = current?.sensorId ?: resolveActiveSensorSerial()
        val startTimeMs = (System.currentTimeMillis() - historyWindowMs).coerceAtLeast(0L)
        val baseHistory = try {
            NotificationHistorySource.getDisplayHistory(startTimeMs, Applic.unit == 1, activeSensorSerial)
        } catch (_: Throwable) {
            emptyList()
        }
        return DisplayTrendSource.augmentHistory(baseHistory, current, activeSensorSerial, startTimeMs)
    }

    @JvmStatic
    fun resolveDisplaySnapshot(
        current: CurrentDisplaySource.Snapshot?,
        historyPoints: List<GlucosePoint>,
        sensorSerial: String? = current?.sensorId
    ): CurrentDisplaySource.Snapshot? {
        if (current != null) {
            return current
        }
        val targetTimeMillis = historyPoints.lastOrNull()?.timestamp ?: return null
        val viewMode = resolveViewMode(sensorSerial)
        return CurrentDisplaySource.resolveFromLive(
            liveValueText = null,
            liveNumericValue = Float.NaN,
            rate = Float.NaN,
            targetTimeMillis = targetTimeMillis,
            sensorId = sensorSerial,
            sensorGen = 0,
            index = 0,
            source = "widget",
            recentPoints = historyPoints,
            viewMode = viewMode,
            isMmol = Applic.unit == 1
        )
    }

    @JvmStatic
    fun resolveDataState(
        current: CurrentDisplaySource.Snapshot?,
        historyPoints: List<GlucosePoint>,
        sensorSerial: String? = current?.sensorId
    ): DisplayDataState.Status {
        return DisplayDataState.resolve(
            sensorPresent = !sensorSerial.isNullOrBlank(),
            currentTimestampMillis = current?.timeMillis ?: 0L,
            latestHistoryTimestampMillis = historyPoints.lastOrNull()?.timestamp ?: 0L
        )
    }

    @JvmStatic
    fun hasCalibration(sensorSerial: String?, viewMode: Int): Boolean {
        return NightscoutCalibration.hasCalibrationForViewMode(sensorSerial, viewMode)
    }
}
