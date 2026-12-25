package com.example

import android.app.Application
import com.example.audio.BibleAudioPlayer
import com.example.data.local.SabdaDatabase
import com.example.data.preferences.SabdaPreferences
import com.example.data.repository.SabdaRepository
import com.example.notifications.DailyReminderScheduler

class AppContainer(application: Application) {
    val database: SabdaDatabase = SabdaDatabase.getInstance(application)
    val preferences: SabdaPreferences = SabdaPreferences(application)
    val repository: SabdaRepository = SabdaRepository(
        database = database,
        bibleDao = database.bibleDao(),
        userActivityDao = database.userActivityDao(),
        preferences = preferences
    )
    val audioPlayer: BibleAudioPlayer = BibleAudioPlayer(application)
}

class SabdaApplication : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        DailyReminderScheduler.createNotificationChannel(this)
        container = AppContainer(this)
    }

    override fun onTerminate() {
        container.audioPlayer.shutdown()
        super.onTerminate()
    }
}
