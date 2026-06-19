package com.sleep.tracker.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.sleep.tracker.data.model.SleepSession

@Database(entities = [SleepSession::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun sleepDao(): SleepDao
}
