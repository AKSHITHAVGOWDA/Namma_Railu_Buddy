package com.example.nammarailubuddy.utils

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class NotificationReceiver : BroadcastReceiver() {

    override fun onReceive(
        context: Context,
        intent: Intent
    ) {

        val title =
            intent.getStringExtra("title")
                ?: "Train Alert"

        val message =
            intent.getStringExtra("message")
                ?: "Train arriving soon"

        val notificationId =
            intent.getIntExtra(
                "notificationId",
                System.currentTimeMillis().toInt()
            )

        NotificationHelper.showNotification(
            context,
            title,
            message,
            notificationId
        )
    }
}