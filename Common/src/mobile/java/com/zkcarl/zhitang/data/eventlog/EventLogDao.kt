package com.zkcarl.zhitang.data.eventlog

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface EventLogDao {
    @Insert
    suspend fun insertNightscoutSend(row: NightscoutSendLogEntity): Long

    @Insert
    suspend fun insertAlertEvent(row: AlertEventLogEntity): Long

    @Query("SELECT * FROM nightscout_send_log ORDER BY atMs DESC LIMIT :limit")
    fun observeNightscoutSends(limit: Int): Flow<List<NightscoutSendLogEntity>>

    @Query("SELECT * FROM alert_event_log ORDER BY atMs DESC LIMIT :limit")
    fun observeAlertEvents(limit: Int): Flow<List<AlertEventLogEntity>>

    @Query(
        """
        DELETE FROM nightscout_send_log WHERE id NOT IN (
            SELECT id FROM nightscout_send_log ORDER BY atMs DESC LIMIT :keep
        )
        """
    )
    suspend fun pruneNightscoutSends(keep: Int)

    @Query(
        """
        DELETE FROM alert_event_log WHERE id NOT IN (
            SELECT id FROM alert_event_log ORDER BY atMs DESC LIMIT :keep
        )
        """
    )
    suspend fun pruneAlertEvents(keep: Int)

    @Query("DELETE FROM nightscout_send_log")
    suspend fun clearNightscoutSends()

    @Query("DELETE FROM alert_event_log")
    suspend fun clearAlertEvents()
}
