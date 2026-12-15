package com.zkcarl.zhitang.receivers

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.zkcarl.zhitang.Log
import com.zkcarl.zhitang.Notify

/**
 * Fires a delayed alert test after the user has locked the screen.
 * Scheduled from [Notify.scheduleTestTrigger] / [Notify.scheduleCustomTestTrigger].
 */
class AlertTestScheduleReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        try {
            when (intent.action) {
                ACTION_TEST_BUILTIN -> {
                    val kind = intent.getIntExtra(EXTRA_KIND, -1)
                    if (kind < 0) {
                        Log.e(LOG_ID, "builtin test missing kind")
                        return
                    }
                    Notify.testTrigger(kind)
                }
                ACTION_TEST_CUSTOM -> {
                    Notify.testCustomTrigger(
                        intent.getStringExtra(EXTRA_SOUND_URI),
                        intent.getBooleanExtra(EXTRA_SOUND, true),
                        intent.getBooleanExtra(EXTRA_VIBRATE, true),
                        intent.getBooleanExtra(EXTRA_FLASH, false),
                        intent.getBooleanExtra(EXTRA_IS_HIGH, false),
                        intent.getStringExtra(EXTRA_DELIVERY_MODE) ?: "alarm",
                        intent.getStringExtra(EXTRA_HAPTIC) ?: "default",
                        intent.getIntExtra(EXTRA_DURATION_SECONDS, 30),
                        intent.getBooleanExtra(EXTRA_OVERRIDE_DND, false),
                        intent.getStringExtra(EXTRA_CUSTOM_ID),
                        intent.getStringExtra(EXTRA_CUSTOM_NAME),
                        intent.getIntExtra(EXTRA_VOLUME_PERCENT, 100),
                    )
                }
                else -> Log.e(LOG_ID, "unknown action ${intent.action}")
            }
        } catch (t: Throwable) {
            if (t is VirtualMachineError) throw t
            Log.stack(LOG_ID, "delayed alert test", t)
        }
    }

    companion object {
        private const val LOG_ID = "AlertTestSchedule"
        const val ACTION_TEST_BUILTIN = "com.zkcarl.zhitang.action.TEST_ALERT_BUILTIN"
        const val ACTION_TEST_CUSTOM = "com.zkcarl.zhitang.action.TEST_ALERT_CUSTOM"
        const val EXTRA_KIND = "kind"
        const val EXTRA_SOUND_URI = "sound_uri"
        const val EXTRA_SOUND = "sound"
        const val EXTRA_VIBRATE = "vibrate"
        const val EXTRA_FLASH = "flash"
        const val EXTRA_IS_HIGH = "is_high"
        const val EXTRA_DELIVERY_MODE = "delivery_mode"
        const val EXTRA_HAPTIC = "haptic"
        const val EXTRA_DURATION_SECONDS = "duration_seconds"
        const val EXTRA_OVERRIDE_DND = "override_dnd"
        const val EXTRA_CUSTOM_ID = "custom_id"
        const val EXTRA_CUSTOM_NAME = "custom_name"
        const val EXTRA_VOLUME_PERCENT = "volume_percent"

        const val REQUEST_BUILTIN = 71001
        const val REQUEST_CUSTOM = 71002
    }
}
