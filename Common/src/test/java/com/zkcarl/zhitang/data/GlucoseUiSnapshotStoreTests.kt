package com.zkcarl.zhitang.data

import com.zkcarl.zhitang.CurrentDisplaySource
import com.zkcarl.zhitang.ui.DisplayValues
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GlucoseUiSnapshotStoreTests {

    @After
    fun tearDown() {
        GlucoseUiSnapshotStore.clearTestOverride()
    }

    @Test
    fun replaceForTestPublishesAndBumpsRevision() {
        val first = sampleSnapshot(revision = 0L, isMmol = false, targetLow = 70f)
        GlucoseUiSnapshotStore.replaceForTest(first)
        val published = GlucoseUiSnapshotStore.current()
        assertTrue(published.revision > 0L)
        assertEquals("mg/dL", published.unitLabel)
        assertEquals(70f, published.targetLow, 0.001f)
        assertFalse(published.isMmol)

        val before = published.revision
        GlucoseUiSnapshotStore.replaceForTest(
            sampleSnapshot(revision = 0L, isMmol = true, targetLow = 3.9f, unitLabel = "mmol/L"),
        )
        val after = GlucoseUiSnapshotStore.current()
        assertTrue(after.revision > before)
        assertTrue(after.isMmol)
        assertEquals("mmol/L", after.unitLabel)
        assertEquals(3.9f, after.targetLow, 0.001f)
    }

    @Test
    fun sameContentIgnoresRevisionOnly() {
        val a = sampleSnapshot(revision = 1L, isMmol = true, targetLow = 3.9f)
        val b = a.copy(revision = 99L)
        assertTrue(GlucoseUiSnapshotStore.sameContent(a, b))
        assertFalse(GlucoseUiSnapshotStore.sameContent(a, a.copy(targetHigh = 12f)))
    }

    @Test
    fun sameContentDetectsSecondaryTertiaryDisplayChange() {
        val base = sampleSnapshot(revision = 1L, isMmol = false, targetLow = 70f)
        val baseCurrent = requireNotNull(base.current)
        val withSecondary = base.copy(
            current = baseCurrent.copy(
                displayValues = baseCurrent.displayValues.copy(
                    secondaryValue = 95f,
                    secondaryStr = "95",
                    tertiaryValue = 90f,
                    tertiaryStr = "90",
                    fullFormatted = "100 · 95 · 90",
                ),
            ),
        )
        assertFalse(GlucoseUiSnapshotStore.sameContent(base, withSecondary))
    }

    @Test
    fun notifyHelpersRefreshFromOverrideWithoutNative() {
        GlucoseUiSnapshotStore.replaceForTest(
            sampleSnapshot(revision = 0L, isMmol = false, targetLow = 80f),
        )
        val before = GlucoseUiSnapshotStore.current().revision
        GlucoseUiSnapshotStore.notifyUnitChanged()
        // Override still wins; refresh republishes with a bumped revision when forced
        // via replace, but notify* rebuilds from override copy — content equal skips.
        assertEquals(before, GlucoseUiSnapshotStore.current().revision)

        GlucoseUiSnapshotStore.replaceForTest(
            sampleSnapshot(revision = 0L, isMmol = true, targetLow = 4.0f, unitLabel = "mmol/L"),
        )
        assertNotEquals(before, GlucoseUiSnapshotStore.current().revision)
        assertTrue(GlucoseUiSnapshotStore.current().isMmol)
    }

    @Test
    fun refreshConnectionOnlyUpdatesAliveWithoutTouchingCurrent() = runBlocking {
        val reading = sampleSnapshot(revision = 0L, isMmol = false, targetLow = 70f)
        GlucoseUiSnapshotStore.replaceForTest(reading)
        val before = GlucoseUiSnapshotStore.current()
        val beforePrimary = before.current!!.primaryStr

        GlucoseUiSnapshotStore.refreshConnectionOnly()
        val after = GlucoseUiSnapshotStore.current()
        assertEquals(beforePrimary, after.current!!.primaryStr)
        assertEquals(before.current, after.current)
        // Override path keeps the same active list unless Natives answers; content
        // equal → revision unchanged when nothing connection-related moved.
        assertEquals(before.revision, after.revision)

        GlucoseUiSnapshotStore.replaceForTest(
            reading.copy(connectionAlive = false, activeSensorIds = emptyList()),
        )
        val mid = GlucoseUiSnapshotStore.current()
        GlucoseUiSnapshotStore.replaceForTest(
            mid.copy(connectionAlive = true, activeSensorIds = listOf("TEST-SENSOR")),
        )
        val toggled = GlucoseUiSnapshotStore.current()
        assertTrue(toggled.connectionAlive)
        assertEquals(listOf("TEST-SENSOR"), toggled.activeSensorIds)
        assertEquals(beforePrimary, toggled.current!!.primaryStr)
    }

    @Test
    fun awaitRefreshUsesOverrideSynchronously() = runBlocking {
        GlucoseUiSnapshotStore.replaceForTest(
            sampleSnapshot(revision = 0L, isMmol = true, targetLow = 3.9f, unitLabel = "mmol/L"),
        )
        val frame = GlucoseUiSnapshotStore.awaitRefresh("TEST-SENSOR")
        assertTrue(frame.isMmol)
        assertEquals("TEST-SENSOR", frame.sensorId)
        assertEquals("mmol/L", frame.unitLabel)
    }

    private fun sampleSnapshot(
        revision: Long,
        isMmol: Boolean,
        targetLow: Float,
        unitLabel: String = if (isMmol) "mmol/L" else "mg/dL",
    ): GlucoseUiSnapshot {
        val primary = if (isMmol) 5.5f else 100f
        val display = DisplayValues(
            primaryValue = primary,
            primaryStr = if (isMmol) "5.5" else "100",
            fullFormatted = if (isMmol) "5.5" else "100",
        )
        val current = CurrentDisplaySource.Snapshot(
            timeMillis = 1_700_000_000_000L,
            rate = 0.1f,
            sensorId = "TEST-SENSOR",
            sensorGen = 0,
            index = 0,
            viewMode = 0,
            source = "test",
            autoValue = primary,
            rawValue = primary,
            sharedDisplayValue = primary,
            sharedMgdl = if (isMmol) (primary * 18f).toInt() else primary.toInt(),
            isMmol = isMmol,
            displayValues = display,
        )
        return GlucoseUiSnapshot(
            revision = revision,
            current = current,
            isMmol = isMmol,
            unitLabel = unitLabel,
            targetLow = targetLow,
            targetHigh = if (isMmol) 10f else 180f,
            veryLow = if (isMmol) 3f else 54f,
            veryHigh = if (isMmol) 13.9f else 250f,
            calibrationRevision = 3L,
            sensorId = "TEST-SENSOR",
            sensorName = "TEST-SENSOR",
            activeSensorIds = listOf("TEST-SENSOR"),
            connectionAlive = true,
        )
    }
}
