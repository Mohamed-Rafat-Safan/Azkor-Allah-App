package com.mohamed.azkorallah.presentation.alarm

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.media.AudioAttributes
import android.os.Build
import androidx.core.app.NotificationCompat
import com.mohamed.azkorallah.R

object PrayerNotificationHelper {

    const val CHANNEL_ID = "prayer_channel"
    private const val CHANNEL_NAME = "Prayer Notifications"

    fun createChannel(context: Context) {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            val manager =
                context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

            val audioAttributes = AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_ALARM)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build()

            val channel = NotificationChannel(
                CHANNEL_ID,
                CHANNEL_NAME,
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                enableVibration(true)
                setSound(null, audioAttributes) // الصوت من MediaPlayer مش من notification
                description = "Prayer time notifications"
            }

            manager.createNotificationChannel(channel)
        }
    }

    fun showNotification(context: Context, prayerName: String, notificationId: Int = 1001) {
        val manager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        createChannel(context)

        val notification = buildNotification(context, prayerName)

        manager.notify(notificationId, notification)
    }

    fun showNormalNotification(context: Context, prayerName: String, notificationId: Int) {
        val manager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.mosque_notfi)
            .setContentTitle("تم الانتهاء من أذان $prayerName")
            .setContentText("تقبل الله منا ومنكم صالح الأعمال")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .setOngoing(false)
            .build()

        manager.notify(notificationId, notification)
    }

    fun buildNotification(context: Context, prayerName: String): Notification {
        return NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.mosque_notfi)
            .setContentTitle("حان الآن موعد صلاة $prayerName")
            .setContentText("الله أكبر الله أكبر")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setCategory(NotificationCompat.CATEGORY_ALARM)
            .setOngoing(false)
            .setAutoCancel(true)
            .setSilent(true)
            .build()
    }
}


/*
object PrayerNotificationHelper {
    fun showNotification(context: Context, prayerName: String) {

        val channelId = "prayer_channel"

        val manager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        val soundUri = "android.resource://${context.packageName}/${R.raw.adhan}".toUri()

        // Android 8+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            val audioAttributes = AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_MEDIA)
                .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                .build()


            val channel = NotificationChannel(
                channelId,
                "Prayer Notifications",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                setSound(soundUri, audioAttributes)
            }

            manager.createNotificationChannel(channel)
        }

        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(R.drawable.mosque_notfi)
            .setSubText("تَطْبِيقُ اذْكُرِ اللَّهَ")
            .setContentTitle("حان الآن موعد صلاة $prayerName")
            .setContentText("الله أكبر الله أكبر")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setCategory(NotificationCompat.CATEGORY_ALARM)
            .setAutoCancel(true)
            .apply {
                // للأندرويد القديم بس
                if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
                    setSound(soundUri)
                }
            }
            .build()

        manager.notify(prayerName.hashCode(), notification)
    }
}


*/