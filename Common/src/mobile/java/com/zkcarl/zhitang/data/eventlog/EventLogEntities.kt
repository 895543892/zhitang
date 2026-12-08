package com.zkcarl.zhitang.data.eventlog

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/** One Nightscout HTTP attempt (entries / treatments / device-status / sensor-start). */
@Entity(
    tableName = "nightscout_send_log",
    indices = [Index(value = ["atMs"])],
)
data class NightscoutSendLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val atMs: Long,
    /** Request kind from NightPost, e.g. primary / device-status(iob) / sensor-start. */
    val channel: String,
    val httpCode: Int,
    val ok: Boolean,
    /** Truncated response / error line for the list subtitle. */
    val summary: String,
)

/** One alert lifecycle event: fired / cleared / snoozed / dismissed. */
@Entity(
    tableName = "alert_event_log",
    indices = [Index(value = ["atMs"])],
)
data class AlertEventLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val atMs: Long,
    val alertTypeId: Int,
    /** fired | cleared | snoozed | dismissed */
    val action: String,
    val detail: String,
)
