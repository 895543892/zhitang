package com.zkcarl.zhitang.data.food

/**
 * Lightweight takeout carb reference — estimates with error bands, never binding.
 */
data class FoodReferenceItem(
    val nameZh: String,
    val categoryZh: String,
    val carbsGramsTypical: Float,
    val carbsGramsLow: Float,
    val carbsGramsHigh: Float,
    val proteinGramsTypical: Float? = null,
    val fatGramsTypical: Float? = null,
    val noteZh: String = "估算值，门店配方差异大",
)

object TakeoutReferenceLibrary {
    val items: List<FoodReferenceItem> = listOf(
        FoodReferenceItem("肉夹馍", "面点", 55f, 40f, 75f, 18f, 20f, "饼皮厚度影响极大"),
        FoodReferenceItem("帕尼尼（火腿芝士）", "西式", 42f, 30f, 58f, 20f, 16f),
        FoodReferenceItem("麻辣烫（清汤菜多）", "川味", 25f, 12f, 45f, 15f, 10f, "粉类会大幅抬升碳水"),
        FoodReferenceItem("麻辣烫（宽粉+肉）", "川味", 70f, 50f, 100f, 25f, 22f, "按碗估算，误差±30%"),
        FoodReferenceItem("椒麻鸡盖饭", "盖饭", 85f, 65f, 110f, 35f, 28f),
        FoodReferenceItem("白粥一小碗", "粥品", 30f, 20f, 40f, 2f, 0.5f),
        FoodReferenceItem("白面包两片", "烘焙", 28f, 22f, 36f, 5f, 2f),
        FoodReferenceItem("奶茶中杯（非零卡糖）", "饮品", 45f, 30f, 65f, 2f, 8f),
        FoodReferenceItem("炸鸡腿（去皮）", "快餐", 8f, 3f, 15f, 28f, 18f),
        FoodReferenceItem("意面番茄肉酱一盘", "西式", 65f, 45f, 90f, 22f, 14f),
    )

    fun search(query: String): List<FoodReferenceItem> {
        val q = query.trim()
        if (q.isEmpty()) return items
        return items.filter {
            it.nameZh.contains(q, ignoreCase = true) ||
                it.categoryZh.contains(q, ignoreCase = true)
        }
    }
}
