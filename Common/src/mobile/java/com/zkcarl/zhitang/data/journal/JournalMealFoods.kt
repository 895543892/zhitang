package com.zkcarl.zhitang.data.journal

/**
 * The foods that made up a carbs journal row. Stored as one TEXT column so a meal of several
 * foods keeps every library id (and the amount of each, when we still have it) instead of
 * dropping all but a single [JournalEntry.foodId].
 *
 * Wire format: `id` or `id:quantity`, comma-separated. Older rows that only have [foodId]
 * still round-trip through [rememberedFoodIds].
 */
internal object JournalMealFoods {
    fun encode(ids: List<Long>, quantities: List<Float> = emptyList()): String? {
        if (ids.isEmpty()) return null
        return ids.mapIndexed { index, id ->
            val quantity = quantities.getOrNull(index)
            if (quantity != null && quantity.isFinite() && quantity > 0f) {
                "$id:${trimFloat(quantity)}"
            } else {
                id.toString()
            }
        }.joinToString(",")
    }

    fun decodeIds(raw: String?): List<Long> = decode(raw).map { it.first }

    fun decodeQuantities(raw: String?): List<Float> {
        val pairs = decode(raw)
        if (pairs.isEmpty() || pairs.any { it.second == null }) return emptyList()
        return pairs.map { it.second!! }
    }

    fun decode(raw: String?): List<Pair<Long, Float?>> {
        if (raw.isNullOrBlank()) return emptyList()
        return raw.split(',').mapNotNull { part ->
            val trimmed = part.trim()
            if (trimmed.isEmpty()) return@mapNotNull null
            val sep = trimmed.indexOf(':')
            if (sep <= 0) {
                trimmed.toLongOrNull()?.let { it to null }
            } else {
                val id = trimmed.substring(0, sep).toLongOrNull() ?: return@mapNotNull null
                id to trimmed.substring(sep + 1).toFloatOrNull()
            }
        }
    }

    private fun trimFloat(value: Float): String {
        val asInt = value.toInt()
        return if (value == asInt.toFloat()) asInt.toString() else value.toString()
    }
}

fun JournalEntry.rememberedFoodIds(): List<Long> =
    foodIds.ifEmpty { listOfNotNull(foodId) }
