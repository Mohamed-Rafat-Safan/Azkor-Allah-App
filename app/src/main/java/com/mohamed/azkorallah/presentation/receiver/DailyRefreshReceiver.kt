package com.mohamed.azkorallah.presentation.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.mohamed.azkorallah.domain.use_case.prayerTimes.PrayerReschedulingUseCase
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class DailyRefreshReceiver() : BroadcastReceiver() {
    @Inject
    lateinit var prayerReschedulingUseCase: PrayerReschedulingUseCase

    override fun onReceive(context: Context, intent: Intent?) {
        CoroutineScope(Dispatchers.IO).launch  {
            prayerReschedulingUseCase.rescheduleTodayPrayerAlarms()
        }
    }

}
