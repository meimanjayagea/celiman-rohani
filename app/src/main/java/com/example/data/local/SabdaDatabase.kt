package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.data.local.seed.BibleCatalogSeed
import com.example.data.local.seed.DevotionAndPlanSeed
import com.example.data.local.seed.NewTestamentSeed
import com.example.data.local.seed.OldTestamentSeed
import com.example.data.local.seed.PrayerAndStorySeed
import com.example.data.local.seed.RegionalLanguagesSeed
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

@Database(
    entities = [
        BibleVersionEntity::class,
        BibleBookEntity::class,
        BibleVerseEntity::class,
        FavoriteVerseEntity::class,
        VerseNoteEntity::class,
        BookmarkEntity::class,
        ReadingHistoryEntity::class,
        ReadingPlanEntity::class,
        ReadingPlanDayEntity::class,
        DevotionEntity::class,
        PrayerEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class SabdaDatabase : RoomDatabase() {
    abstract fun bibleDao(): BibleDao
    abstract fun userActivityDao(): UserActivityDao

    suspend fun ensureSeeded() {
        val bible = bibleDao()
        val activity = userActivityDao()

        val hadFewerVersions = bible.getVersionCountSync() < BibleCatalogSeed.versions.size
        if (hadFewerVersions) {
            bible.insertVersions(BibleCatalogSeed.versions)
            bible.insertBooks(BibleCatalogSeed.books)
        }
        if (bible.getTotalVerseCountSync() == 0) {
            bible.insertVerses(OldTestamentSeed.allVerses())
            bible.insertVerses(NewTestamentSeed.allVerses())
            bible.insertVerses(RegionalLanguagesSeed.allVerses())
        } else if (hadFewerVersions) {
            bible.insertVerses(RegionalLanguagesSeed.allVerses())
        }
        if (activity.getPlanCountSync() == 0) {
            activity.insertPlans(DevotionAndPlanSeed.plans)
            activity.insertPlanDays(DevotionAndPlanSeed.planDays)
        }
        if (activity.getDevotionCountSync() < PrayerAndStorySeed.storyDevotions.size) {
            activity.insertDevotions(PrayerAndStorySeed.storyDevotions)
        }
        if (activity.getPrayerCountSync() == 0) {
            activity.insertPrayers(PrayerAndStorySeed.prayers)
        }
    }

    companion object {
        @Volatile
        private var INSTANCE: SabdaDatabase? = null

        private val seedScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "ALTER TABLE devotions ADD COLUMN story_character TEXT NOT NULL DEFAULT ''"
                )
                db.execSQL(
                    "ALTER TABLE devotions ADD COLUMN reference_label TEXT NOT NULL DEFAULT ''"
                )
                db.execSQL(
                    "ALTER TABLE devotions ADD COLUMN moral_lesson TEXT NOT NULL DEFAULT ''"
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS prayers (
                        id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        title TEXT NOT NULL,
                        category TEXT NOT NULL,
                        verse_ref TEXT NOT NULL,
                        body TEXT NOT NULL,
                        is_favorite INTEGER NOT NULL DEFAULT 0,
                        is_custom INTEGER NOT NULL DEFAULT 0,
                        amen_count INTEGER NOT NULL DEFAULT 0,
                        created_at INTEGER NOT NULL DEFAULT 0
                    )
                    """.trimIndent()
                )
            }
        }

        fun getInstance(context: Context): SabdaDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    SabdaDatabase::class.java,
                    "sabda_offline_bible.db"
                )
                    .addMigrations(MIGRATION_1_2)
                    .addCallback(object : Callback() {
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)
                            seedScope.launch {
                                INSTANCE?.ensureSeeded()
                            }
                        }
                    })
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
