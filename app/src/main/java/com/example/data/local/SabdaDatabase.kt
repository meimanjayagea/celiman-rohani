package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.data.local.seed.BibleCatalogSeed
import com.example.data.local.seed.DevotionAndPlanSeed
import com.example.data.local.seed.NewTestamentSeed
import com.example.data.local.seed.OldTestamentSeed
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
        DevotionEntity::class
    ],
    version = 1,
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
        if (activity.getDevotionCountSync() == 0) {
            activity.insertDevotions(DevotionAndPlanSeed.devotions)
        }
    }

    companion object {
        @Volatile
        private var INSTANCE: SabdaDatabase? = null

        private val seedScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

        fun getInstance(context: Context): SabdaDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    SabdaDatabase::class.java,
                    "sabda_offline_bible.db"
                )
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
