package com.flashit.app

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import com.flashit.app.data.AppDatabase
import com.flashit.app.data.MessageRepository

class FlashItApplication : Application() {
    val database by lazy { AppDatabase.getDatabase(this) }
    val repository by lazy { MessageRepository(database.messageDao()) }

    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Flash Messages",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Motivational messages notifications"
            }
            val notificationManager = getSystemService(NotificationManager::class.java)
            notificationManager.createNotificationChannel(channel)
        }
    }

    companion object {
        const val CHANNEL_ID = "flashit_channel"
    }
}
