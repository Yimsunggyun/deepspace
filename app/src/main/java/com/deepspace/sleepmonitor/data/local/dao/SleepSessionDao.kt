package com.deepspace.sleepmonitor.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.deepspace.sleepmonitor.data.local.entity.SleepSessionEntity

@Dao
interface SleepSessionDao {

    @Query("SELECT * FROM sleep_sessions ORDER BY bedTime DESC LIMIT 1")
    suspend fun getLatest(): SleepSessionEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(session: SleepSessionEntity)

    @Delete
    suspend fun delete(session: SleepSessionEntity)
}
