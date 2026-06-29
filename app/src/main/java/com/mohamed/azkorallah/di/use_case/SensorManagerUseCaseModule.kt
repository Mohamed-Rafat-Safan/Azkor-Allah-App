package com.mohamed.azkorallah.di.use_case

import android.content.Context
import com.mohamed.azkorallah.domain.use_case.qiblaDirection.CompassSensorUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object SensorManagerUseCaseModule {

    @Provides
    @Singleton
    fun provideSensorManagerUseCase(context: Context): CompassSensorUseCase {
        return CompassSensorUseCase(context)
    }

}
