package com.gokulahealth

import android.app.Application
import com.gokulahealth.data.db.AppDatabase
import com.gokulahealth.data.repository.CattleRepository
import com.gokulahealth.data.repository.MilkRepository
import com.gokulahealth.data.repository.VaccineRepository
import com.gokulahealth.notification.NotificationHelper

class GokulaHealthApp : Application() {

    lateinit var database: AppDatabase
        private set
    lateinit var cattleRepository: CattleRepository
        private set
    lateinit var milkRepository: MilkRepository
        private set
    lateinit var vaccineRepository: VaccineRepository
        private set

    override fun onCreate() {
        super.onCreate()
        instance = this

        database = AppDatabase.getInstance(this)
        cattleRepository = CattleRepository(database.cattleDao())
        milkRepository = MilkRepository(database.milkDao())
        vaccineRepository = VaccineRepository(database.vaccineDao())

        NotificationHelper(this).createNotificationChannels()
    }

    companion object {
        lateinit var instance: GokulaHealthApp
            private set
    }
}
