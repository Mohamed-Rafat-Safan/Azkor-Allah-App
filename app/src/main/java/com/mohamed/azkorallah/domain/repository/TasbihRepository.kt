package com.mohamed.azkorallah.domain.repository

import com.mohamed.azkorallah.data.data_sources.local.entity.TasbihEntity
import kotlinx.coroutines.flow.Flow

interface TasbihRepository {
    suspend fun upsertTasbih(tasbih: TasbihEntity)
    fun getTasbihById(id: Int): Flow<TasbihEntity?>
    fun getAllTasbih(): Flow<List<TasbihEntity>>

    suspend fun incrementTasbihCompletedNum(id: Int)
    suspend fun resetTasbihCompletedNum(id: Int)

    suspend fun deleteTasbih(id: Int)
}