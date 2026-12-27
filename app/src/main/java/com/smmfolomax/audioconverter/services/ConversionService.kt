package com.smmfolomax.audioconverter.services

import android.app.Notification
import android.app.PendingIntent
import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.widget.Toast
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import com.smmfolomax.audioconverter.R
import com.smmfolomax.audioconverter.screens.MainActivity

class ConversionService : Service() {

    companion object {
        const val ACTION_START_CONVERSION = "com.smmfolomax.audioconverter.action.START_CONVERSION"
        const val ACTION_CANCEL_CONVERSION = "com.smmfolomax.audioconverter.action.CANCEL_CONVERSION"
        const val NOTIFICATION_ID = 1001
        const val CHANNEL_ID = "conversion_channel"
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val action = intent?.action

        when (action) {
            ACTION_START_CONVERSION -> {
                val uris = intent?.getParcelableArrayListExtra<android.net.Uri>("video_uris")
                if (uris != null && uris.isNotEmpty()) {
                    startForeground(NOTIFICATION_ID, createNotification("جاري التحويل...", 0))
                    // Conversion logic will be implemented with FFmpeg
                    // For now, simulate progress
                    simulateConversion(uris)
                }
            }
            ACTION_CANCEL_CONVERSION -> {
                stopForeground(true)
                stopSelf()
            }
        }

        return START_NOT_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? = null

    private fun createNotification(status: String, progress: Int): Notification {
        val cancelIntent = Intent(this, ConversionService::class.java).apply {
            action = ACTION_CANCEL_CONVERSION
        }
        val cancelPending = PendingIntent.getService(
            this, 0, cancelIntent, PendingIntent.FLAG_IMMUTABLE
        )

        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle(getString(R.string.app_name))
            .setContentText(status)
            .setSmallIcon(android.R.drawable.ic_menu_info_details)
            .setProgress(100, progress, false)
            .addAction(android.R.drawable.ic_menu_close_clear_cancel, "إلغاء", cancelPending)
            .setOngoing(true)
            .build()
    }

    private fun simulateConversion(uris: java.util.List<android.net.Uri>) {
        // Placeholder: real conversion will use FFmpeg
        new Thread {
            for (i in uris.indices) {
                for (p in 0..100 step 10) {
                    Thread.sleep(200)
                    // Update notification
                    val notification = createNotification("تحويل ملف ${i + 1}/${uris.size}", p)
                    startForeground(NOTIFICATION_ID, notification)

                    // Callback to MainActivity
                    val mainActivity = ContextCompat.getSystemService(
                        this@ConversionService, android.app.ActivityManager::class.java
                    ) as? android.app.ActivityManager
                    // Note: Direct callback would use LocalBroadcast or interface
                }
            }
            stopForeground(true)
            stopSelf()
        }.start()
    }
}
