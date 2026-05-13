package com.gokulahealth.alarm

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.gokulahealth.notification.NotificationHelper
import com.gokulahealth.util.Constants

class AlarmReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val notificationType = intent.getStringExtra(Constants.EXTRA_NOTIFICATION_TYPE) ?: return
        val cattleName = intent.getStringExtra(Constants.EXTRA_CATTLE_NAME) ?: "Unknown"
        val notificationHelper = NotificationHelper(context)

        when (notificationType) {
            Constants.NOTIFICATION_TYPE_VACCINE -> {
                val vaccineName = intent.getStringExtra(Constants.EXTRA_VACCINE_NAME) ?: "Vaccine"
                val vaccineId = intent.getIntExtra(Constants.EXTRA_VACCINE_ID, 0)
                notificationHelper.showVaccineNotification(
                    notificationId = vaccineId,
                    cattleName = cattleName,
                    vaccineName = vaccineName
                )
            }
            Constants.NOTIFICATION_TYPE_HEAT -> {
                val cattleId = intent.getIntExtra(Constants.EXTRA_CATTLE_ID, 0)
                notificationHelper.showHeatCycleNotification(
                    notificationId = cattleId + 200000,
                    cattleName = cattleName
                )
            }
        }
    }
}
