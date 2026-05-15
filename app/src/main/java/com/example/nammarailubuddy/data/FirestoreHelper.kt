package com.example.nammarailubuddy.data

import com.google.firebase.firestore.FirebaseFirestore

object FirestoreHelper {

    private val db = FirebaseFirestore.getInstance()

    // 🔹 GET STATIONS
    fun getStations(
        city: String,
        onResult: (List<Pair<String, String>>) -> Unit,
        onFailure: (String) -> Unit
    ) {
        db.collection("cities")
            .document(city)
            .collection("stations")
            .get()
            .addOnSuccessListener { result ->

                val stations = result.map {
                    val name = it.getString("stationName") ?: ""
                    val cityName = it.getString("city") ?: ""
                    Pair(name, cityName)
                }

                onResult(stations)
            }
            .addOnFailureListener {
                onFailure(it.message ?: "Error fetching stations")
            }
    }

    // 🔹 GET PLATFORMS
    fun getPlatforms(
        city: String,
        stationId: String,
        onResult: (List<String>) -> Unit,
        onFailure: (String) -> Unit
    ) {
        db.collection("cities")
            .document(city)
            .collection("stations")
            .document(stationId)
            .collection("platforms")
            .get()
            .addOnSuccessListener { result ->

                val platforms = result.map {
                    it.getString("platformNumber") ?: ""
                }

                onResult(platforms)
            }
            .addOnFailureListener {
                onFailure(it.message ?: "Error fetching platforms")
            }
    }

    // 🔹 GET TRAINS
    fun getTrains(
        city: String,
        stationId: String,
        platformId: String,
        onResult: (List<Map<String, String>>) -> Unit,
        onFailure: (String) -> Unit
    ) {
        db.collection("cities")
            .document(city)
            .collection("stations")
            .document(stationId)
            .collection("platforms")
            .document(platformId)
            .collection("trains")
            .get()
            .addOnSuccessListener { result ->

                val trains = result.map {
                    mapOf(
                        "trainName" to (it.getString("trainName") ?: ""),
                        "trainNumber" to (it.getString("trainNumber") ?: ""),
                        "arrivalTime" to (it.getString("arrivalTime") ?: ""),
                        "departureTime" to (it.getString("departureTime") ?: "")
                    )
                }

                onResult(trains)
            }
            .addOnFailureListener {
                onFailure(it.message ?: "Error fetching trains")
            }
    }
}