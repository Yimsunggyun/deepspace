package com.deepspace.sleepmonitor.data.repository

import com.deepspace.sleepmonitor.domain.model.SleepDisplayData

class SleepRepository {
    fun getDisplayData(): SleepDisplayData = SleepDisplayData.DUMMY
}
