package com.zkcarl.zhitang.data.food

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class MealPhotoDraftTests {
    private fun item(
        id: String,
        name: String,
        grams: Float,
        carbs: Float,
        confidence: Float = 0.9f,
        role: MealPhotoRole = MealPhotoRole.DISH,
        selected: Boolean = confidence >= MealPhotoItem.DEFAULT_SELECT_CONFIDENCE,
    ) = MealPhotoItem(
        id = id,
        name = name,
        grams = grams,
        carbsGrams = carbs,
        confidence = confidence,
        role = role,
        selected = selected,
    )

    @Test
    fun totalsOnlyCountSelectedDishes() {
        val items = listOf(
            item("a", "米饭", 150f, 40f, selected = true),
            item("b", "可乐", 330f, 35f, confidence = 0.3f, selected = false),
        )
        assertEquals(40f, MealPhotoDraftMath.totalCarbs(items), 0.001f)
        assertEquals(150f, MealPhotoDraftMath.totalGrams(items), 0.001f)
        assertEquals(1, MealPhotoDraftMath.selectedCount(items))
    }

    @Test
    fun mergeAppendsAndRenamesCollidingIds() {
        val first = MealPhotoDraft(items = listOf(item("rice", "米饭", 150f, 40f, role = MealPhotoRole.STAPLE)))
        val second = MealPhotoDraft(
            items = listOf(
                item("rice", "米饭", 120f, 32f, role = MealPhotoRole.STAPLE),
                item("soup", "汤", 200f, 8f, role = MealPhotoRole.SOUP),
            ),
            source = MealPhotoSource.CLOUD,
            requestId = "cloud-1",
        )
        val merged = MealPhotoDraftMath.merge(first, second)
        assertEquals(listOf("rice", "rice-2", "soup"), merged.items.map { it.id })
        assertEquals(MealPhotoSource.CLOUD, merged.source)
        assertEquals("cloud-1", merged.requestId)
    }

    @Test
    fun updateGramsScalesMacros() {
        val items = listOf(item("dish", "青椒肉丝", 200f, 12f).copy(proteinGrams = 18f, fatGrams = 10f))
        val updated = MealPhotoDraftMath.updateGrams(items, "dish", 100f)
        assertEquals(100f, updated.single().grams, 0.001f)
        assertEquals(6f, updated.single().carbsGrams, 0.001f)
        assertEquals(9f, updated.single().proteinGrams!!, 0.001f)
        assertEquals(5f, updated.single().fatGrams!!, 0.001f)
    }

    @Test
    fun lowConfidenceStartsUnchecked() {
        assertFalse(item("drink", "可乐", 330f, 35f, confidence = 0.35f).selected)
        assertTrue(item("rice", "米饭", 150f, 40f, confidence = 0.9f).selected)
    }

    @Test
    fun toFoodItemsBuildsCustomHundredGramFoods() {
        val foods = MealPhotoDraftMath.toFoodItems(
            listOf(item("rice", "白米饭", 150f, 39f, role = MealPhotoRole.STAPLE)),
        )
        assertEquals(1, foods.size)
        val (food, amount) = foods.single()
        assertEquals("白米饭", food.name)
        assertEquals(100f, food.referenceGrams)
        assertEquals(26f, food.carbs, 0.001f)
        assertEquals(150f, amount.quantity, 0.001f)
        assertEquals(FoodCategory.GRAIN, food.category)
    }

    @Test
    fun jsonParserReadsCloudPayload() {
        val draft = MealPhotoJson.parse(
            """
            {
              "meal_hint": "午餐",
              "request_id": "r1",
              "items": [
                {"id":"1","name":"米饭","grams":150,"carbs_g":40,"protein_g":4,"fat_g":0.5,"confidence":0.9,"role":"staple"},
                {"name":"","grams":10,"carbs_g":1},
                {"name":"汤","grams":200,"carbs_g":8,"confidence":0.4,"role":"soup"}
              ]
            }
            """.trimIndent(),
        )!!
        assertEquals("午餐", draft.mealHint)
        assertEquals("r1", draft.requestId)
        assertEquals(2, draft.items.size)
        assertEquals(MealPhotoRole.STAPLE, draft.items.first().role)
        assertFalse(draft.items.last().selected)
    }
}
