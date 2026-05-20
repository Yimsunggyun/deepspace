package com.deepspace.sleepmonitor.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sleep_sessions")
data class SleepSessionEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val bedTime: Long,
    val wakeTime: Long,
    val score: Int,
    val deepSleepMinutes: Int,
    val lightSleepMinutes: Int,
    val awakeMinutes: Int,
    val snoringCount: Int
)
