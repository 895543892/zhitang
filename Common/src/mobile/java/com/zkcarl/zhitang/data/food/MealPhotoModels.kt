package com.zkcarl.zhitang.data.food

import com.zkcarl.zhitang.data.journal.JournalFood

/**
 * One dish guessed from a meal photo. [carbsGrams] is for the whole portion of
 * [grams], not per 100 g.
 */
data class MealPhotoItem(
    val id: String,
    val name: String,
    val grams: Float,
    val carbsGrams: Float,
    val proteinGrams: Float? = null,
    val fatGrams: Float? = null,
    val confidence: Float = 1f,
    val role: MealPhotoRole = MealPhotoRole.DISH,
    val selected: Boolean = confidence >= DEFAULT_SELECT_CONFIDENCE,
) {
    companion object {
        const val DEFAULT_SELECT_CONFIDENCE = 0.5f
    }
}

enum class MealPhotoRole {
    STAPLE,
    DISH,
    SOUP,
    DRINK,
    OTHER,
}

data class MealPhotoDraft(
    val items: List<MealPhotoItem> = emptyList(),
    val mealHint: String? = null,
    val requestId: String? = null,
    val source: MealPhotoSource = MealPhotoSource.DEMO,
)

enum class MealPhotoSource {
    DEMO,
    CLOUD,
}

sealed interface MealPhotoResult {
    data class Ok(val draft: MealPhotoDraft) : MealPhotoResult
    data class Failed(val message: String?) : MealPhotoResult
}

object MealPhotoDraftMath {
    fun totalCarbs(items: List<MealPhotoItem>): Float =
        items.filter { it.selected }.sumOf { it.carbsGrams.toDouble() }.toFloat()

    fun totalGrams(items: List<MealPhotoItem>): Float =
        items.filter { it.selected }.sumOf { it.grams.toDouble() }.toFloat()

    fun selectedCount(items: List<MealPhotoItem>): Int = items.count { it.selected }

    /** Append [incoming] onto [existing], giving new ids when names collide. */
    fun merge(existing: MealPhotoDraft, incoming: MealPhotoDraft): MealPhotoDraft {
        if (existing.items.isEmpty()) return incoming
        val used = existing.items.map { it.id }.toMutableSet()
        val appended = incoming.items.map { item ->
            var id = item.id
            var n = 2
            while (!used.add(id)) {
                id = "${item.id}-$n"
                n++
            }
            item.copy(id = id)
        }
        return existing.copy(
            items = sortItems(existing.items + appended),
            mealHint = existing.mealHint ?: incoming.mealHint,
            requestId = listOfNotNull(existing.requestId, incoming.requestId).joinToString("+")
                .ifBlank { null },
            source = when {
                existing.source == MealPhotoSource.CLOUD || incoming.source == MealPhotoSource.CLOUD ->
                    MealPhotoSource.CLOUD
                else -> MealPhotoSource.DEMO
            },
        )
    }

    fun sortItems(items: List<MealPhotoItem>): List<MealPhotoItem> =
        items.sortedWith(
            compareBy<MealPhotoItem> { it.role.ordinal }
                .thenByDescending { it.carbsGrams }
                .thenBy { it.name },
        )

    fun toggle(items: List<MealPhotoItem>, id: String): List<MealPhotoItem> =
        items.map { if (it.id == id) it.copy(selected = !it.selected) else it }

    fun updateGrams(items: List<MealPhotoItem>, id: String, grams: Float): List<MealPhotoItem> =
        items.map { item ->
            if (item.id != id) return@map item
            val safeGrams = grams.takeIf { it.isFinite() && it > 0f } ?: item.grams
            val factor = if (item.grams > 0f) safeGrams / item.grams else 1f
            item.copy(
                grams = safeGrams,
                carbsGrams = (item.carbsGrams * factor).coerceAtLeast(0f),
                proteinGrams = item.proteinGrams?.times(factor),
                fatGrams = item.fatGrams?.times(factor),
            )
        }

    fun updateName(items: List<MealPhotoItem>, id: String, name: String): List<MealPhotoItem> =
        items.map { if (it.id == id) it.copy(name = name) else it }

    fun remove(items: List<MealPhotoItem>, id: String): List<MealPhotoItem> =
        items.filterNot { it.id == id }

    /**
     * Turns selected dishes into journal draft foods. Prefers a library food with the
     * same name so later meals remember it; otherwise builds a custom 100 g reference.
     */
    fun toFoodItems(
        items: List<MealPhotoItem>,
        library: List<JournalFood> = emptyList(),
    ): List<Pair<FoodItem, FoodAmount>> {
        return items.filter { it.selected && it.name.isNotBlank() && it.grams > 0f }.map { item ->
            val libraryFood = library.firstOrNull {
                !it.isArchived && it.displayName.trim().equals(item.name.trim(), ignoreCase = true)
            }
            if (libraryFood != null) {
                val food = libraryFood.toFoodItem()
                val amount = if (food.countedByWeight) {
                    FoodAmount(item.grams)
                } else {
                    FoodAmount(1f)
                }
                food to amount
            } else {
                val per100Carbs = item.carbsGrams * 100f / item.grams
                val per100Protein = item.proteinGrams?.let { it * 100f / item.grams }
                val per100Fat = item.fatGrams?.let { it * 100f / item.grams }
                val food = FoodItem(
                    key = "meal-photo:${item.id}",
                    source = FoodSource.CUSTOM,
                    name = item.name.trim(),
                    referenceGrams = 100f,
                    carbs = per100Carbs.coerceAtLeast(0f),
                    protein = per100Protein?.coerceAtLeast(0f),
                    fat = per100Fat?.coerceAtLeast(0f),
                    category = when (item.role) {
                        MealPhotoRole.STAPLE -> FoodCategory.GRAIN
                        MealPhotoRole.SOUP -> FoodCategory.MIXED
                        MealPhotoRole.DRINK -> FoodCategory.BEVERAGE
                        else -> FoodCategory.MIXED
                    },
                )
                food to FoodAmount(item.grams)
            }
        }
    }
}
