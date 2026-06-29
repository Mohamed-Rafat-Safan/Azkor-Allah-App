package com.mohamed.azkorallah.di.manager

import android.content.Context
import com.mohamed.azkorallah.data.data_sources.local.location.LocationManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object LocationProviderModule {

    @Provides
    @Singleton
    fun provideLocationProviderManager(context: Context): LocationManager {
        return LocationManager(context)
    }
}

