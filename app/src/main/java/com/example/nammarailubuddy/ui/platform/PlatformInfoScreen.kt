package com.example.nammarailubuddy.ui.platform

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DirectionsRailway
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.firebase.firestore.FirebaseFirestore

data class PlatformData(
    val platformId: String,
    val platformNumber: String
)

@Composable
fun PlatformInfoScreen(
    navController: NavController,
    city: String,
    stationId: String,
    stationName: String
) {

    var platformList by remember { mutableStateOf(listOf<PlatformData>()) }
    var isLoading by remember { mutableStateOf(true) }

    val db = FirebaseFirestore.getInstance()

    ////////////////////////////////////////////////////////
    // FETCH FROM FIREBASE
    ////////////////////////////////////////////////////////

    LaunchedEffect(Unit) {

        db.collection("cities")
            .document(city)
            .collection("stations")
            .document(stationId)
            .collection("platforms")
            .get()
            .addOnSuccessListener { result ->

                val tempList = mutableListOf<PlatformData>()

                for (doc in result) {

                    val number =
                        doc.getString("platformNumber") ?: ""

                    tempList.add(
                        PlatformData(
                            platformId = doc.id,
                            platformNumber = number
                        )
                    )
                }

                platformList = tempList
                isLoading = false
            }
    }

    ////////////////////////////////////////////////////////
    // UI
    ////////////////////////////////////////////////////////

    Box(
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
    ) {

        ////////////////////////////////////////////////////////
        // SCROLLABLE CONTENT
        ////////////////////////////////////////////////////////

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 30.dp)
        ) {

            ////////////////////////////////////////////////////////
            // HEADER
            ////////////////////////////////////////////////////////

            item {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(
                                    Color(0xFF2563EB),
                                    Color(0xFF1D4ED8)
                                )
                            )
                        )
                        .statusBarsPadding()
                        .padding(
                            horizontal = 18.dp,
                            vertical = 22.dp
                        )
                ) {

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        ////////////////////////////////////////////////////////
                        // BACK BUTTON
                        ////////////////////////////////////////////////////////

                        Surface(
                            color = Color.White.copy(alpha = 0.14f),
                            shape = RoundedCornerShape(14.dp)
                        ) {

                            IconButton(
                                onClick = {
                                    navController.popBackStack()
                                }
                            ) {

                                Icon(
                                    Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = null,
                                    tint = Color.White
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        ////////////////////////////////////////////////////////
                        // TITLE
                        ////////////////////////////////////////////////////////

                        Column {

                            Text(
                                text = stationName,
                                color = Color.White,
                                fontSize = 25.sp,
                                fontWeight = FontWeight.ExtraBold
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = "Available Railway Platforms",
                                color = Color(0xFFE2E8F0),
                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }

            ////////////////////////////////////////////////////////
            // LOADING
            ////////////////////////////////////////////////////////

            if (isLoading) {

                item {

                    Box(
                        modifier = Modifier
                            .fillParentMaxWidth()
                            .padding(top = 60.dp),

                        contentAlignment = Alignment.Center
                    ) {

                        CircularProgressIndicator(
                            color = Color(0xFF60A5FA)
                        )
                    }
                }

            } else {

                ////////////////////////////////////////////////////////
                // PLATFORM LIST
                ////////////////////////////////////////////////////////

                items(platformList) { platform ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                horizontal = 18.dp,
                                vertical = 10.dp
                            )
                            .shadow(
                                elevation = 10.dp,
                                shape = RoundedCornerShape(28.dp)
                            ),

                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFF111827)
                        ),

                        shape = RoundedCornerShape(28.dp)
                    ) {

                        Column(
                            modifier = Modifier.padding(22.dp)
                        ) {

                            ////////////////////////////////////////////////////////
                            // PLATFORM TITLE
                            ////////////////////////////////////////////////////////

                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                Box(
                                    modifier = Modifier
                                        .background(
                                            Brush.verticalGradient(
                                                colors = listOf(
                                                    Color(0xFF2563EB),
                                                    Color(0xFF1D4ED8)
                                                )
                                            ),
                                            shape = RoundedCornerShape(16.dp)
                                        )
                                        .padding(12.dp)
                                ) {

                                    Icon(
                                        Icons.Default.DirectionsRailway,
                                        contentDescription = null,
                                        tint = Color.White
                                    )
                                }

                                Spacer(modifier = Modifier.width(16.dp))

                                Column {

                                    Text(
                                        text = "Platform ${platform.platformNumber}",
                                        color = Color.White,
                                        fontSize = 21.sp,
                                        fontWeight = FontWeight.Bold
                                    )

                                    Spacer(modifier = Modifier.height(4.dp))

                                    Text(
                                        text = "View trains and confirm alerts",
                                        color = Color(0xFF94A3B8),
                                        fontSize = 13.sp
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(22.dp))

                            ////////////////////////////////////////////////////////
                            // VIEW TRAINS BUTTON
                            ////////////////////////////////////////////////////////

                            Button(
                                onClick = {

                                    navController.navigate(
                                        "trainDetails/$city/$stationId/${platform.platformId}/$stationName"
                                    )
                                },

                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(54.dp),

                                shape = RoundedCornerShape(18.dp),

                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFF2563EB)
                                )
                            ) {

                                Text(
                                    text = "VIEW TRAINS",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            ////////////////////////////////////////////////////////
                            // CONFIRM PLATFORM BUTTON
                            ////////////////////////////////////////////////////////

                            OutlinedButton(
                                onClick = {

                                    navController.navigate(
                                        "platformPing/$city/$stationId/${platform.platformId}/$stationName"
                                    )
                                },

                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(54.dp),

                                shape = RoundedCornerShape(18.dp),

                                colors = ButtonDefaults.outlinedButtonColors(
                                    contentColor = Color.White
                                ),

                                border = ButtonDefaults.outlinedButtonBorder.copy(
                                    brush = Brush.horizontalGradient(
                                        listOf(
                                            Color(0xFF60A5FA),
                                            Color(0xFF2563EB)
                                        )
                                    )
                                )
                            ) {

                                Icon(
                                    Icons.Default.NotificationsActive,
                                    contentDescription = null
                                )

                                Spacer(modifier = Modifier.width(10.dp))

                                Text(
                                    text = "CONFIRM PLATFORM (PING)",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}