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
internal typealias AdaptiveV2TelemetryModel = com.zkcarl.zhitang.drivers.adaptive2.AdaptiveV2TelemetryModel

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
internal class AdaptiveV2LagEstimator :
    com.zkcarl.zhitang.drivers.adaptive2.AdaptiveV2LagEstimatorApi {
    override var lagMinutes = PRIOR_LAG_MINUTES
        private set

    private var correlation = 0.0

    override fun reset() {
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
    override fun update(
        @Suppress("UNUSED_PARAMETER") innovation: Double,
        @Suppress("UNUSED_PARAMETER") rate: Double,
        @Suppress("UNUSED_PARAMETER") dtMinutes: Double,
        @Suppress("UNUSED_PARAMETER") trust: Double,
    ) = Unit

    override fun writeTo(output: DataOutputStream) {
        output.writeDouble(lagMinutes)
        output.writeDouble(correlation)
    }

    override fun readFrom(input: DataInputStream) {
        lagMinutes = input.readDouble()
        correlation = input.readDouble()
    }

    override fun isValid(): Boolean = lagMinutes.isFinite() && lagMinutes in MIN_LAG_MINUTES..MAX_LAG_MINUTES &&
        correlation.isFinite() && abs(correlation) <= CORRELATION_CLAMP * 1.001

    /**
     * Variance of the lag estimate, in minutes squared.
     *
     * Propagated into the reported glucose variance as v²·var(τ), so a fast
     * trajectory under a poorly-known lag widens the interval instead of
     * letting the median make a confident anticipatory excursion.
     */
    override val lagVariance: Double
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

