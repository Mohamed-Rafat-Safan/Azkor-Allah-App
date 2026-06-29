package com.mohamed.azkorallah.data.repository

import com.mohamed.azkorallah.data.data_sources.local.db.TasbihDao
import com.mohamed.azkorallah.data.data_sources.local.entity.TasbihEntity
import com.mohamed.azkorallah.domain.repository.TasbihRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class TasbihRepositoryImpl @Inject constructor(
    private val tasbihDao: TasbihDao
) : TasbihRepository {

    override suspend fun upsertTasbih(tasbih: TasbihEntity) {
        tasbihDao.upsertTasbih(tasbih)
    }

    override fun getTasbihById(id: Int): Flow<TasbihEntity?> {
        return tasbihDao.getTasbihById(id)
    }

    override fun getAllTasbih(): Flow<List<TasbihEntity>> {
        return tasbihDao.getAllTasbih()
    }

    override suspend fun incrementTasbihCompletedNum(id: Int) {
        tasbihDao.incrementTasbihCompletedNum(id)
    }

    override suspend fun resetTasbihCompletedNum(id: Int) {
        tasbihDao.resetTasbihCompletedNum(id)
    }

    override suspend fun deleteTasbih(id: Int) {
        tasbihDao.deleteTasbih(id)
    }

}