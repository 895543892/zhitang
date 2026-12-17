package com.zkcarl.zhitang.ui.util

import java.util.Locale
import com.zkcarl.zhitang.ui.GlucosePoint

object GlucoseFormatter {

    /**
     * Display mg/dL ↔ mmol/L factor — [com.zkcarl.zhitang.GlucoseUnits.MMOL_PER_MGDL_DISPLAY].
     * Same as Applic.mgdLmult / native CONV18 (÷18). Protocol/alert math must use
     * [com.zkcarl.zhitang.GlucoseUnits.MMOL_PER_MGDL_PROTOCOL] instead.
     *
     * Do not use 0.0555 (≈1/18.018): at 108 / 109.8 / 111.6 mg/dL it prints
     * 6.0 / 6.1 / 6.2 while ÷18 prints the same at one decimal.
     */
    const val MGDL_PER_MMOL = com.zkcarl.zhitang.GlucoseUnits.MMOL_PER_MGDL_DISPLAY

    /** Inverse of [MGDL_PER_MMOL] (`1/18`). Kept for call sites that multiply. */
    const val MGDL_TO_MMOL = 1f / MGDL_PER_MMOL

    /** mmol/L always shows one decimal (e.g. 5.6). Kept as a function for call-site stability. */
    fun mmolDecimals(): Int = 1

    /** mg/dL always shows as an integer (e.g. 100). */
    fun mgdlDecimals(): Int = 0

    /**
     * Format a glucose value based on the unit type.
     * mmol/L → one decimal (5.6)
     * mg/dL → integer (100)
     */
    fun format(value: Float, isMmol: Boolean): String {
        return if (isMmol) {
            String.format(Locale.getDefault(), "%.1f", value)
        } else {
            String.format(Locale.getDefault(), "%.0f", value)
        }
    }

    /** Convert mg/dL to mmol/L (÷18). */
    fun mgToMmol(mgDl: Float): Float = mgDl / MGDL_PER_MMOL

    /** Convert mmol/L to mg/dL (×18). */
    fun mmolToMg(mmol: Float): Float = mmol * MGDL_PER_MMOL

    /**
     * Convert an internal mg/dL value to the currently displayed unit value.
     */
    fun displayFromMgDl(valueMgDl: Float, isMmol: Boolean): Float {
        return if (isMmol) mgToMmol(valueMgDl) else valueMgDl
    }

    /**
     * Format a value stored in mg/dL to the selected display unit.
     */
    fun formatFromMgDl(valueMgDl: Float, isMmol: Boolean): String {
        return format(displayFromMgDl(valueMgDl, isMmol), isMmol)
    }

    /** Pattern for [String.format] when the value is already in mmol/L. */
    fun mmolFormatPattern(): String = "%.1f"

    /** Pattern for [String.format] when the value is already in mg/dL. */
    fun mgdlFormatPattern(): String = "%.0f"

    /**
     * Format for CSV / outbound exchange (Always US Locale / Dot separator).
     * Matches on-screen precision: mmol one decimal, mg/dL integer.
     */
    fun formatCsv(value: Float, unit: String): String {
        val isMmol = isMmol(unit)
        return if (isMmol) {
            String.format(Locale.US, "%.1f", value)
        } else {
            String.format(Locale.US, "%.0f", value)
        }
    }

    /**
     * Check if unit string implies mmol/L.
     */
    fun isMmol(unit: String?): Boolean {
        return unit?.contains("mmol", ignoreCase = true) == true
    }

    /**
     * Check global app state for mmol/L preference.
     */
    fun isMmolApp(): Boolean {
        return com.zkcarl.zhitang.Applic.unit == 1
    }
}

/**
 * Convert this raw mg/dL [GlucosePoint] to the requested display unit. Returns
 * the receiver unchanged for mg/dL.
 */
fun GlucosePoint.inDisplayUnit(unit: String): GlucosePoint =
    inDisplayUnit(GlucoseFormatter.isMmol(unit))

fun GlucosePoint.inDisplayUnit(isMmol: Boolean): GlucosePoint {
    if (!isMmol) return this
    return copy(
        value = GlucoseFormatter.mgToMmol(value),
        rawValue = GlucoseFormatter.mgToMmol(rawValue),
        // The credible interval is in the same unit as the value it describes,
        // so it has to convert with it — a band left in mg/dL around an mmol/L
        // line would draw off the top of the chart.
        uncertainty = uncertainty?.scaled(GlucoseFormatter.mgToMmol(1f)),
        // Likewise the recorded display value: it is stored in mg/dL like every
        // other stored number, and a display path that prefers it over `value`
        // would otherwise show 120 where the line reads 6.7.
        sealedDisplayValue = sealedDisplayValue?.let(GlucoseFormatter::mgToMmol)
    )
}

/**
 * Convert a raw mg/dL [GlucosePoint] list to the requested display unit. Returns
 * the receiver unchanged for mg/dL — the common case — so it's always safe to
 * call. Caller is responsible for offloading the work to a background
 * dispatcher when the list is large enough to matter (long histories, stats
 * windows).
 */
fun List<GlucosePoint>.inDisplayUnit(unit: String): List<GlucosePoint> {
    if (!GlucoseFormatter.isMmol(unit)) return this
    return map { it.inDisplayUnit(unit) }
}

/**
 * Same as [List.inDisplayUnit] but resolved against the boolean `isMmol` flag
 * already in the caller's hand. Useful inside hot loops that compute `isMmol`
 * once per emission.
 */
fun List<GlucosePoint>.inDisplayUnit(isMmol: Boolean): List<GlucosePoint> {
    if (!isMmol) return this
    return map { it.inDisplayUnit(true) }
}
