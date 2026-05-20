package com.deepspace.sleepmonitor.data.service

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Intent
import android.media.AudioFormat
import android.media.AudioRecord
import android.media.MediaRecorder
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.deepspace.sleepmonitor.MainActivity
import com.deepspace.sleepmonitor.data.local.SleepDatabase
import com.deepspace.sleepmonitor.data.local.entity.AudioClipEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class SleepRecordingService : Service() {

    companion object {
        const val CHANNEL_ID = "sleep_recording_channel"
        const val NOTIFICATION_ID = 1001
        const val ACTION_START = "ACTION_START"
        const val ACTION_STOP = "ACTION_STOP"
        const val EXTRA_SESSION_ID = "session_id"

        var isRunning = false
        var currentSessionId = -1L
        val detectedEvents = mutableListOf<String>()
        var snoringCount = 0
    }

    private val serviceScope = CoroutineScope(Dispatchers.IO + SupervisorJob())
    private var audioRecord: AudioRecord? = null
    private var sessionId: Long = -1

    private val sampleRate = 44100
    private val bufferSize = AudioRecord.getMinBufferSize(
        sampleRate,
        AudioFormat.CHANNEL_IN_MONO,
        AudioFormat.ENCODING_PCM_16BIT
    )

    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_START -> {
                sessionId = intent.getLongExtra(EXTRA_SESSION_ID, -1)
                isRunning = true
                currentSessionId = sessionId
                startForeground(NOTIFICATION_ID, buildNotification("수면 녹음 중..."))
                startRecording()
            }
            ACTION_STOP -> {
                stopRecording()
                stopForeground(STOP_FOREGROUND_REMOVE)
                stopSelf()
                isRunning = false
            }
        }
        return START_STICKY
    }

    private fun startRecording() {
        serviceScope.launch {
            try {
                audioRecord = AudioRecord(
                    MediaRecorder.AudioSource.MIC,
                    sampleRate,
                    AudioFormat.CHANNEL_IN_MONO,
                    AudioFormat.ENCODING_PCM_16BIT,
                    bufferSize
                )

                if (audioRecord?.state != AudioRecord.STATE_INITIALIZED) {
                    stopSelf()
                    return@launch
                }

                audioRecord?.startRecording()

                val buffer = ShortArray(bufferSize)
                val recentLabels = mutableListOf<String>()
                val dao = SleepDatabase
                    .getDatabase(applicationContext)
                    .audioClipDao()

                while (isRunning) {
                    val readSize = audioRecord?.read(buffer, 0, bufferSize) ?: 0
                    if (readSize > 0) {
                        val db = AudioAnalyzer.calculateDecibel(buffer, readSize)
                        val label = AudioAnalyzer.detectLabel(db)

                        recentLabels.add(label)
                        if (recentLabels.size > 10) recentLabels.removeAt(0)

                        if (label != "SILENT") {
                            val timestamp = SimpleDateFormat(
                                "HH:mm", Locale.getDefault()
                            ).format(Date())

                            val clip = AudioClipEntity(
                                sessionId = sessionId,
                                filePath = "",
                                timestamp = timestamp,
                                durationSec = 1,
                                decibelPeak = db.toFloat(),
                                label = label
                            )
                            dao.insert(clip)

                            if (label == "SNORING") {
                                snoringCount++
                                detectedEvents.add(timestamp)
                                updateNotification("코골이 감지됨 (총 ${snoringCount}회)")
                            }
                        }
                    }
                    delay(1000)
                }
            } catch (e: SecurityException) {
                stopSelf()
            }
        }
    }

    private fun stopRecording() {
        isRunning = false
        audioRecord?.stop()
        audioRecord?.release()
        audioRecord = null
        serviceScope.cancel()
    }

    private fun buildNotification(content: String): Notification {
        val intent = Intent(this, MainActivity::class.java)
        val pendingIntent = PendingIntent.getActivity(
            this, 0, intent,
            PendingIntent.FLAG_IMMUTABLE
        )
        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("Sleep Monitor")
            .setContentText(content)
            .setSmallIcon(android.R.drawable.ic_media_play)
            .setContentIntent(pendingIntent)
            .setOngoing(true)
            .build()
    }

    private fun updateNotification(content: String) {
        val manager = getSystemService(NOTIFICATION_SERVICE) as NotificationManager
        manager.notify(NOTIFICATION_ID, buildNotification(content))
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "수면 녹음",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "수면 중 소리 녹음 및 코골이 감지"
            }
            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onDestroy() {
        super.onDestroy()
        stopRecording()
    }
}
