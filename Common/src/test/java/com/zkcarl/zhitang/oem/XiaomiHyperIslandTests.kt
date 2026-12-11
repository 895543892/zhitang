package com.zkcarl.zhitang.oem

import org.junit.Assert.assertTrue
import org.junit.Test

class XiaomiHyperIslandTests {
    @Test
    fun buildParamJson_containsIslandAndGlucose() {
        val json = XiaomiHyperIsland.buildParamJson(
            business = "health_cgm",
            value = "5.6",
            unit = "mmol/L",
            trend = "↗",
            status = "3 minutes ago",
            ticker = "5.6 mmol/L ↗",
            highlight = "#30A46C",
            shareTitle = "知糖",
            shareBody = "血糖 5.6 mmol/L ↗",
            sequence = 1_700_000_000_000L,
        )
        assertTrue(json.contains("\"param_v2\""))
        assertTrue(json.contains("\"param_island\""))
        assertTrue(json.contains("\"health_cgm\""))
        assertTrue(json.contains("5.6"))
        assertTrue(json.contains("mmol/L"))
        assertTrue(json.contains("#30A46C"))
        assertTrue(json.contains("\"updatable\":true"))
        assertTrue(json.contains("miui.focus.pic_imageText"))
        assertTrue(json.contains("miui.focus.pic_aod"))
    }
}
