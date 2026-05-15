package com.example.nammarailubuddy.data

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.nammarailubuddy.utils.NotificationHelper
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import java.text.SimpleDateFormat
import java.util.*

class TrainWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {

        val db = FirebaseFirestore.getInstance()

        val userId =
            FirebaseAuth.getInstance().currentUser?.uid
                ?: return Result.success()

        try {

            val userPlatforms = db.collection("users")
                .document(userId)
                .collection("confirmedPlatforms")
                .get()
                .await()

            val now = Calendar.getInstance()

            for (platformDoc in userPlatforms.documents) {

                val city =
                    platformDoc.getString("city") ?: continue

                val stationId =
                    platformDoc.getString("stationId") ?: continue

                val platformId =
                    platformDoc.getString("platformId") ?: continue

                val trains = db.collection("cities")
                    .document(city)
                    .collection("stations")
                    .document(stationId)
                    .collection("platforms")
                    .document(platformId)
                    .collection("trains")
                    .get()
                    .await()

                for (train in trains.documents) {

                    val trainName =
                        train.getString("trainName") ?: ""

                    val trainNumber =
                        train.getString("trainNumber") ?: ""

                    // ✅ ARRAY FORMAT
                    val arrivalTimes =
                        train.get("arrivalTimes") as? List<String>
                            ?: emptyList()

                    for (arrivalTime in arrivalTimes) {

                        try {

                            val format = SimpleDateFormat(
                                "hh:mm a",
                                Locale.getDefault()
                            )

                            val trainTime =
                                format.parse(arrivalTime)
                                    ?: continue

                            val trainCal = Calendar.getInstance()
                            trainCal.time = trainTime

                            trainCal.set(
                                Calendar.YEAR,
                                now.get(Calendar.YEAR)
                            )

                            trainCal.set(
                                Calendar.MONTH,
                                now.get(Calendar.MONTH)
                            )

                            trainCal.set(
                                Calendar.DAY_OF_MONTH,
                                now.get(Calendar.DAY_OF_MONTH)
                            )

                            val diff =
                                trainCal.timeInMillis -
                                        now.timeInMillis

                            // 🔔 within next 10 mins
                            if (diff in 0..(10 * 60 * 1000)) {

                                val notificationId =
                                    (trainNumber + arrivalTime).hashCode()

                                NotificationHelper.showNotification(
                                    applicationContext,
                                    "Train Arriving 🚆",
                                    "$trainName ($trainNumber) arriving at Platform $platformId at $arrivalTime",
                                    notificationId
                                )
                            }

                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                    }
                }
            }

            return Result.success()

        } catch (e: Exception) {
            e.printStackTrace()
            return Result.retry()
        }
    }
}