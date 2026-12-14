package com.zkcarl.zhitang.drivers.sibionics.adaptive2

internal typealias AdaptiveV2Sample =
    com.zkcarl.zhitang.drivers.adaptive2.AdaptiveV2Sample
internal typealias AdaptiveV2Reference =
    com.zkcarl.zhitang.drivers.adaptive2.AdaptiveV2Reference

/**
 * Sibionics Adaptive V2 estimator — shared IMM/EKF core with the Sibionics
 * profile (measured lag prior, unmodelled-lead variance, factory sensitivity
 * 1.27).
 */
internal class AdaptiveV2Estimator : com.zkcarl.zhitang.drivers.adaptive2.AdaptiveV2EstimatorCore(
    profile = com.zkcarl.zhitang.drivers.adaptive2.AdaptiveV2EstimatorProfiles.SIBIONICS,
    lagEstimator = AdaptiveV2LagEstimator(),
)
