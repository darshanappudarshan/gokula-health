package com.gokulahealth.data.db

import androidx.room.*
import com.gokulahealth.data.entity.CattleEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CattleDao {

    @Query("SELECT * FROM cattle ORDER BY created_at DESC")
    fun getAllCattle(): Flow<List<CattleEntity>>

    @Query("SELECT * FROM cattle WHERE id = :id")
    fun getCattleById(id: Int): Flow<CattleEntity?>

    @Query("SELECT * FROM cattle WHERE id = :id")
    suspend fun getCattleByIdOnce(id: Int): CattleEntity?

    @Query("SELECT COUNT(*) FROM cattle")
    fun getCattleCount(): Flow<Int>

    @Query("SELECT * FROM cattle WHERE ear_tag_id = :earTagId LIMIT 1")
    suspend fun getCattleByEarTag(earTagId: String): CattleEntity?

    @Query("""
        SELECT * FROM cattle 
        WHERE last_heat_date IS NOT NULL 
        AND (last_heat_date + 21 * 24 * 60 * 60 * 1000) BETWEEN :fromDate AND :toDate
    """)
    fun getCattleInHeatWindow(fromDate: Long, toDate: Long): Flow<List<CattleEntity>>

    @Query("""
        SELECT * FROM cattle 
        WHERE last_heat_date IS NOT NULL
    """)
    fun getCattleWithHeatData(): Flow<List<CattleEntity>>

    @Query("SELECT * FROM cattle WHERE name LIKE '%' || :query || '%' OR ear_tag_id LIKE '%' || :query || '%'")
    fun searchCattle(query: String): Flow<List<CattleEntity>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertCattle(cattle: CattleEntity): Long

    @Update
    suspend fun updateCattle(cattle: CattleEntity)

    @Delete
    suspend fun deleteCattle(cattle: CattleEntity)
}
