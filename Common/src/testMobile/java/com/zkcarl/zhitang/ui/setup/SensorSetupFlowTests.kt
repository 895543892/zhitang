package com.zkcarl.zhitang.ui.setup

import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SensorSetupFlowTests {

    @Test
    fun stepStackBackStopsAtRoot() {
        val stack = SensorSetupStepStack(SensorSetupPhase.INPUT)
        stack.push(SensorSetupPhase.CONNECTING)
        stack.push(SensorSetupPhase.SUCCESS)
        assertEquals(SensorSetupPhase.CONNECTING, stack.backOrNull())
        assertEquals(SensorSetupPhase.INPUT, stack.backOrNull())
        assertNull(stack.backOrNull())
        assertEquals(SensorSetupPhase.INPUT, stack.current)
    }

    @Test
    fun runAttachLinkedMapsToSuccess() = runBlocking {
        val hooks = object : SensorSetupBrandHooks {
            override suspend fun begin() = SensorSetupBeginResult.Ready("s1", "Label")
            override suspend fun awaitLink(sensorId: String) = SensorSetupLinkResult.Linked
            override fun describeFailure(result: SensorSetupLinkResult) = null
        }
        val outcome = SensorSetupFlow.runAttach(hooks, attemptToken = 1)
        assertEquals(SensorSetupPhase.SUCCESS, outcome.phase)
        assertEquals("s1", outcome.sensorId)
        assertEquals("Label", outcome.label)
    }

    @Test
    fun runAttachTimedOutMapsToDegraded() = runBlocking {
        val hooks = object : SensorSetupBrandHooks {
            override suspend fun begin() = SensorSetupBeginResult.Ready("s1")
            override suspend fun awaitLink(sensorId: String) = SensorSetupLinkResult.TimedOut
            override fun describeFailure(result: SensorSetupLinkResult) = null
        }
        val outcome = SensorSetupFlow.runAttach(hooks, attemptToken = 1)
        assertEquals(SensorSetupPhase.DEGRADED, outcome.phase)
    }

    @Test
    fun runAttachRejectedMapsToFailedWithDescription() = runBlocking {
        val hooks = object : SensorSetupBrandHooks {
            override suspend fun begin() = SensorSetupBeginResult.Ready("s1")
            override suspend fun awaitLink(sensorId: String) =
                SensorSetupLinkResult.Rejected("auth")
            override fun describeFailure(result: SensorSetupLinkResult) =
                if (result is SensorSetupLinkResult.Rejected) "auth-failed" else null
        }
        val outcome = SensorSetupFlow.runAttach(hooks, attemptToken = 1)
        assertEquals(SensorSetupPhase.FAILED, outcome.phase)
        assertEquals("auth-failed", outcome.failureMessage)
    }

    @Test
    fun runAttachIgnoresStaleAttempt() = runBlocking {
        var current = 2
        val hooks = object : SensorSetupBrandHooks {
            override suspend fun begin() = SensorSetupBeginResult.Ready("s1")
            override suspend fun awaitLink(sensorId: String) = SensorSetupLinkResult.Linked
            override fun describeFailure(result: SensorSetupLinkResult) = null
        }
        val outcome = SensorSetupFlow.runAttach(
            hooks,
            attemptToken = 1,
            isCurrentAttempt = { it == current },
        )
        assertEquals(SensorSetupPhase.FAILED, outcome.phase)
        assertNull(outcome.sensorId)
    }

    @Test
    fun pollUntilTimesOutWithoutMatch() = runBlocking {
        val started = System.currentTimeMillis()
        val value = SensorSetupFlow.pollUntil(timeoutMs = 80L, intervalMs = 20L) { null }
        assertNull(value)
        assertTrue(System.currentTimeMillis() - started >= 70L)
    }

    @Test
    fun pollUntilReturnsFirstMatch() = runBlocking {
        var n = 0
        val value = SensorSetupFlow.pollUntil(timeoutMs = 1_000L, intervalMs = 10L) {
            n++
            if (n >= 3) "ok" else null
        }
        assertEquals("ok", value)
    }

    @Test
    fun pollUntilSurvivesTransientBlockFailures() = runBlocking {
        var n = 0
        val value = SensorSetupFlow.pollUntil(timeoutMs = 1_000L, intervalMs = 10L) {
            n++
            when {
                n < 2 -> error("decrypt boom")
                n == 2 -> null
                else -> "recovered"
            }
        }
        assertEquals("recovered", value)
        assertTrue(n >= 3)
    }
}
