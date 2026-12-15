package com.zkcarl.zhitang.receivers

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.zkcarl.zhitang.Log
import com.zkcarl.zhitang.alerts.HypoRetestReminder

/**
 * Fires the 15-minute hypo retest reminder scheduled from the alarm "Treated (15g)" action.
 */
class HypoRetestReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != ACTION_RETEST) return
        try {
            HypoRetestReminder.showNow(context)
        } catch (t: Throwable) {
            if (t is VirtualMachineError) throw t
            Log.stack(LOG_ID, "hypo retest reminder", t)
        }
    }

    companion object {
        private const val LOG_ID = "HypoRetestReminder"
        const val ACTION_RETEST = "com.zkcarl.zhitang.action.HYPO_RETEST_REMINDER"
    }
}
