package com.zkcarl.zhitang.data.prediction

import com.zkcarl.zhitang.data.journal.CarbEntry
import com.zkcarl.zhitang.data.journal.IobDose
import com.zkcarl.zhitang.data.journal.JournalIobMath

/**
 * Insulin and carbs on board at a moment, using the same IOB/COB arithmetic as the
 * standard forecast. The adaptive learner reads this so a dose or a meal is not just
 * another unexplained glucose move.
 */
class AdaptiveTreatments(
    doses: List<IobDose>,
    carbs: List<CarbEntry>,
    private val absorptionGramsPerHour: Float = PredictionModelProfile.DEFAULT_CARB_ABSORPTION_GRAMS_PER_HOUR,
) {
    val doses: List<IobDose> = doses.sortedBy { it.timestampMillis }
    val carbs: List<CarbEntry> = carbs.sortedBy { it.timestampMillis }
    private val doseTimes = LongArray(this.doses.size) { this.doses[it].timestampMillis }
    private val carbTimes = LongArray(this.carbs.size) { this.carbs[it].timestampMillis }

    val isEmpty: Boolean get() = doses.isEmpty() && carbs.isEmpty()

    fun fill(t: Long, out: DoubleArray, offset: Int) {
        val iob = JournalIobMath.compute(slice(doses, doseTimes, t), t)
        val cob = JournalIobMath.activeCarbsGrams(slice(carbs, carbTimes, t), t) { absorptionGramsPerHour }
        out[offset] = iob.iobUnits.toDouble()
        out[offset + 1] = iob.eiobUnits.toDouble()
        out[offset + 2] = cob.toDouble()
    }

    companion object {
        val NONE = AdaptiveTreatments(emptyList(), emptyList())
        const val LOOKBACK_MS = 12L * 60 * 60_000

        private fun <T> slice(items: List<T>, times: LongArray, t: Long): List<T> {
            if (items.isEmpty()) return emptyList()
            val from = t - LOOKBACK_MS
            var lo = times.binarySearch(from).let { if (it >= 0) it else -it - 1 }
            while (lo > 0 && times[lo - 1] == from) lo--
            var hi = times.binarySearch(t).let { if (it >= 0) it else -it - 2 }
            while (hi + 1 < times.size && times[hi + 1] == t) hi++
            if (hi < lo) return emptyList()
            return items.subList(lo, hi + 1)
        }
    }
}
