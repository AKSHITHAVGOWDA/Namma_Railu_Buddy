package com.example.nammarailubuddy.ui.coach

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CoachScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
            .statusBarsPadding()
    ) {

        // 🔵 Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        listOf(Color(0xFF5E35B1), Color(0xFF7E57C2))
                    )
                )
                .padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.ArrowBack,
                    contentDescription = null,
                    tint = Color.White
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Coach Position", color = Color.White, fontSize = 18.sp)
            }
        }

        Column(modifier = Modifier.padding(16.dp)) {

            // 🚆 Train Info
            Text(
                text = "Train: Mandya Passenger (06501)",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text("Direction ➜ Towards Mysuru", color = Color.Gray)

            Spacer(modifier = Modifier.height(20.dp))

            // 🚉 Coach List
            CoachItem(1, "Engine", Color(0xFFE57373))
            CoachItem(2, "General", Color(0xFF7986CB))
            CoachItem(3, "General", Color(0xFF7986CB))
            CoachItem(4, "Ladies", Color(0xFFF48FB1))
            CoachItem(5, "General", Color(0xFF7986CB))
            CoachItem(6, "General", Color(0xFF7986CB))

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Note: Position may vary slightly.",
                color = Color.Gray,
                fontSize = 12.sp
            )
        }
    }
}

@Composable
fun CoachItem(number: Int, type: String, color: Color) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        // Coach Box
        Box(
            modifier = Modifier
                .width(70.dp)
                .height(45.dp)
                .background(color, RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(number.toString(), color = Color.White, fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.width(16.dp))

        // Coach Number
        Text(
            text = number.toString(),
            modifier = Modifier.width(30.dp),
            fontSize = 14.sp
        )

        // Coach Type
        Text(
            text = type,
            fontSize = 14.sp
        )
    }
}