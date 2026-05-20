package com.deepspace.sleepmonitor.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.deepspace.sleepmonitor.data.local.entity.AudioClipEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AudioClipDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(clip: AudioClipEntity): Long

    @Query("""
        SELECT * FROM audio_clips
        WHERE sessionId = :sessionId
        ORDER BY timestamp ASC
    """)
    fun getClipsBySession(sessionId: Long): Flow<List<AudioClipEntity>>

    @Query("""
        SELECT * FROM audio_clips
        WHERE sessionId = :sessionId AND label = 'SNORING'
        ORDER BY timestamp ASC
    """)
    fun getSnoringClips(sessionId: Long): Flow<List<AudioClipEntity>>

    @Query("DELETE FROM audio_clips WHERE sessionId = :sessionId")
    suspend fun deleteBySession(sessionId: Long)
}
