package com.gokulahealth.data.db

import androidx.room.*
import com.gokulahealth.data.entity.VaccineEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface VaccineDao {

    @Query("SELECT * FROM vaccines ORDER BY next_due_date ASC")
    fun getAllVaccines(): Flow<List<VaccineEntity>>

    @Query("SELECT * FROM vaccines WHERE cattle_id = :cattleId ORDER BY next_due_date ASC")
    fun getVaccinesForCattle(cattleId: Int): Flow<List<VaccineEntity>>

    @Query("""
        SELECT * FROM vaccines 
        WHERE is_completed = 0 
        AND next_due_date >= :today 
        ORDER BY next_due_date ASC 
        LIMIT 1
    """)
    fun getNextUpcomingVaccine(today: Long): Flow<VaccineEntity?>

    @Query("""
        SELECT * FROM vaccines 
        WHERE is_completed = 0 
        AND next_due_date < :today
        ORDER BY next_due_date ASC
    """)
    fun getOverdueVaccines(today: Long): Flow<List<VaccineEntity>>

    @Query("""
        SELECT * FROM vaccines 
        WHERE is_completed = 0 
        AND next_due_date >= :today 
        ORDER BY next_due_date ASC
    """)
    fun getUpcomingVaccines(today: Long): Flow<List<VaccineEntity>>

    @Query("SELECT * FROM vaccines WHERE id = :id")
    suspend fun getVaccineById(id: Int): VaccineEntity?

    @Query("""
        SELECT COUNT(*) FROM vaccines 
        WHERE cattle_id = :cattleId 
        AND is_completed = 1 
        AND next_due_date BETWEEN :startDate AND :endDate
    """)
    fun getCompletedVaccineCount(cattleId: Int, startDate: Long, endDate: Long): Flow<Int>

    @Query("""
        SELECT COUNT(*) FROM vaccines 
        WHERE cattle_id = :cattleId 
        AND next_due_date BETWEEN :startDate AND :endDate
    """)
    fun getTotalVaccineCount(cattleId: Int, startDate: Long, endDate: Long): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVaccine(vaccine: VaccineEntity): Long

    @Update
    suspend fun updateVaccine(vaccine: VaccineEntity)

    @Delete
    suspend fun deleteVaccine(vaccine: VaccineEntity)
}
