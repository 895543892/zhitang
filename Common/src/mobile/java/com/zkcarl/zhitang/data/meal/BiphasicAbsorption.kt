package com.zkcarl.zhitang.data.meal

import kotlin.math.max

/**
 * Dual-phase meal absorption: starch rises quickly, fat/protein drag 3–4 h later.
 * Pure math used by Meal Assist and compare overlays.
 */
object BiphasicAbsorption {
    data class Phase(
        val startOffsetMinutes: Float,
        val durationMinutes: Float,
        val carbEquivalentGrams: Float,
    )

    data class Plan(
        val kind: MealTemplateKind,
        val fast: Phase,
        val tail: Phase?,
        val totalCarbEquivalent: Float,
    )

    fun plan(
        carbsGrams: Float,
        proteinGrams: Float?,
        fatGrams: Float?,
        kind: MealTemplateKind = MealTemplateKind.infer(carbsGrams, proteinGrams, fatGrams),
    ): Plan {
        val carbs = carbsGrams.coerceAtLeast(0f)
        val fat = fatGrams?.takeIf { it.isFinite() }?.coerceAtLeast(0f) ?: 0f
        val protein = proteinGrams?.takeIf { it.isFinite() }?.coerceAtLeast(0f) ?: 0f
        val fpUnits = ((protein * 4f) + (fat * 9f)) / 100f
        val tailCarbs = (fpUnits * 10f * kind.tailFraction).coerceIn(0f, 80f)
        val fast = Phase(
            startOffsetMinutes = 0f,
            durationMinutes = kind.fastPhaseMinutes.toFloat(),
            carbEquivalentGrams = carbs,
        )
        val tail = if (tailCarbs > 0.5f) {
            Phase(
                startOffsetMinutes = kind.tailDelayMinutes.toFloat(),
                durationMinutes = kind.tailDurationMinutes.toFloat(),
                carbEquivalentGrams = tailCarbs,
            )
        } else {
            null
        }
        return Plan(kind, fast, tail, carbs + (tail?.carbEquivalentGrams ?: 0f))
    }

    /** Smoothstep progress 0..1 for a phase. */
    fun phaseProgress(phase: Phase, elapsedMinutes: Float): Float {
        val local = ((elapsedMinutes - phase.startOffsetMinutes) / phase.durationMinutes.coerceAtLeast(1f))
            .coerceIn(0f, 1f)
        return local * local * (3f - 2f * local)
    }

    /** Absorbed carb-equivalent grams at [elapsedMinutes] after the meal. */
    fun absorbedGrams(plan: Plan, elapsedMinutes: Float): Float {
        val fast = plan.fast.carbEquivalentGrams * phaseProgress(plan.fast, elapsedMinutes)
        val tail = plan.tail?.let { it.carbEquivalentGrams * phaseProgress(it, elapsedMinutes) } ?: 0f
        return fast + tail
    }

    fun remainingGrams(plan: Plan, elapsedMinutes: Float): Float =
        max(0f, plan.totalCarbEquivalent - absorbedGrams(plan, elapsedMinutes))
}
