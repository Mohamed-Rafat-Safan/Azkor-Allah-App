package com.mohamed.azkorallah.domain.repository

import com.mohamed.azkorallah.domain.model.quran.QuranPageData
import com.mohamed.azkorallah.domain.model.quran.QuranAya
import com.mohamed.azkorallah.domain.model.quran.QuranJoza
import com.mohamed.azkorallah.domain.model.quran.QuranPage
import com.mohamed.azkorallah.domain.model.quran.QuranSora

interface QuranRepository {

    suspend fun getAllQuranSoras(): List<QuranSora>

    suspend fun getAllQuranJoza(): List<QuranJoza>

    suspend fun getAllQuranPages(): List<QuranPage>

    suspend fun getAyaBySubText(query: String): List<QuranAya>

    suspend fun getOneQuranPage(pageNum: Int): QuranPageData

}
