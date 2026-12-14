package com.zkcarl.zhitang.drivers.adaptive2

import java.io.DataInputStream
import java.io.DataOutputStream

/**
 * Per-driver lag parameter. Persistence formats differ (Sibionics: two doubles;
 * AiDex: int magic 0), so implementations stay in driver packages.
 */
internal interface AdaptiveV2LagEstimatorApi {
    val lagMinutes: Double
    val lagVariance: Double
    fun reset()
    fun update(innovation: Double, rate: Double, dtMinutes: Double, trust: Double)
    fun writeTo(output: DataOutputStream)
    fun readFrom(input: DataInputStream)
    fun isValid(): Boolean
}
