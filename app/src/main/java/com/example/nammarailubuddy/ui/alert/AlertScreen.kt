package com.example.nammarailubuddy.ui.alert

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.media.MediaPlayer
import android.net.Uri
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat

@Composable
fun AlertScreen() {

    var destination by remember { mutableStateOf("") }
    var isTracking by remember { mutableStateOf(false) }

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
            .statusBarsPadding()
    ) {

        // HEADER
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            Color(0xFF5E35B1),
                            Color(0xFF7E57C2)
                        )
                    )
                )
                .padding(16.dp)
        ) {

            Text(
                text = "Destination Alert",
                color = Color.White,
                fontSize = 20.sp
            )
        }

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = "Select Destination Station",
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            // DESTINATION FIELD
            OutlinedTextField(
                value = destination,
                onValueChange = {
                    destination = it
                },
                placeholder = {
                    Text("Enter station (e.g. Mysuru)")
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // HOW IT WORKS CARD
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Icon(
                            Icons.Default.Info,
                            contentDescription = null
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Text("How it works")
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text("1. Select your destination station")
                    Text("2. Start tracking your journey")
                    Text("3. View live route in Google Maps")
                    Text("4. Get alert near destination (~5 km)")
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // START TRACKING BUTTON
            Button(
                onClick = {

                    isTracking = true

                    // SOUND
                    val mediaPlayer = MediaPlayer.create(
                        context,
                        android.provider.Settings.System.DEFAULT_NOTIFICATION_URI
                    )

                    mediaPlayer.start()

                    // VIBRATION
                    val vibrator =
                        context.getSystemService(Context.VIBRATOR_SERVICE)
                                as Vibrator

                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

                        vibrator.vibrate(
                            VibrationEffect.createOneShot(
                                1000,
                                VibrationEffect.DEFAULT_AMPLITUDE
                            )
                        )

                    } else {

                        vibrator.vibrate(1000)
                    }

                    // NOTIFICATION
                    showNotification(context, destination)

                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),

                shape = RoundedCornerShape(12.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF43A047)
                )
            ) {

                Text("START TRACKING")
            }

            Spacer(modifier = Modifier.height(12.dp))

            // OPEN MAP BUTTON
            Button(
                onClick = {

                    openGoogleMaps(context, destination)

                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),

                shape = RoundedCornerShape(12.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF1E88E5)
                )
            ) {

                Icon(
                    Icons.Default.LocationOn,
                    contentDescription = null
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text("VIEW ROUTE ON MAP")
            }

            Spacer(modifier = Modifier.height(12.dp))

            // STOP BUTTON
            TextButton(
                onClick = {

                    isTracking = false

                },
                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    text = "STOP TRACKING",
                    color = Color.Red
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // STATUS CARD
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    if (isTracking) {

                        Text(
                            text = "Tracking Active",
                            fontSize = 16.sp
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "Alert enabled for $destination"
                        )

                    } else {

                        Text(
                            text = "Tracking Stopped",
                            fontSize = 16.sp
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "Tracking is currently disabled"
                        )
                    }
                }
            }
        }
    }
}

// GOOGLE MAPS FUNCTION
fun openGoogleMaps(
    context: Context,
    destination: String
) {

    val uri = Uri.parse(
        "google.navigation:q=$destination"
    )

    val intent = Intent(
        Intent.ACTION_VIEW,
        uri
    )

    intent.setPackage("com.google.android.apps.maps")

    context.startActivity(intent)
}

// NOTIFICATION FUNCTION
fun showNotification(
    context: Context,
    destination: String
) {

    val channelId = "destination_alert_channel"

    // CREATE CHANNEL
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

        val channel = NotificationChannel(
            channelId,
            "Destination Alerts",
            NotificationManager.IMPORTANCE_HIGH
        )

        val manager =
            context.getSystemService(Context.NOTIFICATION_SERVICE)
                    as NotificationManager

        manager.createNotificationChannel(channel)
    }

    // BUILD NOTIFICATION
    val builder = NotificationCompat.Builder(
        context,
        channelId
    )
        .setSmallIcon(android.R.drawable.ic_dialog_info)
        .setContentTitle("Namma Railu Buddy")
        .setContentText(
            "You are within 5 km of $destination station"
        )
        .setPriority(NotificationCompat.PRIORITY_HIGH)
        .setAutoCancel(true)

    NotificationManagerCompat.from(context)
        .notify(1, builder.build())
}