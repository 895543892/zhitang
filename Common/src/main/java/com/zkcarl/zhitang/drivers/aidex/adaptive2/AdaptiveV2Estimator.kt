// AiDex-specific fork of Sibionics Adaptive V2. Keep changes in this package.
package com.zkcarl.zhitang.drivers.aidex.adaptive2

internal typealias AdaptiveV2Sample =
    com.zkcarl.zhitang.drivers.adaptive2.AdaptiveV2Sample
internal typealias AdaptiveV2Reference =
    com.zkcarl.zhitang.drivers.adaptive2.AdaptiveV2Reference

/**
 * AiDex Adaptive V2 estimator — shared IMM/EKF core with the AiDex profile
 * (no physiological lead, cold-start references, retained sensor priors).
 */
internal class AdaptiveV2Estimator : com.zkcarl.zhitang.drivers.adaptive2.AdaptiveV2EstimatorCore(
    profile = com.zkcarl.zhitang.drivers.adaptive2.AdaptiveV2EstimatorProfiles.AIDEX,
    lagEstimator = AdaptiveV2LagEstimator(),
)
