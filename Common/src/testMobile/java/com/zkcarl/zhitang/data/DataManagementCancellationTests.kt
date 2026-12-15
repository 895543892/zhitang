package com.zkcarl.zhitang.data

import android.app.Application
import android.content.Context
import android.util.Log
import androidx.test.core.app.ApplicationProvider
import com.zkcarl.zhitang.UiRefreshBus
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.ConscryptMode
import org.robolectric.shadows.ShadowLog

/**
 * Clearing history must honour coroutine cancellation: a cancelled wipe must not publish a
 * data refresh, must not return a false "clear failed" result, and must not log
 * [CancellationException] as an error.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], application = Application::class)
@ConscryptMode(ConscryptMode.Mode.OFF)
class DataManagementCancellationTests {
    private val context: Context get() = ApplicationProvider.getApplicationContext()

    @Before
    fun clearLogs() {
        ShadowLog.clear()
    }

    @Test
    fun cancellingClearHistoryDoesNotRefreshOrLogCancellationAsFailure() = runBlocking {
        val revisionBefore = UiRefreshBus.revision.value
        val eraseStarted = kotlinx.coroutines.CompletableDeferred<Unit>()

        val deferred = async {
            DataManagement.clearHistory(
                scope = ClearScope.READINGS,
                context = context,
                eraseUserData = { _, _ ->
                    eraseStarted.complete(Unit)
                    delay(1_000)
                },
            )
        }
        eraseStarted.await()
        delay(100)
        deferred.cancel()

        val outcome = runCatching { deferred.await() }
        assertTrue(outcome.exceptionOrNull() is CancellationException)
        assertNull(
            "Cancellation must not be turned into a false clear-failure result",
            outcome.getOrNull(),
        )
        assertEquals(
            "Cancelled wipe must not call UiRefreshBus.requestDataRefresh()",
            revisionBefore,
            UiRefreshBus.revision.value,
        )

        val failureLogs = ShadowLog.getLogsForTag("DataManagement").filter { it.type == Log.ERROR }
        assertTrue(
            "CancellationException must not be logged as a clear failure",
            failureLogs.none { entry ->
                entry.msg?.contains("Error clearing history") == true ||
                    entry.throwable is CancellationException
            },
        )
    }
}
