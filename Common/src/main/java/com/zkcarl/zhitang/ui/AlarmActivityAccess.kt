package com.zkcarl.zhitang.ui

import android.content.Context
import android.content.Intent

/**
 * The variant's full-screen alarm activity as `src/main` needs it (plan P1/Q1,
 * category S).
 *
 * [com.zkcarl.zhitang.Notify] used to resolve `com.zkcarl.zhitang.ui.AlarmActivity` by name
 * and [com.zkcarl.zhitang.receivers.AlarmLaunchReceiver] imported the class directly;
 * both flavours have their own `AlarmActivity`, so shared code named a variant
 * class. Each flavour registers its implementation from
 * `Specific.registerBridges`, and callers build the Intent through [AlarmActivityAccess].
 */
fun interface AlarmActivityHost {
    /** A bare Intent bound to the flavour's AlarmActivity; callers add the extras. */
    fun newAlarmActivityIntent(context: Context): Intent
}

object AlarmActivityAccess {
    fun isAcknowledged(intent: Intent): Boolean {
        if (intent.getStringExtra(com.zkcarl.zhitang.Notify.EXTRA_CUSTOM_ALERT_ID) != null) return false
        val kind = intent.getIntExtra("EXTRA_ALERT_TYPE_ID", -1)
        val type = com.zkcarl.zhitang.alerts.AlertType.fromId(kind) ?: return false
        if (com.zkcarl.zhitang.alerts.AlertStateTracker.isManualTestActive(type)) return false
        return com.zkcarl.zhitang.WearAlertSync.shouldCloseAlarm(kind,
            intent.getLongExtra(com.zkcarl.zhitang.WearAlertSync.EXTRA_PRESENTED_AT_MS, 0))
    }

    private var observerOwner: Any? = null
    private var observerKind = -1
    private var onAcknowledgement: (() -> Unit)? = null

    fun observeAcknowledgement(owner: Any, kind: Int, callback: () -> Unit) {
        observerOwner = owner
        observerKind = kind
        onAcknowledgement = callback
    }

    fun removeObserver(owner: Any) {
        if (observerOwner === owner) {
            observerOwner = null
            onAcknowledgement = null
        }
    }

    fun acknowledge(kind: Int) {
        if (observerKind == kind) onAcknowledgement?.invoke()
    }

    @Volatile
    private var host: AlarmActivityHost? = null

    @JvmStatic
    fun register(host: AlarmActivityHost) {
        this.host = host
    }

    /** Registration-completeness check (plan §6 Q1). */
    @JvmStatic
    fun isRegistered(): Boolean = host != null

    /**
     * Null where the flavour has no full-screen alarm UI, so the caller keeps its
     * notification fallback. That is the old `ClassNotFoundException` path.
     */
    @JvmStatic
    fun newIntent(context: Context): Intent? = host?.newAlarmActivityIntent(context)
}
