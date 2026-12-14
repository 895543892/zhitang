package com.zkcarl.zhitang

/**
 * Display-unit conversion shared by alerts, charts, and formatters.
 *
 * Keep the factor in one place: alerts previously inlined copies, and the UI
 * formatter must not drift from the alarm math.
 */
object GlucoseUnits {
    /** Same ÷18 as UI [GlucoseFormatter] / Applic.mgdLmult / native CONV18. */
    const val MGDL_PER_MMOL = 18.0f

    @JvmStatic
    fun toMgdl(value: Float, isMmol: Boolean): Float =
        if (!value.isFinite()) Float.NaN else if (isMmol) value * MGDL_PER_MMOL else value

    @JvmStatic
    fun toDisplay(mgdl: Float, isMmol: Boolean): Float =
        if (!mgdl.isFinite()) Float.NaN else if (isMmol) mgdl / MGDL_PER_MMOL else mgdl
}
