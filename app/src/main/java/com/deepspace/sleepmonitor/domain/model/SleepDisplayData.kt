package com.deepspace.sleepmonitor.domain.model

data class SleepDisplayData(
    val durationLabel: String,
    val score: Int,
    val bedTime: String,
    val wakeTime: String,
    val deepSleepMinutes: Int,
    val deepSleepPercent: Int,
    val lightSleepMinutes: Int,
    val lightSleepPercent: Int,
    val awakeMinutes: Int,
    val awakePercent: Int,
    val snoringCount: Int,
    val snoringTimes: List<String>,
    val challengeDays: Int,
    val challengeTotalDays: Int,
    val streakDays: Int
) {
    companion object {
        val DUMMY = SleepDisplayData(
            durationLabel = "7h 42m",
            score = 82,
            bedTime = "23:10",
            wakeTime = "06:52",
            deepSleepMinutes = 134,
            deepSleepPercent = 31,
            lightSleepMinutes = 262,
            lightSleepPercent = 59,
            awakeMinutes = 43,
            awakePercent = 8,
            snoringCount = 3,
            snoringTimes = listOf("01:10", "01:22", "02:10"),
            challengeDays = 9,
            challengeTotalDays = 21,
            streakDays = 5
        )
    }
}
