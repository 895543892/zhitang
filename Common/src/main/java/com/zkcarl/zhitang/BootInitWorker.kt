package com.zkcarl.zhitang

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters

/**
 * Post-boot work that must not run synchronously inside the exported
 * [NumAlarm] receiver. [Applic.initproc] and the first alarm schedule stay on
 * the receiver thread; Bluetooth bring-up and keep-alive are deferred here.
 */
class BootInitWorker(
    appContext: Context,
    params: WorkerParameters,
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        return try {
            if (!keeprunning.started) {
                Applic.possiblybluetooth(applicationContext)
            }
            Result.success()
        } catch (cancelled: kotlinx.coroutines.CancellationException) {
            throw cancelled
        } catch (error: Throwable) {
            Log.stack(LOG_ID, "doWork", error)
            Result.retry()
        }
    }

    companion object {
        private const val LOG_ID = "BootInitWorker"
        private const val UNIQUE_WORK = "boot_init"

        @JvmStatic
        fun enqueue(context: Context) {
            val request = OneTimeWorkRequestBuilder<BootInitWorker>().build()
            WorkManager.getInstance(context.applicationContext).enqueueUniqueWork(
                UNIQUE_WORK,
                ExistingWorkPolicy.REPLACE,
                request,
            )
        }
    }
}
