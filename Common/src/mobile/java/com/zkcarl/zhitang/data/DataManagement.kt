package com.zkcarl.zhitang.data

import android.app.ActivityManager
import android.content.Context
import android.util.Log
import androidx.room.withTransaction
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import com.zkcarl.zhitang.Applic
import com.zkcarl.zhitang.UiRefreshBus
import com.zkcarl.zhitang.data.journal.DeletedJournalEntries
import com.zkcarl.zhitang.data.journal.JournalRepository
import com.zkcarl.zhitang.data.journal.deleteAllJournalEntries

/** What "Clear history" removes. The three are exclusive: the dialog offers one of them. */
enum class ClearScope { READINGS, JOURNAL, BOTH }

/**
 * Handles data clearing operations for app maintenance.
 * Provides 2 levels of data clearing:
 * 1. Clear history: glucose readings, journal entries, or both. Settings, sensors and the
 *    journal's libraries (insulin presets, foods) stay.
 * 2. Factory reset: the system erases the whole app (see [factoryReset])
 */
object DataManagement {
    
    private const val TAG = "DataManagement"
    
    /**
     * Clear glucose readings, journal entries, or both.
     *
     * Readings are tombstoned as they go, so the next sync from a sensor's own store cannot
     * bring them back; see [HistoryRepository.clearAllReadings]. Journal entries leave the way
     * a deleted entry does, with Clone and Nightscout told.
     *
     * The database work itself runs under [NonCancellable] so leaving the screen mid-clear does
     * not leave a half-applied transaction. Cancellation is still honoured before the UI refresh:
     * a cancelled caller must not be told the wipe finished via [UiRefreshBus.requestDataRefresh],
     * and [CancellationException] must not be logged as a clear failure.
     *
     * @param eraseUserData the wipe itself, replaceable so a test can delay or cancel without a
     * real database
     */
    suspend fun clearHistory(
        scope: ClearScope = ClearScope.READINGS,
        context: Context = Applic.app,
        eraseUserData: suspend (ClearScope, Context) -> Unit = { clearScope, clearContext ->
            eraseHistoryRows(clearScope, clearContext)?.let { JournalRepository().announceDeletion(it) }
        },
    ): Boolean {
        return withContext(Dispatchers.IO) {
            try {
                eraseUserData(scope, context)
                currentCoroutineContext().ensureActive()
                UiRefreshBus.requestDataRefresh()
                true
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Error clearing history ($scope)", e)
                false
            }
        }
    }
    
    /**
     * Factory reset: asks the system to erase the app, exactly as "Clear data" does in Android's
     * own settings.
     *
     * The system stops the app first and then removes its databases, preferences, files,
     * cache, scheduled alarms and granted permissions, so nothing running here can write a
     * file back in the middle of it. Deleting those files from inside a live process could:
     * a sensor callback or worker that touched a preference after its file was gone would
     * recreate it from the copy held in memory, with the old settings in it.
     *
     * `true` means the system accepted the request, not that the erase has finished: it does the
     * erasing after stopping the app. The process is killed, so a caller normally never sees
     * `true`; the app starts from its first-run state the next time it is opened. `false` means
     * the request was refused and nothing was erased.
     *
     * @param eraseUserData the request itself, replaceable so a test need not erase the app
     */
    suspend fun factoryReset(
        context: Context = Applic.app,
        eraseUserData: suspend (Context) -> Boolean = { askSystemToEraseUserData(it) },
    ): Boolean {
        return withContext(Dispatchers.IO) {
            try {
                eraseUserData(context)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Error during factory reset", e)
                false
            }
        }
    }

    private fun askSystemToEraseUserData(context: Context): Boolean {
        val activityManager = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        return activityManager.clearApplicationUserData()
    }
}

/**
 * Default wipe for [DataManagement.clearHistory]: one transaction under [NonCancellable] so a
 * failure leaves readings and journal as they were, and leaving the screen does not abort mid-way.
 */
internal suspend fun eraseHistoryRows(scope: ClearScope, context: Context): DeletedJournalEntries? =
    withContext(NonCancellable) {
        val database = HistoryDatabase.getInstance(context)
        if (scope == ClearScope.JOURNAL) {
            database.clearHistoryRows(scope)
        } else {
            HistorySync.catchUpThen { database.clearHistoryRows(scope) }
        }
    }

/**
 * The database half of [DataManagement.clearHistory]: the readings and the journal entries of
 * [scope] go in one transaction, so a failure in either leaves both as they were.
 *
 * @return what the journal clear removed, for [JournalRepository.announceDeletion] to pass on once
 * this has committed; `null` when the journal was not part of [scope]
 */
internal suspend fun HistoryDatabase.clearHistoryRows(scope: ClearScope): DeletedJournalEntries? =
    withTransaction {
        if (scope != ClearScope.JOURNAL) {
            HistoryRepository(this@clearHistoryRows).clearAllReadings()
        }
        if (scope != ClearScope.READINGS) deleteAllJournalEntries() else null
    }
