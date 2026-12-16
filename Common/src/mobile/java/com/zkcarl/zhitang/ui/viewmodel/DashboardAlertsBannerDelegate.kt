package com.zkcarl.zhitang.ui.viewmodel

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.zkcarl.zhitang.R
import com.zkcarl.zhitang.alerts.AlertRepository
import com.zkcarl.zhitang.alerts.CustomAlertRepository
import com.zkcarl.zhitang.rethrowIfFatal

/**
 * Alert master-switch + summary strip previously inline in [DashboardViewModel].
 * Keeps the god-object from absorbing more alert-banner state without a home.
 */
internal class DashboardAlertsBannerDelegate(
    private val onMasterChanged: () -> Unit = {},
) {
    private val _summary = MutableStateFlow("")
    val summary: StateFlow<String> = _summary.asStateFlow()

    private val _masterEnabled = MutableStateFlow(false)
    val masterEnabled: StateFlow<Boolean> = _masterEnabled.asStateFlow()

    fun refreshFromRepositories(context: Context) {
        val anyActive = try {
            AlertRepository.loadAllConfigs().any { it.enabled } ||
                CustomAlertRepository.getAll().any { it.enabled }
        } catch (t: Throwable) {
            rethrowIfFatal(t)
            false
        }
        _masterEnabled.value = anyActive
        _summary.value = if (anyActive) {
            context.getString(R.string.global_active)
        } else {
            context.getString(R.string.global_all_alerts_disabled)
        }
    }

    fun setMasterEnabled(enabled: Boolean, context: Context) {
        try {
            val configs = AlertRepository.loadAllConfigs()
            configs.forEach { config ->
                if (config.enabled != enabled) {
                    AlertRepository.saveConfig(config.copy(enabled = enabled))
                }
            }
            val customAlerts = CustomAlertRepository.getAll()
            val updatedCustomAlerts = customAlerts.map { it.copy(enabled = enabled) }
            if (updatedCustomAlerts != customAlerts) {
                CustomAlertRepository.saveAll(updatedCustomAlerts)
            }
        } catch (t: Throwable) {
            rethrowIfFatal(t)
            throw t
        }
        _masterEnabled.value = enabled
        _summary.value = if (enabled) {
            context.getString(R.string.global_active)
        } else {
            context.getString(R.string.global_all_alerts_disabled)
        }
        onMasterChanged()
    }
}
