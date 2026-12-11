package com.zkcarl.zhitang.receivers

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.zkcarl.zhitang.CustomAlertAccess
import com.zkcarl.zhitang.Log
import com.zkcarl.zhitang.Notify
import com.zkcarl.zhitang.alerts.AlertRepository
import com.zkcarl.zhitang.alerts.AlertType

/**
 * Handles notification actions for alerts (snooze, dismiss, ignore) on both
 * flavours. Custom alerts go through [CustomAlertAccess], which forwards to the
 * engine the phone registers at startup and no-ops where none is registered.
 */
class AlarmActionReceiver : BroadcastReceiver() {

    companion object {
        private const val LOG_ID = "AlarmActionReceiver"
        const val ACTION_SNOOZE = "com.zkcarl.zhitang.ACTION_SNOOZE"
        const val ACTION_DISMISS = "com.zkcarl.zhitang.ACTION_DISMISS"
        const val ACTION_IGNORE = "com.zkcarl.zhitang.ACTION_IGNORE"
        /** Non-exported stop path for ringing glucose alarms (was on exported NumAlarm). */
        const val ACTION_STOP_ALARM = "com.zkcarl.zhitang.ACTION_STOP_ALARM"
        const val EXTRA_ALERT_TYPE_ID = "alert_type_id"
        const val EXTRA_SNOOZE_MINUTES = "snooze_minutes"
    }

    override fun onReceive(context: Context, intent: Intent) {
        val customAlertId = intent.getStringExtra(Notify.EXTRA_CUSTOM_ALERT_ID)
        val fallbackAlertTypeId = intent.getIntExtra(EXTRA_ALERT_TYPE_ID, -1)

        when (intent.action) {
            ACTION_STOP_ALARM -> {
                Log.i(LOG_ID, "Stop Alarm")
                Notify.stopalarm()
            }

            ACTION_DISMISS -> {
                val kind = fallbackAlertTypeId.takeIf { it >= 0 } ?: Notify.resolveAlertKind(-1)
                com.zkcarl.zhitang.alerts.AlarmDeliveryJournal.noteAcknowledged(kind, customAlertId)
                com.zkcarl.zhitang.alerts.AlertActions.handle(kind, customAlertId)
            }

            ACTION_SNOOZE -> {
                val kind = fallbackAlertTypeId.takeIf { it >= 0 } ?: Notify.resolveAlertKind(-1)
                val minutes = if (intent.hasExtra(EXTRA_SNOOZE_MINUTES)) {
                    intent.getIntExtra(EXTRA_SNOOZE_MINUTES, 15)
                } else com.zkcarl.zhitang.alerts.AlertActions.defaultSnoozeMinutes(kind, customAlertId)
                com.zkcarl.zhitang.alerts.AlarmDeliveryJournal.noteAcknowledged(kind, customAlertId)
                com.zkcarl.zhitang.alerts.AlertActions.handle(kind, customAlertId, minutes)
            }

            ACTION_IGNORE -> {
                Log.i(LOG_ID, "Ignore action received for alert type: $fallbackAlertTypeId")
                Notify.cancelQueuedAlarmActivityLaunch(
                    Notify.resolveAlertKind(fallbackAlertTypeId),
                    customAlertId,
                    "notification-ignore"
                )
                Notify.stopalarm()
                if (customAlertId != null) {
                    CustomAlertAccess.ignoreAlert(customAlertId)
                }
                Notify.cancelAlertNotification()
            }
        }
    }
}
