package com.example.nammarailubuddy.data

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.google.firebase.firestore.FirebaseFirestore
import java.text.SimpleDateFormat
import java.util.*

object TrainNotificationHelper {

    fun checkTrainArrival(
        context: Context,
        city: String,
        stationId: String,
        platformId: String
    ) {

        val db = FirebaseFirestore.getInstance()

        db.collection("cities")
            .document(city)
            .collection("stations")
            .document(stationId)
            .collection("platforms")
            .document(platformId)
            .collection("trains")
            .get()

            .addOnSuccessListener { result ->

                val currentTime = Calendar.getInstance()

                val sdf = SimpleDateFormat("hh:mm a", Locale.getDefault())

                for (doc in result) {

                    val trainName = doc.getString("trainName") ?: ""
                    val trainNumber = doc.getString("trainNumber") ?: ""
                    val arrivalTimeStr = doc.getString("arrivalTime") ?: ""

                    try {
                        val arrivalTime = sdf.parse(arrivalTimeStr)

                        val arrivalCalendar = Calendar.getInstance()
                        arrivalCalendar.time = arrivalTime!!

                        // 🔥 SET TODAY DATE
                        val now = Calendar.getInstance()
                        arrivalCalendar.set(Calendar.YEAR, now.get(Calendar.YEAR))
                        arrivalCalendar.set(Calendar.MONTH, now.get(Calendar.MONTH))
                        arrivalCalendar.set(Calendar.DAY_OF_MONTH, now.get(Calendar.DAY_OF_MONTH))

                        val diffMillis = arrivalCalendar.timeInMillis - currentTime.timeInMillis
                        val diffMinutes = diffMillis / (60 * 1000)

                        // 🔔 ALERT WHEN TRAIN IS WITHIN 5 MINUTES
                        if (diffMinutes in 0..5) {

                            showTrainNotification(
                                context,
                                trainName,
                                trainNumber,
                                platformId
                            )
                        }

                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
            }
    }

    private fun showTrainNotification(
        context: Context,
        trainName: String,
        trainNumber: String,
        platformId: String
    ) {

        val channelId = "train_alert_channel"

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            val channel = NotificationChannel(
                channelId,
                "Train Alerts",
                NotificationManager.IMPORTANCE_HIGH
            )

            val manager = context.getSystemService(Context.NOTIFICATION_SERVICE)
                    as NotificationManager

            manager.createNotificationChannel(channel)
        }

        val builder = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("Train Arriving 🚆")
            .setContentText("$trainName ($trainNumber) arriving at Platform $platformId")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)

        NotificationManagerCompat.from(context)
            .notify(System.currentTimeMillis().toInt(), builder.build())
    }
}