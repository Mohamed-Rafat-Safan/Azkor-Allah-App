package com.mohamed.azkorallah.di.use_case

import android.content.Context
import com.mohamed.azkorallah.data.data_sources.local.adhanLibrary.AdhanLibraryManager
import com.mohamed.azkorallah.data.data_sources.local.dataStore.DataStoreManager
import com.mohamed.azkorallah.domain.use_case.prayerTimes.PrayerReschedulingUseCase
import com.mohamed.azkorallah.presentation.alarm.AlarmScheduler
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object PrayerReschedulingUseCaseModule {

    @Provides
    @Singleton
    fun providePrayerReschedulingUseCase(context: Context): PrayerReschedulingUseCase {
        return PrayerReschedulingUseCase(
            adhanLibraryManager = AdhanLibraryManager(),
            dataStoreManager = DataStoreManager(context),
            alarmScheduler = AlarmScheduler(context)
        )
    }

}

