package com.mohamed.azkorallah.data.data_sources.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.mohamed.azkorallah.data.data_sources.local.entity.TasbihEntity


@Database(entities = [TasbihEntity::class], version = 1)
abstract class IslamicDatabase : RoomDatabase() {
    abstract val tasbihDao: TasbihDao
}
