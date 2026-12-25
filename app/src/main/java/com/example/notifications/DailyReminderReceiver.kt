package com.example.notifications

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.R
import com.example.data.local.SabdaDatabase
import com.example.data.preferences.SabdaPreferences
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.util.Calendar

class DailyReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        val pendingResult = goAsync()
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val db = SabdaDatabase.getInstance(context)
                db.ensureSeeded()
                val prefs = SabdaPreferences(context).prefsFlow.first()
                val devotions = db.userActivityDao().observeDevotions().first()
                val dayOfYear = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
                val todayDevotion = devotions.getOrNull(dayOfYear % devotions.size.coerceAtLeast(1))

                val title = todayDevotion?.title ?: context.getString(R.string.notif_morning_title)
                val verseText = if (todayDevotion != null) {
                    db.bibleDao().getVerseRangeSync(
                        prefs.selectedVersion,
                        todayDevotion.bookId,
                        todayDevotion.chapter,
                        todayDevotion.verseStart,
                        todayDevotion.verseStart
                    ).firstOrNull()?.text
                } else null

                val body = if (!verseText.isNullOrBlank()) {
                    "\"$verseText\""
                } else {
                    context.getString(R.string.notif_morning_body)
                }

                DailyReminderScheduler.postMorningNotification(context, title, body)
            } finally {
                pendingResult.finish()
            }
        }
    }
}

class BootReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        if (intent?.action != Intent.ACTION_BOOT_COMPLETED) return
        val pendingResult = goAsync()
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val prefs = SabdaPreferences(context).prefsFlow.first()
                if (prefs.reminderEnabled) {
                    DailyReminderScheduler.scheduleDailyReminder(
                        context,
                        prefs.reminderHour,
                        prefs.reminderMinute
                    )
                }
            } finally {
                pendingResult.finish()
            }
        }
    }
}
