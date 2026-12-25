package com.example.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.ui.theme.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.sabdaDataStore: DataStore<Preferences> by preferencesDataStore(name = "sabda_preferences")

data class SabdaUserPrefs(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val selectedVersion: String = "TB",
    val fontSizeSp: Float = 18f,
    val audioSpeechRate: Float = 0.92f,
    val lastReadBookId: Int = 19, // Mazmur
    val lastReadChapter: Int = 23,
    val reminderEnabled: Boolean = false,
    val reminderHour: Int = 6,
    val reminderMinute: Int = 30
)

class SabdaPreferences(private val context: Context) {

    private object Keys {
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val SELECTED_VERSION = stringPreferencesKey("selected_version")
        val FONT_SIZE_SP = floatPreferencesKey("font_size_sp")
        val AUDIO_RATE = floatPreferencesKey("audio_rate")
        val LAST_BOOK_ID = intPreferencesKey("last_book_id")
        val LAST_CHAPTER = intPreferencesKey("last_chapter")
        val REMINDER_ENABLED = booleanPreferencesKey("reminder_enabled")
        val REMINDER_HOUR = intPreferencesKey("reminder_hour")
        val REMINDER_MINUTE = intPreferencesKey("reminder_minute")
    }

    val prefsFlow: Flow<SabdaUserPrefs> = context.sabdaDataStore.data.map { prefs ->
        val modeName = prefs[Keys.THEME_MODE] ?: ThemeMode.SYSTEM.name
        val mode = runCatching { ThemeMode.valueOf(modeName) }.getOrDefault(ThemeMode.SYSTEM)
        SabdaUserPrefs(
            themeMode = mode,
            selectedVersion = prefs[Keys.SELECTED_VERSION] ?: "TB",
            fontSizeSp = (prefs[Keys.FONT_SIZE_SP] ?: 18f).coerceIn(14f, 28f),
            audioSpeechRate = (prefs[Keys.AUDIO_RATE] ?: 0.92f).coerceIn(0.6f, 1.5f),
            lastReadBookId = prefs[Keys.LAST_BOOK_ID] ?: 19,
            lastReadChapter = prefs[Keys.LAST_CHAPTER] ?: 23,
            reminderEnabled = prefs[Keys.REMINDER_ENABLED] ?: false,
            reminderHour = prefs[Keys.REMINDER_HOUR] ?: 6,
            reminderMinute = prefs[Keys.REMINDER_MINUTE] ?: 30
        )
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.sabdaDataStore.edit { it[Keys.THEME_MODE] = mode.name }
    }

    suspend fun setSelectedVersion(versionCode: String) {
        context.sabdaDataStore.edit { it[Keys.SELECTED_VERSION] = versionCode }
    }

    suspend fun setFontSizeSp(sizeSp: Float) {
        context.sabdaDataStore.edit { it[Keys.FONT_SIZE_SP] = sizeSp.coerceIn(14f, 28f) }
    }

    suspend fun setAudioSpeechRate(rate: Float) {
        context.sabdaDataStore.edit { it[Keys.AUDIO_RATE] = rate.coerceIn(0.6f, 1.5f) }
    }

    suspend fun setLastRead(bookId: Int, chapter: Int, versionCode: String) {
        context.sabdaDataStore.edit {
            it[Keys.LAST_BOOK_ID] = bookId
            it[Keys.LAST_CHAPTER] = chapter
            it[Keys.SELECTED_VERSION] = versionCode
        }
    }

    suspend fun setReminder(enabled: Boolean, hour: Int, minute: Int) {
        context.sabdaDataStore.edit {
            it[Keys.REMINDER_ENABLED] = enabled
            it[Keys.REMINDER_HOUR] = hour.coerceIn(0, 23)
            it[Keys.REMINDER_MINUTE] = minute.coerceIn(0, 59)
        }
    }
}
