package com.mohamed.azkorallah.di.repository

import com.mohamed.azkorallah.data.data_sources.local.db.QuranDao
import com.mohamed.azkorallah.data.repository.QuranRepositoryImpl
import com.mohamed.azkorallah.domain.repository.QuranRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object QuranRepositoryModule {

    @Provides
    @Singleton
    fun provideQuranRepository(quranDao: QuranDao): QuranRepository {
        return QuranRepositoryImpl(quranDao = quranDao)
    }
}