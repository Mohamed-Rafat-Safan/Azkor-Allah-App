package com.mohamed.azkorallah.di

import android.app.Application
import androidx.room.Room
import com.mohamed.azkorallah.data.data_sources.local.db.IslamicDatabase
import com.mohamed.azkorallah.data.data_sources.local.db.QuranDao
import com.mohamed.azkorallah.data.data_sources.local.db.QuranDatabase
import com.mohamed.azkorallah.data.data_sources.local.db.TasbihDao
import com.mohamed.azkorallah.utils.Constant.ISLAMIC_DATABASE_NAME
import com.mohamed.azkorallah.utils.Constant.QURAN_DATABASE_NAME
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideQuranDatabase(
        context: Application,
    ): QuranDatabase {
        return Room.databaseBuilder(
            context = context,
            klass = QuranDatabase::class.java,
            name = QURAN_DATABASE_NAME
        )
            .createFromAsset("quran/databases/$QURAN_DATABASE_NAME")
            .build()
    }

    @Provides
    @Singleton
    fun provideQuranDao(
        quranDatabase: QuranDatabase,
    ): QuranDao = quranDatabase.quranDao


    @Provides
    @Singleton
    fun provideIslamicDatabase(
        context: Application,
    ): IslamicDatabase {
        return Room.databaseBuilder(
            context = context,
            klass = IslamicDatabase::class.java,
            name = ISLAMIC_DATABASE_NAME
        ).build()
    }


    @Provides
    @Singleton
    fun provideTasbihDao(
        islamicDatabase: IslamicDatabase,
    ): TasbihDao = islamicDatabase.tasbihDao

}