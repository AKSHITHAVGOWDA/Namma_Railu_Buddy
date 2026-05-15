package com.example.nammarailubuddy.data

import android.R.id.message
import android.R.id.title
import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.android.gms.location.LocationServices
import com.example.nammarailubuddy.utils.NotificationHelper
import kotlinx.coroutines.tasks.await
import android.location.Location

class DestinationWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {

        val db = FirebaseFirestore.getInstance()
        val userId = FirebaseAuth.getInstance().currentUser?.uid ?: return Result.success()

        val fusedLocationClient =
            LocationServices.getFusedLocationProviderClient(applicationContext)

        try {

            val userData = db.collection("users")
                .document(userId)
                .collection("confirmedPlatforms")
                .get()
                .await()

            if (userData.isEmpty) return Result.success()

            val data = userData.documents[0]

            val city = data.getString("city") ?: return Result.success()
            val stationId = data.getString("stationId") ?: return Result.success()

            val stationDoc = db.collection("cities")
                .document(city)
                .collection("stations")
                .document(stationId)
                .get()
                .await()

            val stationName = stationDoc.getString("name") ?: "Destination"

            val lat = stationDoc.getDouble("latitude")
                ?: stationDoc.getString("latitude")?.toDoubleOrNull()

            val lng = stationDoc.getDouble("longitude")
                ?: stationDoc.getString("longitude")?.toDoubleOrNull()

            if (lat == null || lng == null) return Result.success()

            val location = fusedLocationClient.lastLocation.await()

            if (location != null) {

                val distance = calculateDistance(
                    location.latitude,
                    location.longitude,
                    lat,
                    lng
                )

                if (distance <= 5) {

                    val notificationId =
                        stationName.hashCode()

                    NotificationHelper.showNotification(
                        applicationContext,
                        "Destination Nearby 🚆",
                        "$stationName is within 5 km",
                        notificationId
                    )
                }
            }

            return Result.success()

        } catch (e: Exception) {
            return Result.retry()
        }
    }

    private fun calculateDistance(
        userLat: Double,
        userLng: Double,
        stationLat: Double,
        stationLng: Double
    ): Double {

        val result = FloatArray(1)

        Location.distanceBetween(
            userLat,
            userLng,
            stationLat,
            stationLng,
            result
        )

        return (result[0] / 1000).toDouble()
    }
}