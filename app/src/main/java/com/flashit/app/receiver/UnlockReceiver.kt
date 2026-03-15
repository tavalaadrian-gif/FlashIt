package com.flashit.app.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.flashit.app.service.NotificationService

class UnlockReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        when (intent.action) {
            Intent.ACTION_USER_PRESENT -> {
                val serviceIntent = Intent(context, NotificationService::class.java)
                context.startService(serviceIntent)
            }
            Intent.ACTION_BOOT_COMPLETED -> {
                // Re-register receiver after boot if needed
            }
        }
    }
}
