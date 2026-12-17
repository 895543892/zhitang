package com.zkcarl.zhitang.xiaomi

import com.zkcarl.zhitang.CurrentDisplaySource
import com.zkcarl.zhitang.data.GlucoseUiSnapshot
import com.zkcarl.zhitang.ui.DisplayValues
import com.zkcarl.zhitang.ui.GlucosePoint
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class XiaomiBandProtocolTests {
    @Test
    fun clearJson_hasType() {
        val o = JSONObject(XiaomiBandProtocol.clearJson())
        assertEquals("clear", o.getString("type"))
        assertEquals(1, o.getInt("v"))
    }

    @Test
    fun glucoseJson_fromSnapshot() {
        val snap = GlucoseUiSnapshot(
            current = sampleCurrent(mgdl = 108, rate = 0.2f, time = 1_700_000_000_000L),
            isMmol = true,
            unitLabel = "mmol/L",
            sensorName = "Ottai X1",
            targetLow = 3.9f,
            targetHigh = 10f,
        )
        val json = XiaomiBandProtocol.glucoseJsonFromSnapshot(
            snap,
            recentMgdl = listOf(100, 104, 108),
        )!!
        val o = JSONObject(json)
        assertEquals("glucose", o.getString("type"))
        assertEquals(108, o.getInt("mgdl"))
        assertEquals("mmol", o.getString("unit"))
        assertEquals("Flat", o.getString("trend"))
        assertTrue(o.getString("arrow").isNotEmpty())
        assertEquals(1_700_000_000_000L, o.getLong("ts"))
        assertEquals("Ottai", o.getString("sensor"))
        assertEquals(3, o.getJSONArray("pts").length())
        assertEquals(108, o.getJSONArray("pts").getInt(2))
        assertEquals(70, o.getInt("lo"))
        assertEquals(180, o.getInt("hi"))
    }

    @Test
    fun glucoseJson_nullWithoutReading() {
        assertNull(XiaomiBandProtocol.glucoseJsonFromSnapshot(GlucoseUiSnapshot.EMPTY))
    }

    @Test
    fun recentMgdlFromPoints_downsamplesAndKeepsNewest() {
        val points = (1..100).map { i ->
            GlucosePoint(value = i.toFloat(), time = "", timestamp = i.toLong())
        }
        val pts = XiaomiBandProtocol.recentMgdlFromPoints(points)
        assertEquals(XiaomiBandProtocol.MAX_RECENT_POINTS, pts.size)
        assertEquals(100, pts.last())
    }

    @Test
    fun shortSensorLabel_trims() {
        assertEquals("Ottai", XiaomiBandProtocol.shortSensorLabel("Ottai X1 ABC"))
        assertEquals("", XiaomiBandProtocol.shortSensorLabel("  "))
        assertFalse(XiaomiBandProtocol.shortSensorLabel("A".repeat(40)).length > 16)
    }

    private fun sampleCurrent(mgdl: Int, rate: Float, time: Long): CurrentDisplaySource.Snapshot {
        val display = DisplayValues(
            primaryValue = mgdl / 18f,
            primaryStr = String.format("%.1f", mgdl / 18f),
            secondaryStr = null,
            tertiaryStr = null,
            fullFormatted = String.format("%.1f", mgdl / 18f),
        )
        return CurrentDisplaySource.Snapshot(
            timeMillis = time,
            rate = rate,
            sensorId = "SENSOR1",
            sensorGen = 0,
            index = 0,
            viewMode = 0,
            source = "test",
            autoValue = mgdl.toFloat(),
            rawValue = mgdl.toFloat(),
            sharedDisplayValue = mgdl / 18f,
            sharedMgdl = mgdl,
            isMmol = true,
            displayValues = display,
        )
    }
}
