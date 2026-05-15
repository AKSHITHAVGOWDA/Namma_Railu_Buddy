package com.example.nammarailubuddy.ui.station

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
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

data class StationData(
    val stationId: String,
    val stationName: String,
    val city: String
)

@Composable
fun StationScreen(navController: NavController) {

    val db = FirebaseFirestore.getInstance()

    var stationList by remember { mutableStateOf(listOf<StationData>()) }
    var searchQuery by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(true) }

    ////////////////////////////////////////////////////////
    // FETCH ALL STATIONS FROM FIREBASE
    ////////////////////////////////////////////////////////

    LaunchedEffect(Unit) {

        val tempList = mutableListOf<StationData>()

        db.collection("cities")
            .get()
            .addOnSuccessListener { cityDocs ->

                for (cityDoc in cityDocs) {

                    val cityName = cityDoc.id

                    db.collection("cities")
                        .document(cityName)
                        .collection("stations")
                        .get()
                        .addOnSuccessListener { stationDocs ->

                            for (stationDoc in stationDocs) {

                                val stationName =
                                    stationDoc.getString("stationName") ?: ""

                                tempList.add(
                                    StationData(
                                        stationId = stationDoc.id,
                                        stationName = stationName,
                                        city = cityName
                                    )
                                )
                            }

                            stationList = tempList.toList()
                            isLoading = false
                        }
                }
            }
    }

    ////////////////////////////////////////////////////////
    // FILTER SEARCH
    ////////////////////////////////////////////////////////

    val filteredList = stationList.filter {
        it.stationName.contains(searchQuery, ignoreCase = true) ||
                it.city.contains(searchQuery, ignoreCase = true)
    }

    ////////////////////////////////////////////////////////
    // UI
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
    ) {

        ////////////////////////////////////////////////////////
        // HEADER
        ////////////////////////////////////////////////////////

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
                        text = "Select Station",
                        color = Color.White,
                        fontSize = 26.sp,
                        fontWeight = FontWeight.ExtraBold
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Choose your railway station",
                        color = Color(0xFFE2E8F0),
                        fontSize = 14.sp
                    )
                }
            }
        }

        ////////////////////////////////////////////////////////
        // BODY
        ////////////////////////////////////////////////////////

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(18.dp)
        ) {

            ////////////////////////////////////////////////////////
            // SEARCH BAR
            ////////////////////////////////////////////////////////

            OutlinedTextField(
                value = searchQuery,

                onValueChange = {
                    searchQuery = it
                },

                placeholder = {

                    Text(
                        text = "Search station or city...",
                        color = Color(0xFF94A3B8)
                    )
                },

                leadingIcon = {

                    Icon(
                        Icons.Default.Search,
                        contentDescription = null,
                        tint = Color(0xFF60A5FA)
                    )
                },

                modifier = Modifier.fillMaxWidth(),

                shape = RoundedCornerShape(20.dp),

                singleLine = true,

                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF60A5FA),
                    unfocusedBorderColor = Color(0xFF475569),
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    cursorColor = Color.White,
                    focusedContainerColor = Color(0xFF111827),
                    unfocusedContainerColor = Color(0xFF111827)
                )
            )

            Spacer(modifier = Modifier.height(22.dp))

            ////////////////////////////////////////////////////////
            // LOADING
            ////////////////////////////////////////////////////////

            if (isLoading) {

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {

                    CircularProgressIndicator(
                        color = Color(0xFF60A5FA)
                    )
                }

            } else {

                ////////////////////////////////////////////////////////
                // SCROLLABLE STATION LIST
                ////////////////////////////////////////////////////////

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),

                    verticalArrangement = Arrangement.spacedBy(16.dp),

                    contentPadding = PaddingValues(bottom = 30.dp)
                ) {

                    items(filteredList) { station ->

                        ////////////////////////////////////////////////////////
                        // STATION CARD
                        ////////////////////////////////////////////////////////

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .shadow(
                                    elevation = 10.dp,
                                    shape = RoundedCornerShape(26.dp)
                                )
                                .clickable {

                                    navController.navigate(
                                        "platformInfo/${station.city}/${station.stationId}/${station.stationName}"
                                    )
                                },

                            colors = CardDefaults.cardColors(
                                containerColor = Color(0xFF111827)
                            ),

                            shape = RoundedCornerShape(26.dp)
                        ) {

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(20.dp),

                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                ////////////////////////////////////////////////////////
                                // LOCATION ICON
                                ////////////////////////////////////////////////////////

                                Box(
                                    modifier = Modifier
                                        .background(
                                            Brush.verticalGradient(
                                                colors = listOf(
                                                    Color(0xFF2563EB),
                                                    Color(0xFF1D4ED8)
                                                )
                                            ),
                                            shape = RoundedCornerShape(18.dp)
                                        )
                                        .padding(14.dp)
                                ) {

                                    Icon(
                                        Icons.Default.LocationOn,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(28.dp)
                                    )
                                }

                                Spacer(modifier = Modifier.width(18.dp))

                                ////////////////////////////////////////////////////////
                                // TEXT SECTION
                                ////////////////////////////////////////////////////////

                                Column(
                                    modifier = Modifier.weight(1f)
                                ) {

                                    Text(
                                        text = station.stationName,
                                        color = Color.White,
                                        fontSize = 19.sp,
                                        fontWeight = FontWeight.Bold
                                    )

                                    Spacer(modifier = Modifier.height(5.dp))

                                    Text(
                                        text = station.city,
                                        color = Color(0xFF94A3B8),
                                        fontSize = 14.sp
                                    )
                                }

                                ////////////////////////////////////////////////////////
                                // RIGHT ARROW
                                ////////////////////////////////////////////////////////

                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = Color.White.copy(alpha = 0.08f)
                                ) {

                                    Icon(
                                        Icons.Default.KeyboardArrowRight,
                                        contentDescription = null,
                                        tint = Color(0xFF60A5FA),

                                        modifier = Modifier
                                            .padding(8.dp)
                                            .size(28.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}