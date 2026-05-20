package com.deepspace.sleepmonitor.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.deepspace.sleepmonitor.data.local.dao.AudioClipDao
import com.deepspace.sleepmonitor.data.local.dao.SleepSessionDao
import com.deepspace.sleepmonitor.data.local.entity.AudioClipEntity
import com.deepspace.sleepmonitor.data.local.entity.SleepSessionEntity

@Database(
    entities = [
        SleepSessionEntity::class,
        AudioClipEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class SleepDatabase : RoomDatabase() {

    abstract fun sleepSessionDao(): SleepSessionDao
    abstract fun audioClipDao(): AudioClipDao

    companion object {
        @Volatile
        private var INSTANCE: SleepDatabase? = null

        fun getDatabase(context: Context): SleepDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    SleepDatabase::class.java,
                    "sleep_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
