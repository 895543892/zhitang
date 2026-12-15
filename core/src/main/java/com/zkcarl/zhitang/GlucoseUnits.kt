package com.zkcarl.zhitang

/**
 * Shared mg/dL ↔ mmol/L conversion factors.
 *
 * Display and protocol intentionally use different multipliers — do not collapse them.
 */
object GlucoseUnits {
    /** 显示与用户输入：取整读数优先（÷18 / ×18）。 */
    const val MMOL_PER_MGDL_DISPLAY = 18.0f

    /** 协议与告警：与 Nightscout / 厂商对齐（18.0182）。 */
    const val MMOL_PER_MGDL_PROTOCOL = 18.0182f

    /**
     * Alias of [MMOL_PER_MGDL_DISPLAY] for existing call sites that still say
     * "mg/dL per mmol" (the numeric factor is the same either way).
     */
    const val MGDL_PER_MMOL = MMOL_PER_MGDL_DISPLAY

    @JvmStatic
    fun toMgdl(value: Float, isMmol: Boolean): Float =
        if (!value.isFinite()) Float.NaN else if (isMmol) value * MMOL_PER_MGDL_DISPLAY else value

    @JvmStatic
    fun toDisplay(mgdl: Float, isMmol: Boolean): Float =
        if (!mgdl.isFinite()) Float.NaN else if (isMmol) mgdl / MMOL_PER_MGDL_DISPLAY else mgdl
}
