package com.mohamed.azkorallah.data.repository

import com.mohamed.azkorallah.data.data_sources.local.azkarManager.AzkarFileManager
import com.mohamed.azkorallah.domain.model.azkar.AzkarCategory
import com.mohamed.azkorallah.domain.model.azkar.Zekr
import com.mohamed.azkorallah.domain.repository.AzkarRepository

class AzkarRepositoryImpl(
    private val azkarFileManager: AzkarFileManager
): AzkarRepository {

    override suspend fun getAllAzkar(): List<AzkarCategory> {
        return azkarFileManager.loadAzkarFromAssets()
    }

    override suspend fun getAzkarByCategory(category: String): List<Zekr> {
        val azkar = azkarFileManager.loadAzkarFromAssets()
        return azkar.find { it.category == category }?.zekrList ?: emptyList()
    }
}