/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang

import android.content.Intent
import android.net.Uri
import android.os.Build
import androidx.activity.ComponentActivity
import androidx.health.connect.client.HealthConnectClient
import androidx.health.connect.client.permission.HealthPermission.Companion.getReadPermission
import androidx.health.connect.client.permission.HealthPermission.Companion.getWritePermission
import androidx.health.connect.client.records.BloodGlucoseRecord
import androidx.health.connect.client.records.ExerciseSessionRecord
import androidx.health.connect.client.records.StepsRecord
import androidx.health.connect.client.records.metadata.Device
import androidx.health.connect.client.records.metadata.Device.Companion.TYPE_UNKNOWN
import androidx.health.connect.client.request.ReadRecordsRequest
import androidx.health.connect.client.time.TimeRangeFilter
import com.zkcarl.zhitang.Log.doLog
import com.zkcarl.zhitang.data.journal.JournalEntryInput
import com.zkcarl.zhitang.data.journal.JournalEntrySource
import com.zkcarl.zhitang.data.journal.JournalEntryType
import com.zkcarl.zhitang.data.journal.JournalIntensity
import com.zkcarl.zhitang.data.journal.JournalRepository
import java.time.Instant
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.math.min
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class HealthConnection(private val client: HealthConnectClient) {
    var active = AtomicBoolean(false)
    private val activityImportActive = AtomicBoolean(false)

    private var scope = CoroutineScope(Dispatchers.IO + SupervisorJob())

// active.getAndSet(true) below is the re-entrancy guard.
    @OptIn(ExperimentalStdlibApi::class)
    private fun writeAllIns(sensorptr: Long, sensorName: String) {
        // 0: the driver has no native record (yet), so there is nothing to export
        if (sensorptr == 0L) {
            if (doLog) {
                Log.i(LOG_ID, "writeAll $sensorName: no sensorptr")
            }
            return
        }
        if (active.getAndSet(true)) {
            if (doLog) {
                Log.i(LOG_ID, "writeAll already active")
            }
            return
        }
        scope.launch {
            try {
                Log.i(LOG_ID, "writeAll 0x${sensorptr.toHexString()} $sensorName")
                if (!hasPermission) {
                    checkPermissionsAndRun(MainActivity.thisone)
                    if (!hasPermission) {
                        if (doLog) {
                            Log.i(LOG_ID, "No permission")
                        }
                        return@launch
                    }
                }
                val endstart = Natives.healthConnectfromSensorptr(sensorptr)

                val end = endstart ushr 16
                var start = endstart and 0xFFFF
                if (start == end) {
                    return@launch
                }
                Log.i(LOG_ID, "endstart=$endstart start=$start end=$end len=${end - start}")
                val meta = androidx.health.connect.client.records.metadata.Metadata.unknownRecordingMethod(
                    device = Device(TYPE_UNKNOWN, "Libre", sensorName),
//                val meta = androidx.health.connect.client.records.metadata.Metadata( device=Device("Libre", sensorName)
                )
                while (start < end) {
                    val take = min(end - start, 500)
                    Log.i(LOG_ID, "start=$start take=$take")
                    val siz = client.insertRecords(GlucoseList(meta, sensorptr, start, take)).recordIdsList.size
                    if (siz == 0) {
                        Log.e(LOG_ID, "insertRecors $siz==0")
                        return@launch
                    }
                    Log.i(LOG_ID, "siz=$siz")
                    start += take
                    Natives.healthConnectWritten(sensorptr, start)
                }
            } catch (th: Throwable) {
                if (th is kotlinx.coroutines.CancellationException) throw th
                Log.stack(LOG_ID, "writeAll", th)
            } finally {
                active.set(false)
            }
        }
    }

    private suspend fun checkPermissionsAndRun(act: MainActivity?) {
        Log.i(LOG_ID, "Before getGrantedPermissions()")
        val granted = client.permissionController.getGrantedPermissions()
        Log.i(LOG_ID, "checkPermissionsAndRun granted=$granted")
        if (granted.containsAll(PERMISSIONS)) {
            Log.i(LOG_ID, "granted")
            hasPermission = true
        } else {
            hasPermission = false
            if (act?.permHealth != null) {
                val request = act.permHealth
                withContext(Dispatchers.Main) {
                    request.request(PERMISSIONS)
                }
                Log.i(LOG_ID, "requested")
            } else {
                Log.i(LOG_ID, "no act?.permHealth, not requested")
            }
        }
    }

    private fun importActivityIns(daysBack: Int) {
        if (activityImportActive.getAndSet(true)) {
            if (doLog) {
                Log.i(LOG_ID, "activity import already active")
            }
            return
        }
        scope.launch {
            try {
                if (!hasPermission) {
                    checkPermissionsAndRun(MainActivity.thisone)
                    if (!hasPermission) return@launch
                }
                val now = Instant.now()
                val start = now.minusSeconds(daysBack.coerceIn(1, 30) * 24L * 60L * 60L)
                val repository = JournalRepository()
                var imported = 0

                val sessions = client.readRecords(
                    ReadRecordsRequest(
                        recordType = ExerciseSessionRecord::class,
                        timeRangeFilter = TimeRangeFilter.between(start, now),
                    ),
                ).records
                sessions.forEach { session ->
                    val startMillis = session.startTime.toEpochMilli()
                    val endMillis = session.endTime.toEpochMilli()
                    val durationMinutes = ((endMillis - startMillis) / 60_000L).toInt().coerceAtLeast(1)
                    repository.upsertEntry(
                        JournalEntryInput(
                            timestamp = startMillis,
                            type = JournalEntryType.ACTIVITY,
                            title = session.title?.takeIf { it.isNotBlank() } ?: "Health activity",
                            note = session.notes,
                            durationMinutes = durationMinutes,
                            intensity = durationMinutes.inferredHealthIntensity(),
                            source = JournalEntrySource.HEALTH_CONNECT,
                            sourceRecordId = session.stableHealthRecordId("exercise", startMillis, endMillis),
                        ),
                    )
                    imported++
                }

                val steps = client.readRecords(
                    ReadRecordsRequest(
                        recordType = StepsRecord::class,
                        timeRangeFilter = TimeRangeFilter.between(start, now),
                    ),
                ).records
                steps
                    .filter { it.count >= 250L }
                    .forEach { record ->
                        val startMillis = record.startTime.toEpochMilli()
                        val endMillis = record.endTime.toEpochMilli()
                        val durationMinutes = ((endMillis - startMillis) / 60_000L).toInt().coerceAtLeast(1)
                        repository.upsertEntry(
                            JournalEntryInput(
                                timestamp = startMillis,
                                type = JournalEntryType.ACTIVITY,
                                title = "Steps",
                                note = "${record.count} steps",
                                amount = record.count.toFloat(),
                                durationMinutes = durationMinutes,
                                intensity = record.count.inferredStepIntensity(durationMinutes),
                                source = JournalEntrySource.HEALTH_CONNECT,
                                sourceRecordId = record.stableHealthRecordId("steps", startMillis, endMillis),
                            ),
                        )
                        imported++
                    }
                Log.i(LOG_ID, "Imported $imported Health Connect activity records")
            } catch (th: Throwable) {
                if (th is kotlinx.coroutines.CancellationException) throw th
                Log.stack(LOG_ID, "importActivity", th)
            } finally {
                activityImportActive.set(false)
            }
        }
    }

    companion object {
        val PERMISSIONS =
            if (Build.VERSION.SDK_INT < 28) {
                setOf("")
            } else {
                setOf(
                    getWritePermission(
                        BloodGlucoseRecord::class,
                    ),
                    getReadPermission(ExerciseSessionRecord::class),
                    getReadPermission(StepsRecord::class),
                )
            }
        var hasPermission = false
        private const val LOG_ID = "HealthConnection"

        /** Survives Activity recreation; cancelled only if we ever tear HC down process-wide. */
        private val appScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

        @Volatile
        private var instance: HealthConnection? = null

        private fun googleplay(context: ComponentActivity) {
            val playstr =
                "market://details?id=com.google.android.apps.healthdata&url=healthconnect://onboarding"
            val intent = Intent(Intent.ACTION_VIEW)
            intent.setPackage("com.android.vending")
            intent.setData(Uri.parse(playstr))
            intent.putExtra("overlay", true)
            intent.putExtra("callerId", context.packageName)
            context.startActivity(intent)
        }
        fun init(context: MainActivity) {
            if (instance == null) {
                appScope.launch {
                    susinit(context)
                }
            }
        }
        private suspend fun susinit(context: MainActivity): Int {
            if (Build.VERSION.SDK_INT < 28) {
                return HealthConnectClient.SDK_UNAVAILABLE
            }
            return try {
                var ret = HealthConnectClient.getSdkStatus(context)
                when (ret) {
                    HealthConnectClient.SDK_AVAILABLE -> {
                        Log.i(LOG_ID, "SDK_AVAILABLE")
                        val client = HealthConnectClient.getOrCreate(context)
                        val health = HealthConnection(client)
                        instance = health
                        Log.i(LOG_ID, "after getOrCreate")
                        health.checkPermissionsAndRun(context)
                        Log.i(LOG_ID, "after checkPermissionsAndRun")
                        MainActivity.tryHealth = 0
                    }

                    HealthConnectClient.SDK_UNAVAILABLE_PROVIDER_UPDATE_REQUIRED -> {
                        Log.i(LOG_ID, "SDK_UNAVAILABLE_PROVIDER_UPDATE_REQUIRED")
                        googleplay(context)
                        Log.i(LOG_ID, "After googleplay")
                    }

                    HealthConnectClient.SDK_UNAVAILABLE -> {
                        Log.i(LOG_ID, "SDK_UNAVAILABLE")
                    }

                    else -> Log.e(LOG_ID, "unknown return value from getSdkStatus(context)")
                }
                ret
            } catch (th: Throwable) {
                if (th is kotlinx.coroutines.CancellationException) throw th
                Log.stack(LOG_ID, "exception ", th)
                HealthConnectClient.SDK_UNAVAILABLE
            }
        }

        fun writeAll(sensorptr: Long, sensorname: String) {
            instance?.writeAllIns(sensorptr, sensorname)
        }
        fun importActivity(daysBack: Int = 14) {
            instance?.importActivityIns(daysBack) ?: MainActivity.thisone?.let { context ->
                appScope.launch {
                    susinit(context)
                    instance?.importActivityIns(daysBack)
                }
            }
        }

        /**
         * Sum of [StepsRecord] counts in [start, end). Null when Health Connect is
         * unavailable or the read permission has not been granted yet.
         */
        suspend fun readStepsBetween(start: Instant, end: Instant): Long? {
            val health = instance ?: return null
            if (!hasPermission) return null
            return try {
                health.client.readRecords(
                    ReadRecordsRequest(
                        recordType = StepsRecord::class,
                        timeRangeFilter = TimeRangeFilter.between(start, end),
                    ),
                ).records.sumOf { it.count }
            } catch (th: Throwable) {
                if (th is kotlinx.coroutines.CancellationException) throw th
                Log.stack(LOG_ID, "readStepsBetween", th)
                null
            }
        }

        public fun stop() {
            instance?.scope?.cancel()
            instance = null
        }
    }
}

private fun Int.inferredHealthIntensity(): JournalIntensity = when {
    this >= 75 -> JournalIntensity.INTENSE
    this >= 25 -> JournalIntensity.MODERATE
    else -> JournalIntensity.LIGHT
}

private fun Long.inferredStepIntensity(durationMinutes: Int): JournalIntensity {
    val stepsPerMinute = this.toFloat() / durationMinutes.coerceAtLeast(1)
    return when {
        stepsPerMinute >= 110f -> JournalIntensity.INTENSE
        stepsPerMinute >= 70f -> JournalIntensity.MODERATE
        else -> JournalIntensity.LIGHT
    }
}

private fun androidx.health.connect.client.records.Record.stableHealthRecordId(type: String, startMillis: Long, endMillis: Long): String {
    val id = metadata.id.takeIf { it.isNotBlank() }
    return "health_connect:$type:${id ?: "$startMillis:$endMillis"}"
}
