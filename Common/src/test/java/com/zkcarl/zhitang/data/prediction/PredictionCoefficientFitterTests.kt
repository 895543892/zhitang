package com.zkcarl.zhitang.data.prediction

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test
import com.zkcarl.zhitang.data.journal.CarbEntry
import com.zkcarl.zhitang.data.journal.IobCurvePoint
import com.zkcarl.zhitang.data.journal.IobDose
import com.zkcarl.zhitang.data.journal.JournalIobMath

/**
 * ISF and ICR recovered from glucose that moved exactly as −ISF·insulin + (ISF/ICR)·carbs.
 */
class PredictionCoefficientFitterTests {

    private val minute = 60_000L
    private val start = 1_790_000_000_000L
    private val curve = listOf(
        IobCurvePoint(0, 0f),
        IobCurvePoint(60, 1f),
        IobCurvePoint(120, 0f),
    )

    @Test
    fun recoversIsfAndIcrFromSyntheticResponse() {
        val isf = 40f
        val icr = 10f
        val carbEffect = isf / icr
        val absorption = 10f
        val days = 10
        val n = days * 24 * 12
        val times = LongArray(n) { start + it * 5 * minute }
        val now = times.last()
        val doses = ArrayList<IobDose>()
        val carbs = ArrayList<CarbEntry>()
        var event = 0
        var t = start + 6L * 60 * minute
        while (t < now - 4L * 60 * minute) {
            if (event % 2 == 0) {
                doses += IobDose(t, 2f, curve)
            } else {
                carbs += CarbEntry(t, 20f, 120f)
            }
            event++
            t += 6L * 60 * minute
        }
        val values = FloatArray(n) { i ->
            glucoseAt(times[i], doses, carbs, isf, carbEffect, absorption)
        }
        val history = AdaptiveHistory.of(times, values, List(n) { "A" })
        val result = PredictionCoefficientFitter.fit(history, now, doses, carbs, absorption)
        assertNotNull(result)
        assertEquals(isf, result!!.insulinSensitivityMgDlPerUnit!!, 1f)
        assertEquals(icr, result.carbRatioGramsPerUnit!!, 0.5f)
    }

    private fun glucoseAt(
        at: Long,
        doses: List<IobDose>,
        carbs: List<CarbEntry>,
        isf: Float,
        carbEffect: Float,
        absorptionGramsPerHour: Float,
    ): Float {
        var g = 140.0
        for (dose in doses) {
            g -= isf * dose.amountUnits * delivered(dose, at)
        }
        for (entry in carbs) {
            val minutes = entry.absorptionMinutes
                ?: (entry.grams / absorptionGramsPerHour * 60f).coerceIn(30f, 360f)
            g += carbEffect * entry.grams * progress(entry.timestampMillis, minutes, at)
        }
        return g.toFloat().coerceIn(40f, 400f)
    }

    private fun delivered(dose: IobDose, at: Long): Float {
        if (at < dose.timestampMillis) return 0f
        val remaining = JournalIobMath.remainingCurveFraction(dose.curvePoints, dose.timestampMillis, at)
        return (1f - remaining).coerceIn(0f, 1f)
    }

    private fun progress(startMillis: Long, durationMinutes: Float, atMillis: Long): Float {
        if (atMillis <= startMillis) return 0f
        val elapsedMinutes = (atMillis - startMillis) / 60_000f
        return (elapsedMinutes / durationMinutes.coerceAtLeast(1f)).coerceIn(0f, 1f)
    }
}
