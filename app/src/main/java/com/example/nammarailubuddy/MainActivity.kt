package com.example.nammarailubuddy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.work.*
import java.util.concurrent.TimeUnit
import com.example.nammarailubuddy.navigation.AppNavigation
import com.example.nammarailubuddy.data.DestinationWorker
import com.example.nammarailubuddy.data.TrainWorker

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        startWorkers()

        setContent {
            AppNavigation()
        }
    }

    private fun startWorkers() {

        // Destination alert
        val destinationWork =
            PeriodicWorkRequestBuilder<DestinationWorker>(
                15, TimeUnit.MINUTES
            ).build()

        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "destinationWorker",
            ExistingPeriodicWorkPolicy.KEEP,
            destinationWork
        )

        // Train alert
        val trainWork =
            PeriodicWorkRequestBuilder<TrainWorker>(
                15, TimeUnit.MINUTES
            ).build()

        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "trainWorker",
            ExistingPeriodicWorkPolicy.KEEP,
            trainWork
        )
    }
}