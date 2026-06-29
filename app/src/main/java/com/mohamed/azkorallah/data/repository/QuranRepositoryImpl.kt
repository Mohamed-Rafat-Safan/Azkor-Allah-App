package com.mohamed.azkorallah.data.repository

import com.mohamed.azkorallah.data.data_sources.local.db.QuranDao
import com.mohamed.azkorallah.domain.model.quran.QuranPageData
import com.mohamed.azkorallah.domain.model.quran.QuranAya
import com.mohamed.azkorallah.domain.model.quran.QuranJoza
import com.mohamed.azkorallah.domain.model.quran.QuranPage
import com.mohamed.azkorallah.domain.model.quran.QuranSora
import com.mohamed.azkorallah.domain.repository.QuranRepository

class QuranRepositoryImpl(
    private val quranDao: QuranDao,
) : QuranRepository {

    override suspend fun getAllQuranSoras(): List<QuranSora> {
        return quranDao.getAllQuranSoras()
    }

    override suspend fun getAllQuranJoza(): List<QuranJoza> {
        return quranDao.getAllQuranJoza()
    }

    override suspend fun getAllQuranPages(): List<QuranPage> {
        return quranDao.getAllQuranPages()
    }

    override suspend fun getAyaBySubText(query: String): List<QuranAya> {
        return quranDao.getAyaBySubText(query)
    }

    override suspend fun getOneQuranPage(pageNum: Int): QuranPageData {
        return quranDao.getQuranPageData(pageNum)
    }

}
