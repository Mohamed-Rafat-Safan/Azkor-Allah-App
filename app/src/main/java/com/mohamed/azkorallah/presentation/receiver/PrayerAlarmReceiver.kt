package com.mohamed.azkorallah.presentation.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.PowerManager
import androidx.core.content.ContextCompat
import com.mohamed.azkorallah.presentation.service.AdhanForegroundService

class PrayerAlarmReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {

        val prayerName = intent.getStringExtra("PRAYER_NAME") ?: return
        val prayerTime = intent.getLongExtra("PRAYER_TIME", 0L)

        // screen light
        wakeScreen(context)

        // show notification
        val intent = Intent(context, AdhanForegroundService::class.java).apply {
            putExtra("prayer_name", prayerName)
        }

        ContextCompat.startForegroundService(context, intent)

    }

    private fun wakeScreen(context: Context) {
        val powerManager =
            context.getSystemService(Context.POWER_SERVICE) as PowerManager

        val wakeLock = powerManager.newWakeLock(
            PowerManager.SCREEN_BRIGHT_WAKE_LOCK or
                    PowerManager.ACQUIRE_CAUSES_WAKEUP,
            "AzkarAllah:PrayerWakeLock"
        )

        // 15 second
        wakeLock.acquire(15_000)
    }
}
