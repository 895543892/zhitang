package com.zkcarl.zhitang.data.exercise

/**
 * Exercise branch model: pre / during / post glucose risk heuristics.
 * Decision-support only — pairs with [com.zkcarl.zhitang.data.journal.IobRiskHint] disclaimer.
 */
enum class ExerciseKind(val labelZh: String) {
    AEROBIC("有氧"),
    STRENGTH("力量"),
}

enum class ExercisePhase(val labelZh: String) {
    BEFORE("运动前"),
    DURING("运动中"),
    AFTER("运动后"),
}

data class ExerciseRiskTip(
    val phase: ExercisePhase,
    val kind: ExerciseKind,
    val titleZh: String,
    val detailZh: String,
    val carbDecayFactor: Float,
)

object ExerciseScenario {
    fun tip(
        phase: ExercisePhase,
        kind: ExerciseKind,
        glucoseMgdl: Float?,
        iobUnits: Float?,
    ): ExerciseRiskTip {
        val iob = iobUnits ?: 0f
        val g = glucoseMgdl
        return when (phase) {
            ExercisePhase.BEFORE -> ExerciseRiskTip(
                phase, kind,
                titleZh = "运动前预判",
                detailZh = when {
                    g != null && g < 100f -> "血糖偏低，运动前可考虑少量碳水垫底。"
                    iob >= 2f -> "活性胰岛素较高，有氧时低血糖风险上升。"
                    kind == ExerciseKind.STRENGTH -> "力量训练可能先升后降，留意结束后 2–6 小时。"
                    else -> "有氧通常拉低血糖，备好快升碳水。"
                },
                carbDecayFactor = if (kind == ExerciseKind.AEROBIC) 1.25f else 1.05f,
            )
            ExercisePhase.DURING -> ExerciseRiskTip(
                phase, kind,
                titleZh = "运动中",
                detailZh = if (kind == ExerciseKind.AEROBIC) {
                    "碳水吸收可按加速约 25% 估算；出现手抖/出冷汗立即暂停。"
                } else {
                    "组间若血糖上升属常见，仍需防结束后延迟低血糖。"
                },
                carbDecayFactor = if (kind == ExerciseKind.AEROBIC) 1.35f else 1.1f,
            )
            ExercisePhase.AFTER -> ExerciseRiskTip(
                phase, kind,
                titleZh = "运动后延迟风险",
                detailZh = when {
                    kind == ExerciseKind.AEROBIC -> "有氧后 2–12 小时仍可能低血糖，夜间更需留意。"
                    else -> "力量训练后肌糖原回补可能拉低血糖，尤其睡前。"
                },
                carbDecayFactor = 0.9f,
            )
        }
    }
}
