package com.gokulahealth.notification

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import androidx.core.app.NotificationCompat
import com.gokulahealth.R
import com.gokulahealth.util.Constants

class NotificationHelper(private val context: Context) {

    private val notificationManager =
        context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

    fun createNotificationChannels() {
        val vaccineChannel = NotificationChannel(
            Constants.VACCINATION_CHANNEL_ID,
            "Vaccination Reminders",
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = "Cattle vaccination due date alerts"
            enableVibration(true)
            setShowBadge(true)
        }

        val heatChannel = NotificationChannel(
            Constants.HEAT_CYCLE_CHANNEL_ID,
            "Heat Cycle Alerts",
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = "Cattle heat cycle prediction alerts"
            enableVibration(true)
            setShowBadge(true)
        }

        notificationManager.createNotificationChannel(vaccineChannel)
        notificationManager.createNotificationChannel(heatChannel)
    }

    fun showVaccineNotification(
        notificationId: Int,
        cattleName: String,
        vaccineName: String
    ) {
        val notification = NotificationCompat.Builder(context, Constants.VACCINATION_CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_vaccine)
            .setContentTitle("💉 Vaccination Due Today")
            .setContentText("$cattleName needs $vaccineName vaccination")
            .setStyle(
                NotificationCompat.BigTextStyle()
                    .bigText("$cattleName needs $vaccineName vaccination today. Please visit your veterinarian.")
            )
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .setVibrate(longArrayOf(0, 250, 250, 250))
            .build()

        notificationManager.notify(notificationId, notification)
    }

    fun showHeatCycleNotification(
        notificationId: Int,
        cattleName: String
    ) {
        val notification = NotificationCompat.Builder(context, Constants.HEAT_CYCLE_CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_heat)
            .setContentTitle("🔴 Heat Cycle Alert")
            .setContentText("$cattleName may come into heat within 3 days")
            .setStyle(
                NotificationCompat.BigTextStyle()
                    .bigText("$cattleName is expected to come into heat within the next 3 days. Watch for signs of estrus.")
            )
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .setVibrate(longArrayOf(0, 250, 250, 250))
            .build()

        notificationManager.notify(notificationId, notification)
    }
}
