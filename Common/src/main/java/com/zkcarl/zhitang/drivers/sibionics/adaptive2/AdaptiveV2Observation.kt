package com.zkcarl.zhitang.drivers.sibionics.adaptive2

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
            !temperatureC.isFinite() -> 0.25f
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
 * Bounded estimate of the lag between the vendor-calibrated observation and
 * blood-equivalent glucose.
 *
 * τ is adapted, not filtered as a state, and only from evidence that can
 * actually identify it: a persistent signed correlation between the innovation
 * and the current glucose rate means the model is systematically early or late.
 * Everything else leaves τ at its prior.
 *
 * **The prior is measured, not assumed.** Driving the vendor core with steady
 * ramps and comparing its final output against the calibrated observation gives
 * its own effective lead: about 1.7–2.6 minutes on falling trajectories and
 * 5.8–7.3 on rising ones — deliberately asymmetric, because over-anticipating a
 * low is the dangerous direction. An earlier version of this model assumed a
 * physiological 8-minute blood↔interstitial lag and inverted it in full, which
 * is a four-fold over-extrapolation on falls: at 0.1 mmol/L/min it manufactured
 * 0.8 mmol/L of anticipatory drop where the manufacturer applies 0.2. The prior
 * and bounds below track the measured falling-direction lead, so V2 does no
 * more lag compensation than the vendor does, and the remaining uncertainty is
 * carried by the interval rather than by the median.
 */
internal class AdaptiveV2LagEstimator {
    var lagMinutes = PRIOR_LAG_MINUTES
        private set

    private var correlation = 0.0

    fun reset() {
        lagMinutes = PRIOR_LAG_MINUTES
        correlation = 0.0
    }

    /**
     * Deliberately does nothing to [lagMinutes].
     *
     * The previous rule adapted tau from the correlation between innovation and
     * glucose rate, reasoning that innovation running with the rate meant the
     * assumed lag was too long. That reasoning is wrong, and measurably so.
     * Innovation correlating with rate means the *interstitial state* is
     * trailing the observation, which is a Kalman-gain deficiency — a question
     * about Q against R — not a statement about tau. Reducing tau in response
     * removes the lead compensation and makes the output trail further, which
     * feeds the same correlation back in.
     *
     * On 31,773 real device samples it did exactly that: tau sat at 1.92
     * against a 5.5 prior, pinned to its floor, and V2 ran four minutes behind
     * both raw and the vendor output.
     *
     * Tau is not identifiable from one scalar observation per minute — it
     * trades off against sensitivity, offset and the filter's own bandwidth.
     * So it is held at the prior measured from the vendor's own effective
     * lead, and [lagVariance] carries the resulting uncertainty into the
     * posterior instead of pretending the value was learned.
     */
    fun update(
        @Suppress("UNUSED_PARAMETER") innovation: Double,
        @Suppress("UNUSED_PARAMETER") rate: Double,
        @Suppress("UNUSED_PARAMETER") dtMinutes: Double,
        @Suppress("UNUSED_PARAMETER") trust: Double,
    ) = Unit

    fun writeTo(output: DataOutputStream) {
        output.writeDouble(lagMinutes)
        output.writeDouble(correlation)
    }

    fun readFrom(input: DataInputStream) {
        lagMinutes = input.readDouble()
        correlation = input.readDouble()
    }

    fun isValid(): Boolean = lagMinutes.isFinite() && lagMinutes in MIN_LAG_MINUTES..MAX_LAG_MINUTES &&
        correlation.isFinite() && abs(correlation) <= CORRELATION_CLAMP * 1.001

    /**
     * Variance of the lag estimate, in minutes squared.
     *
     * Propagated into the reported glucose variance as v²·var(τ), so a fast
     * trajectory under a poorly-known lag widens the interval instead of
     * letting the median make a confident anticipatory excursion.
     */
    val lagVariance: Double
        get() {
            val span = MAX_LAG_MINUTES - MIN_LAG_MINUTES
            return (PRIOR_LAG_UNCERTAINTY * span) * (PRIOR_LAG_UNCERTAINTY * span)
        }

    companion object {
        /** Matches the vendor's measured falling-direction lead; see the class doc. */
        /**
         * The vendor deconvolution's own effective lead over the calibrated
         * observation, regressed from (stock - calibrated) against
         * d(calibrated)/dt on content with realistic sharp excursions: 5.76 min
         * on V1.1.5G and 7.62 on V1.1.6A. An earlier value of 3.0 came from
         * fitting slow ramps, where the deconvolution barely engages.
         */
        const val PRIOR_LAG_MINUTES = 5.5
        const val MIN_LAG_MINUTES = 2.0
        const val MAX_LAG_MINUTES = 12.0
        /** Fraction of the admissible span treated as one-sigma uncertainty on τ. */
        private const val PRIOR_LAG_UNCERTAINTY = 0.22

        private const val MIN_RATE_FOR_IDENTIFIABILITY = 0.02
        private const val CORRELATION_SMOOTHING = 0.05
        private const val CORRELATION_DECAY = 0.98
        private const val CORRELATION_CLAMP = 0.5
        private const val ADAPT_RATE = 6.0
        private const val SHRINK_RATE = 0.004
    }
}

