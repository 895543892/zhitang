package com.zkcarl.zhitang.data.prediction

import android.content.SharedPreferences
import java.util.Calendar
import java.util.TimeZone
import kotlin.math.roundToInt

data class BasalProfileBlock(
    val startMinuteOfDay: Int,
    val unitsPerHour: Float
)

/**
 * Scheduled pump basal rates by time of day (AAPS-style absolute U/h).
 * Temp basal entries override the scheduled rate while they run; prediction and
 * basal IOB use the deviation from this profile, not absolute basal delivery.
 */
@ConsistentCopyVisibility
data class BasalProfile private constructor(
    val blocks: List<BasalProfileBlock>
) {
    fun rateAt(
        timestamp: Long,
        timeZone: TimeZone = TimeZone.getDefault()
    ): Float {
        val calendar = Calendar.getInstance(timeZone).apply { timeInMillis = timestamp }
        return rateAtMinute(
            calendar.get(Calendar.HOUR_OF_DAY) * MINUTES_PER_HOUR + calendar.get(Calendar.MINUTE)
        )
    }

    fun rateAtMinute(minuteOfDay: Int): Float {
        val minute = minuteOfDay.coerceIn(0, LAST_MINUTE_OF_DAY)
        return blocks.lastOrNull { it.startMinuteOfDay <= minute }?.unitsPerHour
            ?: blocks.first().unitsPerHour
    }

    fun endMinuteFor(blockIndex: Int): Int {
        return blocks.getOrNull(blockIndex + 1)?.startMinuteOfDay?.minus(1) ?: LAST_MINUTE_OF_DAY
    }

    /** Total scheduled basal units over 24 hours. */
    fun dailyTotalUnits(): Float {
        var total = 0.0
        blocks.forEachIndexed { index, block ->
            val start = block.startMinuteOfDay
            val endExclusive = endMinuteFor(index) + 1
            val hours = (endExclusive - start).coerceAtLeast(0) / 60.0
            total += block.unitsPerHour.toDouble() * hours
        }
        return total.toFloat()
    }

    fun addBlock(startMinuteOfDay: Int): BasalProfile {
        val start = startMinuteOfDay.coerceIn(1, LAST_MINUTE_OF_DAY)
        if (blocks.any { it.startMinuteOfDay == start } || blocks.size >= MAX_BLOCKS) return this
        return create(
            blocks + BasalProfileBlock(start, rateAtMinute(start)),
            blocks.first().unitsPerHour
        )
    }

    fun removeBlock(startMinuteOfDay: Int): BasalProfile {
        if (startMinuteOfDay == 0 || blocks.size == 1) return this
        return create(blocks.filterNot { it.startMinuteOfDay == startMinuteOfDay }, blocks.first().unitsPerHour)
    }

    fun moveBlock(oldStartMinuteOfDay: Int, newStartMinuteOfDay: Int): BasalProfile {
        if (oldStartMinuteOfDay == 0) return this
        val newStart = newStartMinuteOfDay.coerceIn(1, LAST_MINUTE_OF_DAY)
        if (newStart != oldStartMinuteOfDay && blocks.any { it.startMinuteOfDay == newStart }) return this
        val moving = blocks.firstOrNull { it.startMinuteOfDay == oldStartMinuteOfDay } ?: return this
        return create(
            blocks.filterNot { it.startMinuteOfDay == oldStartMinuteOfDay } +
                moving.copy(startMinuteOfDay = newStart),
            blocks.first().unitsPerHour
        )
    }

    fun updateBlock(startMinuteOfDay: Int, unitsPerHour: Float): BasalProfile {
        if (blocks.none { it.startMinuteOfDay == startMinuteOfDay }) return this
        return create(
            blocks.map { block ->
                if (block.startMinuteOfDay != startMinuteOfDay) block
                else block.copy(unitsPerHour = unitsPerHour.normalizeRate())
            },
            blocks.first().unitsPerHour
        )
    }

    fun suggestedSplitMinute(): Int {
        val largest = blocks.indices.maxByOrNull { index ->
            endMinuteFor(index) - blocks[index].startMinuteOfDay + 1
        } ?: return MINUTES_PER_DAY / 2
        val start = blocks[largest].startMinuteOfDay
        val endExclusive = endMinuteFor(largest) + 1
        val midpoint = start + (endExclusive - start) / 2
        val rounded = ((midpoint + 15) / 30) * 30
        return rounded.coerceIn(1, LAST_MINUTE_OF_DAY)
    }

    fun encode(): String = blocks.joinToString(BLOCK_SEPARATOR) { block ->
        "${block.startMinuteOfDay}$FIELD_SEPARATOR${block.unitsPerHour}"
    }

    companion object {
        const val MINUTES_PER_HOUR = 60
        const val MINUTES_PER_DAY = 24 * MINUTES_PER_HOUR
        const val LAST_MINUTE_OF_DAY = MINUTES_PER_DAY - 1
        const val MAX_BLOCKS = 24
        const val RATE_MIN = 0f
        const val RATE_MAX = 10f
        const val RATE_STEP = 0.05f

        private const val BLOCK_SEPARATOR = ";"
        private const val FIELD_SEPARATOR = ","

        fun zero(): BasalProfile = create(
            listOf(BasalProfileBlock(0, 0f)),
            0f
        )

        fun single(unitsPerHour: Float): BasalProfile {
            val rate = unitsPerHour.normalizeRate()
            return create(listOf(BasalProfileBlock(0, rate)), rate)
        }

        fun decode(encoded: String?): BasalProfile {
            if (encoded.isNullOrBlank()) return zero()
            val parsed = encoded.split(BLOCK_SEPARATOR).mapNotNull { rawBlock ->
                val fields = rawBlock.split(FIELD_SEPARATOR)
                if (fields.size != 2) return@mapNotNull null
                val start = fields[0].toIntOrNull() ?: return@mapNotNull null
                val rate = fields[1].toFloatOrNull() ?: return@mapNotNull null
                BasalProfileBlock(start, rate)
            }
            return create(parsed, 0f)
        }

        private fun create(
            candidates: List<BasalProfileBlock>,
            fallbackRate: Float
        ): BasalProfile {
            val normalizedFallback = fallbackRate.normalizeRate()
            val normalized = candidates
                .asSequence()
                .filter { it.startMinuteOfDay in 0..LAST_MINUTE_OF_DAY }
                .map { block ->
                    block.copy(
                        unitsPerHour = block.unitsPerHour
                            .takeIf(Float::isFinite)
                            ?.coerceIn(RATE_MIN, RATE_MAX)
                            ?: normalizedFallback
                    )
                }
                .distinctBy { it.startMinuteOfDay }
                .sortedBy { it.startMinuteOfDay }
                .toMutableList()
            if (normalized.none { it.startMinuteOfDay == 0 }) {
                normalized += BasalProfileBlock(0, normalizedFallback)
                normalized.sortBy { it.startMinuteOfDay }
            }
            return BasalProfile(normalized.take(MAX_BLOCKS))
        }

        private fun Float.normalizeRate(): Float {
            val clamped = takeIf(Float::isFinite)?.coerceIn(RATE_MIN, RATE_MAX) ?: 0f
            val steps = (clamped / RATE_STEP).roundToInt()
            return (steps * RATE_STEP).coerceIn(RATE_MIN, RATE_MAX)
        }
    }
}

object BasalProfileStore {
    const val PROFILE_KEY = com.zkcarl.zhitang.settings.KEY_BASAL_PROFILE

    @JvmStatic
    fun load(preferences: SharedPreferences): BasalProfile {
        return BasalProfile.decode(preferences.getString(PROFILE_KEY, null))
    }

    @JvmStatic
    fun save(preferences: SharedPreferences, profile: BasalProfile) {
        preferences.edit()
            .putString(PROFILE_KEY, profile.encode())
            .apply()
    }

    /**
     * True once the user has written a basal profile. Unsaved installs keep the
     * zero default and prediction falls back to absolute temp-basal treatment.
     */
    @JvmStatic
    fun isSaved(preferences: SharedPreferences): Boolean =
        preferences.contains(PROFILE_KEY)
}
