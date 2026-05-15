package com.example.nammarailubuddy.ui.alert

import android.annotation.SuppressLint
import android.location.Location
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import com.google.android.gms.location.LocationServices
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.example.nammarailubuddy.utils.NotificationHelper
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@SuppressLint("MissingPermission")
@Composable
fun DestinationAlertScreen() {

    val context = LocalContext.current
    val db = FirebaseFirestore.getInstance()
    val userId = FirebaseAuth.getInstance().currentUser?.uid ?: ""

    val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)

    var stationName by remember { mutableStateOf("") }
    var distance by remember { mutableStateOf(0.0) }
    var status by remember { mutableStateOf("Initializing...") }
    var notified by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {

        if (userId.isEmpty()) {
            status = "Login required"
            return@LaunchedEffect
        }

        db.collection("users")
            .document(userId)
            .collection("confirmedPlatforms")
            .get()
            .addOnSuccessListener { docs ->

                if (docs.isEmpty) {
                    status = "No platform confirmed"
                    return@addOnSuccessListener
                }

                val data = docs.documents[0]

                val city = data.getString("city") ?: return@addOnSuccessListener
                val stationId = data.getString("stationId") ?: return@addOnSuccessListener

                db.collection("cities")
                    .document(city)
                    .collection("stations")
                    .document(stationId)
                    .get()
                    .addOnSuccessListener { stationDoc ->

                        stationName = stationDoc.getString("name") ?: stationId

                        val stationLat = stationDoc.getDouble("latitude")
                            ?: stationDoc.getString("latitude")?.toDoubleOrNull()

                        val stationLng = stationDoc.getDouble("longitude")
                            ?: stationDoc.getString("longitude")?.toDoubleOrNull()

                        if (stationLat == null || stationLng == null) {
                            status = "Station location missing"
                            return@addOnSuccessListener
                        }

                        status = "Tracking your location..."

                        scope.launch {

                            while (true) {

                                fusedLocationClient.lastLocation
                                    .addOnSuccessListener { location ->

                                        if (location != null) {

                                            distance = calculateDistance(
                                                location.latitude,
                                                location.longitude,
                                                stationLat,
                                                stationLng
                                            ).toDouble()

                                            status = "Live tracking active"

                                            // 🔔 NOTIFICATION LOGIC
                                            if (distance <= 5 && !notified) {

                                                val notificationId =
                                                    stationName.hashCode()

                                                NotificationHelper.showNotification(
                                                    context,
                                                    "Destination Nearby 🚆",
                                                    "$stationName is within 5 km",
                                                    notificationId
                                                )

                                                notified = true
                                                status = "You are near your destination!"
                                            }
                                        }
                                    }

                                delay(5000)
                            }
                        }
                    }
            }
    }

    ////////////////////////////////////////////////////////
    // UI DESIGN
    ////////////////////////////////////////////////////////

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF020617),
                        Color(0xFF0F172A),
                        Color(0xFF1E293B)
                    )
                )
            )
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        ////////////////////////////////////////////////////////
        // HEADER
        ////////////////////////////////////////////////////////

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(
                    elevation = 10.dp,
                    shape = RoundedCornerShape(28.dp)
                ),

            shape = RoundedCornerShape(28.dp),

            colors = CardDefaults.cardColors(
                containerColor = Color.Transparent
            )
        ) {

            Box(
                modifier = Modifier
                    .background(
                        Brush.horizontalGradient(
                            listOf(
                                Color(0xFF2563EB),
                                Color(0xFF1D4ED8)
                            )
                        )
                    )
                    .padding(24.dp)
            ) {

                Column {

                    Text(
                        text = "🚆 Destination Alert",
                        color = Color.White,
                        fontSize = 26.sp,
                        fontWeight = FontWeight.ExtraBold
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Live tracking for your destination station",
                        color = Color(0xFFE2E8F0),
                        fontSize = 14.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(26.dp))

        ////////////////////////////////////////////////////////
        // STATION CARD
        ////////////////////////////////////////////////////////

        AlertInfoCard(
            title = "Destination Station",
            value = stationName.ifEmpty { "Fetching..." },
            valueColor = Color(0xFF60A5FA)
        )

        Spacer(modifier = Modifier.height(18.dp))

        ////////////////////////////////////////////////////////
        // DISTANCE CARD
        ////////////////////////////////////////////////////////

        AlertInfoCard(
            title = "Distance to Destination",
            value = "%.2f km".format(distance),
            valueColor = Color.White
        )

        Spacer(modifier = Modifier.height(18.dp))

        ////////////////////////////////////////////////////////
        // STATUS CARD
        ////////////////////////////////////////////////////////

        AlertInfoCard(
            title = "Tracking Status",
            value = status,
            valueColor = Color(0xFF4ADE80)
        )

        Spacer(modifier = Modifier.height(24.dp))

        ////////////////////////////////////////////////////////
        // FOOTER CARD
        ////////////////////////////////////////////////////////

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(
                    elevation = 8.dp,
                    shape = RoundedCornerShape(24.dp)
                ),

            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF111827)
            ),

            shape = RoundedCornerShape(24.dp)
        ) {

            Column(
                modifier = Modifier.padding(22.dp)
            ) {

                Text(
                    text = "Smart Railway Assistance",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "The app continuously tracks your distance and sends alerts when your destination station is nearby.",
                    color = Color(0xFFCBD5E1),
                    fontSize = 14.sp,
                    lineHeight = 22.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}

////////////////////////////////////////////////////////
// INFO CARD
////////////////////////////////////////////////////////

@Composable
fun AlertInfoCard(
    title: String,
    value: String,
    valueColor: Color
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(24.dp)
            ),

        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF111827)
        ),

        shape = RoundedCornerShape(24.dp)
    ) {

        Column(
            modifier = Modifier.padding(22.dp)
        ) {

            Text(
                text = title,
                color = Color(0xFF94A3B8),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = value,
                color = valueColor,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

////////////////////////////////////////////////////////

fun calculateDistance(
    userLat: Double,
    userLng: Double,
    stationLat: Double,
    stationLng: Double
): Float {

    val results = FloatArray(1)

    Location.distanceBetween(
        userLat,
        userLng,
        stationLat,
        stationLng,
        results
    )

    return results[0] / 1000
}