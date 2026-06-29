package com.mohamed.azkorallah.presentation.alarm

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import android.provider.Settings
import com.batoulapps.adhan2.Prayer
import com.mohamed.azkorallah.presentation.receiver.PrayerAlarmReceiver
import com.mohamed.azkorallah.utils.Converter.prayerNameArabic
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
class AlarmScheduler(private val context: Context) {

    fun schedulePrayerAlarm(
        prayerType: Prayer,
        prayerTime: Instant
    ) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S &&
            !alarmManager.canScheduleExactAlarms()
        ) {
            val intent = Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
            context.startActivity(intent)
            return
        }

        val intent = Intent(context, PrayerAlarmReceiver::class.java).apply {
            putExtra("PRAYER_NAME", prayerNameArabic(prayerType))
            putExtra("PRAYER_TIME", prayerTime.toEpochMilliseconds())
        }

        val pendingIntent = PendingIntent.getBroadcast(
            context,
            prayerType.name.hashCode(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        alarmManager.setExactAndAllowWhileIdle(
            AlarmManager.RTC_WAKEUP,
            prayerTime.toEpochMilliseconds(),
            pendingIntent
        )
    }

    fun cancelPrayerAlarm(prayerType: Prayer){
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent(context, PrayerAlarmReceiver::class.java)

        val pendingIntent = PendingIntent.getBroadcast(
            context,
            prayerType.name.hashCode(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        alarmManager.cancel(pendingIntent)
    }

    fun cancelAllAlarms() {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        Prayer.entries.forEach { prayer ->
            val intent = Intent(context, PrayerAlarmReceiver::class.java)

            val pendingIntent = PendingIntent.getBroadcast(
                context,
                prayer.name.hashCode(),
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            alarmManager.cancel(pendingIntent)
        }
    }

}