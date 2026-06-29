package com.mohamed.azkorallah.data.data_sources.local.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.mohamed.azkorallah.data.data_sources.local.entity.TasbihEntity
import com.mohamed.azkorallah.utils.Constant.TASBIH_TABLE
import kotlinx.coroutines.flow.Flow

@Dao
interface TasbihDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertTasbih(tasbih: TasbihEntity)

    @Query("SELECT * FROM $TASBIH_TABLE WHERE id = :id")
    fun getTasbihById(id: Int): Flow<TasbihEntity?>

    @Query("SELECT * FROM $TASBIH_TABLE")
    fun getAllTasbih(): Flow<List<TasbihEntity>>

    @Query("UPDATE $TASBIH_TABLE SET completedNum = completedNum + 1 WHERE id = :id ")
    suspend fun incrementTasbihCompletedNum(id: Int)

    @Query("UPDATE $TASBIH_TABLE SET completedNum = 0 WHERE id = :id ")
    suspend fun resetTasbihCompletedNum(id: Int)

    @Query("DELETE FROM $TASBIH_TABLE WHERE id = :id")
    suspend fun deleteTasbih(id: Int)

//    @Query("SELECT * FROM tasbih WHERE tasbih LIKE '%' || :query || '%'")
//    suspend fun getTasbihByText(query: String): TasbihEntity?
}