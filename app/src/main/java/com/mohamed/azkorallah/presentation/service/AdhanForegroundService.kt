package com.mohamed.azkorallah.presentation.service

import android.app.Service
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import com.mohamed.azkorallah.presentation.alarm.PrayerNotificationHelper

class AdhanForegroundService : Service() {

    private lateinit var adhanPlayer: AdhanPlayer
    private val notificationId = 1001 // ID ثابت للإشعار

    override fun onCreate() {
        super.onCreate()
        adhanPlayer = AdhanPlayer(this)
        PrayerNotificationHelper.createChannel(this)
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val prayerName = intent?.getStringExtra("prayer_name") ?: "الصلاة"

        val notification = PrayerNotificationHelper.buildNotification(this, prayerName)

        // Foreground Notification أثناء الأذان
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            startForeground(
                notificationId,
                notification,
                ServiceInfo.FOREGROUND_SERVICE_TYPE_MEDIA_PLAYBACK
            )
        } else {
            startForeground(notificationId, notification)
        }

        adhanPlayer.play(prayerName)
        adhanPlayer.onAdhanFinished = {
            // أوقف Foreground
            stopForeground(STOP_FOREGROUND_REMOVE)

            // عرض Notification عادي بعد انتهاء الأذان بنفس الـ ID
            PrayerNotificationHelper.showNormalNotification(this, prayerName, notificationId)

            // أوقف السيرفيس
            stopSelf()
        }

        return START_NOT_STICKY
    }

    override fun onDestroy() {
        adhanPlayer.stop()
        stopForeground(STOP_FOREGROUND_REMOVE)
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
