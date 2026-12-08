package com.zkcarl.zhitang.alerts

/**
 * Presentation severity for notifications / in-app banners.
 * Warning = predictive or slow climb; Urgent = already out of range.
 */
enum class AlertSeverity {
    INFO,
    WARNING,
    URGENT,
}

object AlertSeverityPolicy {
    fun of(type: AlertType): AlertSeverity = when (type) {
        AlertType.VERY_LOW, AlertType.VERY_HIGH -> AlertSeverity.URGENT
        AlertType.LOW, AlertType.HIGH, AlertType.PERSISTENT_HIGH,
        AlertType.FALLING_FAST, AlertType.RISING_FAST -> AlertSeverity.URGENT
        AlertType.PRE_LOW, AlertType.PRE_HIGH, AlertType.MISSED_READING,
        AlertType.SENSOR_EXPIRY, AlertType.LOSS -> AlertSeverity.WARNING
        AlertType.AVAILABLE, AlertType.AMOUNT, AlertType.SIGNAL_RESTORED -> AlertSeverity.INFO
    }

    fun titlePrefixZh(severity: AlertSeverity): String = when (severity) {
        AlertSeverity.URGENT -> "紧急"
        AlertSeverity.WARNING -> "预警"
        AlertSeverity.INFO -> "提示"
    }

    /** Relative vibration weight for OEM patterns (1=soft, 3=strong). */
    fun vibrationWeight(severity: AlertSeverity): Int = when (severity) {
        AlertSeverity.URGENT -> 3
        AlertSeverity.WARNING -> 2
        AlertSeverity.INFO -> 1
    }
}
