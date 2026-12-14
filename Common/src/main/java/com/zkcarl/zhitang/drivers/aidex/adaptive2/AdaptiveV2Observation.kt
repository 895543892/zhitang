// AiDex-specific fork of Sibionics Adaptive V2. Keep changes in this package.
package com.zkcarl.zhitang.drivers.aidex.adaptive2

import java.io.DataInputStream
import java.io.DataOutputStream
import kotlin.math.abs
import kotlin.math.exp
import kotlin.math.ln
import kotlin.math.max
import kotlin.math.min


internal typealias AdaptiveV2Telemetry = com.zkcarl.zhitang.drivers.adaptive2.AdaptiveV2Telemetry
internal typealias AdaptiveV2NoiseModel = com.zkcarl.zhitang.drivers.adaptive2.AdaptiveV2NoiseModel
internal typealias AdaptiveV2ObservationModel = com.zkcarl.zhitang.drivers.adaptive2.AdaptiveV2ObservationModel
internal typealias AdaptiveV2TelemetryModel = com.zkcarl.zhitang.drivers.adaptive2.AdaptiveV2TelemetryModel

/**
 * AiDex lag is not identifiable from raw/auto pairs. No Sibionics-derived lead
 * is applied. The 0..12-minute uncertainty range is a modelling assumption,
 * carried into the interval rather than extrapolated into the central value.
 */
internal class AdaptiveV2LagEstimator :
    com.zkcarl.zhitang.drivers.adaptive2.AdaptiveV2LagEstimatorApi {
    override val lagMinutes: Double get() = 0.0
    override val lagVariance: Double get() = 12.0
    override fun reset() = Unit
    override fun update(innovation: Double, rate: Double, dtMinutes: Double, trust: Double) = Unit
    override fun writeTo(output: DataOutputStream) = output.writeInt(0)
    override fun readFrom(input: DataInputStream) { require(input.readInt() == 0) }
    override fun isValid(): Boolean = true
}

