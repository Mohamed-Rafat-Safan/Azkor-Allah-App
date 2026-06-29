package com.mohamed.azkorallah.presentation.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.mohamed.azkorallah.presentation.alarm.RescheduleAlarm

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        when (intent?.action) {
            Intent.ACTION_BOOT_COMPLETED,
            Intent.ACTION_MY_PACKAGE_REPLACED,
            Intent.ACTION_TIME_CHANGED,
            Intent.ACTION_TIMEZONE_CHANGED -> {
                // reschedule alarms
                RescheduleAlarm(context).rescheduleTodayPrayerAlarms()
            }
        }
    }
}
