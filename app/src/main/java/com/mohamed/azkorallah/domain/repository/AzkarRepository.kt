package com.mohamed.azkorallah.domain.repository

import com.mohamed.azkorallah.domain.model.azkar.AzkarCategory
import com.mohamed.azkorallah.domain.model.azkar.Zekr

interface AzkarRepository {
    suspend fun getAllAzkar(): List<AzkarCategory>

    suspend fun getAzkarByCategory(category: String): List<Zekr>

}