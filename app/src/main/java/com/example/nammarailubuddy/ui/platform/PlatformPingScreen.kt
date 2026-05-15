package com.example.nammarailubuddy.ui.platform

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nammarailubuddy.utils.NotificationHelper
import com.example.nammarailubuddy.utils.NotificationReceiver
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun PlatformPingScreen(
    city: String,
    stationId: String,
    platformId: String,
    stationName: String
) {

    val context = LocalContext.current
    val db = FirebaseFirestore.getInstance()

    val userId = FirebaseAuth.getInstance().currentUser?.uid ?: ""

    var isConfirmed by remember { mutableStateOf(false) }
    var confirmationCount by remember { mutableStateOf(0L) }

    val userCollection = db.collection("users")
        .document(userId)
        .collection("confirmedPlatforms")

    val userRef = userCollection.document(platformId)

    val platformRef = db.collection("cities")
        .document(city)
        .collection("stations")
        .document(stationId)
        .collection("platforms")
        .document(platformId)

    //////////////////////////////////////////////////////
    // LOAD DATA
    //////////////////////////////////////////////////////

    LaunchedEffect(Unit) {

        platformRef.addSnapshotListener { snapshot, _ ->

            if (snapshot != null && snapshot.exists()) {
                confirmationCount =
                    snapshot.getLong("confirmationCount") ?: 0
            }
        }

        userRef.get().addOnSuccessListener {
            isConfirmed = it.exists()
        }
    }

    //////////////////////////////////////////////////////
    // UI
    //////////////////////////////////////////////////////

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF0F172A),
                        Color(0xFF111827),
                        Color(0xFF1E293B)
                    )
                )
            )
            .padding(20.dp)
    ) {

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF1E293B)
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 10.dp
            ),
            shape = RoundedCornerShape(24.dp)
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                //////////////////////////////////////////////////////
                // TITLE
                //////////////////////////////////////////////////////

                Text(
                    text = "Platform Confirmation",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(24.dp))

                //////////////////////////////////////////////////////
                // INFO CARDS
                //////////////////////////////////////////////////////

                InfoCard(
                    title = "Station",
                    value = stationName
                )

                Spacer(modifier = Modifier.height(14.dp))

                InfoCard(
                    title = "Platform",
                    value = platformId
                )

                Spacer(modifier = Modifier.height(14.dp))

                InfoCard(
                    title = "Confirmations",
                    value = confirmationCount.toString()
                )

                Spacer(modifier = Modifier.height(30.dp))

                //////////////////////////////////////////////////////
                // CONFIRM BUTTON
                //////////////////////////////////////////////////////

                Button(
                    onClick = {

                        if (userId.isEmpty()) {

                            Toast.makeText(
                                context,
                                "Login required",
                                Toast.LENGTH_SHORT
                            ).show()

                            return@Button
                        }

                        if (isConfirmed) {

                            Toast.makeText(
                                context,
                                "Already confirmed",
                                Toast.LENGTH_SHORT
                            ).show()

                            return@Button
                        }

                        userCollection.get().addOnSuccessListener { docs ->

                            //////////////////////////////////////////////////////
                            // ONLY ONE STATION ALLOWED
                            //////////////////////////////////////////////////////

                            if (docs.documents.isNotEmpty()) {

                                val existingStationId =
                                    docs.documents[0].getString("stationId")

                                if (
                                    existingStationId != null &&
                                    existingStationId != stationId
                                ) {

                                    Toast.makeText(
                                        context,
                                        "You can confirm only one station at a time",
                                        Toast.LENGTH_LONG
                                    ).show()

                                    return@addOnSuccessListener
                                }
                            }

                            //////////////////////////////////////////////////////
                            // CREATE PLATFORM DOC IF NOT EXISTS
                            //////////////////////////////////////////////////////

                            platformRef.get().addOnSuccessListener { doc ->

                                if (!doc.exists()) {

                                    platformRef.set(
                                        mapOf(
                                            "confirmationCount" to 0
                                        ),
                                        SetOptions.merge()
                                    )
                                }

                                //////////////////////////////////////////////////////
                                // SAVE USER CONFIRMATION
                                //////////////////////////////////////////////////////

                                userRef.set(
                                    mapOf(
                                        "city" to city,
                                        "stationId" to stationId,
                                        "platformId" to platformId,
                                        "stationName" to stationName,
                                        "timestamp" to System.currentTimeMillis()
                                    )
                                )

                                //////////////////////////////////////////////////////
                                // INCREMENT COUNT
                                //////////////////////////////////////////////////////

                                platformRef.update(
                                    "confirmationCount",
                                    FieldValue.increment(1)
                                )

                                isConfirmed = true

                                Toast.makeText(
                                    context,
                                    "Platform Confirmed",
                                    Toast.LENGTH_SHORT
                                ).show()

                                //////////////////////////////////////////////////////
                                // SCHEDULE TRAIN ALERTS
                                //////////////////////////////////////////////////////

                                fetchAndScheduleTrainAlerts(
                                    context,
                                    db,
                                    city,
                                    stationId,
                                    platformId
                                )
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF2563EB),
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(
                        "CONFIRM PLATFORM",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                //////////////////////////////////////////////////////
                // CANCEL BUTTON
                //////////////////////////////////////////////////////

                OutlinedButton(
                    onClick = {

                        if (!isConfirmed) {

                            Toast.makeText(
                                context,
                                "Not confirmed",
                                Toast.LENGTH_SHORT
                            ).show()

                            return@OutlinedButton
                        }

                        userRef.delete()

                        platformRef.get().addOnSuccessListener { doc ->

                            val current =
                                doc.getLong("confirmationCount") ?: 0

                            if (current > 0) {

                                platformRef.update(
                                    "confirmationCount",
                                    FieldValue.increment(-1)
                                )
                            }
                        }

                        cancelAllNotifications(
                            context,
                            db,
                            city,
                            stationId,
                            platformId
                        )

                        isConfirmed = false

                        Toast.makeText(
                            context,
                            "Confirmation Cancelled",
                            Toast.LENGTH_SHORT
                        ).show()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = Color.White
                    ),
                    border = ButtonDefaults.outlinedButtonBorder.copy(
                        width = 1.dp
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(
                        "CANCEL CONFIRMATION",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

////////////////////////////////////////////////////////////
// PROFESSIONAL INFO CARD
////////////////////////////////////////////////////////////

@Composable
fun InfoCard(
    title: String,
    value: String
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(Color(0xFF334155))
            .padding(18.dp)
    ) {

        Text(
            text = title,
            color = Color(0xFFCBD5E1),
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = value,
            color = Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

////////////////////////////////////////////////////////////
// TRAIN ALERTS
////////////////////////////////////////////////////////////

fun fetchAndScheduleTrainAlerts(
    context: Context,
    db: FirebaseFirestore,
    city: String,
    stationId: String,
    platformId: String
) {

    db.collection("cities")
        .document(city)
        .collection("stations")
        .document(stationId)
        .collection("platforms")
        .document(platformId)
        .collection("trains")
        .get()
        .addOnSuccessListener { trains ->

            val now = Calendar.getInstance()

            for (train in trains.documents) {

                val trainName =
                    train.getString("trainName") ?: "Train"

                val trainNumber =
                    train.getString("trainNumber") ?: "0000"

                val arrivalTimes =
                    train.get("arrivalTimes") as? List<*>
                        ?: emptyList<Any>()

                for (time in arrivalTimes) {

                    val arrivalTime = time.toString()

                    try {

                        val format = SimpleDateFormat(
                            "hh:mm a",
                            Locale.getDefault()
                        )

                        val parsedTime =
                            format.parse(arrivalTime)
                                ?: continue

                        val trainCal = Calendar.getInstance()

                        trainCal.time = parsedTime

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

                        val notifyTime =
                            trainCal.timeInMillis -
                                    (10 * 60 * 1000)

                        val requestCode =
                            (trainNumber + arrivalTime + platformId)
                                .hashCode()

                        if (diff > 0 &&
                            diff <= 10 * 60 * 1000
                        ) {

                            NotificationHelper.showNotification(
                                context,
                                "Train Arriving 🚆",
                                "$trainName ($trainNumber)\nArriving at Platform $platformId at $arrivalTime",
                                requestCode
                            )
                        }

                        else if (diff > 10 * 60 * 1000) {

                            val intent =
                                Intent(
                                    context,
                                    NotificationReceiver::class.java
                                ).apply {

                                    putExtra(
                                        "title",
                                        "Train Arriving 🚆"
                                    )

                                    putExtra(
                                        "message",
                                        "$trainName ($trainNumber)\nArriving at Platform $platformId at $arrivalTime"
                                    )

                                    putExtra(
                                        "notificationId",
                                        requestCode
                                    )
                                }

                            val pendingIntent =
                                PendingIntent.getBroadcast(
                                    context,
                                    requestCode,
                                    intent,
                                    PendingIntent.FLAG_UPDATE_CURRENT or
                                            PendingIntent.FLAG_IMMUTABLE
                                )

                            val alarmManager =
                                context.getSystemService(
                                    Context.ALARM_SERVICE
                                ) as AlarmManager

                            alarmManager.setExactAndAllowWhileIdle(
                                AlarmManager.RTC_WAKEUP,
                                notifyTime,
                                pendingIntent
                            )
                        }

                    } catch (e: Exception) {

                        e.printStackTrace()
                    }
                }
            }
        }
}

////////////////////////////////////////////////////////////
// DESTINATION ALERT
////////////////////////////////////////////////////////////

fun scheduleDestinationReminder(
    context: Context,
    stationName: String
) {

    val intent =
        Intent(
            context,
            NotificationReceiver::class.java
        ).apply {

            putExtra(
                "title",
                "Destination Alert 📍"
            )

            putExtra(
                "message",
                "You are nearing $stationName"
            )
        }

    val pendingIntent =
        PendingIntent.getBroadcast(
            context,
            stationName.hashCode(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or
                    PendingIntent.FLAG_IMMUTABLE
        )

    val alarmManager =
        context.getSystemService(
            Context.ALARM_SERVICE
        ) as AlarmManager

    val triggerTime =
        System.currentTimeMillis() + (1 * 60 * 1000)

    alarmManager.setExactAndAllowWhileIdle(
        AlarmManager.RTC_WAKEUP,
        triggerTime,
        pendingIntent
    )
}

////////////////////////////////////////////////////////////
// CANCEL NOTIFICATIONS
////////////////////////////////////////////////////////////

fun cancelAllNotifications(
    context: Context,
    db: FirebaseFirestore,
    city: String,
    stationId: String,
    platformId: String
) {

    val alarmManager =
        context.getSystemService(
            Context.ALARM_SERVICE
        ) as AlarmManager

    val prefs =
        context.getSharedPreferences(
            "train_alerts",
            Context.MODE_PRIVATE
        )

    db.collection("cities")
        .document(city)
        .collection("stations")
        .document(stationId)
        .collection("platforms")
        .document(platformId)
        .collection("trains")
        .get()
        .addOnSuccessListener { trains ->

            for (train in trains.documents) {

                val trainNumber =
                    train.getString("trainNumber") ?: continue

                val key =
                    trainNumber + platformId

                val intent =
                    Intent(
                        context,
                        NotificationReceiver::class.java
                    )

                val pendingIntent =
                    PendingIntent.getBroadcast(
                        context,
                        key.hashCode(),
                        intent,
                        PendingIntent.FLAG_UPDATE_CURRENT or
                                PendingIntent.FLAG_IMMUTABLE
                    )

                alarmManager.cancel(pendingIntent)

                prefs.edit()
                    .remove(key)
                    .apply()
            }
        }
}

fun startDestinationTracking(
    context: Context,
    city: String,
    stationId: String
) {

    val request =
        androidx.work.PeriodicWorkRequestBuilder<
                com.example.nammarailubuddy.utils.DestinationWorker
                >(
            15,
            java.util.concurrent.TimeUnit.MINUTES
        ).build()

    androidx.work.WorkManager
        .getInstance(context)
        .enqueueUniquePeriodicWork(
            "destination_tracking",
            androidx.work.ExistingPeriodicWorkPolicy.UPDATE,
            request
        )
}