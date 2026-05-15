package com.example.nammarailubuddy.ui.platform

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.firebase.firestore.FirebaseFirestore

@Composable
fun PlatformTrainDetailsScreen(
    navController: NavController,
    city: String,
    stationId: String,
    platformId: String,
    stationName: String
) {

    val db = FirebaseFirestore.getInstance()

    var trains by remember {
        mutableStateOf<List<Map<String, Any>>>(emptyList())
    }

    var selectedCoachLayout by remember {
        mutableStateOf<List<*>?>(null)
    }

    var selectedTrainName by remember {
        mutableStateOf("")
    }

    var loading by remember { mutableStateOf(true) }

    ////////////////////////////////////////////////////////////
    // FETCH TRAINS
    ////////////////////////////////////////////////////////////

    LaunchedEffect(Unit) {

        db.collection("cities")
            .document(city)
            .collection("stations")
            .document(stationId)
            .collection("platforms")
            .document(platformId)
            .collection("trains")
            .get()
            .addOnSuccessListener { result ->

                val trainList = mutableListOf<Map<String, Any>>()

                for (doc in result.documents) {
                    trainList.add(doc.data ?: emptyMap())
                }

                trains = trainList
                loading = false
            }
            .addOnFailureListener {
                loading = false
            }
    }

    ////////////////////////////////////////////////////////////
    // UI
    ////////////////////////////////////////////////////////////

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

        ////////////////////////////////////////////////////////////
        // HEADER
        ////////////////////////////////////////////////////////////

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            Color(0xFF2563EB),
                            Color(0xFF1D4ED8)
                        )
                    )
                )
                .padding(22.dp)
        ) {

            Column {

                Text(
                    text = stationName,
                    color = Color.White,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.ExtraBold
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Platform $platformId",
                    color = Color(0xFFE2E8F0),
                    fontSize = 15.sp
                )
            }
        }

        ////////////////////////////////////////////////////////////
        // TRAIN LIST
        ////////////////////////////////////////////////////////////

        if (loading) {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {

                CircularProgressIndicator(
                    color = Color(0xFF60A5FA)
                )
            }

        } else {

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(18.dp),

                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                //////////////////////////////////////////////////////
                // TRAIN ITEMS
                //////////////////////////////////////////////////////

                items(trains) { train ->

                    val trainName =
                        train["trainName"]?.toString()
                            ?: "Unknown Train"

                    val trainNumber =
                        train["trainNumber"]?.toString()
                            ?: "--"

                    //////////////////////////////////////////////////////
                    // ARRAY VALUES
                    //////////////////////////////////////////////////////

                    val arrivalTimes =
                        train["arrivalTimes"] as? List<*>
                            ?: emptyList<String>()

                    val departureTimes =
                        train["departureTimes"] as? List<*>
                            ?: emptyList<String>()

                    val coachLayout =
                        train["coachLayout"] as? List<*>

                    //////////////////////////////////////////////////////
                    // TRAIN CARD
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

                            //////////////////////////////////////////////////////
                            // TRAIN NAME
                            //////////////////////////////////////////////////////

                            Text(
                                text = trainName,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 22.sp,
                                color = Color.White
                            )

                            Spacer(modifier = Modifier.height(14.dp))

                            //////////////////////////////////////////////////////
                            // TRAIN NUMBER
                            //////////////////////////////////////////////////////

                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                Icon(
                                    Icons.Default.Train,
                                    contentDescription = null,
                                    tint = Color(0xFF60A5FA),
                                    modifier = Modifier.size(20.dp)
                                )

                                Spacer(modifier = Modifier.width(8.dp))

                                Text(
                                    text = "Train No: $trainNumber",
                                    color = Color(0xFFCBD5E1),
                                    fontSize = 15.sp
                                )
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            //////////////////////////////////////////////////////
                            // ARRIVAL TIMES
                            //////////////////////////////////////////////////////

                            Text(
                                text = "Arrival Times",
                                color = Color(0xFF4ADE80),
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            arrivalTimes.forEachIndexed { index, time ->

                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {

                                    Icon(
                                        Icons.Default.AccessTime,
                                        contentDescription = null,
                                        tint = Color(0xFF4ADE80),
                                        modifier = Modifier.size(18.dp)
                                    )

                                    Spacer(modifier = Modifier.width(8.dp))

                                    Text(
                                        text = time.toString(),
                                        color = Color.White,
                                        fontSize = 15.sp
                                    )
                                }

                                if (index != arrivalTimes.lastIndex) {
                                    Spacer(modifier = Modifier.height(6.dp))
                                }
                            }

                            Spacer(modifier = Modifier.height(18.dp))

                            //////////////////////////////////////////////////////
                            // DEPARTURE TIMES
                            //////////////////////////////////////////////////////

                            Text(
                                text = "Departure Times",
                                color = Color(0xFFFACC15),
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            departureTimes.forEachIndexed { index, time ->

                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {

                                    Icon(
                                        Icons.Default.Schedule,
                                        contentDescription = null,
                                        tint = Color(0xFFFACC15),
                                        modifier = Modifier.size(18.dp)
                                    )

                                    Spacer(modifier = Modifier.width(8.dp))

                                    Text(
                                        text = time.toString(),
                                        color = Color.White,
                                        fontSize = 15.sp
                                    )
                                }

                                if (index != departureTimes.lastIndex) {
                                    Spacer(modifier = Modifier.height(6.dp))
                                }
                            }

                            Spacer(modifier = Modifier.height(22.dp))

                            //////////////////////////////////////////////////////
                            // BUTTON
                            //////////////////////////////////////////////////////

                            Button(
                                onClick = {
                                    selectedCoachLayout = coachLayout
                                    selectedTrainName = trainName
                                },

                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp),

                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFF2563EB)
                                ),

                                shape = RoundedCornerShape(16.dp)
                            ) {

                                Icon(
                                    Icons.Default.ViewModule,
                                    contentDescription = null
                                )

                                Spacer(modifier = Modifier.width(8.dp))

                                Text(
                                    text = "View Coach Layout",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                ////////////////////////////////////////////////////////
                // COACH LAYOUT SECTION
                ////////////////////////////////////////////////////////

                item {

                    if (selectedCoachLayout != null) {

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Text(
                                text = "$selectedTrainName Layout",
                                fontSize = 22.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White
                            )

                            OutlinedButton(
                                onClick = {
                                    selectedCoachLayout = null
                                    selectedTrainName = ""
                                },

                                colors = ButtonDefaults.outlinedButtonColors(
                                    contentColor = Color.White
                                )
                            ) {

                                Text("Close")
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        ////////////////////////////////////////////////////
                        // ENGINE
                        ////////////////////////////////////////////////////

                        EngineCoachVertical()

                        ////////////////////////////////////////////////////
                        // COACHES
                        ////////////////////////////////////////////////////

                        selectedCoachLayout!!.forEach { coach ->

                            CoachVerticalItem(
                                coachName = coach.toString()
                            )
                        }

                        Spacer(modifier = Modifier.height(30.dp))
                    }
                }
            }
        }
    }
}

////////////////////////////////////////////////////////////
// ENGINE
////////////////////////////////////////////////////////////

@Composable
fun EngineCoachVertical() {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(105.dp)
            .padding(vertical = 6.dp)
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(22.dp)
            ),

        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF374151)
        ),

        shape = RoundedCornerShape(22.dp)
    ) {

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),

            verticalAlignment = Alignment.CenterVertically
        ) {

            Surface(
                shape = RoundedCornerShape(16.dp),
                color = Color.White.copy(alpha = 0.14f)
            ) {

                Icon(
                    imageVector = Icons.Default.DirectionsRailway,
                    contentDescription = null,
                    tint = Color.White,

                    modifier = Modifier
                        .padding(12.dp)
                        .size(38.dp)
                )
            }

            Spacer(modifier = Modifier.width(18.dp))

            Column {

                Text(
                    text = "ENGINE",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Front locomotive section",
                    color = Color(0xFFD1D5DB),
                    fontSize = 13.sp
                )
            }
        }
    }
}

////////////////////////////////////////////////////////////
// COACH ITEM
////////////////////////////////////////////////////////////

@Composable
fun CoachVerticalItem(coachName: String) {

    val color = when {

        coachName.contains("First AC", true) ->
            Color(0xFF5B21B6)

        coachName.contains("2-tier", true) ||
                coachName.contains("AC 2", true) ->
            Color(0xFF4338CA)

        coachName.contains("3-tier", true) ||
                coachName.contains("AC 3", true) ->
            Color(0xFF2563EB)

        coachName.contains("Chair", true) ->
            Color(0xFF059669)

        coachName.contains("Sleeper", true) ->
            Color(0xFF92400E)

        coachName.contains("General", true) ->
            Color(0xFF4B5563)

        else ->
            Color(0xFF7C3AED)
    }

    val icon = when {

        coachName.contains("Sleeper", true) ->
            Icons.Default.Hotel

        coachName.contains("Chair", true) ->
            Icons.Default.AirlineSeatReclineNormal

        coachName.contains("AC", true) ->
            Icons.Default.Star

        else ->
            Icons.Default.Person
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(95.dp)
            .padding(vertical = 6.dp)
            .shadow(
                elevation = 6.dp,
                shape = RoundedCornerShape(20.dp)
            ),

        colors = CardDefaults.cardColors(
            containerColor = color
        ),

        shape = RoundedCornerShape(20.dp)
    ) {

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(18.dp),

            verticalAlignment = Alignment.CenterVertically
        ) {

            Surface(
                shape = RoundedCornerShape(14.dp),
                color = Color.White.copy(alpha = 0.16f)
            ) {

                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = Color.White,

                    modifier = Modifier
                        .padding(10.dp)
                        .size(34.dp)
                )
            }

            Spacer(modifier = Modifier.width(18.dp))

            Text(
                text = coachName,
                color = Color.White,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 19.sp
            )
        }
    }
}