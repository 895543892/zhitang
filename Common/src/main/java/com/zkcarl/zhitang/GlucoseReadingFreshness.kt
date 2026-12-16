package com.zkcarl.zhitang

/**
 * Wall-clock age bands for the home glucose tile's freshness dot.
 *
 * Reading timestamps are wall-clock sample times, so age is
 * `nowMillis - readingMillis`. Pass a tick from [WallClock] / a remembered
 * snapshot — do not call [System.currentTimeMillis] inside Compose bodies for
 * age. No valid timestamp → [Band.UNKNOWN] (UI draws no dot rather than
 * inventing a neutral colour).
 */
object GlucoseReadingFreshness {
    const val FRESH_MAX_MS: Long = 6L * 60_000L
    const val AGING_MAX_MS: Long = 15L * 60_000L

    enum class Band {
        /** ≤ 6 minutes. */
        FRESH,
        /** > 6 and ≤ 15 minutes. */
        AGING,
        /** > 15 minutes. */
        STALE,
        /** Missing or non-positive reading timestamp. */
        UNKNOWN,
    }

    @JvmStatic
    @JvmOverloads
    fun band(
        readingMillis: Long?,
        nowMillis: Long = System.currentTimeMillis(),
    ): Band {
        if (readingMillis == null || readingMillis <= 0L) return Band.UNKNOWN
        val ageMs = (nowMillis - readingMillis).coerceAtLeast(0L)
        return when {
            ageMs <= FRESH_MAX_MS -> Band.FRESH
            ageMs <= AGING_MAX_MS -> Band.AGING
            else -> Band.STALE
        }
    }

    /**
     * Delay until the band can change, or null once already [Band.STALE] /
     * [Band.UNKNOWN] (no further colour transition without a new reading).
     */
    @JvmStatic
    @JvmOverloads
    fun nextBandChangeDelayMs(
        readingMillis: Long?,
        nowMillis: Long = System.currentTimeMillis(),
    ): Long? {
        if (readingMillis == null || readingMillis <= 0L) return null
        val ageMs = (nowMillis - readingMillis).coerceAtLeast(0L)
        return when {
            ageMs <= FRESH_MAX_MS -> (FRESH_MAX_MS - ageMs + 1L).coerceAtLeast(1L)
            ageMs <= AGING_MAX_MS -> (AGING_MAX_MS - ageMs + 1L).coerceAtLeast(1L)
            else -> null
        }
    }
}
