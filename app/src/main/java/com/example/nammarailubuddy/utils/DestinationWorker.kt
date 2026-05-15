package com.example.nammarailubuddy.utils

import android.Manifest
import android.content.Context
import android.location.Location
import androidx.annotation.RequiresPermission
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.google.android.gms.location.LocationServices
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class DestinationWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    @RequiresPermission(allOf = [
        Manifest.permission.ACCESS_FINE_LOCATION,
        Manifest.permission.ACCESS_COARSE_LOCATION
    ])
    override suspend fun doWork(): Result {

        try {

            val db = FirebaseFirestore.getInstance()

            val userId =
                FirebaseAuth.getInstance()
                    .currentUser?.uid
                    ?: return Result.success()

            //////////////////////////////////////////////////////
            // GET CONFIRMED PLATFORM
            //////////////////////////////////////////////////////

            val docs = db.collection("users")
                .document(userId)
                .collection("confirmedPlatforms")
                .get()
                .await()

            if (docs.isEmpty) {
                return Result.success()
            }

            val data = docs.documents[0]

            val city =
                data.getString("city")
                    ?: return Result.success()

            val stationId =
                data.getString("stationId")
                    ?: return Result.success()

            //////////////////////////////////////////////////////
            // GET STATION LOCATION
            //////////////////////////////////////////////////////

            val stationDoc = db.collection("cities")
                .document(city)
                .collection("stations")
                .document(stationId)
                .get()
                .await()

            val stationName =
                stationDoc.getString("name")
                    ?: stationId

            val stationLat =
                stationDoc.getDouble("latitude")
                    ?: return Result.success()

            val stationLng =
                stationDoc.getDouble("longitude")
                    ?: return Result.success()

            //////////////////////////////////////////////////////
            // GET USER LOCATION
            //////////////////////////////////////////////////////

            val fusedClient =
                LocationServices.getFusedLocationProviderClient(
                    applicationContext
                )

            val location =
                fusedClient.lastLocation.await()
                    ?: return Result.success()

            //////////////////////////////////////////////////////
            // CALCULATE DISTANCE
            //////////////////////////////////////////////////////

            val results = FloatArray(1)

            Location.distanceBetween(
                location.latitude,
                location.longitude,
                stationLat,
                stationLng,
                results
            )

            val distanceKm = results[0] / 1000

            //////////////////////////////////////////////////////
            // IF WITHIN 5KM
            //////////////////////////////////////////////////////

            if (distanceKm <= 5) {

                val notificationId =
                    stationName.hashCode()

                NotificationHelper.showNotification(
                    applicationContext,
                    "Destination Nearby 🚆",
                    "$stationName is within 5 km",
                    notificationId
                )
            }

            return Result.success()

        } catch (e: Exception) {

            return Result.retry()
        }
    }
}