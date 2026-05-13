package com.gokulahealth.data.repository

import com.gokulahealth.data.db.MilkDao
import com.gokulahealth.data.entity.MilkEntryEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class MilkRepository(private val milkDao: MilkDao) {

    fun getEntriesForCattle(cattleId: Int): Flow<List<MilkEntryEntity>> =
        milkDao.getEntriesForCattle(cattleId)

    fun getEntriesForRange(cattleId: Int, startDate: Long, endDate: Long): Flow<List<MilkEntryEntity>> =
        milkDao.getEntriesForRange(cattleId, startDate, endDate)

    fun getTotalYieldForDate(date: Long): Flow<Float> =
        milkDao.getTotalYieldForDate(date)

    fun getYesterdayTotalYield(yesterday: Long): Flow<Float> =
        milkDao.getYesterdayTotalYield(yesterday)

    fun getMonthlyAverage(cattleId: Int, startDate: Long, endDate: Long): Flow<Float> =
        milkDao.getMonthlyAverage(cattleId, startDate, endDate)

    fun getMonthlyTotal(cattleId: Int, startDate: Long, endDate: Long): Flow<Float> =
        milkDao.getMonthlyTotal(cattleId, startDate, endDate)

    suspend fun getEntryForDate(cattleId: Int, date: Long): MilkEntryEntity? = withContext(Dispatchers.IO) {
        milkDao.getEntryForDate(cattleId, date)
    }

    suspend fun insertEntry(entry: MilkEntryEntity): Long = withContext(Dispatchers.IO) {
        milkDao.insertEntry(entry)
    }

    suspend fun updateEntry(entry: MilkEntryEntity) = withContext(Dispatchers.IO) {
        milkDao.updateEntry(entry)
    }

    suspend fun deleteEntry(entry: MilkEntryEntity) = withContext(Dispatchers.IO) {
        milkDao.deleteEntry(entry)
    }
}
