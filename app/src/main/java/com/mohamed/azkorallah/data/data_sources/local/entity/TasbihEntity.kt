package com.mohamed.azkorallah.data.data_sources.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.mohamed.azkorallah.utils.Constant.TASBIH_TABLE

@Entity(tableName = TASBIH_TABLE)
data class TasbihEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0 ,
    val tasbih: String = "",
    val description: String = "",
    val count: Int = 0,
    val completedNum: Int = 0
)
