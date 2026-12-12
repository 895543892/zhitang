package com.zkcarl.zhitang

import android.content.Intent
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class NumAlarmActionTests {
    @Test
    fun allowsBootAndAlarmActionsOnly() {
        assertTrue(NumAlarm.isAllowedAction(null))
        assertTrue(NumAlarm.isAllowedAction(""))
        assertTrue(NumAlarm.isAllowedAction(Intent.ACTION_BOOT_COMPLETED))
        assertTrue(NumAlarm.isAllowedAction("android.intent.action.QUICKBOOT_POWERON"))
        assertTrue(NumAlarm.isAllowedAction("scheduleProfileAlarm"))
        assertFalse(NumAlarm.isAllowedAction(Intent.ACTION_USER_PRESENT))
        assertFalse(NumAlarm.isAllowedAction("com.evil.FORGE_ALARM"))
    }
}
