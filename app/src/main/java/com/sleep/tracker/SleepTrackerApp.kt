package com.sleep.tracker

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class SleepTrackerApp : Application() {
    override fun onCreate() {
        super.onCreate()
    }
}
