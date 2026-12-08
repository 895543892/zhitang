package com.zkcarl.zhitang.data.meal

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import com.zkcarl.zhitang.data.calibration.CalibrationTimingAdvisor
import com.zkcarl.zhitang.data.journal.IobRiskHint
import com.zkcarl.zhitang.data.journal.MealHorizonReview

class MealAssistCoreTests {
    @Test
    fun highFatInfersSlowTemplate() {
        assertEquals(
            MealTemplateKind.HIGH_FAT_SLOW,
            MealTemplateKind.infer(40f, protein = 28f, fat = 32f)
        )
    }

    @Test
    fun biphasicLeavesTailAfterFastPhase() {
        val plan = BiphasicAbsorption.plan(50f, 25f, 30f, MealTemplateKind.HIGH_FAT_SLOW)
        val at90 = BiphasicAbsorption.absorbedGrams(plan, 90f)
        val at240 = BiphasicAbsorption.absorbedGrams(plan, 240f)
        assertTrue(at240 > at90)
        assertTrue(plan.tail != null)
    }

    @Test
    fun mealTagsRoundTripInNote() {
        val encoded = MealStructuredTag.encode("麻辣烫", setOf(MealStructuredTag.TAKEOUT, MealStructuredTag.HIGH_FAT))
        val tags = MealStructuredTag.parse(encoded)
        assertEquals(setOf(MealStructuredTag.TAKEOUT, MealStructuredTag.HIGH_FAT), tags)
        assertEquals("麻辣烫", MealStructuredTag.displayNote(encoded))
    }

    @Test
    fun horizonReviewDetectsLateRise() {
        val meal = 1_700_000_000_000L
        val samples = listOf(
            meal to 110f,
            meal + 2 * 3_600_000L to 140f,
            meal + 3 * 3_600_000L to 155f,
            meal + 4 * 3_600_000L to 180f,
        )
        val review = MealHorizonReview.of(meal, samples, meal + 5 * 3_600_000L)!!
        assertTrue(review.lateRise)
        assertEquals(180f, review.glucoseAtHours(4))
    }

    @Test
    fun calibrationAdvisorBlocksRapidTrend() {
        val now = 1_700_000_000_000L
        val recent = listOf(
            now - 10 * 60_000L to 120f,
            now - 5 * 60_000L to 150f,
            now to 180f,
        )
        val verdict = CalibrationTimingAdvisor.verdict(now, recent, lastMealAtMs = null)
        assertTrue(!verdict.allowPrompt)
    }

    @Test
    fun iobRiskWarnsOnStacking() {
        val hint = IobRiskHint.evaluate(activeIobUnits = 2.5f, addingUnits = 3f)!!
        assertEquals(IobRiskHint.Level.HIGH, hint.level)
        assertTrue(hint.messageZh.contains("活性胰岛素"))
    }

    @Test
    fun compareReportSuggestsCause() {
        val pred = (0..240 step 15).map { it to (120f + it * 0.2f) }
        val actual = listOf(
            0L to 120f,
            120L * 60_000 to 160f,
            210L * 60_000 to 210f,
        )
        val report = MealAssistCompare.report(
            mealAtMs = 0L,
            kind = MealTemplateKind.HIGH_FAT_SLOW,
            predicted = pred,
            actualSamples = actual,
        )
        assertTrue(report.meanAbsoluteErrorMgdl != null)
        assertTrue(report.likelyCauseZh != null)
    }
}
