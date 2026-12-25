package com.example.data.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "bible_versions")
data class BibleVersionEntity(
    @PrimaryKey val code: String,
    val name: String,
    @ColumnInfo(name = "short_description") val shortDescription: String,
    @ColumnInfo(name = "language_tag") val languageTag: String,
    @ColumnInfo(name = "is_offline_ready") val isOfflineReady: Boolean = true,
    @ColumnInfo(name = "display_order") val displayOrder: Int = 0
)

@Entity(
    tableName = "bible_books",
    indices = [Index(value = ["book_key"], unique = true)]
)
data class BibleBookEntity(
    @PrimaryKey val id: Int,
    @ColumnInfo(name = "book_key") val key: String,
    @ColumnInfo(name = "name_id") val nameId: String,
    @ColumnInfo(name = "name_en") val nameEn: String,
    val abbreviation: String,
    val testament: String, // "PL" or "PB"
    @ColumnInfo(name = "total_chapters") val totalChapters: Int
)

@Entity(
    tableName = "bible_verses",
    foreignKeys = [
        ForeignKey(
            entity = BibleVersionEntity::class,
            parentColumns = ["code"],
            childColumns = ["version_code"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = BibleBookEntity::class,
            parentColumns = ["id"],
            childColumns = ["book_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["version_code", "book_id", "chapter", "verse"], unique = true),
        Index(value = ["book_id", "chapter", "verse"]),
        Index(value = ["version_code"]),
        Index(value = ["book_id"])
    ]
)
data class BibleVerseEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "version_code") val versionCode: String,
    @ColumnInfo(name = "book_id") val bookId: Int,
    val chapter: Int,
    val verse: Int,
    val text: String,
    @ColumnInfo(name = "topic_tags") val topicTags: String = ""
)

@Entity(tableName = "favorite_verses")
data class FavoriteVerseEntity(
    @PrimaryKey @ColumnInfo(name = "reference_key") val referenceKey: String,
    @ColumnInfo(name = "book_id") val bookId: Int,
    val chapter: Int,
    val verse: Int,
    @ColumnInfo(name = "version_code") val versionCode: String,
    @ColumnInfo(name = "snippet_text") val snippetText: String,
    @ColumnInfo(name = "is_favorite") val isFavorite: Boolean = true,
    @ColumnInfo(name = "highlight_color") val highlightColor: String = HighlightColors.NONE,
    @ColumnInfo(name = "created_at") val createdAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "verse_notes",
    indices = [Index(value = ["reference_key"], unique = true)]
)
data class VerseNoteEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "reference_key") val referenceKey: String,
    @ColumnInfo(name = "book_id") val bookId: Int,
    val chapter: Int,
    val verse: Int,
    @ColumnInfo(name = "version_code") val versionCode: String,
    @ColumnInfo(name = "note_text") val noteText: String,
    @ColumnInfo(name = "updated_at") val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey @ColumnInfo(name = "reference_key") val referenceKey: String,
    @ColumnInfo(name = "book_id") val bookId: Int,
    val chapter: Int,
    val verse: Int,
    @ColumnInfo(name = "version_code") val versionCode: String,
    val label: String,
    @ColumnInfo(name = "created_at") val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "reading_history")
data class ReadingHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "book_id") val bookId: Int,
    val chapter: Int,
    @ColumnInfo(name = "version_code") val versionCode: String,
    @ColumnInfo(name = "read_at") val readAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "reading_plans")
data class ReadingPlanEntity(
    @PrimaryKey val id: String,
    val title: String,
    val description: String,
    @ColumnInfo(name = "category_tag") val categoryTag: String,
    @ColumnInfo(name = "total_days") val totalDays: Int,
    @ColumnInfo(name = "display_order") val displayOrder: Int = 0
)

@Entity(
    tableName = "reading_plan_days",
    foreignKeys = [
        ForeignKey(
            entity = ReadingPlanEntity::class,
            parentColumns = ["id"],
            childColumns = ["plan_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["plan_id", "day_number"], unique = true)]
)
data class ReadingPlanDayEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "plan_id") val planId: String,
    @ColumnInfo(name = "day_number") val dayNumber: Int,
    val title: String,
    @ColumnInfo(name = "book_id") val bookId: Int,
    val chapter: Int,
    @ColumnInfo(name = "verse_start") val verseStart: Int,
    @ColumnInfo(name = "verse_end") val verseEnd: Int,
    @ColumnInfo(name = "summary_text") val summaryText: String,
    @ColumnInfo(name = "is_completed") val isCompleted: Boolean = false,
    @ColumnInfo(name = "completed_at") val completedAt: Long? = null
)

@Entity(tableName = "devotions")
data class DevotionEntity(
    @PrimaryKey val id: Int,
    val title: String,
    @ColumnInfo(name = "theme_tag") val themeTag: String,
    @ColumnInfo(name = "story_character") val storyCharacter: String = "",
    @ColumnInfo(name = "reference_label") val referenceLabel: String = "",
    @ColumnInfo(name = "moral_lesson") val moralLesson: String = "",
    @ColumnInfo(name = "book_id") val bookId: Int,
    val chapter: Int,
    @ColumnInfo(name = "verse_start") val verseStart: Int,
    @ColumnInfo(name = "verse_end") val verseEnd: Int,
    @ColumnInfo(name = "reflection_body") val reflectionBody: String,
    val prayer: String,
    @ColumnInfo(name = "is_read") val isRead: Boolean = false
)

@Entity(tableName = "prayers")
data class PrayerEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val category: String,
    @ColumnInfo(name = "verse_ref") val verseRef: String,
    val body: String,
    @ColumnInfo(name = "is_favorite") val isFavorite: Boolean = false,
    @ColumnInfo(name = "is_custom") val isCustom: Boolean = false,
    @ColumnInfo(name = "amen_count") val amenCount: Int = 0,
    @ColumnInfo(name = "created_at") val createdAt: Long = System.currentTimeMillis()
)

object HighlightColors {
    const val NONE = "NONE"
    const val GOLD = "GOLD"
    const val SAGE = "SAGE"
    const val ROSE = "ROSE"
    const val SKY = "SKY"
}

data class VerseSearchResult(
    val id: Long,
    @ColumnInfo(name = "version_code") val versionCode: String,
    @ColumnInfo(name = "book_id") val bookId: Int,
    @ColumnInfo(name = "book_name_id") val bookNameId: String,
    @ColumnInfo(name = "book_name_en") val bookNameEn: String,
    val chapter: Int,
    val verse: Int,
    val text: String,
    @ColumnInfo(name = "topic_tags") val topicTags: String
)

data class AvailableChapterRow(
    @ColumnInfo(name = "book_id") val bookId: Int,
    val chapter: Int,
    @ColumnInfo(name = "verse_count") val verseCount: Int
)

fun makeReferenceKey(bookId: Int, chapter: Int, verse: Int): String =
    "$bookId:$chapter:$verse"
