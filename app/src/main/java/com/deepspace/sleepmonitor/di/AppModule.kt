package com.deepspace.sleepmonitor.di

import com.deepspace.sleepmonitor.data.repository.SleepRepository

// Hilt 의존성 추가 후 @Module / @InstallIn 으로 교체 예정
object AppModule {
    fun provideSleepRepository(): SleepRepository = SleepRepository()
}
