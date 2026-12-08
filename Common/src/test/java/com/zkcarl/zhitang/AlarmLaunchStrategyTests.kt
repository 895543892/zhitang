package com.zkcarl.zhitang

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AlarmLaunchStrategyTests {

    @Test
    fun reliableForegroundPathSkipsAlarmManagerBackup() {
        assertTrue(AlarmLaunchStrategy.shouldAttemptDirectStart())
        assertFalse(AlarmLaunchStrategy.shouldQueueBackup(true))
    }

    @Test
    fun unreliableBackgroundPathQueuesAlarmManagerBackup() {
        // Unlocked screen alone is not "reliable": BAL can swallow startActivity.
        assertTrue(AlarmLaunchStrategy.shouldAttemptDirectStart())
        assertTrue(AlarmLaunchStrategy.shouldQueueBackup(false))
    }
}
