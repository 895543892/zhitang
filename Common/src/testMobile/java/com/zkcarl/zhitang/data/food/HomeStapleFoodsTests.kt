package com.zkcarl.zhitang.data.food

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class HomeStapleFoodsTests {
    @Test
    fun chineseStaplesHaveCarbsPerHundredGramsAndGi() {
        val foods = HomeStapleFoods.entries("zh").map { it.item }
        assertTrue(foods.size >= 90)
        assertTrue(foods.any { it.name == "馒头" })
        assertTrue(foods.any { it.name == "饺子" })
        assertTrue(foods.any { it.name == "白粥" })
        assertTrue(foods.any { it.name == "油条" })
        assertTrue(foods.any { it.name == "小笼包" })
        assertTrue(foods.any { it.name == "珍珠奶茶" })
        assertEquals(foods.size, foods.map { it.key }.distinct().size)
        assertEquals(foods.size, foods.map { it.name }.distinct().size)
        foods.forEach { food ->
            assertEquals(100f, food.referenceGrams)
            assertTrue(food.name, food.carbs in 0f..80f)
            assertNotNull(food.name, food.gi)
            assertTrue(food.name, food.gi!! in 0..150)
            assertNotNull(food.name, food.category)
            assertNotNull(food.name, food.glycemicClass)
            assertTrue(food.barcode == null)
        }
    }

    @Test
    fun riceIsHighGiAndAppleIsLowGi() {
        val rice = HomeStapleFoods.entries("zh").first { it.item.name == "米饭" }.item
        assertEquals(GlycemicClass.HIGH, rice.glycemicClass)
        assertTrue(rice.carbsPer100!! in 20f..30f)
        assertEquals(36, GlycemicIndex.gi("common:apple"))
        assertEquals(GlycemicClass.LOW, GlycemicClass.fromGi(36))
        assertEquals(GlycemicClass.MEDIUM, GlycemicClass.fromGi(61))
        assertEquals(GlycemicClass.HIGH, GlycemicClass.fromGi(73))
    }

    @Test
    fun libraryInputsKeepSourceKeysForSeeding() {
        val inputs = HomeStapleFoods.libraryInputs("zh")
        assertTrue(inputs.all { it.sourceKey?.startsWith("home:") == true })
        assertTrue(inputs.all { it.referenceGrams == 100f })
        assertTrue(inputs.all { it.gi != null })
        assertTrue(inputs.all { it.kept && it.isBuiltIn })
    }
}
