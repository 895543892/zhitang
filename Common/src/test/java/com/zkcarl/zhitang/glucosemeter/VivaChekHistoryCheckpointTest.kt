package com.zkcarl.zhitang.glucosemeter

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class VivaChekHistoryCheckpointTest {
    @Test
    fun keyNormalizesMeterAddress() {
        assertEquals(
            "vgm_full_history_AA:BB:CC:DD:EE:FF",
            VivaChekHistoryCheckpoint.key("aa:bb:cc:dd:ee:ff"),
        )
        assertNull(VivaChekHistoryCheckpoint.key("  "))
        assertNull(VivaChekHistoryCheckpoint.key(null))
    }
}
