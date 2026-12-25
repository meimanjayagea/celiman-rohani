package com.example.ui

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.audio.AudioPlaybackState
import com.example.audio.AudioVerseItem
import com.example.audio.BibleAudioPlayer
import com.example.data.local.AvailableChapterRow
import com.example.data.local.BibleBookEntity
import com.example.data.local.BibleVerseEntity
import com.example.data.local.BibleVersionEntity
import com.example.data.local.BookmarkEntity
import com.example.data.local.DevotionEntity
import com.example.data.local.FavoriteVerseEntity
import com.example.data.local.PrayerEntity
import com.example.data.local.ReadingHistoryEntity
import com.example.data.local.ReadingPlanDayEntity
import com.example.data.local.ReadingPlanEntity
import com.example.data.local.VerseNoteEntity
import com.example.data.local.VerseSearchResult
import com.example.data.local.makeReferenceKey
import com.example.data.preferences.SabdaUserPrefs
import com.example.data.repository.SabdaRepository
import com.example.notifications.DailyReminderScheduler
import com.example.ui.theme.ThemeMode
import kotlinx.coroutines.delay
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Calendar

enum class MainTab {
    HOME, BIBLE, SEARCH, PLANS, SAVED
}

data class VerseRefTarget(
    val bookId: Int,
    val bookName: String,
    val chapter: Int,
    val verse: Int,
    val versionCode: String,
    val text: String
)

data class ShareCardPayload(
    val verseText: String,
    val reference: String,
    val versionCode: String
)

data class VerseOfDayUi(
    val bookId: Int,
    val bookName: String,
    val chapter: Int,
    val verse: Int,
    val text: String,
    val versionCode: String
)

@OptIn(ExperimentalCoroutinesApi::class)
class SabdaViewModel(
    private val repository: SabdaRepository,
    private val audioPlayer: BibleAudioPlayer
) : ViewModel() {

    private val _isDbReady = MutableStateFlow(false)
    val isDbReady: StateFlow<Boolean> = _isDbReady.asStateFlow()

    private val _loadingProgress = MutableStateFlow(0.12f)
    val loadingProgress: StateFlow<Float> = _loadingProgress.asStateFlow()

    private val _loadingMessage = MutableStateFlow("Membuka perpustakaan firman…")
    val loadingMessage: StateFlow<String> = _loadingMessage.asStateFlow()

    private val _activeTab = MutableStateFlow(MainTab.HOME)
    val activeTab: StateFlow<MainTab> = _activeTab.asStateFlow()

    private val _showSettings = MutableStateFlow(false)
    val showSettings: StateFlow<Boolean> = _showSettings.asStateFlow()

    private val _activeDevotion = MutableStateFlow<DevotionEntity?>(null)
    val activeDevotion: StateFlow<DevotionEntity?> = _activeDevotion.asStateFlow()

    private val _sharePayload = MutableStateFlow<ShareCardPayload?>(null)
    val sharePayload: StateFlow<ShareCardPayload?> = _sharePayload.asStateFlow()

    private val _compareTarget = MutableStateFlow<VerseRefTarget?>(null)
    val compareTarget: StateFlow<VerseRefTarget?> = _compareTarget.asStateFlow()

    private val _selectedReaderBookId = MutableStateFlow(19)
    val selectedReaderBookId: StateFlow<Int> = _selectedReaderBookId.asStateFlow()

    private val _selectedReaderChapter = MutableStateFlow(23)
    val selectedReaderChapter: StateFlow<Int> = _selectedReaderChapter.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _searchVersionFilter = MutableStateFlow("ALL")
    val searchVersionFilter: StateFlow<String> = _searchVersionFilter.asStateFlow()

    private val _selectedTopic = MutableStateFlow<String?>(null)
    val selectedTopic: StateFlow<String?> = _selectedTopic.asStateFlow()

    private val _snackbarEvents = MutableSharedFlow<String>(extraBufferCapacity = 4)
    val snackbarEvents: SharedFlow<String> = _snackbarEvents.asSharedFlow()

    val userPrefs: StateFlow<SabdaUserPrefs> = repository.userPrefs.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        SabdaUserPrefs()
    )

    val versions: StateFlow<List<BibleVersionEntity>> = repository.versions.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

    val books: StateFlow<List<BibleBookEntity>> = repository.books.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

    val totalVerseCount: StateFlow<Int> = repository.totalVerseCount.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        0
    )

    val populatedBookCount: StateFlow<Int> = repository.populatedBookCount.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        0
    )

    val availableChapters: StateFlow<List<AvailableChapterRow>> = userPrefs
        .map { it.selectedVersion }
        .distinctUntilChanged()
        .flatMapLatest { repository.observeAvailableChapters(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val currentVerses: StateFlow<List<BibleVerseEntity>> = combine(
        userPrefs.map { it.selectedVersion }.distinctUntilChanged(),
        _selectedReaderBookId,
        _selectedReaderChapter
    ) { version, bookId, chapter ->
        Triple(version, bookId, chapter)
    }.flatMapLatest { (version, bookId, chapter) ->
        repository.observeChapterVerses(version, bookId, chapter)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val chapterMarks: StateFlow<Map<Int, FavoriteVerseEntity>> = combine(
        _selectedReaderBookId,
        _selectedReaderChapter
    ) { bookId, chapter -> bookId to chapter }
        .flatMapLatest { (bookId, chapter) ->
            repository.observeChapterMarks(bookId, chapter)
        }
        .map { list -> list.associateBy { it.verse } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    val chapterNotes: StateFlow<Map<Int, VerseNoteEntity>> = combine(
        _selectedReaderBookId,
        _selectedReaderChapter
    ) { bookId, chapter -> bookId to chapter }
        .flatMapLatest { (bookId, chapter) ->
            repository.observeChapterNotes(bookId, chapter)
        }
        .map { list -> list.associateBy { it.verse } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    val parallelVerses: StateFlow<List<BibleVerseEntity>> = _compareTarget
        .flatMapLatest { target ->
            if (target == null) flowOf(emptyList())
            else repository.observeParallelVerses(target.bookId, target.chapter, target.verse)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val searchResults: StateFlow<List<VerseSearchResult>> = combine(
        _searchQuery,
        _searchVersionFilter,
        _selectedTopic,
        userPrefs.map { it.selectedVersion }.distinctUntilChanged()
    ) { query, filter, topic, defaultVersion ->
        Triple(query, filter, topic to defaultVersion)
    }.flatMapLatest { (query, filter, topicPair) ->
        val (topic, defaultVersion) = topicPair
        when {
            query.isNotBlank() -> repository.searchVerses(query, filter)
            !topic.isNullOrBlank() -> repository.searchByTopic(
                topic,
                if (filter == "ALL") defaultVersion else filter
            )
            else -> flowOf(emptyList())
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val favorites: StateFlow<List<FavoriteVerseEntity>> = repository.favorites.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
    )

    val notes: StateFlow<List<VerseNoteEntity>> = repository.notes.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
    )

    val bookmarks: StateFlow<List<BookmarkEntity>> = repository.bookmarks.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
    )

    val history: StateFlow<List<ReadingHistoryEntity>> = repository.history.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
    )

    val plans: StateFlow<List<ReadingPlanEntity>> = repository.plans.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
    )

    val allPlanDays: StateFlow<List<ReadingPlanDayEntity>> = repository.allPlanDays.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
    )

    val devotions: StateFlow<List<DevotionEntity>> = repository.devotions.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
    )

    val prayers: StateFlow<List<PrayerEntity>> = repository.prayers.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
    )

    val audioState: StateFlow<AudioPlaybackState> = audioPlayer.state

    val todayDevotion: StateFlow<DevotionEntity?> = devotions.map { list ->
        if (list.isEmpty()) null
        else {
            val day = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
            list[day % list.size]
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    private val _verseOfDay = MutableStateFlow<VerseOfDayUi?>(null)
    val verseOfDay: StateFlow<VerseOfDayUi?> = _verseOfDay.asStateFlow()

    private val _activeDevotionVerses = MutableStateFlow<List<BibleVerseEntity>>(emptyList())
    val activeDevotionVerses: StateFlow<List<BibleVerseEntity>> = _activeDevotionVerses.asStateFlow()

    init {
        viewModelScope.launch {
            _loadingProgress.value = 0.22f
            _loadingMessage.value = "Menyiapkan versi TB, TL, BIS & KJV…"
            repository.ensureDatabaseReady()
            delay(650)

            _loadingProgress.value = 0.58f
            _loadingMessage.value = "Memuat Li Niha, Jawa, Sunda & Batak…"
            val prefs = repository.userPrefs.first()
            _selectedReaderBookId.value = prefs.lastReadBookId
            _selectedReaderChapter.value = prefs.lastReadChapter
            audioPlayer.setSpeechRate(prefs.audioSpeechRate)
            delay(650)

            _loadingProgress.value = 0.86f
            _loadingMessage.value = "Menyusun kumpulan doa & kisah Alkitab…"
            refreshVerseOfDay(prefs.selectedVersion)
            delay(550)

            _loadingProgress.value = 1f
            _loadingMessage.value = "Siap dibaca offline"
            delay(350)

            _isDbReady.value = true
        }
        viewModelScope.launch {
            userPrefs.map { it.selectedVersion }.distinctUntilChanged().collect { ver ->
                if (_isDbReady.value) {
                    refreshVerseOfDay(ver)
                    _activeDevotion.value?.let { loadDevotionVerses(it, ver) }
                }
            }
        }
        viewModelScope.launch {
            userPrefs.map { it.audioSpeechRate }.distinctUntilChanged().collect { rate ->
                audioPlayer.setSpeechRate(rate)
            }
        }
    }

    private suspend fun refreshVerseOfDay(versionCode: String) {
        val candidates = listOf(
            Triple(19, 23, 1),
            Triple(25, 3, 23),
            Triple(24, 29, 11),
            Triple(43, 3, 16),
            Triple(50, 4, 7),
            Triple(23, 41, 10),
            Triple(46, 13, 13),
            Triple(40, 11, 28)
        )
        val pick = candidates[Calendar.getInstance().get(Calendar.DAY_OF_YEAR) % candidates.size]
        val verse = repository.getVerseRange(versionCode, pick.first, pick.second, pick.third, pick.third)
            .firstOrNull()
            ?: repository.getVerseRange("TB", pick.first, pick.second, pick.third, pick.third).firstOrNull()
        val book = repository.getBookById(pick.first)
        if (verse != null && book != null) {
            _verseOfDay.value = VerseOfDayUi(
                bookId = book.id,
                bookName = book.nameId,
                chapter = verse.chapter,
                verse = verse.verse,
                text = verse.text,
                versionCode = verse.versionCode
            )
        }
    }

    private fun loadDevotionVerses(devotion: DevotionEntity, versionCode: String) {
        viewModelScope.launch {
            val found = repository.getVerseRange(
                versionCode, devotion.bookId, devotion.chapter, devotion.verseStart, devotion.verseEnd
            )
            _activeDevotionVerses.value = if (found.isNotEmpty()) found else {
                repository.getVerseRange(
                    "TB", devotion.bookId, devotion.chapter, devotion.verseStart, devotion.verseEnd
                )
            }
        }
    }

    fun selectTab(tab: MainTab) {
        _activeTab.value = tab
    }

    fun openSettings() {
        _showSettings.value = true
    }

    fun closeSettings() {
        _showSettings.value = false
    }

    fun openDevotion(devotion: DevotionEntity) {
        _activeDevotion.value = devotion
        loadDevotionVerses(devotion, userPrefs.value.selectedVersion)
    }

    fun closeDevotion() {
        _activeDevotion.value = null
    }

    fun markDevotionRead(devotionId: Int, isRead: Boolean) {
        viewModelScope.launch {
            repository.markDevotionRead(devotionId, isRead)
            _activeDevotion.value = _activeDevotion.value?.takeIf { it.id == devotionId }?.copy(isRead = isRead)
        }
    }

    fun togglePrayerFavorite(prayer: PrayerEntity) {
        viewModelScope.launch {
            repository.setPrayerFavorite(prayer.id, !prayer.isFavorite)
            emitMessage(if (!prayer.isFavorite) "Doa disimpan ke favorit" else "Dihapus dari favorit")
        }
    }

    fun sayAmen(prayer: PrayerEntity) {
        viewModelScope.launch {
            repository.incrementPrayerAmen(prayer.id)
            emitMessage("Amin! Doa ini telah didoakan (${prayer.amenCount + 1}x)")
        }
    }

    fun addCustomPrayer(title: String, category: String, verseRef: String, body: String) {
        viewModelScope.launch {
            if (title.isBlank() || body.isBlank()) return@launch
            repository.addCustomPrayer(title, category, verseRef, body)
            emitMessage("Doa pribadi berhasil disimpan")
        }
    }

    fun deleteCustomPrayer(prayerId: Long) {
        viewModelScope.launch {
            repository.deletePrayer(prayerId)
            emitMessage("Doa dihapus")
        }
    }

    fun openShareCard(payload: ShareCardPayload) {
        _sharePayload.value = payload
    }

    fun closeShareCard() {
        _sharePayload.value = null
    }

    fun openCompare(target: VerseRefTarget) {
        _compareTarget.value = target
    }

    fun closeCompare() {
        _compareTarget.value = null
    }

    fun navigateToPassage(bookId: Int, chapter: Int, versionCode: String? = null) {
        viewModelScope.launch {
            val targetVersion = versionCode ?: userPrefs.value.selectedVersion
            if (versionCode != null && versionCode != userPrefs.value.selectedVersion) {
                repository.setSelectedVersion(versionCode)
            }
            _selectedReaderBookId.value = bookId
            _selectedReaderChapter.value = chapter
            _activeDevotion.value = null
            _showSettings.value = false
            _activeTab.value = MainTab.BIBLE
            repository.recordHistory(bookId, chapter, targetVersion)
        }
    }

    fun setSelectedVersion(versionCode: String) {
        viewModelScope.launch {
            repository.setSelectedVersion(versionCode)
            repository.recordHistory(
                _selectedReaderBookId.value,
                _selectedReaderChapter.value,
                versionCode
            )
        }
    }

    fun goAdjacentChapter(delta: Int) {
        val chapters = availableChapters.value
        if (chapters.isEmpty()) return
        val currentIdx = chapters.indexOfFirst {
            it.bookId == _selectedReaderBookId.value && it.chapter == _selectedReaderChapter.value
        }
        val target = when {
            currentIdx >= 0 -> chapters.getOrNull(currentIdx + delta)
            delta > 0 -> chapters.firstOrNull()
            else -> chapters.lastOrNull()
        }
        if (target != null) {
            navigateToPassage(target.bookId, target.chapter)
        }
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
        if (query.isNotBlank()) _selectedTopic.value = null
    }

    fun updateSearchVersionFilter(filter: String) {
        _searchVersionFilter.value = filter
    }

    fun selectTopic(topic: String?) {
        _selectedTopic.value = if (_selectedTopic.value == topic) null else topic
        if (_selectedTopic.value != null) _searchQuery.value = ""
    }

    fun exploreTopicFromHome(topic: String) {
        _selectedTopic.value = topic
        _searchQuery.value = ""
        _activeTab.value = MainTab.SEARCH
    }

    fun toggleFavorite(verse: BibleVerseEntity, bookName: String) {
        viewModelScope.launch {
            val saved = repository.toggleFavorite(
                bookId = verse.bookId,
                chapter = verse.chapter,
                verse = verse.verse,
                versionCode = verse.versionCode,
                snippetText = verse.text
            )
            emitMessage(if (saved) "$bookName ${verse.chapter}:${verse.verse} disimpan ke favorit" else "Dihapus dari favorit")
        }
    }

    fun toggleFavoriteByTarget(target: VerseRefTarget) {
        viewModelScope.launch {
            val saved = repository.toggleFavorite(
                bookId = target.bookId,
                chapter = target.chapter,
                verse = target.verse,
                versionCode = target.versionCode,
                snippetText = target.text
            )
            emitMessage(if (saved) "Disimpan ke favorit" else "Dihapus dari favorit")
        }
    }

    fun removeFavorite(refKey: String) {
        viewModelScope.launch { repository.removeFavorite(refKey) }
    }

    fun setHighlight(verse: BibleVerseEntity, colorKey: String) {
        viewModelScope.launch {
            repository.setHighlightColor(
                bookId = verse.bookId,
                chapter = verse.chapter,
                verse = verse.verse,
                versionCode = verse.versionCode,
                snippetText = verse.text,
                colorKey = colorKey
            )
        }
    }

    fun saveNote(bookId: Int, chapter: Int, verse: Int, versionCode: String, text: String) {
        viewModelScope.launch {
            repository.saveNote(bookId, chapter, verse, versionCode, text)
            emitMessage(if (text.isBlank()) "Catatan dihapus" else "Catatan disimpan")
        }
    }

    fun deleteNote(refKey: String) {
        viewModelScope.launch {
            repository.deleteNote(refKey)
            emitMessage("Catatan dihapus")
        }
    }

    fun toggleChapterBookmark(bookName: String) {
        val bookId = _selectedReaderBookId.value
        val chapter = _selectedReaderChapter.value
        val version = userPrefs.value.selectedVersion
        viewModelScope.launch {
            val saved = repository.toggleBookmark(
                bookId = bookId,
                chapter = chapter,
                verse = 0,
                versionCode = version,
                label = "$bookName $chapter"
            )
            emitMessage(if (saved) "Penanda $bookName $chapter disimpan" else "Penanda dihapus")
        }
    }

    fun toggleVerseBookmark(verse: BibleVerseEntity, bookName: String) {
        viewModelScope.launch {
            val saved = repository.toggleBookmark(
                bookId = verse.bookId,
                chapter = verse.chapter,
                verse = verse.verse,
                versionCode = verse.versionCode,
                label = "$bookName ${verse.chapter}:${verse.verse}"
            )
            emitMessage(if (saved) "Penanda disimpan" else "Penanda dihapus")
        }
    }

    fun deleteBookmark(refKey: String) {
        viewModelScope.launch {
            repository.deleteBookmark(refKey)
            emitMessage("Penanda dihapus")
        }
    }

    fun isCurrentChapterBookmarked(allBookmarks: List<BookmarkEntity>): Boolean {
        val key = makeReferenceKey(_selectedReaderBookId.value, _selectedReaderChapter.value, 0)
        return allBookmarks.any { it.referenceKey == key }
    }

    fun clearHistory() {
        viewModelScope.launch {
            repository.clearHistory()
            emitMessage("Riwayat bacaan dibersihkan")
        }
    }

    fun togglePlanDayCompleted(day: ReadingPlanDayEntity) {
        viewModelScope.launch {
            repository.togglePlanDayCompleted(day.id, !day.isCompleted)
        }
    }

    // Audio
    fun playCurrentChapter(bookName: String) {
        val verses = currentVerses.value
        if (verses.isEmpty()) return
        val ver = versions.value.find { it.code == userPrefs.value.selectedVersion }
        audioPlayer.playChapter(
            title = "$bookName ${_selectedReaderChapter.value} (${userPrefs.value.selectedVersion})",
            languageTag = ver?.languageTag ?: "id-ID",
            verses = verses.map { AudioVerseItem(it.verse, it.text) }
        )
    }

    fun playSingleVerse(title: String, versionCode: String, verseNumber: Int, text: String) {
        val ver = versions.value.find { it.code == versionCode }
        audioPlayer.playSingleVerse(
            title = "$title ($versionCode)",
            languageTag = ver?.languageTag ?: "id-ID",
            verseNumber = verseNumber,
            text = text
        )
    }

    fun stopAudio() = audioPlayer.stop()
    fun skipNextAudio() = audioPlayer.skipNext()
    fun skipPreviousAudio() = audioPlayer.skipPrevious()

    // Preferences
    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch { repository.setThemeMode(mode) }
    }

    fun cycleQuickTheme() {
        val next = when (userPrefs.value.themeMode) {
            ThemeMode.LIGHT -> ThemeMode.DARK
            ThemeMode.DARK -> ThemeMode.LIGHT
            ThemeMode.SYSTEM -> ThemeMode.DARK
        }
        setThemeMode(next)
    }

    fun adjustFontSize(delta: Float) {
        val next = (userPrefs.value.fontSizeSp + delta).coerceIn(14f, 28f)
        viewModelScope.launch { repository.setFontSizeSp(next) }
    }

    fun setFontSize(sizeSp: Float) {
        viewModelScope.launch { repository.setFontSizeSp(sizeSp) }
    }

    fun setAudioRate(rate: Float) {
        viewModelScope.launch { repository.setAudioSpeechRate(rate) }
    }

    fun updateReminder(context: Context, enabled: Boolean, hour: Int, minute: Int) {
        viewModelScope.launch {
            repository.setReminder(enabled, hour, minute)
            if (enabled) {
                DailyReminderScheduler.scheduleDailyReminder(context, hour, minute)
                val formatted = "%02d:%02d".format(hour, minute)
                emitMessage("Pengingat pagi aktif pukul $formatted")
            } else {
                DailyReminderScheduler.cancelDailyReminder(context)
                emitMessage("Pengingat pagi dimatikan")
            }
        }
    }

    fun copyVerseText(context: Context, text: String, reference: String, versionCode: String) {
        val clipboard = context.getSystemService(ClipboardManager::class.java)
        clipboard?.setPrimaryClip(ClipData.newPlainText("Sabda", "\"$text\" — $reference ($versionCode)"))
        emitMessage("Ayat disalin ke papan klip")
    }

    fun emitMessage(message: String) {
        _snackbarEvents.tryEmit(message)
    }

    fun bookNameById(bookId: Int): String =
        books.value.find { it.id == bookId }?.nameId ?: "Kitab $bookId"

    companion object {
        fun provideFactory(
            repository: SabdaRepository,
            audioPlayer: BibleAudioPlayer
        ): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return SabdaViewModel(repository, audioPlayer) as T
            }
        }
    }
}
