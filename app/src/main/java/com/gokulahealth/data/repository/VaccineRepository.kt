package com.gokulahealth.data.repository

import com.gokulahealth.data.db.VaccineDao
import com.gokulahealth.data.entity.VaccineEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class VaccineRepository(private val vaccineDao: VaccineDao) {

    fun getAllVaccines(): Flow<List<VaccineEntity>> = vaccineDao.getAllVaccines()

    fun getVaccinesForCattle(cattleId: Int): Flow<List<VaccineEntity>> =
        vaccineDao.getVaccinesForCattle(cattleId)

    fun getNextUpcomingVaccine(today: Long): Flow<VaccineEntity?> =
        vaccineDao.getNextUpcomingVaccine(today)

    fun getOverdueVaccines(today: Long): Flow<List<VaccineEntity>> =
        vaccineDao.getOverdueVaccines(today)

    fun getUpcomingVaccines(today: Long): Flow<List<VaccineEntity>> =
        vaccineDao.getUpcomingVaccines(today)

    fun getCompletedVaccineCount(cattleId: Int, startDate: Long, endDate: Long): Flow<Int> =
        vaccineDao.getCompletedVaccineCount(cattleId, startDate, endDate)

    fun getTotalVaccineCount(cattleId: Int, startDate: Long, endDate: Long): Flow<Int> =
        vaccineDao.getTotalVaccineCount(cattleId, startDate, endDate)

    suspend fun getVaccineById(id: Int): VaccineEntity? = withContext(Dispatchers.IO) {
        vaccineDao.getVaccineById(id)
    }

    suspend fun insertVaccine(vaccine: VaccineEntity): Long = withContext(Dispatchers.IO) {
        vaccineDao.insertVaccine(vaccine)
    }

    suspend fun updateVaccine(vaccine: VaccineEntity) = withContext(Dispatchers.IO) {
        vaccineDao.updateVaccine(vaccine)
    }

    suspend fun deleteVaccine(vaccine: VaccineEntity) = withContext(Dispatchers.IO) {
        vaccineDao.deleteVaccine(vaccine)
    }
}
