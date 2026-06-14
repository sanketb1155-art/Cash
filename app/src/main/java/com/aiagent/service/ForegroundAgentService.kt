// ai-agent-app/app/src/main/java/com/aiagent/service/ForegroundAgentService.kt
package com.aiagent.service

import android.app.PendingIntent
import android.app.Service
import android.content.Intent
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.aiagent.Constants
import com.aiagent.MainActivity
import com.aiagent.R
import com.aiagent.floating.FloatingOrb
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.*

@AndroidEntryPoint
class ForegroundAgentService : Service() {

    private lateinit var floatingOrb: FloatingOrb
    private val serviceScope = CoroutineScope(Dispatchers.Main + SupervisorJob())

    override fun onCreate() {
        super.onCreate()
        floatingOrb = FloatingOrb(this)
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val notificationIntent = Intent(this, MainActivity::class.java)
        val pendingIntent = PendingIntent.getActivity(
            this, 0, notificationIntent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val notification = NotificationCompat.Builder(this, Constants.FOREGROUND_CHANNEL_ID)
            .setContentTitle("AI Agent Active")
            .setContentText("Tap to open")
            .setSmallIcon(R.drawable.ic_notification)
            .setContentIntent(pendingIntent)
            .setOngoing(true)
            .build()

        startForeground(Constants.FOREGROUND_NOTIFICATION_ID, notification)

        // Show floating orb if overlay permission granted
        if (android.provider.Settings.canDrawOverlays(this)) {
            floatingOrb.show()
        }

        return START_STICKY
    }

    override fun onDestroy() {
        serviceScope.cancel()
        floatingOrb.hide()
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}