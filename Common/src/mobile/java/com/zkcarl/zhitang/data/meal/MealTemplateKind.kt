package com.zkcarl.zhitang.data.meal

/**
 * Dietary absorption presets for Meal Assist. Maps to biphasic timing:
 * fast starch rise + delayed fat/protein tail.
 */
enum class MealTemplateKind(
    val storageValue: String,
    val labelZh: String,
    val examplesZh: String,
    /** Fast carb phase length (minutes). */
    val fastPhaseMinutes: Int,
    /** Delay before fat/protein tail starts (minutes). */
    val tailDelayMinutes: Int,
    /** Fat/protein tail length (minutes). */
    val tailDurationMinutes: Int,
    /** Share of fat/protein unit carbs attributed to the delayed phase (0–1). */
    val tailFraction: Float,
) {
    NORMAL(
        storageValue = "normal",
        labelZh = "普通餐",
        examplesZh = "家常菜、均衡配比",
        fastPhaseMinutes = 90,
        tailDelayMinutes = 50,
        tailDurationMinutes = 150,
        tailFraction = 0.42f,
    ),
    HIGH_FAT_SLOW(
        storageValue = "high_fat_slow",
        labelZh = "高脂慢升餐",
        examplesZh = "椒麻鸡、麻辣烫、肉夹馍",
        fastPhaseMinutes = 75,
        tailDelayMinutes = 110,
        tailDurationMinutes = 240,
        tailFraction = 0.65f,
    ),
    FAST_CARB(
        storageValue = "fast_carb",
        labelZh = "快升碳水",
        examplesZh = "白面包、粥、果汁",
        fastPhaseMinutes = 55,
        tailDelayMinutes = 30,
        tailDurationMinutes = 90,
        tailFraction = 0.25f,
    );

    companion object {
        fun fromStorage(value: String?): MealTemplateKind =
            entries.firstOrNull { it.storageValue == value } ?: NORMAL

        /** Heuristic when macros are known but the user did not pick a template. */
        fun infer(carbs: Float, protein: Float?, fat: Float?): MealTemplateKind {
            val fatG = fat?.takeIf { it.isFinite() }?.coerceAtLeast(0f) ?: 0f
            val proteinG = protein?.takeIf { it.isFinite() }?.coerceAtLeast(0f) ?: 0f
            val carbG = carbs.coerceAtLeast(0f)
            return when {
                fatG >= 25f || (fatG >= 15f && proteinG >= 20f) -> HIGH_FAT_SLOW
                carbG >= 40f && fatG < 8f && proteinG < 12f -> FAST_CARB
                else -> NORMAL
            }
        }
    }
}
