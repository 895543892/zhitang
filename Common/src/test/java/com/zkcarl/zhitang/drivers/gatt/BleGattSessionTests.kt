package com.zkcarl.zhitang.drivers.gatt

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.util.ArrayDeque

class BleGattSessionTests {
    private val timedOut = mutableListOf<String>()
    private lateinit var scheduler: QueueScheduler
    private lateinit var session: BleGattSession<String>
    private var drainCount = 0

    @Before
    fun setUp() {
        timedOut.clear()
        drainCount = 0
        scheduler = QueueScheduler()
        session = BleGattSession(
            scheduler = scheduler,
            timeoutMs = 10_000L,
            onTimeout = { _, op -> timedOut += op },
        )
        session.onDrain = { drainCount += 1 }
    }

    @Test
    fun failAndPostDrainDoesNotRecurseSynchronously() {
        session.enqueue("a")
        session.enqueue("b")
        session.enqueue("c")
        val first = session.beginNext()
        assertEquals("a", first)
        assertTrue(session.isActive())

        session.failAndPostDrain()
        assertEquals(0, drainCount)
        assertFalse(session.isActive())
        assertNull(session.inFlight())

        scheduler.runPending()
        assertEquals(1, drainCount)
    }

    @Test
    fun completePostsDrainThenIdleCallbackWhenEmpty() {
        session.enqueue("only")
        assertEquals("only", session.beginNext())
        var idle = 0
        session.complete(onIdleAfterDrain = { idle += 1 })
        assertEquals(0, drainCount)
        assertEquals(0, idle)

        scheduler.runPending()
        assertEquals(1, drainCount)
        assertEquals(1, idle)
        assertTrue(session.isIdle())
    }

    @Test
    fun completeSkipsIdleCallbackWhenNextOpStartedByDrain() {
        session.enqueue("a")
        session.enqueue("b")
        assertEquals("a", session.beginNext())
        var idle = 0
        session.onDrain = {
            drainCount += 1
            session.beginNext()
        }
        session.complete(onIdleAfterDrain = { idle += 1 })
        scheduler.runPending()
        assertEquals(1, drainCount)
        assertEquals(0, idle)
        assertEquals("b", session.inFlight())
        assertTrue(session.isActive())
    }

    @Test
    fun invalidateClearsQueueAndCancelsTimeout() {
        session.enqueue("a")
        session.enqueue("b")
        session.beginNext()
        session.invalidate()
        assertTrue(session.isIdle())
        assertEquals(0, session.pendingCount())
        scheduler.runPending()
        assertTrue(timedOut.isEmpty())
    }

    @Test
    fun retryableExhaustionHelper() {
        val op = object : BleGattRetryable {
            override var retryCount: Int = 0
        }
        assertFalse(op.isExhausted(2))
        assertEquals(1, op.noteFailure())
        assertFalse(op.isExhausted(2))
        assertEquals(2, op.noteFailure())
        assertTrue(op.isExhausted(2))
    }

    /** Captures posts so tests can assert sync vs async without a Looper. */
    private class QueueScheduler : BleGattScheduler {
        private val pending = ArrayDeque<Runnable>()
        private val delayed = mutableListOf<Pair<Runnable, Long>>()

        override fun post(r: Runnable) {
            pending.addLast(r)
        }

        override fun postDelayed(r: Runnable, delayMs: Long) {
            delayed += r to delayMs
        }

        override fun removeCallbacks(r: Runnable) {
            pending.removeAll { it === r }
            delayed.removeAll { it.first === r }
        }

        fun runPending() {
            while (pending.isNotEmpty()) {
                pending.removeFirst().run()
            }
        }
    }
}
