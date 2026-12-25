package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface UserActivityDao {

    // Favorites & Highlights
    @Query("SELECT * FROM favorite_verses WHERE is_favorite = 1 ORDER BY created_at DESC")
    fun observeFavorites(): Flow<List<FavoriteVerseEntity>>

    @Query("SELECT * FROM favorite_verses WHERE book_id = :bookId AND chapter = :chapter")
    fun observeChapterMarks(bookId: Int, chapter: Int): Flow<List<FavoriteVerseEntity>>

    @Query("SELECT * FROM favorite_verses WHERE reference_key = :refKey LIMIT 1")
    suspend fun getVerseMark(refKey: String): FavoriteVerseEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertVerseMark(entity: FavoriteVerseEntity)

    @Query("DELETE FROM favorite_verses WHERE reference_key = :refKey")
    suspend fun deleteVerseMark(refKey: String)

    // Notes
    @Query("SELECT * FROM verse_notes ORDER BY updated_at DESC")
    fun observeAllNotes(): Flow<List<VerseNoteEntity>>

    @Query("SELECT * FROM verse_notes WHERE book_id = :bookId AND chapter = :chapter")
    fun observeChapterNotes(bookId: Int, chapter: Int): Flow<List<VerseNoteEntity>>

    @Query("SELECT * FROM verse_notes WHERE reference_key = :refKey LIMIT 1")
    suspend fun getNoteByRef(refKey: String): VerseNoteEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertNote(note: VerseNoteEntity)

    @Query("DELETE FROM verse_notes WHERE reference_key = :refKey")
    suspend fun deleteNoteByRef(refKey: String)

    // Bookmarks
    @Query("SELECT * FROM bookmarks ORDER BY created_at DESC")
    fun observeBookmarks(): Flow<List<BookmarkEntity>>

    @Query("SELECT * FROM bookmarks WHERE reference_key = :refKey LIMIT 1")
    suspend fun getBookmarkByRef(refKey: String): BookmarkEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertBookmark(bookmark: BookmarkEntity)

    @Query("DELETE FROM bookmarks WHERE reference_key = :refKey")
    suspend fun deleteBookmark(refKey: String)

    // Reading History
    @Query("SELECT * FROM reading_history ORDER BY read_at DESC LIMIT 40")
    fun observeHistory(): Flow<List<ReadingHistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHistory(entry: ReadingHistoryEntity)

    @Query("DELETE FROM reading_history WHERE book_id = :bookId AND chapter = :chapter AND version_code = :versionCode")
    suspend fun deleteDuplicateHistory(bookId: Int, chapter: Int, versionCode: String)

    @Query("DELETE FROM reading_history")
    suspend fun clearHistory()

    // Reading Plans
    @Query("SELECT * FROM reading_plans ORDER BY display_order ASC")
    fun observePlans(): Flow<List<ReadingPlanEntity>>

    @Query("SELECT * FROM reading_plan_days WHERE plan_id = :planId ORDER BY day_number ASC")
    fun observePlanDays(planId: String): Flow<List<ReadingPlanDayEntity>>

    @Query("SELECT * FROM reading_plan_days ORDER BY plan_id ASC, day_number ASC")
    fun observeAllPlanDays(): Flow<List<ReadingPlanDayEntity>>

    @Query("UPDATE reading_plan_days SET is_completed = :completed, completed_at = :completedAt WHERE id = :dayId")
    suspend fun setPlanDayCompleted(dayId: Long, completed: Boolean, completedAt: Long?)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlans(plans: List<ReadingPlanEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlanDays(days: List<ReadingPlanDayEntity>)

    @Query("SELECT COUNT(*) FROM reading_plans")
    suspend fun getPlanCountSync(): Int

    // Devotions
    @Query("SELECT * FROM devotions ORDER BY id ASC")
    fun observeDevotions(): Flow<List<DevotionEntity>>

    @Query("UPDATE devotions SET is_read = :isRead WHERE id = :devotionId")
    suspend fun setDevotionRead(devotionId: Int, isRead: Boolean)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDevotions(devotions: List<DevotionEntity>)

    @Query("SELECT COUNT(*) FROM devotions")
    suspend fun getDevotionCountSync(): Int

    // Prayers
    @Query("SELECT * FROM prayers ORDER BY is_favorite DESC, is_custom DESC, id ASC")
    fun observePrayers(): Flow<List<PrayerEntity>>

    @Query("UPDATE prayers SET is_favorite = :isFavorite WHERE id = :prayerId")
    suspend fun setPrayerFavorite(prayerId: Long, isFavorite: Boolean)

    @Query("UPDATE prayers SET amen_count = amen_count + 1 WHERE id = :prayerId")
    suspend fun incrementPrayerAmen(prayerId: Long)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPrayer(prayer: PrayerEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPrayers(prayers: List<PrayerEntity>)

    @Query("DELETE FROM prayers WHERE id = :prayerId")
    suspend fun deletePrayer(prayerId: Long)

    @Query("SELECT COUNT(*) FROM prayers")
    suspend fun getPrayerCountSync(): Int
}
