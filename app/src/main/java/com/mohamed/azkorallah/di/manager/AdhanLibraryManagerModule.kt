package com.mohamed.azkorallah.di.manager

import com.mohamed.azkorallah.data.data_sources.local.adhanLibrary.AdhanLibraryManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AdhanLibraryManagerModule {

    @Provides
    @Singleton
    fun provideAdhanLibraryManagerModule(): AdhanLibraryManager {
        return AdhanLibraryManager()
    }
}

