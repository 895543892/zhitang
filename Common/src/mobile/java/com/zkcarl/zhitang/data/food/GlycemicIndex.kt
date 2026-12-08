package com.zkcarl.zhitang.data.food

/**
 * Published average GI (glucose = 100) for bundled everyday foods, and the diet
 * group they belong in. Values are typical table figures, not a person's own
 * response; a library edit can replace them.
 */
internal object GlycemicIndex {
    fun lookup(key: String): Pair<Int, FoodCategory>? = table[key.removePrefix(CommonFoods.KEY_PREFIX)]

    fun gi(key: String): Int? = lookup(key)?.first

    fun category(key: String): FoodCategory? = lookup(key)?.second

    /** Absorption window from GI when the person has not set one. */
    fun absorptionMinutes(gi: Int): Int = when {
        gi >= 70 -> 60
        gi >= 55 -> 120
        else -> 180
    }

    private val table: Map<String, Pair<Int, FoodCategory>> = mapOf(
        "apple" to (36 to FoodCategory.FRUIT),
        "banana" to (51 to FoodCategory.FRUIT),
        "orange" to (43 to FoodCategory.FRUIT),
        "mandarin" to (47 to FoodCategory.FRUIT),
        "pear" to (38 to FoodCategory.FRUIT),
        "grapes" to (53 to FoodCategory.FRUIT),
        "watermelon" to (76 to FoodCategory.FRUIT),
        "mango" to (51 to FoodCategory.FRUIT),
        "peach" to (42 to FoodCategory.FRUIT),
        "kiwi" to (50 to FoodCategory.FRUIT),
        "rice_white_cooked" to (73 to FoodCategory.GRAIN),
        "rice_brown_cooked" to (68 to FoodCategory.GRAIN),
        "rice_white_dry" to (73 to FoodCategory.GRAIN),
        "sushi_rice" to (87 to FoodCategory.GRAIN),
        "fried_rice" to (80 to FoodCategory.MIXED),
        "oatmeal_cooked" to (55 to FoodCategory.GRAIN),
        "oats_dry" to (55 to FoodCategory.GRAIN),
        "pasta_cooked" to (49 to FoodCategory.GRAIN),
        "egg_noodles_cooked" to (40 to FoodCategory.GRAIN),
        "rice_noodles_cooked" to (53 to FoodCategory.GRAIN),
        "bread_white" to (75 to FoodCategory.GRAIN),
        "bread_whole_wheat" to (69 to FoodCategory.GRAIN),
        "bread_rye" to (58 to FoodCategory.GRAIN),
        "potato_boiled" to (78 to FoodCategory.STARCH),
        "potato_baked" to (85 to FoodCategory.STARCH),
        "mashed_potatoes" to (83 to FoodCategory.STARCH),
        "sweet_potato" to (61 to FoodCategory.STARCH),
        "sweet_corn" to (52 to FoodCategory.STARCH),
        "carrot" to (39 to FoodCategory.VEGETABLE),
        "milk_whole" to (31 to FoodCategory.DAIRY),
        "yogurt_plain" to (27 to FoodCategory.DAIRY),
        "yogurt_fruit" to (41 to FoodCategory.DAIRY),
        "soy_milk" to (34 to FoodCategory.BEVERAGE),
        "tofu" to (15 to FoodCategory.PROTEIN),
        "lentils_cooked" to (32 to FoodCategory.PROTEIN),
        "chickpeas_cooked" to (28 to FoodCategory.PROTEIN),
        "honey" to (61 to FoodCategory.SWEET),
        "sugar" to (65 to FoodCategory.SWEET),
        "cola" to (63 to FoodCategory.BEVERAGE),
        "pizza" to (60 to FoodCategory.MIXED),
        "instant_noodles_dry" to (47 to FoodCategory.GRAIN),
        "popcorn" to (65 to FoodCategory.SNACK),
        "potato_chips" to (56 to FoodCategory.SNACK),
        "ice_cream" to (57 to FoodCategory.SWEET),
        "milk_chocolate" to (40 to FoodCategory.SWEET),
        "dark_chocolate" to (23 to FoodCategory.SWEET)
    )
}
