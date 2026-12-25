package com.example.data.repository

import com.example.data.local.AvailableChapterRow
import com.example.data.local.BibleBookEntity
import com.example.data.local.BibleDao
import com.example.data.local.BibleVerseEntity
import com.example.data.local.BibleVersionEntity
import com.example.data.local.BookmarkEntity
import com.example.data.local.DevotionEntity
import com.example.data.local.FavoriteVerseEntity
import com.example.data.local.HighlightColors
import com.example.data.local.PrayerEntity
import com.example.data.local.ReadingHistoryEntity
import com.example.data.local.ReadingPlanDayEntity
import com.example.data.local.ReadingPlanEntity
import com.example.data.local.SabdaDatabase
import com.example.data.local.UserActivityDao
import com.example.data.local.VerseNoteEntity
import com.example.data.local.VerseSearchResult
import com.example.data.local.makeReferenceKey
import com.example.data.preferences.SabdaPreferences
import com.example.data.preferences.SabdaUserPrefs
import com.example.ui.theme.ThemeMode
import kotlinx.coroutines.flow.Flow

class SabdaRepository(
    private val database: SabdaDatabase,
    private val bibleDao: BibleDao,
    private val userActivityDao: UserActivityDao,
    private val preferences: SabdaPreferences
) {
    val userPrefs: Flow<SabdaUserPrefs> = preferences.prefsFlow
    val versions: Flow<List<BibleVersionEntity>> = bibleDao.observeVersions()
    val books: Flow<List<BibleBookEntity>> = bibleDao.observeBooks()
    val favorites: Flow<List<FavoriteVerseEntity>> = userActivityDao.observeFavorites()
    val notes: Flow<List<VerseNoteEntity>> = userActivityDao.observeAllNotes()
    val bookmarks: Flow<List<BookmarkEntity>> = userActivityDao.observeBookmarks()
    val history: Flow<List<ReadingHistoryEntity>> = userActivityDao.observeHistory()
    val plans: Flow<List<ReadingPlanEntity>> = userActivityDao.observePlans()
    val allPlanDays: Flow<List<ReadingPlanDayEntity>> = userActivityDao.observeAllPlanDays()
    val devotions: Flow<List<DevotionEntity>> = userActivityDao.observeDevotions()
    val prayers: Flow<List<PrayerEntity>> = userActivityDao.observePrayers()
    val totalVerseCount: Flow<Int> = bibleDao.observeTotalVerseCount()
    val populatedBookCount: Flow<Int> = bibleDao.observePopulatedBookCount()

    suspend fun ensureDatabaseReady() {
        database.ensureSeeded()
    }

    fun observeChapterVerses(versionCode: String, bookId: Int, chapter: Int): Flow<List<BibleVerseEntity>> =
        bibleDao.observeChapterVerses(versionCode, bookId, chapter)

    fun observeParallelVerses(bookId: Int, chapter: Int, verse: Int): Flow<List<BibleVerseEntity>> =
        bibleDao.observeParallelVerses(bookId, chapter, verse)

    fun observeAvailableChapters(versionCode: String): Flow<List<AvailableChapterRow>> =
        bibleDao.observeAvailableChapters(versionCode)

    fun observeChapterMarks(bookId: Int, chapter: Int): Flow<List<FavoriteVerseEntity>> =
        userActivityDao.observeChapterMarks(bookId, chapter)

    fun observeChapterNotes(bookId: Int, chapter: Int): Flow<List<VerseNoteEntity>> =
        userActivityDao.observeChapterNotes(bookId, chapter)

    fun searchVerses(query: String, versionCode: String): Flow<List<VerseSearchResult>> =
        bibleDao.searchVerses(query.trim(), versionCode)

    fun searchByTopic(topic: String, versionCode: String): Flow<List<VerseSearchResult>> =
        bibleDao.searchByTopic(topic, versionCode)

    suspend fun getVerseRange(
        versionCode: String,
        bookId: Int,
        chapter: Int,
        verseStart: Int,
        verseEnd: Int
    ): List<BibleVerseEntity> =
        bibleDao.getVerseRangeSync(versionCode, bookId, chapter, verseStart, verseEnd)

    suspend fun getBookById(bookId: Int): BibleBookEntity? = bibleDao.getBookById(bookId)

    // Favorites & Highlights
    suspend fun toggleFavorite(
        bookId: Int,
        chapter: Int,
        verse: Int,
        versionCode: String,
        snippetText: String
    ): Boolean {
        val refKey = makeReferenceKey(bookId, chapter, verse)
        val existing = userActivityDao.getVerseMark(refKey)
        return if (existing != null && existing.isFavorite) {
            if (existing.highlightColor == HighlightColors.NONE) {
                userActivityDao.deleteVerseMark(refKey)
            } else {
                userActivityDao.upsertVerseMark(existing.copy(isFavorite = false))
            }
            false
        } else {
            userActivityDao.upsertVerseMark(
                FavoriteVerseEntity(
                    referenceKey = refKey,
                    bookId = bookId,
                    chapter = chapter,
                    verse = verse,
                    versionCode = versionCode,
                    snippetText = snippetText,
                    isFavorite = true,
                    highlightColor = existing?.highlightColor ?: HighlightColors.NONE,
                    createdAt = System.currentTimeMillis()
                )
            )
            true
        }
    }

    suspend fun setHighlightColor(
        bookId: Int,
        chapter: Int,
        verse: Int,
        versionCode: String,
        snippetText: String,
        colorKey: String
    ) {
        val refKey = makeReferenceKey(bookId, chapter, verse)
        val existing = userActivityDao.getVerseMark(refKey)
        if (colorKey == HighlightColors.NONE && (existing == null || !existing.isFavorite)) {
            userActivityDao.deleteVerseMark(refKey)
        } else {
            userActivityDao.upsertVerseMark(
                FavoriteVerseEntity(
                    referenceKey = refKey,
                    bookId = bookId,
                    chapter = chapter,
                    verse = verse,
                    versionCode = versionCode,
                    snippetText = snippetText,
                    isFavorite = existing?.isFavorite ?: false,
                    highlightColor = colorKey,
                    createdAt = existing?.createdAt ?: System.currentTimeMillis()
                )
            )
        }
    }

    suspend fun removeFavorite(referenceKey: String) {
        val existing = userActivityDao.getVerseMark(referenceKey) ?: return
        if (existing.highlightColor == HighlightColors.NONE) {
            userActivityDao.deleteVerseMark(referenceKey)
        } else {
            userActivityDao.upsertVerseMark(existing.copy(isFavorite = false))
        }
    }

    // Notes
    suspend fun saveNote(
        bookId: Int,
        chapter: Int,
        verse: Int,
        versionCode: String,
        noteText: String
    ) {
        val trimmed = noteText.trim()
        val refKey = makeReferenceKey(bookId, chapter, verse)
        if (trimmed.isEmpty()) {
            userActivityDao.deleteNoteByRef(refKey)
        } else {
            val existing = userActivityDao.getNoteByRef(refKey)
            userActivityDao.upsertNote(
                VerseNoteEntity(
                    id = existing?.id ?: 0,
                    referenceKey = refKey,
                    bookId = bookId,
                    chapter = chapter,
                    verse = verse,
                    versionCode = versionCode,
                    noteText = trimmed,
                    updatedAt = System.currentTimeMillis()
                )
            )
        }
    }

    suspend fun deleteNote(referenceKey: String) {
        userActivityDao.deleteNoteByRef(referenceKey)
    }

    // Bookmarks
    suspend fun toggleBookmark(
        bookId: Int,
        chapter: Int,
        verse: Int,
        versionCode: String,
        label: String
    ): Boolean {
        val refKey = makeReferenceKey(bookId, chapter, verse)
        val existing = userActivityDao.getBookmarkByRef(refKey)
        return if (existing != null) {
            userActivityDao.deleteBookmark(refKey)
            false
        } else {
            userActivityDao.upsertBookmark(
                BookmarkEntity(
                    referenceKey = refKey,
                    bookId = bookId,
                    chapter = chapter,
                    verse = verse,
                    versionCode = versionCode,
                    label = label,
                    createdAt = System.currentTimeMillis()
                )
            )
            true
        }
    }

    suspend fun deleteBookmark(referenceKey: String) {
        userActivityDao.deleteBookmark(referenceKey)
    }

    // Reading History
    suspend fun recordHistory(bookId: Int, chapter: Int, versionCode: String) {
        userActivityDao.deleteDuplicateHistory(bookId, chapter, versionCode)
        userActivityDao.insertHistory(
            ReadingHistoryEntity(
                bookId = bookId,
                chapter = chapter,
                versionCode = versionCode,
                readAt = System.currentTimeMillis()
            )
        )
        preferences.setLastRead(bookId, chapter, versionCode)
    }

    suspend fun clearHistory() {
        userActivityDao.clearHistory()
    }

    // Reading Plans & Devotions
    suspend fun togglePlanDayCompleted(dayId: Long, completed: Boolean) {
        userActivityDao.setPlanDayCompleted(
            dayId = dayId,
            completed = completed,
            completedAt = if (completed) System.currentTimeMillis() else null
        )
    }

    suspend fun markDevotionRead(devotionId: Int, isRead: Boolean) {
        userActivityDao.setDevotionRead(devotionId, isRead)
    }

    // Prayers
    suspend fun setPrayerFavorite(prayerId: Long, isFavorite: Boolean) {
        userActivityDao.setPrayerFavorite(prayerId, isFavorite)
    }

    suspend fun incrementPrayerAmen(prayerId: Long) {
        userActivityDao.incrementPrayerAmen(prayerId)
    }

    suspend fun addCustomPrayer(title: String, category: String, verseRef: String, body: String) {
        userActivityDao.insertPrayer(
            PrayerEntity(
                title = title.trim(),
                category = category.trim().ifEmpty { "Pribadi" },
                verseRef = verseRef.trim(),
                body = body.trim(),
                isCustom = true,
                isFavorite = true,
                createdAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun deletePrayer(prayerId: Long) {
        userActivityDao.deletePrayer(prayerId)
    }

    // Preferences
    suspend fun setThemeMode(mode: ThemeMode) = preferences.setThemeMode(mode)
    suspend fun setSelectedVersion(versionCode: String) = preferences.setSelectedVersion(versionCode)
    suspend fun setFontSizeSp(sizeSp: Float) = preferences.setFontSizeSp(sizeSp)
    suspend fun setAudioSpeechRate(rate: Float) = preferences.setAudioSpeechRate(rate)
    suspend fun setReminder(enabled: Boolean, hour: Int, minute: Int) =
        preferences.setReminder(enabled, hour, minute)
}
