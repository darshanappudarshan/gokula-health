package com.gokulahealth.data.repository

import com.gokulahealth.data.db.CattleDao
import com.gokulahealth.data.entity.CattleEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class CattleRepository(private val cattleDao: CattleDao) {

    fun getAllCattle(): Flow<List<CattleEntity>> = cattleDao.getAllCattle()

    fun getCattleById(id: Int): Flow<CattleEntity?> = cattleDao.getCattleById(id)

    fun getCattleCount(): Flow<Int> = cattleDao.getCattleCount()

    fun getCattleInHeatWindow(fromDate: Long, toDate: Long): Flow<List<CattleEntity>> =
        cattleDao.getCattleInHeatWindow(fromDate, toDate)

    fun getCattleWithHeatData(): Flow<List<CattleEntity>> = cattleDao.getCattleWithHeatData()

    fun searchCattle(query: String): Flow<List<CattleEntity>> = cattleDao.searchCattle(query)

    suspend fun getCattleByIdOnce(id: Int): CattleEntity? = withContext(Dispatchers.IO) {
        cattleDao.getCattleByIdOnce(id)
    }

    suspend fun isEarTagUnique(earTagId: String): Boolean = withContext(Dispatchers.IO) {
        cattleDao.getCattleByEarTag(earTagId) == null
    }

    suspend fun insertCattle(cattle: CattleEntity): Long = withContext(Dispatchers.IO) {
        cattleDao.insertCattle(cattle)
    }

    suspend fun updateCattle(cattle: CattleEntity) = withContext(Dispatchers.IO) {
        cattleDao.updateCattle(cattle)
    }

    suspend fun deleteCattle(cattle: CattleEntity) = withContext(Dispatchers.IO) {
        cattleDao.deleteCattle(cattle)
    }
}
