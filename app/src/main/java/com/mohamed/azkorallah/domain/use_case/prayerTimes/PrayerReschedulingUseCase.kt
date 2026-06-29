package com.mohamed.azkorallah.domain.use_case.prayerTimes

import android.util.Log
import com.batoulapps.adhan2.Prayer
import com.mohamed.azkorallah.data.data_sources.local.adhanLibrary.AdhanLibraryManager
import com.mohamed.azkorallah.data.data_sources.local.dataStore.DataStoreManager
import com.mohamed.azkorallah.presentation.alarm.AlarmScheduler
import com.mohamed.azkorallah.presentation.prayer_times.PrayerNotificationKeys
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

//

@OptIn(ExperimentalTime::class)
class PrayerReschedulingUseCase @Inject constructor(
    private val adhanLibraryManager: AdhanLibraryManager,
    private val dataStoreManager: DataStoreManager,
    private val alarmScheduler: AlarmScheduler
) {

    suspend fun rescheduleTodayPrayerAlarms() = coroutineScope {

        Log.d("PrayerReschedulingUseCase", "rescheduleTodayPrayerAlarms: Stared function")

        // Delete all old alarms
        alarmScheduler.cancelAllAlarms()

        //  Retrieve current location
        val (lat, lng) = dataStoreManager.getLocation().first()

        if (lat == null || lng == null) {
            return@coroutineScope
        }

        // get all prayer times for today
        val prayerTimes = adhanLibraryManager.getPrayerTimes(lat, lng)

        // Schedule each new alarm if notifications are enable
        Prayer.entries.forEach { prayer ->
            val isNotificationEnabled = isPrayerHaveNotification(prayerType = prayer).first()

            if (isNotificationEnabled) {
                // Calculate prayer time for today
                val prayerDate = prayerTimes.timeForPrayer(prayer) ?: return@forEach
                val now = Clock.System.now()

                if (prayerDate > now) {
                    alarmScheduler.schedulePrayerAlarm(
                        prayerType = prayer,
                        prayerTime = prayerDate
                    )
                }

            }
        }

        Log.d("PrayerReschedulingUseCase", "rescheduleTodayPrayerAlarms: End function")

    }

    private fun isPrayerHaveNotification(
        prayerType: Prayer
    ): Flow<Boolean> {
        if (prayerType == Prayer.SUNRISE || prayerType == Prayer.NONE) return flowOf(false)
        val key = PrayerNotificationKeys.fromType(prayerType)
        return dataStoreManager.getNotification(key)
    }
}

