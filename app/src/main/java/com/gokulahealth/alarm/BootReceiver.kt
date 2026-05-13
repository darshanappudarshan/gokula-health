package com.gokulahealth.alarm

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.gokulahealth.data.db.AppDatabase
import com.gokulahealth.util.DateUtils
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class BootReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Intent.ACTION_BOOT_COMPLETED) return

        val db = AppDatabase.getInstance(context)
        val scheduler = AlarmScheduler(context)
        val today = DateUtils.todayEpoch()

        CoroutineScope(Dispatchers.IO).launch {
            // Re-schedule vaccine alarms
            val vaccines = db.vaccineDao().getUpcomingVaccines(today).first()
            for (vaccine in vaccines) {
                val cattle = db.cattleDao().getCattleByIdOnce(vaccine.cattleId)
                scheduler.scheduleVaccineAlarm(
                    requestCode = vaccine.alarmRequestCode,
                    dueDateEpoch = vaccine.nextDueDate,
                    cattleName = cattle?.name ?: "Unknown",
                    vaccineName = vaccine.vaccineName,
                    cattleId = vaccine.cattleId
                )
            }

            // Re-schedule heat cycle alarms
            val cattleWithHeat = db.cattleDao().getCattleWithHeatData().first()
            for (cattle in cattleWithHeat) {
                cattle.lastHeatDate?.let { lastHeat ->
                    val nextHeat = DateUtils.nextHeatDate(lastHeat)
                    if (nextHeat > System.currentTimeMillis()) {
                        scheduler.scheduleHeatCycleAlarm(
                            requestCode = cattle.id,
                            expectedHeatDateEpoch = nextHeat,
                            cattleName = cattle.name,
                            cattleId = cattle.id
                        )
                    }
                }
            }
        }
    }
}
