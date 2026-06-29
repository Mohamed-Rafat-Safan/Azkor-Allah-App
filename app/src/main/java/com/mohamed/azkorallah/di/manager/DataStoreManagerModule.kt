package com.mohamed.azkorallah.di.manager

import android.content.Context
import com.mohamed.azkorallah.data.data_sources.local.dataStore.DataStoreManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataStoreManagerModule {

    @Provides
    @Singleton
    fun provideDataStoreRepository(
        context: Context
    ): DataStoreManager {
        return DataStoreManager(context)
    }
}