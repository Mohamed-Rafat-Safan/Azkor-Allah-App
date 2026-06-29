package com.mohamed.azkorallah.data.data_sources.local.db

import androidx.room.Dao
import androidx.room.Query
import com.mohamed.azkorallah.domain.model.quran.QuranPageData
import com.mohamed.azkorallah.domain.model.quran.QuranAya
import com.mohamed.azkorallah.domain.model.quran.QuranJoza
import com.mohamed.azkorallah.domain.model.quran.QuranPage
import com.mohamed.azkorallah.domain.model.quran.QuranSora
import com.mohamed.azkorallah.utils.Constant.QURAN_TABLE

@Dao
interface QuranDao {

    @Query(
        """
            SELECT 
                sora_num AS soraNum,
                sora_name_ar AS arName,
                sora_name_en AS enName,
                sora_type AS soraType,
                COUNT(aya_num) AS ayaNum,
                MIN(page) AS page
            FROM $QURAN_TABLE
            GROUP BY sora_num
            ORDER BY sora_num
        """
    )
    suspend fun getAllQuranSoras(): List<QuranSora>


    @Query(
        """
            SELECT 
                jozz_num AS jozaNum,
                jozz_name_ar As jozaName,
                MIN(page) AS startPage,
                MAX(page) AS endPage
            FROM $QURAN_TABLE
            GROUP BY jozz_num
            ORDER BY jozz_num
        """
    )
    suspend fun getAllQuranJoza(): List<QuranJoza>


    @Query(
        """
        SELECT 
            t.page AS page,
            t.sora_num AS soraNum,
            t.sora_name_ar AS soraNameAr,
            t.sora_name_en AS soraNameEn,
            t.sora_type AS soraType
        FROM $QURAN_TABLE t        
        INNER JOIN (
            SELECT page, MIN(aya_num) AS minAya
            FROM $QURAN_TABLE
            GROUP BY page
        ) m
        ON t.page = m.page AND t.aya_num = m.minAya
        GROUP BY t.page
        ORDER BY t.page
    """
    )
    suspend fun getAllQuranPages(): List<QuranPage>


    @Query(
        """
            SELECT  
                aya_num AS ayaNum, 
                aya_text AS ayaText,
                aya_text_emlaey AS ayaTextEmlaey,
                sora_name_ar AS soraName,
                sora_num AS soraNum,
                jozz_name_ar AS jozzName,
                page AS page
            FROM $QURAN_TABLE 
            WHERE aya_text_emlaey LIKE '%' || :subAya || '%'
        """
    )
    suspend fun getAyaBySubText(subAya: String): List<QuranAya>


    @Query(
        """
        SELECT 
            page AS pageNum,
            sora_name_ar AS soraName,
            jozz_name_ar AS jozaName,
            aya_num AS ayaNum,
            line_start AS lineStart
        FROM $QURAN_TABLE
        WHERE page = :pageNum
        ORDER BY aya_num ASC, line_start ASC
        LIMIT 1
    """
    )
    suspend fun getQuranPageData(pageNum: Int): QuranPageData


}