package com.mohamed.azkorallah.di

import android.content.Context
import com.mohamed.azkorallah.presentation.alarm.AlarmScheduler
import com.mohamed.azkorallah.presentation.alarm.RescheduleAlarm
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AlarmSchedulerModule {

    @Provides
    @Singleton
    fun provideAlarmScheduler(context: Context): AlarmScheduler {
        return AlarmScheduler(context)
    }


    @Provides
    @Singleton
    fun provideRescheduleAlarm(context: Context): RescheduleAlarm {
        return RescheduleAlarm(context)
    }

}

