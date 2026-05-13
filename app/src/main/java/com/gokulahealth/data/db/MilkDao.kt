package com.gokulahealth.data.db

import androidx.room.*
import com.gokulahealth.data.entity.MilkEntryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MilkDao {

    @Query("SELECT * FROM milk_entries WHERE cattle_id = :cattleId ORDER BY date DESC")
    fun getEntriesForCattle(cattleId: Int): Flow<List<MilkEntryEntity>>

    @Query("""
        SELECT * FROM milk_entries 
        WHERE cattle_id = :cattleId 
        AND date BETWEEN :startDate AND :endDate 
        ORDER BY date ASC
    """)
    fun getEntriesForRange(cattleId: Int, startDate: Long, endDate: Long): Flow<List<MilkEntryEntity>>

    @Query("SELECT COALESCE(SUM(total_liters), 0) FROM milk_entries WHERE date = :date")
    fun getTotalYieldForDate(date: Long): Flow<Float>

    @Query("""
        SELECT COALESCE(SUM(total_liters), 0) FROM milk_entries 
        WHERE date = :yesterday
    """)
    fun getYesterdayTotalYield(yesterday: Long): Flow<Float>

    @Query("""
        SELECT COALESCE(AVG(total_liters), 0) FROM milk_entries 
        WHERE cattle_id = :cattleId 
        AND date BETWEEN :startDate AND :endDate
    """)
    fun getMonthlyAverage(cattleId: Int, startDate: Long, endDate: Long): Flow<Float>

    @Query("""
        SELECT COALESCE(SUM(total_liters), 0) FROM milk_entries 
        WHERE cattle_id = :cattleId 
        AND date BETWEEN :startDate AND :endDate
    """)
    fun getMonthlyTotal(cattleId: Int, startDate: Long, endDate: Long): Flow<Float>

    @Query("SELECT * FROM milk_entries WHERE cattle_id = :cattleId AND date = :date LIMIT 1")
    suspend fun getEntryForDate(cattleId: Int, date: Long): MilkEntryEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEntry(entry: MilkEntryEntity): Long

    @Update
    suspend fun updateEntry(entry: MilkEntryEntity)

    @Delete
    suspend fun deleteEntry(entry: MilkEntryEntity)
}
