package com.flashit.app.service

import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.flashit.app.FlashItApplication
import com.flashit.app.MainActivity
import com.flashit.app.R
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class NotificationService : Service() {

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        showNotification()
        return START_NOT_STICKY
    }

    private fun showNotification() {
        val app = application as FlashItApplication
        val prefs = getSharedPreferences("flashit_prefs", Context.MODE_PRIVATE)

        if (!prefs.getBoolean("notifications_enabled", true)) {
            stopSelf()
            return
        }

        CoroutineScope(Dispatchers.IO).launch {
            val message = app.repository.getRandomMessage()
            val messageText = message?.text ?: return@launch

            message.let {
                app.repository.incrementDisplayCount(it.id)
            }

            val intent = Intent(this@NotificationService, MainActivity::class.java)
            val pendingIntent = PendingIntent.getActivity(
                this@NotificationService, 0, intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            val notification = NotificationCompat.Builder(this@NotificationService, FlashItApplication.CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_notification)
                .setContentTitle("✨ Flash'It")
                .setContentText(messageText)
                .setStyle(NotificationCompat.BigTextStyle().bigText(messageText))
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true)
                .build()

            val notificationManager = getSystemService(NotificationManager::class.java)
            notificationManager.notify(1, notification)

            stopSelf()
        }
    }
}
