package com.zkcarl.zhitang.data.sensor

import com.zkcarl.zhitang.R
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class HistoryGapPolicyTests {
    @Test
    fun medtrumLiveOnlyIsUnavailable() {
        val state = HistoryGapPolicy.resolve(
            capability = HistoryGapCapability.BACKFILL_UNSUPPORTED,
            catchingUp = false,
        )
        assertEquals(HistoryGapPhase.UNAVAILABLE, state.phase)
        assertEquals(R.string.history_gap_unsupported_live_only, HistoryGapPolicy.messageResId(state))
        assertTrue(state.showsUserBanner)
    }

    @Test
    fun supportedCatchUpShowsBackfilling() {
        val state = HistoryGapPolicy.resolve(
            capability = HistoryGapCapability.BACKFILL_SUPPORTED,
            catchingUp = true,
        )
        assertEquals(HistoryGapPhase.BACKFILLING, state.phase)
        assertEquals(R.string.history_gap_backfilling, HistoryGapPolicy.messageResId(state))
    }

    @Test
    fun rehydratingTakesPriority() {
        val state = HistoryGapPolicy.resolve(
            capability = HistoryGapCapability.BACKFILL_SUPPORTED,
            catchingUp = true,
            rehydrating = true,
        )
        assertEquals(HistoryGapPhase.REHYDRATING, state.phase)
        assertEquals(R.string.history_gap_rehydrating, HistoryGapPolicy.messageResId(state))
    }

    @Test
    fun limitedSessionShowsLimitedCopy() {
        val state = HistoryGapPolicy.resolve(
            capability = HistoryGapCapability.BACKFILL_SUPPORTED,
            catchingUp = false,
            limitedThisSession = true,
        )
        assertEquals(HistoryGapCapability.BACKFILL_LIMITED, state.capability)
        assertEquals(HistoryGapPhase.UNAVAILABLE, state.phase)
        assertEquals(R.string.history_gap_limited, HistoryGapPolicy.messageResId(state))
    }

    @Test
    fun idleSupportedHasNoBanner() {
        val state = HistoryGapPolicy.resolve(
            capability = HistoryGapCapability.BACKFILL_SUPPORTED,
            catchingUp = false,
        )
        assertEquals(HistoryGapPhase.IDLE, state.phase)
        assertNull(HistoryGapPolicy.messageResId(state))
        assertFalse(state.showsUserBanner)
    }
}
