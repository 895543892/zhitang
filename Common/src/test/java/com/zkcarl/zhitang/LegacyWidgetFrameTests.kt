package com.zkcarl.zhitang

import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Test

class LegacyWidgetFrameTests {
    private val now = 1_800_000_000_000L
    private val history = listOf(GlucosePoint(now - 5 * 60_000L, 100f), GlucosePoint(now, 110f))

    @Test fun oneLoadSuppliesTheSnapshotAndUnmodifiedMeasuredDeltaForTheWholeWidgetBatch() {
        // Snapshot primary must match the newest history point so arrow and Δ use the same rise.
        val shown = deltaSnapshot(at = now, auto = 110f)
        val augmented = DisplayTrendSource.augmentHistory(history, shown, "sensor", 0L)
        var loads = 0
        val frame = WidgetDisplaySource.resolveWidgetFrame(true, 5, { now }, 330_000L) {
            loads++
            CurrentDisplaySource.ResolvedReading(shown, augmented, history)
        }
        assertEquals(1, loads)
        // Widget frame may rewrite rate to the TrendEngine / two-point slope; identity is not required.
        assertEquals(shown.timeMillis, frame.snapshot?.timeMillis)
        assertEquals(shown.primaryValue, frame.snapshot?.primaryValue ?: Float.NaN, 0f)
        // Rising +10 mg/dL over 5 min → about +2 mg/dL/min → tip up.
        org.junit.Assert.assertTrue(
            "widget arrow rate ${frame.snapshot?.rate} should be clearly rising",
            (frame.snapshot?.rate ?: 0f) > 0.5f
        )
        assertEquals("+10", frame.deltaText)
        assertEquals(110f, history.last().value, 0f)
    }

    @Test fun missingOrStaleFramesNeverProvideADelta() {
        assertEquals("", WidgetDisplaySource.resolveWidgetFrame(true, 5, { now }, 330_000L) { null }.deltaText)
        val reading = CurrentDisplaySource.ResolvedReading(deltaSnapshot(at = now), history, history)
        assertEquals("", WidgetDisplaySource.resolveWidgetFrame(true, 5, { now + 330_001L }, 330_000L) { reading }.deltaText)
        assertEquals("", WidgetDisplaySource.resolveWidgetFrame(false, 5, { now }, 330_000L) { reading }.deltaText)
        val withoutMeasuredHistory = CurrentDisplaySource.ResolvedReading(deltaSnapshot(at = now), history)
        assertEquals("", WidgetDisplaySource.resolveWidgetFrame(true, 5, { now }, 330_000L) { withoutMeasuredHistory }.deltaText)
    }

    @Test fun currentResolutionRetainsTheMeasuredInputSeparatelyFromItsSmoothedSeries() {
        val measured = (0..10).map { minute ->
            GlucosePoint(now - (10 - minute) * 60_000L, if (minute == 10) 130f else 100f)
        }
        val resolved = requireNotNull(CurrentDisplaySource.resolveReading(
            current = null, recentPoints = measured, historyStart = now - 25 * 60_000L,
            viewMode = 0, isMmol = false,
            smoothingMode = CurrentDisplaySource.SmoothingMode(true, 5, false),
            sensorId = "sensor", nowMillis = now
        ))
        assertSame(measured, resolved.measuredPoints)
        assertEquals(130f, resolved.measuredPoints.last().value, 0f)
        org.junit.Assert.assertTrue(resolved.points.last().value < resolved.measuredPoints.last().value)
    }

    @Test fun widgetArrowUsesMeasuredRiseEvenWhenSmoothedSeriesIsFlat() {
        // Flat plateau then a clear +10 mg/dL jump over 5 minutes. Ottai-style rate=0
        // on the snapshot must not pin the glyph flat when measured history is rising.
        val measured = (0..10).map { minute ->
            val value = when {
                minute >= 10 -> 110f
                minute >= 5 -> 100f + (minute - 5) * 2f
                else -> 100f
            }
            GlucosePoint(now - (10 - minute) * 60_000L, value)
        }
        val smoothed = measured.map { point ->
            GlucosePoint(point.timestamp, if (point.timestamp == now) 101f else 100f)
        }
        val shown = deltaSnapshot(at = now, auto = 110f).copy(rate = 0f)
        val frame = WidgetDisplaySource.resolveWidgetFrame(true, 5, { now }, 330_000L) {
            CurrentDisplaySource.ResolvedReading(shown, smoothed, measured)
        }
        org.junit.Assert.assertTrue(
            "measured rise must tilt the widget arrow up, got rate=${frame.snapshot?.rate}",
            (frame.snapshot?.rate ?: 0f) > 0.5f
        )
        assertEquals("+10", frame.deltaText)
        assertEquals(0f, shown.rate, 0f) // input stayed Ottai-flat; frame rewrote it
    }

    @Test fun mergeUiSnapshotRatePinsTheGlyphToTheCoherentSnapshot() {
        val frame = deltaSnapshot(at = now, auto = 110f).copy(rate = 0.2f) // inside flat dead zone
        val ui = frame.copy(rate = 1.2f) // hero / floating show tip-up
        val merged = WidgetDisplaySource.mergeUiSnapshotRate(frame, ui)
        assertEquals(1.2f, merged?.rate ?: Float.NaN, 0f)
        assertEquals(frame.timeMillis, merged?.timeMillis)
        assertEquals(frame.primaryValue, merged?.primaryValue ?: Float.NaN, 0f)
    }

    @Test fun mergeUiSnapshotRateIgnoresADifferentReading() {
        val frame = deltaSnapshot(at = now, auto = 110f).copy(rate = 0.2f)
        val older = deltaSnapshot(at = now - 60_000L, auto = 100f).copy(rate = 2f)
        assertSame(frame, WidgetDisplaySource.mergeUiSnapshotRate(frame, older))
        assertSame(frame, WidgetDisplaySource.mergeUiSnapshotRate(frame, null))
        assertEquals(older, WidgetDisplaySource.mergeUiSnapshotRate(null, older))
    }
}
