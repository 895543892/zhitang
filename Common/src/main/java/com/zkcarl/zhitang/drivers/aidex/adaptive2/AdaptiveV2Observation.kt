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

/**
 * Derives [AdaptiveV2Telemetry] from raw front-end signals and tracks the
 * baselines they are measured against.
 */
internal class AdaptiveV2TelemetryModel {
    private var lastTemperature = Float.NaN
    private var impedanceBaseline = Float.NaN

    fun reset() {
        lastTemperature = Float.NaN
        impedanceBaseline = Float.NaN
    }

    fun evaluate(temperatureC: Float, impedance: Float, qualityFlags: Int): AdaptiveV2Telemetry {
        val temperatureStep = if (lastTemperature.isFinite() && temperatureC.isFinite()) {
            abs(temperatureC - lastTemperature)
        } else {
            0f
        }
        val temperatureQuality = when {
            !temperatureC.isFinite() -> 1f
            temperatureC in 28f..40f -> 1f
            temperatureC in 10f..42f -> 0.60f
            else -> 0.20f
        } * (1f / (1f + temperatureStep / TEMPERATURE_STEP_SCALE))

        val impedanceDisturbance = if (
            impedance.isFinite() && impedance > 0f && impedanceBaseline.isFinite()
        ) {
            (abs(impedance - impedanceBaseline) / max(abs(impedanceBaseline), 1f) /
                IMPEDANCE_DISTURBANCE_SCALE).coerceIn(0f, 1f)
        } else {
            0f
        }
        val impedanceQuality = (1f - IMPEDANCE_QUALITY_WEIGHT * impedanceDisturbance)
            .coerceIn(MIN_QUALITY, 1f)

        val vendorSevere = qualityFlags and VENDOR_SEVERE_MASK != 0
        val vendorWarning = qualityFlags and VENDOR_WARNING_MASK != 0
        val vendorArtifactHint = when {
            vendorSevere -> 1f
            vendorWarning -> 0.5f
            else -> 0f
        }

        // A temperature transient must raise measurement noise, not move
        // glucose: the front end's own compensation is momentarily unreliable.
        val noiseInflation = (
            (1f / max(temperatureQuality, MIN_QUALITY)) *
                (1f / max(impedanceQuality, MIN_QUALITY)) *
                (1f + VENDOR_NOISE_WEIGHT * vendorArtifactHint)
            ).coerceIn(1f, MAX_NOISE_INFLATION)

        return AdaptiveV2Telemetry(
            temperatureQuality = temperatureQuality.coerceIn(MIN_QUALITY, 1f),
            impedanceQuality = impedanceQuality,
            impedanceDisturbance = impedanceDisturbance,
            vendorArtifactHint = vendorArtifactHint,
            noiseInflation = noiseInflation,
            severe = vendorSevere || (temperatureC.isFinite() && temperatureC !in 10f..42f),
        )
    }

    /** Advances the baselines. Anomalous impedance is learned slowly so a real disturbance stays visible. */
    fun advance(temperatureC: Float, impedance: Float) {
        if (temperatureC.isFinite()) lastTemperature = temperatureC
        if (impedance.isFinite() && impedance > 0f) {
            impedanceBaseline = if (impedanceBaseline.isFinite()) {
                val relative = abs(impedance - impedanceBaseline) / max(abs(impedanceBaseline), 1f)
                val rate = if (relative > ANOMALY_FRACTION) SLOW_LEARNING_RATE else LEARNING_RATE
                impedanceBaseline * (1f - rate) + impedance * rate
            } else {
                impedance
            }
        }
    }

    fun writeTo(output: DataOutputStream) {
        output.writeFloat(lastTemperature)
        output.writeFloat(impedanceBaseline)
    }

    fun readFrom(input: DataInputStream) {
        lastTemperature = input.readFloat()
        impedanceBaseline = input.readFloat()
    }

    fun isValid(): Boolean = (lastTemperature.isNaN() || lastTemperature in -40f..90f) &&
        (impedanceBaseline.isNaN() || impedanceBaseline > 0f)

    private companion object {
        private const val TEMPERATURE_STEP_SCALE = 1.4f
        private const val IMPEDANCE_DISTURBANCE_SCALE = 0.35f
        private const val IMPEDANCE_QUALITY_WEIGHT = 0.75f
        private const val VENDOR_NOISE_WEIGHT = 3f
        private const val MAX_NOISE_INFLATION = 24f
        private const val MIN_QUALITY = 0.12f
        private const val ANOMALY_FRACTION = 0.5f
        private const val LEARNING_RATE = 0.04f
        private const val SLOW_LEARNING_RATE = 0.004f
        private const val VENDOR_SEVERE_MASK = 0x30
        private const val VENDOR_WARNING_MASK = 0x0F
    }
}

/**
 * AiDex lag is not identifiable from raw/auto pairs. No Sibionics-derived lead
 * is applied. The 0..12-minute uncertainty range is a modelling assumption,
 * carried into the interval rather than extrapolated into the central value.
 */
internal class AdaptiveV2LagEstimator {
    val lagMinutes: Double get() = 0.0
    val lagVariance: Double get() = 12.0
    fun reset() = Unit
    fun update(innovation: Double, rate: Double, dtMinutes: Double, trust: Double) = Unit
    fun writeTo(output: DataOutputStream) = output.writeInt(0)
    fun readFrom(input: DataInputStream) { require(input.readInt() == 0) }
    fun isValid(): Boolean = true
}

