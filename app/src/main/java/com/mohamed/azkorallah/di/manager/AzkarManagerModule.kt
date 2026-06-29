package com.mohamed.azkorallah.di.manager

import android.content.Context
import com.mohamed.azkorallah.data.data_sources.local.azkarManager.AzkarFileManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AzkarManagerModule {

    @Provides
    @Singleton
    fun provideAzkarFileManagerModule(
        context: Context
    ): AzkarFileManager {
        return AzkarFileManager(context)
    }
}