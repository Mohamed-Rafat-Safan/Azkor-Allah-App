package com.mohamed.azkorallah.presentation

import android.app.Application
import com.mohamed.azkorallah.presentation.alarm.RescheduleAlarm
import com.jakewharton.threetenabp.AndroidThreeTen
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class MyApp : Application(){

    override fun onCreate() {
        super.onCreate()

        AndroidThreeTen.init(this)

        RescheduleAlarm(this).rescheduleTodayPrayerAlarms()
    }

}