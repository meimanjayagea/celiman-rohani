package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface BibleDao {

    @Query("SELECT * FROM bible_versions ORDER BY display_order ASC")
    fun observeVersions(): Flow<List<BibleVersionEntity>>

    @Query("SELECT * FROM bible_versions ORDER BY display_order ASC")
    suspend fun getVersionsSync(): List<BibleVersionEntity>

    @Query("SELECT * FROM bible_books ORDER BY id ASC")
    fun observeBooks(): Flow<List<BibleBookEntity>>

    @Query("SELECT * FROM bible_books WHERE id = :bookId LIMIT 1")
    suspend fun getBookById(bookId: Int): BibleBookEntity?

    @Query(
        """
        SELECT * FROM bible_verses
        WHERE version_code = :versionCode
          AND book_id = :bookId
          AND chapter = :chapter
        ORDER BY verse ASC
        """
    )
    fun observeChapterVerses(
        versionCode: String,
        bookId: Int,
        chapter: Int
    ): Flow<List<BibleVerseEntity>>

    @Query(
        """
        SELECT * FROM bible_verses
        WHERE version_code = :versionCode
          AND book_id = :bookId
          AND chapter = :chapter
        ORDER BY verse ASC
        """
    )
    suspend fun getChapterVersesSync(
        versionCode: String,
        bookId: Int,
        chapter: Int
    ): List<BibleVerseEntity>

    @Query(
        """
        SELECT * FROM bible_verses
        WHERE book_id = :bookId
          AND chapter = :chapter
          AND verse = :verse
        ORDER BY CASE version_code
            WHEN 'TB' THEN 1
            WHEN 'TL' THEN 2
            WHEN 'BIS' THEN 3
            WHEN 'KJV' THEN 4
            WHEN 'NIAS' THEN 5
            WHEN 'JAWA' THEN 6
            WHEN 'SUNDA' THEN 7
            WHEN 'BATAK' THEN 8
            ELSE 9
        END
        """
    )
    fun observeParallelVerses(
        bookId: Int,
        chapter: Int,
        verse: Int
    ): Flow<List<BibleVerseEntity>>

    @Query(
        """
        SELECT * FROM bible_verses
        WHERE version_code = :versionCode
          AND book_id = :bookId
          AND chapter = :chapter
          AND verse BETWEEN :verseStart AND :verseEnd
        ORDER BY verse ASC
        """
    )
    suspend fun getVerseRangeSync(
        versionCode: String,
        bookId: Int,
        chapter: Int,
        verseStart: Int,
        verseEnd: Int
    ): List<BibleVerseEntity>

    @Query(
        """
        SELECT DISTINCT v.book_id, v.chapter, COUNT(*) AS verse_count
        FROM bible_verses v
        WHERE v.version_code = :versionCode
        GROUP BY v.book_id, v.chapter
        ORDER BY v.book_id ASC, v.chapter ASC
        """
    )
    fun observeAvailableChapters(versionCode: String): Flow<List<AvailableChapterRow>>

    @Query(
        """
        SELECT v.id, v.version_code, v.book_id,
               b.name_id AS book_name_id, b.name_en AS book_name_en,
               v.chapter, v.verse, v.text, v.topic_tags
        FROM bible_verses v
        INNER JOIN bible_books b ON b.id = v.book_id
        WHERE (:versionCode = 'ALL' OR v.version_code = :versionCode)
          AND (
              v.text LIKE '%' || :query || '%'
              OR v.topic_tags LIKE '%' || :query || '%'
              OR b.name_id LIKE '%' || :query || '%'
              OR b.name_en LIKE '%' || :query || '%'
              OR b.abbreviation LIKE '%' || :query || '%'
          )
        ORDER BY v.book_id ASC, v.chapter ASC, v.verse ASC, v.version_code ASC
        LIMIT 120
        """
    )
    fun searchVerses(query: String, versionCode: String): Flow<List<VerseSearchResult>>

    @Query(
        """
        SELECT v.id, v.version_code, v.book_id,
               b.name_id AS book_name_id, b.name_en AS book_name_en,
               v.chapter, v.verse, v.text, v.topic_tags
        FROM bible_verses v
        INNER JOIN bible_books b ON b.id = v.book_id
        WHERE v.version_code = :versionCode
          AND LOWER(v.topic_tags) LIKE '%' || LOWER(:topic) || '%'
        ORDER BY v.book_id ASC, v.chapter ASC, v.verse ASC
        LIMIT 80
        """
    )
    fun searchByTopic(topic: String, versionCode: String): Flow<List<VerseSearchResult>>

    @Query("SELECT COUNT(*) FROM bible_verses")
    fun observeTotalVerseCount(): Flow<Int>

    @Query("SELECT COUNT(DISTINCT book_id) FROM bible_verses")
    fun observePopulatedBookCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM bible_verses")
    suspend fun getTotalVerseCountSync(): Int

    @Query("SELECT COUNT(*) FROM bible_versions")
    suspend fun getVersionCountSync(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVersions(versions: List<BibleVersionEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBooks(books: List<BibleBookEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVerses(verses: List<BibleVerseEntity>)
}
