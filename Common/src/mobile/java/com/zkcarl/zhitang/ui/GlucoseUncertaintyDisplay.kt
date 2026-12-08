package com.zkcarl.zhitang.ui

import android.content.Context
import com.zkcarl.zhitang.data.settings.UncertaintySettingsRepository

/** Dashboard uncertainty visibility. Stored estimator intervals are unaffected by this preference. */
object GlucoseUncertaintyDisplay {
    fun isRibbonEnabled(context: Context): Boolean =
        UncertaintySettingsRepository(context).isRibbonEnabled

    fun setRibbonEnabled(context: Context, enabled: Boolean) {
        runCatching { UncertaintySettingsRepository(context).setRibbonEnabled(enabled) }
        com.zkcarl.zhitang.UiRefreshBus.requestStatusRefresh()
    }
}
