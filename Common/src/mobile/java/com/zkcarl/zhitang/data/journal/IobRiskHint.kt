package com.zkcarl.zhitang.data.journal

/**
 * Soft risk tip when logging insulin while substantial IOB remains.
 * Never blocks dosing — decision support only.
 */
data class IobRiskHint(
    val activeIobUnits: Float,
    val addingUnits: Float,
    val combinedUnits: Float,
    val level: Level,
    val messageZh: String,
) {
    enum class Level { NONE, CAUTION, HIGH }

    companion object {
        const val MEDICAL_DISCLAIMER_ZH =
            "仅作风险提示与模拟参考，不构成打针医嘱，不能替代医疗决策。"

        fun evaluate(activeIobUnits: Float, addingUnits: Float): IobRiskHint? {
            val active = activeIobUnits.takeIf { it.isFinite() && it > 0f } ?: return null
            val add = addingUnits.takeIf { it.isFinite() && it > 0f } ?: return null
            val combined = active + add
            val level = when {
                active >= 3f || combined >= 5f -> Level.HIGH
                active >= 1.5f || combined >= 3f -> Level.CAUTION
                else -> Level.NONE
            }
            if (level == Level.NONE) return null
            val message = when (level) {
                Level.HIGH ->
                    "当前仍有约 ${fmt(active)} U 活性胰岛素，再追加 ${fmt(add)} U 后合计约 ${fmt(combined)} U，请谨慎。"
                Level.CAUTION ->
                    "仍有约 ${fmt(active)} U IOB，追加需结合血糖趋势判断。"
                Level.NONE -> return null
            }
            return IobRiskHint(active, add, combined, level, message)
        }

        private fun fmt(v: Float): String =
            if (v >= 10f) "%.0f".format(v) else "%.1f".format(v)
    }
}
