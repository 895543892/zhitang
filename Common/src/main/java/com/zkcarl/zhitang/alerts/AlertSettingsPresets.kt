package com.zkcarl.zhitang.alerts

/**
 * First-run alert bundles. Each preset is a full [AlertConfig] map so a new
 * user can pick one chip instead of editing a dozen thresholds. Advanced
 * settings still expose every type after the pick.
 *
 * Thresholds follow the project's [AlertDefaults] plus common CGM / Nightscout
 * habits: night packs warn earlier on lows and gaps; quiet packs raise bars
 * and mute forecasts.
 */
enum class AlertSettingsPreset(val id: String) {
    STANDARD("standard"),
    NIGHT_SENSITIVE("night_sensitive"),
    QUIET("quiet");

    companion object {
        fun fromId(raw: String?): AlertSettingsPreset? =
            entries.firstOrNull { it.id == raw }
    }
}

object AlertSettingsPresets {

    // --- Night: warn earlier on lows, keep highs a bit higher so mild highs
    // don't steal sleep. mmol / mg/dL pairs stay in lockstep (*18).
    const val NIGHT_LOW_MMOL = 4.0f
    const val NIGHT_LOW_MGDL = 72f
    const val NIGHT_VERY_LOW_MMOL = 3.3f
    const val NIGHT_VERY_LOW_MGDL = 60f
    const val NIGHT_HIGH_MMOL = 10.0f
    const val NIGHT_HIGH_MGDL = 180f
    const val NIGHT_VERY_HIGH_MMOL = 13.9f
    const val NIGHT_VERY_HIGH_MGDL = 250f
    const val NIGHT_PRE_LOW_MMOL = 4.4f
    const val NIGHT_PRE_LOW_MGDL = 80f
    const val NIGHT_FORECAST_MINUTES = 30
    const val NIGHT_MISSED_READING_MINUTES = 20
    const val NIGHT_LOSS_MINUTES = 20

    // --- Quiet: only more severe bands; forecasts and trend counters off.
    const val QUIET_LOW_MMOL = 3.3f
    const val QUIET_LOW_MGDL = 60f
    const val QUIET_VERY_LOW_MMOL = 3.0f
    const val QUIET_VERY_LOW_MGDL = 54f
    const val QUIET_HIGH_MMOL = 13.9f
    const val QUIET_HIGH_MGDL = 250f
    const val QUIET_VERY_HIGH_MMOL = 16.7f
    const val QUIET_VERY_HIGH_MGDL = 300f

    fun configsFor(preset: AlertSettingsPreset, isMmol: Boolean): List<AlertConfig> =
        AlertType.settingsEntries.map { configFor(preset, it, isMmol) }

    fun configFor(preset: AlertSettingsPreset, type: AlertType, isMmol: Boolean): AlertConfig {
        val base = AlertDefaults.defaultConfig(type, isMmol)
        return when (preset) {
            AlertSettingsPreset.STANDARD -> base
            AlertSettingsPreset.NIGHT_SENSITIVE -> nightConfig(base, type, isMmol)
            AlertSettingsPreset.QUIET -> quietConfig(base, type, isMmol)
        }
    }

    /**
     * Apply a preset: write every settings entry, remember the selection, and
     * return the configs that were saved (for in-memory UI maps).
     */
    fun apply(preset: AlertSettingsPreset, isMmol: Boolean): List<AlertConfig> {
        val configs = configsFor(preset, isMmol)
        configs.forEach { AlertRepository.saveConfig(it) }
        AlertRepository.saveSettingsPreset(preset)
        return configs
    }

    private fun nightConfig(base: AlertConfig, type: AlertType, isMmol: Boolean): AlertConfig =
        when (type) {
            AlertType.LOW -> base.copy(
                enabled = true,
                threshold = if (isMmol) NIGHT_LOW_MMOL else NIGHT_LOW_MGDL,
                overrideDND = true,
                defaultSnoozeMinutes = 10,
            )
            AlertType.VERY_LOW -> base.copy(
                enabled = true,
                threshold = if (isMmol) NIGHT_VERY_LOW_MMOL else NIGHT_VERY_LOW_MGDL,
                overrideDND = true,
                flashEnabled = true,
                defaultSnoozeMinutes = 5,
            )
            AlertType.HIGH -> base.copy(
                enabled = true,
                threshold = if (isMmol) NIGHT_HIGH_MMOL else NIGHT_HIGH_MGDL,
                defaultSnoozeMinutes = 45,
            )
            AlertType.VERY_HIGH -> base.copy(
                enabled = true,
                threshold = if (isMmol) NIGHT_VERY_HIGH_MMOL else NIGHT_VERY_HIGH_MGDL,
                overrideDND = true,
                defaultSnoozeMinutes = 30,
            )
            AlertType.PRE_LOW -> base.copy(
                enabled = true,
                threshold = if (isMmol) NIGHT_PRE_LOW_MMOL else NIGHT_PRE_LOW_MGDL,
                forecastMinutes = NIGHT_FORECAST_MINUTES,
                defaultSnoozeMinutes = 15,
            )
            AlertType.PRE_HIGH -> base.copy(enabled = false)
            AlertType.FALLING_FAST -> base.copy(enabled = true, defaultSnoozeMinutes = 15)
            AlertType.RISING_FAST -> base.copy(enabled = false)
            AlertType.MISSED_READING -> base.copy(
                enabled = true,
                durationMinutes = NIGHT_MISSED_READING_MINUTES,
                defaultSnoozeMinutes = 20,
            )
            AlertType.LOSS -> base.copy(
                enabled = true,
                durationMinutes = NIGHT_LOSS_MINUTES,
                deliveryMode = AlertDeliveryMode.NOTIFICATION_ONLY,
                defaultSnoozeMinutes = 20,
            )
            AlertType.SIGNAL_RESTORED -> base.copy(enabled = true)
            AlertType.SENSOR_EXPIRY -> base.copy(enabled = true)
            AlertType.PERSISTENT_HIGH -> base.copy(enabled = false)
            else -> base
        }

    private fun quietConfig(base: AlertConfig, type: AlertType, isMmol: Boolean): AlertConfig =
        when (type) {
            AlertType.LOW -> base.copy(
                enabled = true,
                threshold = if (isMmol) QUIET_LOW_MMOL else QUIET_LOW_MGDL,
                deliveryMode = AlertDeliveryMode.SYSTEM_ALARM,
                overrideDND = false,
                defaultSnoozeMinutes = 30,
            )
            AlertType.VERY_LOW -> base.copy(
                enabled = true,
                threshold = if (isMmol) QUIET_VERY_LOW_MMOL else QUIET_VERY_LOW_MGDL,
                deliveryMode = AlertDeliveryMode.SYSTEM_ALARM,
                overrideDND = true,
                flashEnabled = true,
                defaultSnoozeMinutes = 15,
            )
            AlertType.HIGH -> base.copy(
                enabled = true,
                threshold = if (isMmol) QUIET_HIGH_MMOL else QUIET_HIGH_MGDL,
                deliveryMode = AlertDeliveryMode.NOTIFICATION_ONLY,
                overrideDND = false,
                defaultSnoozeMinutes = 60,
            )
            AlertType.VERY_HIGH -> base.copy(
                enabled = true,
                threshold = if (isMmol) QUIET_VERY_HIGH_MMOL else QUIET_VERY_HIGH_MGDL,
                deliveryMode = AlertDeliveryMode.SYSTEM_ALARM,
                overrideDND = false,
                defaultSnoozeMinutes = 45,
            )
            AlertType.PRE_LOW,
            AlertType.PRE_HIGH,
            AlertType.FALLING_FAST,
            AlertType.RISING_FAST,
            AlertType.MISSED_READING,
            AlertType.LOSS,
            AlertType.SIGNAL_RESTORED,
            AlertType.PERSISTENT_HIGH,
            AlertType.SENSOR_EXPIRY -> base.copy(enabled = false)
            else -> base.copy(enabled = false)
        }
}
