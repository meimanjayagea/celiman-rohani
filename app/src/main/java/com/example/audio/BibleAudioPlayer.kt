package com.example.audio

import android.content.Context
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale

data class AudioPlaybackState(
    val isReady: Boolean = false,
    val isPlaying: Boolean = false,
    val isUnavailable: Boolean = false,
    val activeVerseNumber: Int? = null,
    val activeTitle: String = "",
    val languageTag: String = "id-ID",
    val queueIndex: Int = 0,
    val queueSize: Int = 0
)

data class AudioVerseItem(
    val verseNumber: Int,
    val text: String
)

class BibleAudioPlayer(context: Context) {

    private var tts: TextToSpeech? = null
    private var currentQueue: List<AudioVerseItem> = emptyList()
    private var currentSpeechRate: Float = 0.92f
    private var currentLanguageTag: String = "id-ID"
    private var isStoppedByUser: Boolean = false

    private val _state = MutableStateFlow(AudioPlaybackState())
    val state: StateFlow<AudioPlaybackState> = _state.asStateFlow()

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                configureListener()
                applyLanguage(currentLanguageTag)
                _state.value = _state.value.copy(isReady = true, isUnavailable = false)
            } else {
                _state.value = _state.value.copy(isReady = false, isUnavailable = true)
            }
        }
    }

    private fun configureListener() {
        tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) {
                val verseNum = utteranceId?.removePrefix("verse_")?.toIntOrNull()
                if (verseNum != null) {
                    _state.value = _state.value.copy(
                        isPlaying = true,
                        activeVerseNumber = verseNum
                    )
                }
            }

            override fun onDone(utteranceId: String?) {
                if (isStoppedByUser) return
                val nextIndex = _state.value.queueIndex + 1
                if (nextIndex < currentQueue.size) {
                    speakAtIndex(nextIndex)
                } else {
                    _state.value = _state.value.copy(
                        isPlaying = false,
                        activeVerseNumber = null,
                        queueIndex = 0
                    )
                }
            }

            @Deprecated("Deprecated in Java")
            override fun onError(utteranceId: String?) {
                _state.value = _state.value.copy(isPlaying = false, activeVerseNumber = null)
            }
        })
    }

    private fun applyLanguage(languageTag: String) {
        val engine = tts ?: return
        currentLanguageTag = languageTag
        val locale = if (languageTag.startsWith("en", ignoreCase = true)) {
            Locale.US
        } else {
            Locale.forLanguageTag("id-ID")
        }
        val result = engine.setLanguage(locale)
        if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
            // Fallback gently to default locale so audio still works if Indonesian voice isn't installed
            val fallback = engine.setLanguage(Locale.getDefault())
            val unavailable = fallback == TextToSpeech.LANG_MISSING_DATA ||
                fallback == TextToSpeech.LANG_NOT_SUPPORTED
            _state.value = _state.value.copy(isUnavailable = unavailable)
        } else {
            _state.value = _state.value.copy(isUnavailable = false)
        }
        engine.setSpeechRate(currentSpeechRate)
    }

    fun setSpeechRate(rate: Float) {
        currentSpeechRate = rate.coerceIn(0.6f, 1.5f)
        tts?.setSpeechRate(currentSpeechRate)
    }

    fun playChapter(
        title: String,
        languageTag: String,
        verses: List<AudioVerseItem>,
        startVerseNumber: Int? = null
    ) {
        if (verses.isEmpty()) return
        val engine = tts ?: return
        isStoppedByUser = false
        currentQueue = verses
        applyLanguage(languageTag)
        val startIndex = if (startVerseNumber != null) {
            verses.indexOfFirst { it.verseNumber == startVerseNumber }.coerceAtLeast(0)
        } else {
            0
        }
        _state.value = _state.value.copy(
            isPlaying = true,
            activeTitle = title,
            languageTag = languageTag,
            queueIndex = startIndex,
            queueSize = verses.size,
            activeVerseNumber = verses[startIndex].verseNumber
        )
        engine.stop()
        speakAtIndex(startIndex)
    }

    fun playSingleVerse(title: String, languageTag: String, verseNumber: Int, text: String) {
        playChapter(
            title = title,
            languageTag = languageTag,
            verses = listOf(AudioVerseItem(verseNumber, text)),
            startVerseNumber = verseNumber
        )
    }

    private fun speakAtIndex(index: Int) {
        val engine = tts ?: return
        val item = currentQueue.getOrNull(index) ?: return
        _state.value = _state.value.copy(
            isPlaying = true,
            queueIndex = index,
            activeVerseNumber = item.verseNumber
        )
        val params = Bundle()
        engine.speak(item.text, TextToSpeech.QUEUE_FLUSH, params, "verse_${item.verseNumber}")
    }

    fun skipNext() {
        if (currentQueue.isEmpty()) return
        val next = (_state.value.queueIndex + 1).coerceAtMost(currentQueue.lastIndex)
        if (next != _state.value.queueIndex || !_state.value.isPlaying) {
            isStoppedByUser = false
            speakAtIndex(next)
        }
    }

    fun skipPrevious() {
        if (currentQueue.isEmpty()) return
        val prev = (_state.value.queueIndex - 1).coerceAtLeast(0)
        isStoppedByUser = false
        speakAtIndex(prev)
    }

    fun stop() {
        isStoppedByUser = true
        tts?.stop()
        _state.value = _state.value.copy(
            isPlaying = false,
            activeVerseNumber = null,
            queueIndex = 0
        )
    }

    fun shutdown() {
        isStoppedByUser = true
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
