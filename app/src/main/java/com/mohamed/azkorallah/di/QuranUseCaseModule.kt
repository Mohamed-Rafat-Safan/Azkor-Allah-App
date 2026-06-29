package com.mohamed.azkorallah.di

//import com.mohamed.azkorallah.domain.repository.QuranRepository
//import dagger.Module
//import dagger.Provides
//import dagger.hilt.InstallIn
//import dagger.hilt.components.SingletonComponent
//import javax.inject.Singleton
//
//@Module
//@InstallIn(SingletonComponent::class)
//object QuranUseCaseModule {
//
//    @Provides
//    @Singleton
//    fun provideQuranUseCase(repository: QuranRepository): QuranUseCase {
//        return QuranUseCase(
//            getQuranSurahs = GetQuranSurahs(repository),
//            getAllQuranPages = GetAllQuranPages(repository)
//        )
//    }
//}