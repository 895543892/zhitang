package com.zkcarl.zhitang.data.prediction

import java.time.LocalDate
import java.time.ZoneOffset
import java.util.TimeZone
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PredictionModelEstimatorTests {
    private val utc: TimeZone = TimeZone.getTimeZone("UTC")
    private val profile = PredictionModelProfile.single(10f, 54f, 35f)

    @Test
    fun fiveDaysAtFiftyUnitsUses500And1800Rules() {
        val insulin = (0 until 5).flatMap { day ->
            listOf(
                insulin(day, 8, 10f),
                insulin(day, 12, 12f),
                insulin(day, 18, 8f),
                insulin(day, 22, 20f)
            )
        }
        val result = estimate(nowDay = 5, insulin = insulin)
        val ready = result as PredictionModelEstimator.Result.Ready
        assertEquals(5, ready.daysUsed)
        assertEquals(50f, ready.tddUnits, 0.05f)
        assertEquals(50f, ready.bolusTddUnits, 0.05f)
        assertEquals(0f, ready.basalTddUnits, 0.05f)
        assertEquals(10f, ready.blocks.single().carbRatioGramsPerUnit, 0f)
        assertEquals(36f, ready.blocks.single().insulinSensitivityMgDlPerUnit, 0f)
        assertEquals(0, ready.blocks.single().mealPairCount)
        assertEquals(null, ready.blocks.single().carbAbsorptionGramsPerHour)
    }

    @Test
    fun basalProfileAddsToTddForRules() {
        // 20 U bolus/day + 30 U basal profile → TDD 50 → ICR 10, ISF 36
        val insulin = (0 until 5).map { insulin(it, 8, 20f) }
        val ready = PredictionModelEstimator.estimate(
            nowMillis = ts(5, 12),
            insulin = insulin,
            carbs = emptyList(),
            current = profile,
            timeZone = utc,
            basalProfileDailyUnits = 30f
        ) as PredictionModelEstimator.Result.Ready
        assertEquals(50f, ready.tddUnits, 0.05f)
        assertEquals(20f, ready.bolusTddUnits, 0.05f)
        assertEquals(30f, ready.basalTddUnits, 0.05f)
        assertEquals(10f, ready.blocks.single().carbRatioGramsPerUnit, 0f)
        assertEquals(36f, ready.blocks.single().insulinSensitivityMgDlPerUnit, 0f)
    }

    @Test
    fun longActingInjectionsCountAsBasalWhenNoProfile() {
        val insulin = (0 until 5).flatMap { day ->
            listOf(
                insulin(day, 8, 20f, countsAsBolus = true),
                insulin(day, 22, 30f, countsAsBolus = false)
            )
        }
        val result = estimate(nowDay = 5, insulin = insulin) as PredictionModelEstimator.Result.Ready
        assertEquals(50f, result.tddUnits, 0.05f)
        assertEquals(20f, result.bolusTddUnits, 0.05f)
        assertEquals(30f, result.basalTddUnits, 0.05f)
    }

    @Test
    fun twoDaysOfInsulinIsNotEnough() {
        val insulin = (0 until 2).map { insulin(it, 8, 20f) }
        val result = estimate(nowDay = 2, insulin = insulin)
        assertEquals(PredictionModelEstimator.Result.NotEnoughInsulin, result)
    }

    @Test
    fun enoughMealPairsReplaceThe500Rule() {
        val insulin = (0 until 5).flatMap { day ->
            listOf(insulin(day, 8, 4f), insulin(day, 18, 36f))
        }
        val carbs = (0 until 5).map { carb(it, 8, 60f) }
        val result = estimate(nowDay = 5, insulin = insulin, carbs = carbs)
        val ready = result as PredictionModelEstimator.Result.Ready
        assertEquals(5, ready.mealPairs)
        assertEquals(15f, ready.blocks.single().carbRatioGramsPerUnit, 0f)
        assertEquals(45f, ready.blocks.single().insulinSensitivityMgDlPerUnit, 0f)
    }

    @Test
    fun periodUsesItsOwnMealPairs() {
        val split = PredictionModelProfile.single(10f, 54f).addBlock(16 * 60)
        val insulin = (0 until 5).flatMap { day ->
            listOf(insulin(day, 8, 2f), insulin(day, 19, 5f), insulin(day, 22, 33f))
        }
        val carbs = (0 until 5).flatMap { day ->
            listOf(carb(day, 8, 30f), carb(day, 19, 40f))
        }
        val result = estimate(nowDay = 5, insulin = insulin, carbs = carbs, current = split)
        val ready = result as PredictionModelEstimator.Result.Ready
        assertEquals(15f, ready.blocks[0].carbRatioGramsPerUnit, 0f)
        assertEquals(8f, ready.blocks[1].carbRatioGramsPerUnit, 0f)
    }

    @Test
    fun mealDurationSetsAbsorption() {
        val insulin = (0 until 5).map { insulin(it, 8, 20f) }
        val carbs = (0 until 5).map { carb(it, 8, 45f, durationMinutes = 90) }
        val result = estimate(nowDay = 5, insulin = insulin, carbs = carbs)
        val ready = result as PredictionModelEstimator.Result.Ready
        assertEquals(30f, ready.blocks.single().carbAbsorptionGramsPerHour)
    }

    @Test
    fun glucoseResponseReplaces500And1800Rules() {
        val insulin = (0 until 5).flatMap { day ->
            listOf(
                insulin(day, 8, 10f),
                insulin(day, 12, 12f),
                insulin(day, 18, 8f),
                insulin(day, 22, 20f)
            )
        }
        val tdd = estimate(nowDay = 5, insulin = insulin)
        val overlaid = PredictionModelEstimator.overlayGlucoseFit(
            tdd,
            PredictionCoefficientFitter.Result(
                insulinSensitivityMgDlPerUnit = 48f,
                carbRatioGramsPerUnit = 12f,
                samples = 40
            ),
            profile
        ) as PredictionModelEstimator.Result.Ready
        val block = overlaid.blocks.single()
        assertEquals(12f, block.carbRatioGramsPerUnit, 0f)
        assertEquals(48f, block.insulinSensitivityMgDlPerUnit, 0f)
        assertTrue(block.carbRatioFromGlucose)
        assertTrue(block.sensitivityFromGlucose)
    }

    @Test
    fun glucoseResponseWorksWithoutThreeInsulinDays() {
        val overlaid = PredictionModelEstimator.overlayGlucoseFit(
            PredictionModelEstimator.Result.NotEnoughInsulin,
            PredictionCoefficientFitter.Result(
                insulinSensitivityMgDlPerUnit = 40f,
                carbRatioGramsPerUnit = 8f,
                samples = 30
            ),
            profile
        ) as PredictionModelEstimator.Result.Ready
        assertEquals(0, overlaid.daysUsed)
        assertEquals(8f, overlaid.blocks.single().carbRatioGramsPerUnit, 0f)
        assertEquals(40f, overlaid.blocks.single().insulinSensitivityMgDlPerUnit, 0f)
    }

    private fun estimate(
        nowDay: Int,
        insulin: List<PredictionModelEstimator.InsulinLog>,
        carbs: List<PredictionModelEstimator.CarbLog> = emptyList(),
        current: PredictionModelProfile = profile
    ) = PredictionModelEstimator.estimate(
        nowMillis = ts(nowDay, 12),
        insulin = insulin,
        carbs = carbs,
        current = current,
        timeZone = utc
    )

    private fun insulin(day: Int, hour: Int, units: Float, countsAsBolus: Boolean = true) =
        PredictionModelEstimator.InsulinLog(ts(day, hour), units, countsAsBolus)

    private fun carb(day: Int, hour: Int, grams: Float, durationMinutes: Int? = null) =
        PredictionModelEstimator.CarbLog(ts(day, hour), grams, durationMinutes)

    private fun ts(day: Int, hour: Int): Long =
        LocalDate.of(2024, 6, 1).plusDays(day.toLong())
            .atTime(hour, 0)
            .toInstant(ZoneOffset.UTC)
            .toEpochMilli()
}
