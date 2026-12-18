package com.zkcarl.zhitang.hyperos

import com.zkcarl.zhitang.CurrentDisplaySource
import com.zkcarl.zhitang.data.GlucoseUiSnapshot
import com.zkcarl.zhitang.ui.DisplayValues
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class HyperOsIslandPayloadTests {
    @Test
    fun fromSnapshot_mmolOneDecimalAndArrow() {
        val frame = HyperOsIslandPayload.fromSnapshot(
            GlucoseUiSnapshot(
                current = sampleCurrent(mgdl = 108, rate = 0.2f, time = 1_700_000_000_000L, isMmol = true),
                isMmol = true,
                unitLabel = "mmol/L",
            ),
        )
        assertNotNull(frame)
        assertEquals("6.0", frame!!.valueText)
        assertTrue(frame.arrow.isNotBlank())
        assertEquals("mmol/L", frame.unitLabel)
        assertTrue(frame.title.startsWith("6.0 "))
        assertTrue(frame.title.contains(frame.arrow))
        assertEquals("mmol/L", frame.text)
    }

    @Test
    fun fromSnapshot_mgdlInteger() {
        val frame = HyperOsIslandPayload.fromSnapshot(
            GlucoseUiSnapshot(
                current = sampleCurrent(mgdl = 108, rate = 0f, time = 1_700_000_000_000L, isMmol = false),
                isMmol = false,
                unitLabel = "mg/dL",
            ),
        )
        assertNotNull(frame)
        assertEquals("108", frame!!.valueText)
        assertEquals("mg/dL", frame.unitLabel)
    }

    @Test
    fun fromSnapshot_nullWithoutReading() {
        assertNull(HyperOsIslandPayload.fromSnapshot(GlucoseUiSnapshot.EMPTY))
    }

    @Test
    fun focusParam_hasParamV2IslandAreas() {
        val json = HyperOsIslandPayload.buildFocusParam("6.0", "→", "mmol/L")
        val root = JSONObject(json)
        assertTrue(root.has("param_v2"))
        val param = root.getJSONObject("param_v2")
        assertTrue(param.getBoolean("updatable"))
        assertEquals("6.0 →", param.getString("ticker"))
        val island = param.getJSONObject("param_island")
        assertEquals(1, island.getInt("islandProperty"))
        assertEquals("6.0", island.getJSONObject("smallIslandArea").getJSONObject("textInfo").getString("title"))
        assertEquals("→", island.getJSONObject("smallIslandArea").getJSONObject("textInfo").getString("content"))
    }

    private fun sampleCurrent(
        mgdl: Int,
        rate: Float,
        time: Long,
        isMmol: Boolean,
    ): CurrentDisplaySource.Snapshot {
        val primary = if (isMmol) mgdl / 18f else mgdl.toFloat()
        val primaryStr = if (isMmol) {
            String.format("%.1f", primary)
        } else {
            mgdl.toString()
        }
        val display = DisplayValues(
            primaryValue = primary,
            primaryStr = primaryStr,
            secondaryStr = null,
            tertiaryStr = null,
            fullFormatted = primaryStr,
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
            sharedDisplayValue = primary,
            sharedMgdl = mgdl,
            isMmol = isMmol,
            displayValues = display,
        )
    }
}
