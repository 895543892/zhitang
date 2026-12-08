package com.zkcarl.zhitang.data.meal

/**
 * Structured meal notes stored as compact tokens inside [JournalEntry.note]
 * so no DB migration is required. Display strips the tokens.
 */
enum class MealStructuredTag(val token: String, val labelZh: String) {
    TAKEOUT("takeout", "外出外卖"),
    LATE_NIGHT("late_night", "宵夜"),
    PRE_EXERCISE("pre_exercise", "运动前餐"),
    FASTING("fasting", "空腹餐"),
    HIGH_FAT("high_fat", "高脂餐"),
    WORKDAY("workday", "工作日");

    companion object {
        private val TOKEN_REGEX = Regex("""\[tag:([a-z_]+)]""")

        fun parse(note: String?): Set<MealStructuredTag> {
            if (note.isNullOrBlank()) return emptySet()
            return TOKEN_REGEX.findAll(note).mapNotNull { match ->
                entries.firstOrNull { it.token == match.groupValues[1] }
            }.toSet()
        }

        fun displayNote(note: String?): String? {
            if (note.isNullOrBlank()) return null
            val cleaned = TOKEN_REGEX.replace(note, "").replace(Regex("""\s{2,}"""), " ").trim()
            return cleaned.ifBlank { null }
        }

        fun encode(noteBody: String?, tags: Set<MealStructuredTag>): String? {
            val body = noteBody?.trim().orEmpty()
            val tagPart = tags.sortedBy { it.token }.joinToString(" ") { "[tag:${it.token}]" }
            return listOf(body, tagPart).filter { it.isNotBlank() }.joinToString(" ").ifBlank { null }
        }

        fun toggled(current: Set<MealStructuredTag>, tag: MealStructuredTag): Set<MealStructuredTag> =
            if (tag in current) current - tag else current + tag
    }
}
