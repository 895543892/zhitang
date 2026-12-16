package com.zkcarl.zhitang

import android.content.Intent
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class NumAlarmActionTests {
    @Test
    fun allowsBootAndInternalAlarmActionsOnly() {
        assertFalse(NumAlarm.isAllowedAction(null))
        assertFalse(NumAlarm.isAllowedAction(""))
        assertTrue(NumAlarm.isAllowedAction(Intent.ACTION_BOOT_COMPLETED))
        assertTrue(NumAlarm.isAllowedAction("android.intent.action.QUICKBOOT_POWERON"))
        assertTrue(NumAlarm.isAllowedAction(NumAlarm.ACTION_NUM_ALARM))
        assertTrue(NumAlarm.isAllowedAction(NumAlarm.ACTION_PROFILE_ALARM))
        assertFalse(NumAlarm.isAllowedAction("scheduleProfileAlarm"))
        assertFalse(NumAlarm.isAllowedAction(Intent.ACTION_USER_PRESENT))
        assertFalse(NumAlarm.isAllowedAction("com.evil.FORGE_ALARM"))
    }
}
