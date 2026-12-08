package com.zkcarl.zhitang.data.sensor

/**
 * Probe lifecycle summary for Ottai / Libre style sensors — UI-facing snapshot only.
 */
data class CalibrationHistoryRow(
    val atMs: Long,
    val meterMgdl: Float,
    val sensorMgdl: Float?,
) {
    val errorMgdl: Float? get() = sensorMgdl?.let { it - meterMgdl }
}

data class SensorLifecycleSnapshot(
    val displayName: String,
    val serial: String?,
    val startedAtMs: Long?,
    val expiresAtMs: Long?,
    val remainingHours: Float?,
    /** 0–100 signal quality heuristic; null when unknown. */
    val signalQualityPercent: Int?,
    val recentCalibrations: List<CalibrationHistoryRow>,
    val meanAbsCalibrationErrorMgdl: Float?,
    val ignoreExpiryExperimental: Boolean,
) {
    val statusZh: String
        get() {
            val hours = remainingHours
            return when {
                hours == null -> "剩余时长未知"
                hours <= 0f -> if (ignoreExpiryExperimental) "已到期（实验：忽略到期仍在用）" else "已到期"
                hours < 24f -> "剩余约 ${hours.toInt()} 小时"
                else -> "剩余约 ${(hours / 24f).toInt()} 天"
            }
        }

    /** Quiet health tips for the sensor centre — status text, not banners. */
    val calibrationHealthZh: String?
        get() {
            val mae = meanAbsCalibrationErrorMgdl ?: return null
            return when {
                mae < 15f -> "校正健康：近次偏差稳定"
                mae < 30f -> "校正健康：偶有漂移，建议增加指尖比对"
                else -> "校正健康：偏差偏大，建议复核校准"
            }
        }

    val noiseHintZh: String?
        get() {
            val q = signalQualityPercent ?: return null
            return when {
                q >= 70 -> null
                q >= 40 -> "噪声提示：信号一般，曲线可能抖动"
                else -> "噪声提示：信号偏弱，读数可信度下降"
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
        ignoreExpiryExperimental: Boolean,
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
            ignoreExpiryExperimental = ignoreExpiryExperimental,
        )
    }
}
