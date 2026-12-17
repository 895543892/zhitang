package com.zkcarl.zhitang.ui.util

import java.util.Locale
import org.junit.Assert.assertEquals
import org.junit.Test

class GlucoseFormatterTests {

    @Test
    fun mgToMmolUsesDivideBy18Not0555() {
        // Values that used to print as .x9 with ×0.0555 once mmol locked to 1dp.
        assertEquals("6.0", GlucoseFormatter.formatFromMgDl(108f, isMmol = true))
        assertEquals("6.1", GlucoseFormatter.formatFromMgDl(109.8f, isMmol = true))
        assertEquals("6.1", GlucoseFormatter.formatFromMgDl(110f, isMmol = true))
        assertEquals("6.2", GlucoseFormatter.formatFromMgDl(111.6f, isMmol = true))
    }

    @Test
    fun mmolRoundTripIsInverseOfMgPath() {
        val mg = 109.8f
        val mmol = GlucoseFormatter.mgToMmol(mg)
        assertEquals(mg, GlucoseFormatter.mmolToMg(mmol), 1e-4f)
    }

    @Test
    fun factorsMatchApplicLivePath() {
        assertEquals(18.0f, GlucoseFormatter.MGDL_PER_MMOL, 0f)
        assertEquals(1f / 18f, GlucoseFormatter.MGDL_TO_MMOL, 0f)
    }

    @Test
    fun mmolFormatUsesOneDecimalAndMgdlIntegerInUsLocale() {
        val previous = Locale.getDefault()
        try {
            Locale.setDefault(Locale.US)
            assertEquals("5.6", GlucoseFormatter.format(5.6f, isMmol = true))
            assertEquals("100", GlucoseFormatter.format(100f, isMmol = false))
        } finally {
            Locale.setDefault(previous)
        }
    }
}
