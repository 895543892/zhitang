package com.zkcarl.zhitang.drivers.adaptive2

import java.io.DataInputStream
import java.io.DataOutputStream
import kotlin.math.abs
import kotlin.math.exp
import kotlin.math.ln
import kotlin.math.max
import kotlin.math.min

internal data class AdaptiveV2Telemetry(
    val temperatureQuality: Float,
    val impedanceQuality: Float,
    val impedanceDisturbance: Float,
    val vendorArtifactHint: Float,
    /** Multiplier applied to measurement variance; ≥ 1. */
    val noiseInflation: Float,
    val severe: Boolean,
)

internal class AdaptiveV2NoiseModel {
    /** Adapted baseline measurement variance, mmol²/L². */
    var measurementVariance = INITIAL_VARIANCE
        private set

    fun reset() {
        measurementVariance = INITIAL_VARIANCE
    }

    /**
     * Effective variance for this sample, before the robust weight.
     *
     * Sensor age matters: a fresh sensor is genuinely noisier and its factory
     * calibration is least settled, so early samples are trusted less.
     */
    fun observationVariance(telemetry: AdaptiveV2Telemetry, sensorAgeMinutes: Int): Double {
        val warmupFactor = if (sensorAgeMinutes >= WARMUP_MINUTES) {
            1.0
        } else {
            val progress = sensorAgeMinutes.toDouble() / WARMUP_MINUTES
            1.0 + WARMUP_NOISE_MULTIPLIER * (1.0 - progress)
        }
        return measurementVariance * telemetry.noiseInflation * warmupFactor
    }

    /**
     * Student-t robust weight w = (ν+1)/(ν+d²), where d² is the squared
     * normalised innovation. Dividing the variance by w is one IRLS step of the
     * t-likelihood and reduces to the Gaussian update when the residual is small.
     */
    fun robustWeight(normalisedSquared: Double): Double =
        (DEGREES_OF_FREEDOM + 1.0) / (DEGREES_OF_FREEDOM + max(normalisedSquared, 0.0))

    /** Log density of a Student-t innovation; used for the mode likelihoods. */
    fun logLikelihood(innovation: Double, innovationVariance: Double): Double {
        val s = max(innovationVariance, MIN_VARIANCE)
        val normalisedSquared = innovation * innovation / s
        return LOG_T_NORMALISER - 0.5 * ln(s) -
            0.5 * (DEGREES_OF_FREEDOM + 1.0) * ln(1.0 + normalisedSquared / DEGREES_OF_FREEDOM)
    }

    /**
     * Adapts the baseline variance toward the observed innovation statistics.
     *
     * Two guards matter more than the rate. The bounds stop the model from
     * learning an enormous variance and going permanently deaf; and adaptation
     * is suppressed while the artifact hypothesis is strong, so a transient
     * event is not mistaken for a permanent change in sensor noise.
     */
    fun adapt(
        innovation: Double,
        priorVariance: Double,
        artifactProbability: Float,
        learningEnabled: Boolean,
    ) {
        if (!learningEnabled || !innovation.isFinite() || !priorVariance.isFinite()) return
        val suppression = (1.0 - artifactProbability.toDouble()).coerceIn(0.0, 1.0)
        if (suppression < MIN_ADAPT_SUPPRESSION) return
        val residual = innovation * innovation - priorVariance
        val target = (measurementVariance + residual).coerceIn(MIN_VARIANCE, MAX_VARIANCE)
        val rate = ADAPT_RATE * suppression
        measurementVariance = (measurementVariance + rate * (target - measurementVariance))
            .coerceIn(MIN_VARIANCE, MAX_VARIANCE)
    }

    fun writeTo(output: DataOutputStream) = output.writeDouble(measurementVariance)

    fun readFrom(input: DataInputStream) {
        measurementVariance = input.readDouble()
    }

    fun isValid(): Boolean = measurementVariance.isFinite() &&
        measurementVariance in MIN_VARIANCE..MAX_VARIANCE

    companion object {
        /** ν = 4: heavy enough to survive real CGM outliers, light enough to stay efficient. */
        const val DEGREES_OF_FREEDOM = 4.0

        const val INITIAL_VARIANCE = 0.030
        const val MIN_VARIANCE = 0.004
        const val MAX_VARIANCE = 1.6

        private const val ADAPT_RATE = 0.012
        private const val MIN_ADAPT_SUPPRESSION = 0.45
        private const val WARMUP_MINUTES = 120
        private const val WARMUP_NOISE_MULTIPLIER = 3.0

        // log Γ((ν+1)/2) − log Γ(ν/2) − ½log(νπ) for ν = 4.
        private val LOG_T_NORMALISER = run {
            val nu = DEGREES_OF_FREEDOM
            lnGamma((nu + 1.0) / 2.0) - lnGamma(nu / 2.0) - 0.5 * ln(nu * Math.PI)
        }

        /** Lanczos approximation; evaluated once for the fixed ν above. */
        private fun lnGamma(x: Double): Double {
            val coefficients = doubleArrayOf(
                76.18009172947146, -86.50532032941677, 24.01409824083091,
                -1.231739572450155, 0.1208650973866179e-2, -0.5395239384953e-5,
            )
            var y = x
            val tmp = x + 5.5 - (x + 0.5) * ln(x + 5.5)
            var series = 1.000000000190015
            for (coefficient in coefficients) {
                y += 1.0
                series += coefficient / y
            }
            return -tmp + ln(2.5066282746310005 * series / x)
        }
    }
}


internal object AdaptiveV2ObservationModel {
    /**
     * The calibrated observation constrains the *displayed* level directly.
     *
     * It used to read [V2.I], the interstitial compartment, which sits behind
     * [V2.B] through a first-order lag. That put a low-pass stage in front of
     * the output: the observation could only reach the displayed state through
     * the B/I covariance, so each minute's movement arrived attenuated and the
     * remainder arrived later. Measured on the device trace, the median
     * same-minute step response was 0.85 and a fifth of all moving minutes
     * delivered under half their move — the temporal smearing seen at 14:18,
     * where the observation moved +0.46 and the estimate +0.24.
     *
     * No smoothing was ever asked for. Reading [V2.B] makes a valid new minute
     * constrain the level on that minute, at full gain. Drift correction,
     * artifact rejection and uncertainty all still act here; what is gone is
     * the compartment that made a current observation arrive late.
     *
     * [V2.I] remains in the state as the trailing interstitial estimate, which
     * is what a lead correction is computed against — a correction applied on
     * top of a current level, never a filter in front of it.
     */
    fun jacobian(out: DoubleArray, state: DoubleArray) {
        val sensitivity = exp(state[V2.LOG_S].coerceIn(MIN_LOG_S, MAX_LOG_S))
        out.fill(0.0)
        out[V2.B] = sensitivity
        out[V2.LOG_S] = sensitivity * state[V2.B]
        out[V2.BIAS] = 1.0
        out[V2.ARTIFACT] = 1.0
    }

    fun predicted(state: DoubleArray): Double {
        val sensitivity = exp(state[V2.LOG_S].coerceIn(MIN_LOG_S, MAX_LOG_S))
        return sensitivity * state[V2.B] + state[V2.BIAS] + state[V2.ARTIFACT]
    }

    /** Reference (fingerstick) anchors observe blood-equivalent glucose directly. */
    fun referenceJacobian(out: DoubleArray) {
        out.fill(0.0)
        out[V2.B] = 1.0
    }

    fun clampSensorStates(state: DoubleArray) {
        state[V2.LOG_S] = state[V2.LOG_S].coerceIn(MIN_LOG_S, MAX_LOG_S)
        state[V2.BIAS] = state[V2.BIAS].coerceIn(MIN_BIAS, MAX_BIAS)
        state[V2.ARTIFACT] = state[V2.ARTIFACT].coerceIn(MIN_ARTIFACT, MAX_ARTIFACT)
        state[V2.B] = state[V2.B].coerceIn(MIN_GLUCOSE, MAX_GLUCOSE)
        state[V2.I] = state[V2.I].coerceIn(MIN_GLUCOSE, MAX_GLUCOSE)
        state[V2.V] = state[V2.V].coerceIn(-MAX_RATE, MAX_RATE)
        state[V2.ACC] = state[V2.ACC].coerceIn(-MAX_ACCELERATION, MAX_ACCELERATION)
    }

    /** ±25% sensitivity: beyond this the sensor is not usable, not mis-calibrated. */
    private const val MIN_LOG_S = -0.29
    private const val MAX_LOG_S = 0.22
    private const val MIN_BIAS = -2.5
    private const val MAX_BIAS = 2.5
    private const val MIN_ARTIFACT = -8.0
    private const val MAX_ARTIFACT = 8.0

    const val MIN_GLUCOSE = 0.6
    const val MAX_GLUCOSE = 35.0
    private const val MAX_RATE = 0.8
    private const val MAX_ACCELERATION = 0.25

    fun isStateValid(state: DoubleArray): Boolean {
        for (value in state) if (!value.isFinite()) return false
        return state[V2.B] in MIN_GLUCOSE..MAX_GLUCOSE &&
            state[V2.I] in MIN_GLUCOSE..MAX_GLUCOSE &&
            abs(state[V2.V]) <= MAX_RATE * 1.001 &&
            state[V2.LOG_S] in MIN_LOG_S * 1.001..MAX_LOG_S * 1.001 &&
            state[V2.BIAS] in MIN_BIAS * 1.001..MAX_BIAS * 1.001
    }

    fun sensitivityOf(state: DoubleArray): Float =
        exp(state[V2.LOG_S].coerceIn(MIN_LOG_S, MAX_LOG_S)).toFloat()

    fun softLimit(value: Double, limit: Double): Double = min(abs(value), limit) * (if (value < 0) -1.0 else 1.0)
}
