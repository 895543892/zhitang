package com.zkcarl.zhitang.ui.util

import com.zkcarl.zhitang.ui.GlucosePoint

/** Carry display facts and Auto uncertainty across the mobile/shared chart boundary. */
internal fun GlucosePoint.toSharedGlucosePoint(): com.zkcarl.zhitang.GlucosePoint =
    com.zkcarl.zhitang.GlucosePoint(timestamp, value, rawValue).also {
        it.sealedDisplayValue = sealedDisplayValue ?: Float.NaN
        it.sealedDisplayViewMode = sealedDisplayViewMode ?: -1
        it.sensorSerial = sensorSerial
        it.uncertainty = uncertainty
    }
