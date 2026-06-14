// ai-agent-app/app/src/main/java/com/aiagent/AIApplication.kt
package com.aiagent

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class AIApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
    }

    private fun createNotificationChannel() {
        val channel = NotificationChannel(
            Constants.FOREGROUND_CHANNEL_ID,
            "AI Agent Service",
            NotificationManager.IMPORTANCE_LOW
        ).apply {
            description = "Persistent notification for AI Agent foreground service"
        }
        val manager = getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(channel)
    }
}