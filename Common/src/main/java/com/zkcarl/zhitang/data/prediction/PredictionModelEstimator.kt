package com.zkcarl.zhitang.data.prediction

import java.util.Calendar
import java.util.TimeZone
import kotlin.math.abs
import kotlin.math.roundToInt

/**
 * Starting ICR / ISF / absorption from journal insulin and meals.
 *
 * Sensitivity is the 1800 rule on median daily insulin. Carb ratio prefers
 * paired meal+insulin amounts when there are enough of them, otherwise the
 * 500 rule. Absorption is median grams/hour from meals that recorded a
 * duration. Dose target is a treatment goal and is not estimated here.
 */
object PredictionModelEstimator {
    const val LOOKBACK_DAYS = 14
    const val MIN_DAYS_WITH_INSULIN = 3
    const val MIN_MEAL_PAIRS = 4
    const val MIN_PERIOD_PAIRS = 3
    const val MIN_ABSORPTION_SAMPLES = 3
    const val MEAL_PAIR_WINDOW_MS = 45L * 60_000L
    const val RULE_500 = 500.0
    const val RULE_1800 = 1800.0
    const val MIN_TDD_UNITS = 4.0
    const val MAX_TDD_UNITS = 200.0

    data class InsulinLog(
        val timestampMillis: Long,
        val units: Float,
        /** Bolus / meal insulin for TDD bolus half and meal pairing. */
        val countsAsBolus: Boolean = true
    )
    data class CarbLog(
        val timestampMillis: Long,
        val grams: Float,
        val durationMinutes: Int? = null
    )

    data class SuggestedBlock(
        val startMinuteOfDay: Int,
        val endMinuteOfDay: Int,
        val carbRatioGramsPerUnit: Float,
        val insulinSensitivityMgDlPerUnit: Float,
        val carbAbsorptionGramsPerHour: Float?,
        val mealPairCount: Int,
        val carbRatioFromGlucose: Boolean = false,
        val sensitivityFromGlucose: Boolean = false,
    ) {
        val fromGlucoseResponse: Boolean get() = carbRatioFromGlucose || sensitivityFromGlucose
        val carbRatioFromMeals: Boolean get() = mealPairCount > 0 && !carbRatioFromGlucose
    }

    sealed class Result {
        data class Ready(
            val tddUnits: Float,
            val daysUsed: Int,
            val mealPairs: Int,
            val blocks: List<SuggestedBlock>,
            val bolusTddUnits: Float = tddUnits,
            val basalTddUnits: Float = 0f
        ) : Result()

        data object NotEnoughInsulin : Result()
    }

    fun estimate(
        nowMillis: Long,
        insulin: List<InsulinLog>,
        carbs: List<CarbLog>,
        current: PredictionModelProfile,
        timeZone: TimeZone = TimeZone.getDefault(),
        /**
         * Scheduled basal U/day from [BasalProfile]. When > 0, preferred over
         * long-acting journal injections for the basal half of TDD (avoids
         * double-counting pump basal + Tresiba logs).
         */
        basalProfileDailyUnits: Float = 0f
    ): Result {
        val windowStart = nowMillis - LOOKBACK_DAYS * 24L * 60L * 60L * 1000L
        val recentInsulin = insulin.filter {
            it.timestampMillis in windowStart..nowMillis && it.units.isFinite() && it.units > 0f
        }
        val recentBolus = recentInsulin.filter { it.countsAsBolus }
        val recentBasalInjections = recentInsulin.filter { !it.countsAsBolus }
        val recentCarbs = carbs.filter {
            it.timestampMillis in windowStart..nowMillis && it.grams.isFinite() && it.grams > 0f
        }
        val bolusByDay = recentBolus
            .groupBy { dayKey(it.timestampMillis, timeZone) }
            .mapValues { (_, day) -> day.sumOf { it.units.toDouble() } }
        val basalInjectionByDay = recentBasalInjections
            .groupBy { dayKey(it.timestampMillis, timeZone) }
            .mapValues { (_, day) -> day.sumOf { it.units.toDouble() } }
        val profileBasal = basalProfileDailyUnits
            .takeIf { it.isFinite() && it > 0f }
            ?.toDouble()
        val dayKeys = (bolusByDay.keys + basalInjectionByDay.keys).toSortedSet()
        // Prefer days that have bolus; if only basal injections exist, still count them.
        val seedKeys = if (bolusByDay.isNotEmpty()) bolusByDay.keys else dayKeys
        val dailyTotals = seedKeys.map { key ->
            val bolus = bolusByDay[key] ?: 0.0
            val basal = profileBasal ?: (basalInjectionByDay[key] ?: 0.0)
            bolus + basal
        }.filter { it >= MIN_TDD_UNITS / 4.0 }
        if (dailyTotals.size < MIN_DAYS_WITH_INSULIN) return Result.NotEnoughInsulin
        val tdd = median(dailyTotals).coerceIn(MIN_TDD_UNITS, MAX_TDD_UNITS)
        val bolusDaily = bolusByDay.values.filter { it >= 0.0 }
        val bolusTdd = if (bolusDaily.isNotEmpty()) {
            median(bolusDaily).coerceIn(0.0, MAX_TDD_UNITS)
        } else {
            0.0
        }
        val basalTdd = when {
            profileBasal != null -> profileBasal.coerceIn(0.0, MAX_TDD_UNITS)
            basalInjectionByDay.isNotEmpty() ->
                median(basalInjectionByDay.values.toList()).coerceIn(0.0, MAX_TDD_UNITS)
            else -> (tdd - bolusTdd).coerceAtLeast(0.0)
        }
        val ruleIcr = roundToStep(
            (RULE_500 / tdd).toFloat(),
            PredictionModelProfile.CARB_RATIO_STEP
        ).coerceIn(PredictionModelProfile.CARB_RATIO_MIN, PredictionModelProfile.CARB_RATIO_MAX)
        val isf = roundToStep(
            (RULE_1800 / tdd).toFloat(),
            1f
        ).coerceIn(
            PredictionModelProfile.INSULIN_SENSITIVITY_MIN,
            PredictionModelProfile.INSULIN_SENSITIVITY_MAX
        )
        val pairs = pairMeals(recentCarbs, recentBolus)
        val dayIcr = if (pairs.size >= MIN_MEAL_PAIRS) {
            roundToStep(median(pairs.map { it.gramsPerUnit }).toFloat(), PredictionModelProfile.CARB_RATIO_STEP)
                .coerceIn(PredictionModelProfile.CARB_RATIO_MIN, PredictionModelProfile.CARB_RATIO_MAX)
        } else {
            ruleIcr
        }
        val absorption = medianAbsorption(recentCarbs)
        val blocks = current.blocks.mapIndexed { index, block ->
            val start = block.startMinuteOfDay
            val end = current.endMinuteFor(index)
            val periodPairs = pairs.filter { minuteOfDay(it.carbTimeMillis, timeZone) in start..end }
            val (icr, pairCount) = when {
                periodPairs.size >= MIN_PERIOD_PAIRS ->
                    roundToStep(
                        median(periodPairs.map { it.gramsPerUnit }).toFloat(),
                        PredictionModelProfile.CARB_RATIO_STEP
                    ).coerceIn(
                        PredictionModelProfile.CARB_RATIO_MIN,
                        PredictionModelProfile.CARB_RATIO_MAX
                    ) to periodPairs.size
                pairs.size >= MIN_MEAL_PAIRS -> dayIcr to pairs.size
                else -> ruleIcr to 0
            }
            SuggestedBlock(
                startMinuteOfDay = start,
                endMinuteOfDay = end,
                carbRatioGramsPerUnit = icr,
                insulinSensitivityMgDlPerUnit = isf,
                carbAbsorptionGramsPerHour = absorption,
                mealPairCount = pairCount
            )
        }
        return Result.Ready(
            tddUnits = roundToStep(tdd.toFloat(), 0.1f),
            daysUsed = dailyTotals.size,
            mealPairs = pairs.size,
            blocks = blocks,
            bolusTddUnits = roundToStep(bolusTdd.toFloat(), 0.1f),
            basalTddUnits = roundToStep(basalTdd.toFloat(), 0.1f)
        )
    }

    fun overlayGlucoseFit(
        base: Result,
        fit: PredictionCoefficientFitter.Result?,
        current: PredictionModelProfile,
    ): Result {
        if (fit == null) return base
        val isf = fit.insulinSensitivityMgDlPerUnit
        val icr = fit.carbRatioGramsPerUnit
        if (isf == null && icr == null) return base
        val ready = when (base) {
            is Result.Ready -> base
            Result.NotEnoughInsulin -> Result.Ready(
                tddUnits = 0f,
                daysUsed = 0,
                mealPairs = 0,
                blocks = current.blocks.mapIndexed { index, block ->
                    SuggestedBlock(
                        startMinuteOfDay = block.startMinuteOfDay,
                        endMinuteOfDay = current.endMinuteFor(index),
                        carbRatioGramsPerUnit = block.carbRatioGramsPerUnit,
                        insulinSensitivityMgDlPerUnit = block.insulinSensitivityMgDlPerUnit,
                        carbAbsorptionGramsPerHour = null,
                        mealPairCount = 0,
                    )
                }
            )
        }
        return ready.copy(
            blocks = ready.blocks.map { block ->
                block.copy(
                    carbRatioGramsPerUnit = icr ?: block.carbRatioGramsPerUnit,
                    insulinSensitivityMgDlPerUnit = isf ?: block.insulinSensitivityMgDlPerUnit,
                    mealPairCount = if (icr != null) 0 else block.mealPairCount,
                    carbRatioFromGlucose = icr != null,
                    sensitivityFromGlucose = isf != null,
                )
            }
        )
    }

    private data class MealPair(
        val carbTimeMillis: Long,
        val gramsPerUnit: Double
    )

    private fun pairMeals(carbs: List<CarbLog>, insulin: List<InsulinLog>): List<MealPair> {
        val unused = insulin
            .sortedBy { it.timestampMillis }
            .map { it.timestampMillis to it.units }
            .toMutableList()
        val pairs = ArrayList<MealPair>()
        for (carb in carbs.sortedBy { it.timestampMillis }) {
            var bestIndex = -1
            var bestDelta = Long.MAX_VALUE
            for (i in unused.indices) {
                val delta = abs(unused[i].first - carb.timestampMillis)
                if (delta <= MEAL_PAIR_WINDOW_MS && delta < bestDelta) {
                    bestDelta = delta
                    bestIndex = i
                }
            }
            if (bestIndex < 0) continue
            val units = unused.removeAt(bestIndex).second
            val ratio = carb.grams / units
            if (ratio in PredictionModelProfile.CARB_RATIO_MIN.toDouble()..
                PredictionModelProfile.CARB_RATIO_MAX.toDouble()
            ) {
                pairs += MealPair(carb.timestampMillis, ratio.toDouble())
            }
        }
        return pairs
    }

    private fun medianAbsorption(carbs: List<CarbLog>): Float? {
        val rates = carbs.mapNotNull { carb ->
            val minutes = carb.durationMinutes?.takeIf { it in 20..360 } ?: return@mapNotNull null
            val hours = minutes / 60.0
            if (hours <= 0.0) return@mapNotNull null
            val rate = carb.grams / hours
            rate.takeIf { it in PredictionModelProfile.CARB_ABSORPTION_MIN.toDouble()..
                PredictionModelProfile.CARB_ABSORPTION_MAX.toDouble() }
        }
        if (rates.size < MIN_ABSORPTION_SAMPLES) return null
        return roundToStep(median(rates).toFloat(), 1f).coerceIn(
            PredictionModelProfile.CARB_ABSORPTION_MIN,
            PredictionModelProfile.CARB_ABSORPTION_MAX
        )
    }

    private fun median(values: List<Double>): Double {
        val sorted = values.sorted()
        val n = sorted.size
        if (n == 0) return Double.NaN
        return if (n % 2 == 1) sorted[n / 2] else (sorted[n / 2 - 1] + sorted[n / 2]) / 2.0
    }

    private fun roundToStep(value: Float, step: Float): Float {
        if (!value.isFinite() || step <= 0f) return value
        return (value / step).roundToInt() * step
    }

    private fun minuteOfDay(timestampMillis: Long, timeZone: TimeZone): Int {
        val calendar = Calendar.getInstance(timeZone).apply { timeInMillis = timestampMillis }
        return calendar.get(Calendar.HOUR_OF_DAY) * PredictionModelProfile.MINUTES_PER_HOUR +
            calendar.get(Calendar.MINUTE)
    }

    private fun dayKey(timestampMillis: Long, timeZone: TimeZone): Int {
        val calendar = Calendar.getInstance(timeZone).apply { timeInMillis = timestampMillis }
        return calendar.get(Calendar.YEAR) * 1000 + calendar.get(Calendar.DAY_OF_YEAR)
    }
}
