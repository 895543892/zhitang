package com.zkcarl.zhitang.data.eventlog

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

internal const val EVENT_LOG_DATABASE_VERSION = 1

/**
 * Nightscout send + alert event history, kept out of [com.zkcarl.zhitang.data.HistoryDatabase]
 * so this feature does not touch the long glucose-history migration chain.
 */
@Database(
    entities = [NightscoutSendLogEntity::class, AlertEventLogEntity::class],
    version = EVENT_LOG_DATABASE_VERSION,
    exportSchema = true,
)
abstract class EventLogDatabase : RoomDatabase() {
    abstract fun eventLogDao(): EventLogDao

    companion object {
        private const val FILE_NAME = "event_log.db"

        @Volatile
        private var instance: EventLogDatabase? = null

        fun getInstance(context: Context): EventLogDatabase =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    EventLogDatabase::class.java,
                    FILE_NAME,
                ).build().also { instance = it }
            }
    }
}
