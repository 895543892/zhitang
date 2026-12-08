package com.zkcarl.zhitang.drivers.sibionics

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import com.zkcarl.zhitang.drivers.sibionics.v115gclip.ExactV115GClip

class SibionicsExactV115GClipSnapshotTests {
    @Test
    fun restoreRejectsTruncatedAndTamperedSnapshots() {
        val clip = ExactV115GClip()
        clip.update(
            adjusted = 6.2f,
            filter1 = 6.1f,
            filter2 = 6.0f,
            filter3 = 5.9f,
            filter4 = 5.8f,
            filter5 = 5.7f,
            tempRunningM20 = 32.4f,
            tempUpAverage = 0.1f,
            tempDownAverage = 0.0f,
            base = 6.0f,
            stageCount = 1,
        )
        val snapshot = clip.snapshot()
        assertTrue(clip.restore(snapshot))
        assertFalse(ExactV115GClip().restore(snapshot.copyOf(snapshot.size - 1)))
        val badMagic = snapshot.copyOf().also { it[0] = (it[0] + 1).toByte() }
        assertFalse(ExactV115GClip().restore(badMagic))
        val badVersion = snapshot.copyOf().also { it[4] = 9 }
        assertFalse(ExactV115GClip().restore(badVersion))
    }
}
