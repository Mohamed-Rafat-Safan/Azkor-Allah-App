package com.mohamed.azkorallah.di.repository

import com.mohamed.azkorallah.data.data_sources.remote.api.RadioApi
import com.mohamed.azkorallah.data.repository.RadioRepositoryImpl
import com.mohamed.azkorallah.domain.repository.RadioRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RadioRepositoryModule {

    @Provides
    @Singleton
    fun provideRadioRepository(radioApi: RadioApi): RadioRepository {
        return RadioRepositoryImpl(radioApi)
    }
}