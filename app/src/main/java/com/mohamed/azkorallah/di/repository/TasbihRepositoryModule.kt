package com.mohamed.azkorallah.di.repository

import com.mohamed.azkorallah.data.data_sources.local.db.TasbihDao
import com.mohamed.azkorallah.data.repository.TasbihRepositoryImpl
import com.mohamed.azkorallah.domain.repository.TasbihRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object TasbihRepositoryModule {

    @Provides
    @Singleton
    fun provideTasbihRepository(tasbihDao: TasbihDao): TasbihRepository {
        return TasbihRepositoryImpl(tasbihDao)
    }
}