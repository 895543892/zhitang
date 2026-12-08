package com.zkcarl.zhitang.data.journal

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class MealGlucoseReviewTests {
    private val mealAt = 1_000_000L
    private val hour = 60L * 60_000L

    @Test
    fun twoHourDeltaUsesTheReadingNearestTheWindowEnd() {
        val samples = listOf(
            mealAt to 100f,
            mealAt + hour to 140f,
            mealAt + 2 * hour to 130f,
        )
        val review = MealGlucoseReview.of(mealAt, samples, nowMs = mealAt + 3 * hour)!!
        assertTrue(review.windowComplete)
        assertEquals(100f, review.startMgdl, 0f)
        assertEquals(130f, review.endMgdl!!, 0f)
        assertEquals(30f, review.deltaMgdl!!, 0f)
        assertEquals(140f, review.peakMgdl!!, 0f)
    }

    @Test
    fun incompleteWindowHasNoDeltaYet() {
        val samples = listOf(mealAt to 90f, mealAt + 30L * 60_000L to 110f)
        val review = MealGlucoseReview.of(mealAt, samples, nowMs = mealAt + hour)!!
        assertFalse(review.windowComplete)
        assertNull(review.endMgdl)
        assertEquals(110f, review.peakMgdl!!, 0f)
    }

    @Test
    fun missingAReadingNearTheMealReturnsNull() {
        val samples = listOf(mealAt + hour to 120f)
        assertNull(MealGlucoseReview.of(mealAt, samples, nowMs = mealAt + 3 * hour))
    }

    @Test
    fun signedDeltaUsesAPlusForARise() {
        val review = MealGlucoseReview(mealAt, 90f, 126f, 130f, true)
        assertNotNull(review.signedDelta(isMmol = false))
        assertTrue(review.signedDelta(isMmol = false)!!.startsWith("+"))
    }
}

class JournalMealFoodsTests {
    @Test
    fun encodeKeepsEveryIdAndQuantity() {
        val raw = JournalMealFoods.encode(listOf(4L, 5L, 4L), listOf(50f, 100f, 25f))
        assertEquals("4:50,5:100,4:25", raw)
        assertEquals(listOf(4L, 5L, 4L), JournalMealFoods.decodeIds(raw))
        assertEquals(listOf(50f, 100f, 25f), JournalMealFoods.decodeQuantities(raw))
    }

    @Test
    fun idsWithoutQuantitiesStillRoundTrip() {
        val raw = JournalMealFoods.encode(listOf(8L, 9L))
        assertEquals("8,9", raw)
        assertEquals(listOf(8L, 9L), JournalMealFoods.decodeIds(raw))
        assertTrue(JournalMealFoods.decodeQuantities(raw).isEmpty())
    }

    @Test
    fun rememberedFoodIdsFallsBackToTheSingleFoodId() {
        val entry = JournalEntry(
            1, 0, null, JournalEntryType.CARBS, "Saved", null, 10f, null, 90, null,
            null, 4L, 2f, 1f, JournalEntrySource.MANUAL, null, 0, 0
        )
        assertEquals(listOf(4L), entry.rememberedFoodIds())
        assertEquals(listOf(4L, 5L), entry.copy(foodIds = listOf(4L, 5L)).rememberedFoodIds())
    }
}
