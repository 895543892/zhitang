package com.zkcarl.zhitang.hyperos

import com.zkcarl.zhitang.CurrentDisplaySource
import com.zkcarl.zhitang.ExchangeTrend
import com.zkcarl.zhitang.data.GlucoseUiSnapshot
import com.zkcarl.zhitang.ui.DisplayValues
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.Locale

class HyperOsIslandPayloadTests {
    @Test
    fun fromSnapshot_mmolOneDecimalAndArrow() {
        val frame = HyperOsIslandPayload.fromSnapshot(
            mmolSnapshot(rate = 0.2f),
            locale = Locale.SIMPLIFIED_CHINESE,
            nowMillis = 1_700_000_000_000L,
        )
        assertNotNull(frame)
        assertEquals("6.0", frame!!.valueText)
        assertTrue(frame.arrow.isNotBlank())
        assertEquals("mmol/L", frame.unitLabel)
        assertTrue(frame.title.startsWith("6.0 "))
        assertTrue(frame.title.contains(frame.arrow))
        assertEquals("→", frame.arrow)
        assertEquals("mmol/L", frame.text)
        assertEquals("6.0", frame.expandTitle)
        assertEquals("mmol/L", frame.expandContent)
        assertTrue(frame.expandSub.contains("平稳"))
        assertTrue(frame.expandSub.contains("范围内"))
    }

    @Test
    fun fromSnapshot_usesMagnitudeArrows() {
        assertEquals("↗", arrowForRate(1.5f))
        assertEquals("↑", arrowForRate(2.5f))
        assertEquals("↑↑", arrowForRate(3.5f))
        assertEquals("↘", arrowForRate(-1.5f))
        assertEquals("↓", arrowForRate(-2.5f))
        assertEquals("↓↓", arrowForRate(-3.5f))
    }

    @Test
    fun fromSnapshot_mgdlInteger() {
        val frame = HyperOsIslandPayload.fromSnapshot(
            GlucoseUiSnapshot(
                current = sampleCurrent(mgdl = 108, rate = 0f, time = 1_700_000_000_000L, isMmol = false),
                isMmol = false,
                unitLabel = "mg/dL",
                targetLow = 70f,
                targetHigh = 180f,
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
    fun rangeLabel_marksLowAndHigh() {
        val snapshot = mmolSnapshot(rate = 0f)
        assertEquals("偏低", HyperOsIslandPayload.rangeLabel(3.5f, snapshot, Locale.SIMPLIFIED_CHINESE))
        assertEquals("范围内", HyperOsIslandPayload.rangeLabel(6.0f, snapshot, Locale.SIMPLIFIED_CHINESE))
        assertEquals("偏高", HyperOsIslandPayload.rangeLabel(11.2f, snapshot, Locale.SIMPLIFIED_CHINESE))
        assertEquals("很低", HyperOsIslandPayload.rangeLabel(2.6f, snapshot, Locale.SIMPLIFIED_CHINESE))
        assertEquals("很高", HyperOsIslandPayload.rangeLabel(15.0f, snapshot, Locale.SIMPLIFIED_CHINESE))
    }

    @Test
    fun trendLabel_matchesMagnitude() {
        assertEquals("快速上升", HyperOsIslandPayload.trendLabel(ExchangeTrend.DOUBLE_UP, Locale.SIMPLIFIED_CHINESE))
        assertEquals("Steady", HyperOsIslandPayload.trendLabel(ExchangeTrend.FLAT, Locale.US))
    }

    @Test
    fun focusParam_hasParamV2IslandAreas() {
        val json = HyperOsIslandPayload.buildFocusParam(
            "6.0",
            "→",
            "mmol/L",
            expandSub = "→ 平稳 · 范围内",
            showInShade = false,
        )
        val root = JSONObject(json)
        assertTrue(root.has("param_v2"))
        val param = root.getJSONObject("param_v2")
        assertTrue(param.getBoolean("updatable"))
        assertFalse(param.getBoolean("isShowNotification"))
        assertFalse(param.getBoolean("islandFirstFloat"))
        assertEquals("6.0 →", param.getString("ticker"))
        assertEquals(HyperOsIslandPayload.PIC_GLUCOSE, param.getString("tickerPic"))
        val island = param.getJSONObject("param_island")
        assertEquals(2, island.getInt("islandProperty"))
        assertEquals(
            HyperOsIslandPayload.PIC_VALUE,
            island.getJSONObject("smallIslandArea").getJSONObject("picInfo").getString("pic"),
        )
        val big = island.getJSONObject("bigIslandArea")
        val bigLeft = big.getJSONObject("imageTextInfoLeft")
        assertEquals(1, bigLeft.getInt("type"))
        assertFalse(bigLeft.has("picInfo"))
        assertEquals("6.0", bigLeft.getJSONObject("textInfo").getString("title"))
        assertTrue(bigLeft.getJSONObject("textInfo").getBoolean("narrowFont"))
        assertFalse(bigLeft.getJSONObject("textInfo").has("content"))
        assertFalse(big.has("imageTextInfoRight"))
        assertEquals("→", big.getJSONObject("textInfo").getString("title"))
        assertFalse(big.getJSONObject("textInfo").has("content"))
        val iconText = param.getJSONObject("iconTextInfo")
        assertEquals("6.0", iconText.getString("title"))
        assertEquals("mmol/L", iconText.getString("content"))
        assertEquals("→ 平稳 · 范围内", iconText.getString("subContent"))
        assertEquals(HyperOsIslandPayload.PIC_GLUCOSE, iconText.getJSONObject("animIconInfo").getString("src"))
        val pic = param.getJSONObject("picInfo")
        assertEquals(1, pic.getInt("type"))
        assertEquals(HyperOsIslandPayload.PIC_GLUCOSE, pic.getString("pic"))
        assertFalse(param.has("baseInfo"))
        assertFalse(param.has("pic_chart"))
    }

    private fun arrowForRate(rate: Float): String {
        val frame = HyperOsIslandPayload.fromSnapshot(mmolSnapshot(rate = rate))
        return frame!!.arrow
    }

    private fun mmolSnapshot(rate: Float): GlucoseUiSnapshot =
        GlucoseUiSnapshot(
            current = sampleCurrent(mgdl = 108, rate = rate, time = 1_700_000_000_000L, isMmol = true),
            isMmol = true,
            unitLabel = "mmol/L",
            targetLow = 3.9f,
            targetHigh = 10f,
            veryLow = 3.0f,
            veryHigh = 13.9f,
        )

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
