package com.zkcarl.zhitang.ui.setup

import com.zkcarl.zhitang.rethrowIfFatal
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.withTimeoutOrNull

/**
 * Shared sensor-setup attach flow: steps, back stack, timeout / retry / degradation.
 *
 * Brands only implement [SensorSetupBrandHooks] (`begin` / `awaitLink` / `describeFailure`).
 * Do not copy `while (true)` link polls into wizards — use [pollUntil] or [runAttach].
 */
object SensorSetupFlow {
    const val DEFAULT_LINK_TIMEOUT_MS = 90_000L
    const val DEFAULT_POLL_MS = 500L
    /** Fire-and-forget brands that cannot observe GATT yet (e.g. iCan onboarding). */
    const val DEFAULT_SETTLE_MS = 2_000L

    /**
     * `begin` → `awaitLink`, with attempt-token guards so a replaced attach cannot
     * mutate the wizard after the user started another serial / device.
     */
    suspend fun runAttach(
        hooks: SensorSetupBrandHooks,
        attemptToken: Int,
        isCurrentAttempt: (Int) -> Boolean = { it == attemptToken },
    ): SensorSetupAttachOutcome {
        val begun = try {
            hooks.begin()
        } catch (c: CancellationException) {
            throw c
        } catch (t: Throwable) {
            rethrowIfFatal(t)
            val link = SensorSetupLinkResult.Failed(cause = t)
            return SensorSetupAttachOutcome(
                phase = SensorSetupPhase.FAILED,
                linkResult = link,
                failureMessage = hooks.describeFailure(link),
            )
        }
        if (!isCurrentAttempt(attemptToken)) {
            return SensorSetupAttachOutcome(phase = SensorSetupPhase.FAILED)
        }
        return when (begun) {
            is SensorSetupBeginResult.Failed -> {
                val link = SensorSetupLinkResult.Failed(cause = begun.cause, code = begun.code)
                SensorSetupAttachOutcome(
                    phase = SensorSetupPhase.FAILED,
                    linkResult = link,
                    failureMessage = hooks.describeFailure(link),
                )
            }
            is SensorSetupBeginResult.Ready -> {
                val link = try {
                    hooks.awaitLink(begun.sensorId)
                } catch (c: CancellationException) {
                    throw c
                } catch (t: Throwable) {
                    rethrowIfFatal(t)
                    SensorSetupLinkResult.Failed(cause = t)
                }
                if (!isCurrentAttempt(attemptToken)) {
                    return SensorSetupAttachOutcome(phase = SensorSetupPhase.FAILED)
                }
                when (link) {
                    SensorSetupLinkResult.Linked -> SensorSetupAttachOutcome(
                        phase = SensorSetupPhase.SUCCESS,
                        sensorId = begun.sensorId,
                        label = begun.label,
                        linkResult = link,
                    )
                    SensorSetupLinkResult.TimedOut -> SensorSetupAttachOutcome(
                        phase = SensorSetupPhase.DEGRADED,
                        sensorId = begun.sensorId,
                        label = begun.label,
                        linkResult = link,
                    )
                    is SensorSetupLinkResult.Rejected,
                    is SensorSetupLinkResult.Failed -> SensorSetupAttachOutcome(
                        phase = SensorSetupPhase.FAILED,
                        sensorId = begun.sensorId,
                        label = begun.label,
                        linkResult = link,
                        failureMessage = hooks.describeFailure(link),
                    )
                }
            }
        }
    }

    /**
     * Poll until [block] returns non-null, or [timeoutMs] elapses → null.
     * Replaces open-ended `while (true)` connection waits.
     *
     * Non-fatal failures inside [block] are swallowed so a decrypt / IO throw
     * cannot cancel the surrounding LaunchedEffect and leave the wizard stuck
     * on CONNECTING; the poll continues until match or timeout (degraded path).
     */
    suspend fun <T> pollUntil(
        timeoutMs: Long = DEFAULT_LINK_TIMEOUT_MS,
        intervalMs: Long = DEFAULT_POLL_MS,
        block: suspend () -> T?,
    ): T? = withTimeoutOrNull(timeoutMs) {
        var value: T? = null
        while (value == null) {
            value = try {
                block()
            } catch (c: CancellationException) {
                throw c
            } catch (t: Throwable) {
                rethrowIfFatal(t)
                null
            }
            if (value == null) delay(intervalMs)
        }
        value
    }

    suspend fun settle(ms: Long = DEFAULT_SETTLE_MS) {
        delay(ms)
    }
}

/** Brand-only hooks for [SensorSetupFlow.runAttach]. */
interface SensorSetupBrandHooks {
    suspend fun begin(): SensorSetupBeginResult
    suspend fun awaitLink(sensorId: String): SensorSetupLinkResult
    fun describeFailure(result: SensorSetupLinkResult): String?
}

sealed class SensorSetupBeginResult {
    data class Ready(val sensorId: String, val label: String = sensorId) : SensorSetupBeginResult()
    data class Failed(val cause: Throwable? = null, val code: String? = null) : SensorSetupBeginResult()
}

sealed class SensorSetupLinkResult {
    data object Linked : SensorSetupLinkResult()
    /** Driver keeps trying; UI may show a degraded "saved / still searching" step. */
    data object TimedOut : SensorSetupLinkResult()
    data class Rejected(val code: String) : SensorSetupLinkResult()
    data class Failed(val cause: Throwable? = null, val code: String? = null) : SensorSetupLinkResult()
}

enum class SensorSetupPhase {
    INPUT,
    CONNECTING,
    SUCCESS,
    /** Locally saved; link not confirmed within timeout. */
    DEGRADED,
    FAILED,
}

data class SensorSetupAttachOutcome(
    val phase: SensorSetupPhase,
    val sensorId: String? = null,
    val label: String? = null,
    val linkResult: SensorSetupLinkResult? = null,
    val failureMessage: String? = null,
)

/**
 * LIFO return stack for wizard steps. Root is never popped; [backOrNull] returns null there
 * so the host can dismiss.
 */
class SensorSetupStepStack<S>(initial: S) {
    private val stack = ArrayDeque<S>().apply { addLast(initial) }

    val current: S get() = stack.last()
    val depth: Int get() = stack.size

    fun push(step: S) {
        if (stack.lastOrNull() != step) stack.addLast(step)
    }

    fun replace(step: S) {
        if (stack.isNotEmpty()) stack.removeLast()
        stack.addLast(step)
    }

    fun backOrNull(): S? {
        if (stack.size <= 1) return null
        stack.removeLast()
        return stack.last()
    }

    fun reset(step: S) {
        stack.clear()
        stack.addLast(step)
    }
}
