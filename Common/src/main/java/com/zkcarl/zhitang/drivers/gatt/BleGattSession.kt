package com.zkcarl.zhitang.drivers.gatt

import android.os.Handler
import java.util.ArrayDeque

/**
 * Shared **GATT operation queue / drain** session.
 *
 * Owns the repeated plumbing every BLE driver copies: pending queue,
 * in-flight/`gattOpActive`, per-op timeout [Runnable], invalidate/clear on
 * retired GATT, and async drain after failure (so stack depth stays constant).
 *
 * This is intentionally **not** [com.zkcarl.zhitang.drivers.reconnect.BleTransportSession]:
 * transport owns reconnect scheduling / Exact Alarm / elapsedRealtime stale clocks.
 * Drivers compose both; this type only focuses on the GattOp queue.
 *
 * Drivers keep protocol work: command bytes, `when (op)` characteristic mapping,
 * and notification frame parsing. They call [beginNext] from `drainGattQueue`,
 * [complete] from success callbacks, and [failAndPostDrain] from dispatch failures.
 */
class BleGattSession<Op : Any>(
    private val scheduler: BleGattScheduler,
    private val timeoutMs: Long,
    /**
     * Fired when the in-flight op's timeout elapses. [owner] is the token passed
     * to [beginNext] (typically the [android.bluetooth.BluetoothGatt] instance
     * at arm time) so drivers can ignore late timers after transport swap.
     */
    private val onTimeout: (owner: Any?, op: Op) -> Unit,
) {
    constructor(
        handler: Handler,
        timeoutMs: Long,
        onTimeout: (owner: Any?, op: Op) -> Unit,
    ) : this(HandlerBleGattScheduler(handler), timeoutMs, onTimeout)

    private val queue = ArrayDeque<Op>()

    @Volatile
    private var active: Boolean = false

    @Volatile
    private var inFlightOp: Op? = null

    private var timeoutOwner: Any? = null
    private var timeoutRunnable: Runnable? = null

    fun isActive(): Boolean = active

    fun inFlight(): Op? = inFlightOp

    fun pendingCount(): Int = queue.size

    fun hasPending(): Boolean = queue.isNotEmpty()

    fun isIdle(): Boolean = !active && queue.isEmpty()

    fun enqueue(op: Op) {
        queue.addLast(op)
    }

    fun enqueueFirst(op: Op) {
        queue.addFirst(op)
    }

    fun removeAll(predicate: (Op) -> Boolean): Boolean = queue.removeAll(predicate)

    fun snapshot(): List<Op> = queue.toList()

    /**
     * Cancel timeout, drop queue + in-flight. Call when the GATT transport is
     * detached/retired so late callbacks cannot complete a newer op.
     */
    fun invalidate() {
        cancelTimeout()
        queue.clear()
        inFlightOp = null
        timeoutOwner = null
        active = false
    }

    fun clearQueueOnly() {
        queue.clear()
    }

    fun cancelTimeout() {
        timeoutRunnable?.let { scheduler.removeCallbacks(it) }
        timeoutRunnable = null
    }

    /**
     * If idle and the queue is non-empty, dequeue the next op, mark active, arm
     * timeout, and return it. Returns null when nothing should start (still
     * active, empty queue). Caller must check GATT availability **before** this
     * when the driver wants to leave the queue intact on a null GATT
     * (ICanHealth); AiDex-style drivers may [beginNext] then [invalidate] on null.
     *
     * @param owner transport identity captured for the timeout guard (usually the
     *   live BluetoothGatt). May be null when the driver does not need that check.
     */
    fun beginNext(owner: Any? = null): Op? {
        if (active || queue.isEmpty()) return null
        val op = queue.removeFirst()
        inFlightOp = op
        timeoutOwner = owner
        active = true
        armTimeout(op)
        return op
    }

    /**
     * Success path: clear in-flight and [postDrain] the next op.
     * Never drains synchronously.
     *
     * @param onIdleAfterDrain invoked after the posted drain runs, only when the
     *   session is still idle (queue empty, not active). Matches former
     *   `finishGattOp()` → `maybeHandleQueueDrained()` ordering without stacking
     *   drain frames.
     */
    fun complete(onIdleAfterDrain: (() -> Unit)? = null) {
        cancelTimeout()
        inFlightOp = null
        timeoutOwner = null
        active = false
        scheduler.post {
            // Driver supplies the real drain body (characteristic mapping).
            onDrain?.invoke()
            if (onIdleAfterDrain != null && isIdle()) {
                onIdleAfterDrain()
            }
        }
    }

    /**
     * Failure path while dispatching (missing char, writeDescriptor false, …).
     * Clears in-flight and posts drain — **never** call drain synchronously here.
     */
    fun failAndPostDrain() {
        cancelTimeout()
        inFlightOp = null
        timeoutOwner = null
        active = false
        postDrain()
    }

    /** Schedule [onDrain] without touching in-flight state. */
    fun postDrain() {
        scheduler.post { onDrain?.invoke() }
    }

    /**
     * Mark inactive without posting drain (e.g. bonding pause, or watchdog that
     * retires the whole transport instead of advancing the queue).
     */
    fun markInactive() {
        cancelTimeout()
        inFlightOp = null
        timeoutOwner = null
        active = false
    }

    /**
     * Driver-installed drain entry (typically `drainGattQueue`). Session posts
     * this after [complete] / [failAndPostDrain] / [postDrain].
     */
    var onDrain: (() -> Unit)? = null

    private fun armTimeout(op: Op) {
        cancelTimeout()
        val owner = timeoutOwner
        val timeout = Runnable {
            if (inFlightOp === op && active) {
                onTimeout(owner, op)
            }
        }
        timeoutRunnable = timeout
        scheduler.postDelayed(timeout, timeoutMs)
    }
}

/** Optional retry counter carried on driver GattOp types (AiDex-style). */
interface BleGattRetryable {
    var retryCount: Int
}

fun BleGattRetryable.noteFailure(): Int {
    retryCount += 1
    return retryCount
}

fun BleGattRetryable.isExhausted(maxRetries: Int): Boolean = retryCount >= maxRetries
