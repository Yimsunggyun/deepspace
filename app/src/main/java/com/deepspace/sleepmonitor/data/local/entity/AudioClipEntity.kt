package com.deepspace.sleepmonitor.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "audio_clips")
data class AudioClipEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val sessionId: Long,
    val filePath: String,
    val timestamp: String,
    val durationSec: Int,
    val decibelPeak: Float,
    val label: String
)
