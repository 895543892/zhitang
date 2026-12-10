package com.zkcarl.zhitang.data.sensor

/**
 * Cross-vendor language for what happens to the glucose curve after a gap.
 * Drivers report capability; UI maps to one shared set of user-facing states.
 */
enum class HistoryGapCapability {
    /** Driver can request missing history after reconnect. */
    BACKFILL_SUPPORTED,
    /** Live-only: gaps stay empty (e.g. Medtrum). */
    BACKFILL_UNSUPPORTED,
    /** Normally supported, but this session/model cannot auto-fetch. */
    BACKFILL_LIMITED,
}

enum class HistoryGapPhase {
    IDLE,
    BACKFILLING,
    REHYDRATING,
    COMPLETE,
    UNAVAILABLE,
}

data class HistoryGapState(
    val capability: HistoryGapCapability,
    val phase: HistoryGapPhase,
) {
    val showsUserBanner: Boolean
        get() = phase == HistoryGapPhase.BACKFILLING ||
            phase == HistoryGapPhase.REHYDRATING ||
            phase == HistoryGapPhase.UNAVAILABLE ||
            (capability != HistoryGapCapability.BACKFILL_SUPPORTED && phase != HistoryGapPhase.COMPLETE)
}

object HistoryGapPolicy {
    fun resolve(
        capability: HistoryGapCapability,
        catchingUp: Boolean,
        rehydrating: Boolean = false,
        limitedThisSession: Boolean = false,
    ): HistoryGapState {
        val effectiveCapability = when {
            limitedThisSession -> HistoryGapCapability.BACKFILL_LIMITED
            else -> capability
        }
        val phase = when {
            rehydrating -> HistoryGapPhase.REHYDRATING
            catchingUp && effectiveCapability == HistoryGapCapability.BACKFILL_SUPPORTED ->
                HistoryGapPhase.BACKFILLING
            catchingUp && effectiveCapability == HistoryGapCapability.BACKFILL_LIMITED ->
                HistoryGapPhase.BACKFILLING
            effectiveCapability == HistoryGapCapability.BACKFILL_UNSUPPORTED ->
                HistoryGapPhase.UNAVAILABLE
            limitedThisSession -> HistoryGapPhase.UNAVAILABLE
            else -> HistoryGapPhase.IDLE
        }
        return HistoryGapState(effectiveCapability, phase)
    }

    fun messageResId(state: HistoryGapState): Int? = when (state.phase) {
        HistoryGapPhase.BACKFILLING -> com.zkcarl.zhitang.R.string.history_gap_backfilling
        HistoryGapPhase.REHYDRATING -> com.zkcarl.zhitang.R.string.history_gap_rehydrating
        HistoryGapPhase.UNAVAILABLE -> when (state.capability) {
            HistoryGapCapability.BACKFILL_UNSUPPORTED ->
                com.zkcarl.zhitang.R.string.history_gap_unsupported_live_only
            HistoryGapCapability.BACKFILL_LIMITED ->
                com.zkcarl.zhitang.R.string.history_gap_limited
            else -> com.zkcarl.zhitang.R.string.history_gap_unsupported_live_only
        }
        HistoryGapPhase.IDLE, HistoryGapPhase.COMPLETE -> null
    }
}
