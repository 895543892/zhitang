package com.zkcarl.zhitang.data.sensor

/**
 * Probe lifecycle summary for managed sensors — UI-facing snapshot only.
 * Display strings are resolved in Compose via [com.zkcarl.zhitang.ui.sensor.SensorLifecycleCard].
 */
data class CalibrationHistoryRow(
    val atMs: Long,
    val meterMgdl: Float,
    val sensorMgdl: Float?,
) {
    val errorMgdl: Float? get() = sensorMgdl?.let { it - meterMgdl }
}

enum class SensorLifetimeStatusKind {
    UNKNOWN,
    EXPIRED,
    HOURS_LEFT,
    DAYS_LEFT,
}

enum class CalibrationHealthKind {
    STABLE,
    DRIFT,
    LARGE_ERROR,
}

enum class SignalNoiseKind {
    FAIR,
    WEAK,
}

data class SensorLifecycleSnapshot(
    val displayName: String,
    val serial: String?,
    val startedAtMs: Long?,
    /** Countdown end (accepted maxActive when known). */
    val expiresAtMs: Long?,
    val remainingHours: Float?,
    /** 0–100 signal quality heuristic; null when unknown. */
    val signalQualityPercent: Int?,
    val recentCalibrations: List<CalibrationHistoryRow>,
    val meanAbsCalibrationErrorMgdl: Float?,
    /** Rated wear end when it differs from [expiresAtMs] (extended lifetime). */
    val ratedExpiresAtMs: Long? = null,
    /** One-line expiry behaviour for this vendor (resource id), or 0 if none. */
    val expiryBehaviourResId: Int = 0,
) {
    val lifetimeStatusKind: SensorLifetimeStatusKind
        get() {
            val hours = remainingHours ?: return SensorLifetimeStatusKind.UNKNOWN
            return when {
                hours <= 0f -> SensorLifetimeStatusKind.EXPIRED
                hours < 24f -> SensorLifetimeStatusKind.HOURS_LEFT
                else -> SensorLifetimeStatusKind.DAYS_LEFT
            }
        }

    val lifetimeStatusAmount: Int
        get() {
            val hours = remainingHours ?: return 0
            return when (lifetimeStatusKind) {
                SensorLifetimeStatusKind.HOURS_LEFT -> hours.toInt().coerceAtLeast(0)
                SensorLifetimeStatusKind.DAYS_LEFT -> (hours / 24f).toInt().coerceAtLeast(1)
                else -> 0
            }
        }

    val pastRatedWear: Boolean
        get() {
            val rated = ratedExpiresAtMs ?: return false
            val now = System.currentTimeMillis()
            return now >= rated && (expiresAtMs == null || now < expiresAtMs)
        }

    val calibrationHealthKind: CalibrationHealthKind?
        get() {
            val mae = meanAbsCalibrationErrorMgdl ?: return null
            return when {
                mae < 15f -> CalibrationHealthKind.STABLE
                mae < 30f -> CalibrationHealthKind.DRIFT
                else -> CalibrationHealthKind.LARGE_ERROR
            }
        }

    val signalNoiseKind: SignalNoiseKind?
        get() {
            val q = signalQualityPercent ?: return null
            return when {
                q >= 70 -> null
                q >= 40 -> SignalNoiseKind.FAIR
                else -> SignalNoiseKind.WEAK
            }
        }
}

object SensorLifecycleBoard {
    fun build(
        displayName: String,
        serial: String?,
        startedAtMs: Long?,
        expiresAtMs: Long?,
        nowMs: Long,
        signalQualityPercent: Int?,
        calibrations: List<CalibrationHistoryRow>,
        ratedExpiresAtMs: Long? = null,
        expiryBehaviourResId: Int = 0,
    ): SensorLifecycleSnapshot {
        val remaining = expiresAtMs?.let { (it - nowMs) / 3_600_000f }
        val recent = calibrations.sortedByDescending { it.atMs }.take(8)
        val mae = recent.mapNotNull { it.errorMgdl?.let { e -> kotlin.math.abs(e) } }
            .takeIf { it.isNotEmpty() }
            ?.average()
            ?.toFloat()
        return SensorLifecycleSnapshot(
            displayName = displayName,
            serial = serial,
            startedAtMs = startedAtMs,
            expiresAtMs = expiresAtMs,
            remainingHours = remaining,
            signalQualityPercent = signalQualityPercent?.coerceIn(0, 100),
            recentCalibrations = recent,
            meanAbsCalibrationErrorMgdl = mae,
            ratedExpiresAtMs = ratedExpiresAtMs,
            expiryBehaviourResId = expiryBehaviourResId,
        )
    }
}
