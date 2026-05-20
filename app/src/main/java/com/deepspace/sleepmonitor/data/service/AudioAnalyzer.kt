package com.deepspace.sleepmonitor.data.service

import kotlin.math.log10
import kotlin.math.sqrt

object AudioAnalyzer {

    private const val SNORING_DB_THRESHOLD = 45.0
    private const val NOISE_DB_THRESHOLD = 35.0

    fun calculateDecibel(buffer: ShortArray, size: Int): Double {
        var sum = 0.0
        for (i in 0 until size) {
            sum += buffer[i].toLong() * buffer[i].toLong()
        }
        val rms = sqrt(sum / size)
        return if (rms > 0) 20 * log10(rms) else 0.0
    }

    fun detectLabel(decibel: Double): String {
        return when {
            decibel >= SNORING_DB_THRESHOLD -> "SNORING"
            decibel >= NOISE_DB_THRESHOLD   -> "NOISE"
            else                            -> "SILENT"
        }
    }

    fun isSnoringPattern(recentLabels: List<String>): Boolean {
        if (recentLabels.size < 3) return false
        val snoringCount = recentLabels
            .takeLast(5)
            .count { it == "SNORING" }
        return snoringCount >= 3
    }
}
