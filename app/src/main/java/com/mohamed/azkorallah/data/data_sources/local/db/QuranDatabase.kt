package com.mohamed.azkorallah.data.data_sources.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.mohamed.azkorallah.data.data_sources.local.entity.QuranEntity

@Database(entities = [QuranEntity::class], version = 1)
abstract class QuranDatabase : RoomDatabase() {
    abstract val quranDao: QuranDao
}