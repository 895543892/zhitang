package com.zkcarl.zhitang.drivers.adaptive2

/**
 * Behavioural knobs that differ between Sibionics Adaptive V2 and the AiDex
 * fork. Algorithm structure stays shared in [AdaptiveV2EstimatorCore].
 */
internal data class AdaptiveV2EstimatorProfile(
    val defaultFactorySensitivity: Float,
    val missingTemperatureQuality: Float,
    /** Share of (τ·rate)² added to reported glucose variance; 0 disables. */
    val unmodelledLeadShare: Double,
    /** AiDex folds fingersticks into cold-start / gap reinit; Sibionics waits. */
    val applyReferencesOnColdStart: Boolean,
    /** AiDex also accepts references up to 1 minute before the sample. */
    val acceptReferenceOneMinutePast: Boolean,
    /**
     * AiDex seeds LOG_S/BIAS from retained priors and deconvolves the start
     * level; Sibionics starts from the observation with zero sensor priors.
     */
    val seedSensorPriorsOnInitialize: Boolean,
)

internal object AdaptiveV2EstimatorProfiles {
    val SIBIONICS = AdaptiveV2EstimatorProfile(
        defaultFactorySensitivity = 1.27f,
        missingTemperatureQuality = 0.25f,
        unmodelledLeadShare = 1.0,
        applyReferencesOnColdStart = false,
        acceptReferenceOneMinutePast = false,
        seedSensorPriorsOnInitialize = false,
    )

    val AIDEX = AdaptiveV2EstimatorProfile(
        defaultFactorySensitivity = 1f,
        missingTemperatureQuality = 1f,
        unmodelledLeadShare = 0.0,
        applyReferencesOnColdStart = true,
        acceptReferenceOneMinutePast = true,
        seedSensorPriorsOnInitialize = true,
    )
}
