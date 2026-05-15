package com.example.nammarailubuddy.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController) {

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

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(22.dp)
        ) {

            //////////////////////////////////////////////////////
            // HEADER
            //////////////////////////////////////////////////////

            Text(
                text = "Namma-Railu Buddy 🚆",
                color = Color.White,
                fontSize = 30.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Hello, Akshitha 👋",
                color = Color(0xFFE2E8F0),
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Your smart railway travel companion",
                color = Color(0xFF94A3B8),
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(34.dp))

            //////////////////////////////////////////////////////
            // DASHBOARD TITLE
            //////////////////////////////////////////////////////

            Text(
                text = "Quick Actions",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(22.dp))

            //////////////////////////////////////////////////////
            // CARD 1
            //////////////////////////////////////////////////////

            DashboardCard(
                title = "Station Selection",
                subtitle = "Check platforms & train details",
                icon = Icons.Default.LocationOn,
                gradient = listOf(
                    Color(0xFF2563EB),
                    Color(0xFF1D4ED8)
                )
            ) {
                navController.navigate("station")
            }

            Spacer(modifier = Modifier.height(18.dp))

            //////////////////////////////////////////////////////
            // CARD 2
            //////////////////////////////////////////////////////

            DashboardCard(
                title = "Destination Alert",
                subtitle = "Get notified near your station",
                icon = Icons.Default.Notifications,
                gradient = listOf(
                    Color(0xFF059669),
                    Color(0xFF047857)
                )
            ) {
                navController.navigate("destinationalert")
            }

            Spacer(modifier = Modifier.height(18.dp))

            //////////////////////////////////////////////////////
            // CARD 3
            //////////////////////////////////////////////////////

            DashboardCard(
                title = "Profile & Settings",
                subtitle = "Manage your account",
                icon = Icons.Default.Settings,
                gradient = listOf(
                    Color(0xFF7C3AED),
                    Color(0xFF5B21B6)
                )
            ) {
                navController.navigate("profile")
            }

            Spacer(modifier = Modifier.height(30.dp))

            //////////////////////////////////////////////////////
            // FOOTER
            //////////////////////////////////////////////////////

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
                        text = "Travel Smarter",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Track platforms, receive live alerts, and travel stress-free with real-time railway assistance.",
                        color = Color(0xFFCBD5E1),
                        fontSize = 14.sp,
                        lineHeight = 22.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

////////////////////////////////////////////////////////
// DASHBOARD CARD
////////////////////////////////////////////////////////

@Composable
fun DashboardCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    gradient: List<Color>,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(140.dp)
            .shadow(
                elevation = 10.dp,
                shape = RoundedCornerShape(28.dp)
            )
            .clickable { onClick() },

        shape = RoundedCornerShape(28.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        )
    ) {

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(gradient)
                )
                .padding(22.dp)
        ) {

            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {

                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White.copy(alpha = 0.18f)
                ) {

                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier
                            .padding(12.dp)
                            .size(32.dp)
                    )
                }

                Column {

                    Text(
                        text = title,
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = subtitle,
                        color = Color.White.copy(alpha = 0.92f),
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}