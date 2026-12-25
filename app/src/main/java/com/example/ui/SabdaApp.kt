package com.example.ui

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.local.BibleVerseEntity
import com.example.data.local.HighlightColors
import com.example.data.local.makeReferenceKey
import com.example.share.VerseCardExporter
import com.example.ui.components.BookChapterPickerSheet
import com.example.ui.components.CompareVersionsSheet
import com.example.ui.components.MiniAudioPlayerBar
import com.example.ui.components.NoteEditorDialog
import com.example.ui.components.VerseActionSheet
import com.example.ui.components.VersionPickerSheet
import com.example.ui.screens.BibleReaderScreen
import com.example.ui.screens.DevotionDetailScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.PlansScreen
import com.example.ui.screens.SavedScreen
import com.example.ui.screens.SearchScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.ShareCardScreen
import com.example.ui.screens.SplashLoadingScreen
import com.example.ui.theme.SabdaTheme

private data class NavDestinationItem(
    val tab: MainTab,
    val labelRes: Int,
    val iconSelected: ImageVector,
    val iconUnselected: ImageVector,
    val testTag: String
)

private val mainDestinations = listOf(
    NavDestinationItem(MainTab.HOME, R.string.nav_home, Icons.Rounded.Home, Icons.Outlined.Home, "nav_home"),
    NavDestinationItem(MainTab.BIBLE, R.string.nav_bible, Icons.Rounded.MenuBook, Icons.Outlined.MenuBook, "nav_bible"),
    NavDestinationItem(MainTab.SEARCH, R.string.nav_search, Icons.Rounded.Search, Icons.Outlined.Search, "nav_search"),
    NavDestinationItem(MainTab.PLANS, R.string.nav_plans, Icons.Rounded.AutoStories, Icons.Outlined.AutoStories, "nav_plans"),
    NavDestinationItem(MainTab.SAVED, R.string.nav_saved, Icons.Rounded.Bookmark, Icons.Outlined.BookmarkBorder, "nav_saved")
)

private data class NoteDialogTarget(
    val bookId: Int,
    val bookName: String,
    val chapter: Int,
    val verse: Int,
    val versionCode: String,
    val initialText: String
)

@Composable
fun SabdaApp(viewModel: SabdaViewModel) {
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }

    val isDbReady by viewModel.isDbReady.collectAsStateWithLifecycle()
    val loadingProgress by viewModel.loadingProgress.collectAsStateWithLifecycle()
    val loadingMessage by viewModel.loadingMessage.collectAsStateWithLifecycle()
    val prefs by viewModel.userPrefs.collectAsStateWithLifecycle()
    val activeTab by viewModel.activeTab.collectAsStateWithLifecycle()
    val showSettings by viewModel.showSettings.collectAsStateWithLifecycle()
    val activeDevotion by viewModel.activeDevotion.collectAsStateWithLifecycle()
    val activeDevotionVerses by viewModel.activeDevotionVerses.collectAsStateWithLifecycle()
    val sharePayload by viewModel.sharePayload.collectAsStateWithLifecycle()
    val compareTarget by viewModel.compareTarget.collectAsStateWithLifecycle()
    val parallelVerses by viewModel.parallelVerses.collectAsStateWithLifecycle()

    val versions by viewModel.versions.collectAsStateWithLifecycle()
    val books by viewModel.books.collectAsStateWithLifecycle()
    val availableChapters by viewModel.availableChapters.collectAsStateWithLifecycle()
    val currentBookId by viewModel.selectedReaderBookId.collectAsStateWithLifecycle()
    val currentChapter by viewModel.selectedReaderChapter.collectAsStateWithLifecycle()
    val currentVerses by viewModel.currentVerses.collectAsStateWithLifecycle()
    val chapterMarks by viewModel.chapterMarks.collectAsStateWithLifecycle()
    val chapterNotes by viewModel.chapterNotes.collectAsStateWithLifecycle()

    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val searchFilter by viewModel.searchVersionFilter.collectAsStateWithLifecycle()
    val selectedTopic by viewModel.selectedTopic.collectAsStateWithLifecycle()
    val searchResults by viewModel.searchResults.collectAsStateWithLifecycle()

    val favorites by viewModel.favorites.collectAsStateWithLifecycle()
    val notes by viewModel.notes.collectAsStateWithLifecycle()
    val bookmarks by viewModel.bookmarks.collectAsStateWithLifecycle()
    val history by viewModel.history.collectAsStateWithLifecycle()
    val plans by viewModel.plans.collectAsStateWithLifecycle()
    val allPlanDays by viewModel.allPlanDays.collectAsStateWithLifecycle()
    val devotions by viewModel.devotions.collectAsStateWithLifecycle()
    val prayers by viewModel.prayers.collectAsStateWithLifecycle()
    val todayDevotion by viewModel.todayDevotion.collectAsStateWithLifecycle()
    val verseOfDay by viewModel.verseOfDay.collectAsStateWithLifecycle()
    val audioState by viewModel.audioState.collectAsStateWithLifecycle()
    val totalVerses by viewModel.totalVerseCount.collectAsStateWithLifecycle()
    val populatedBooks by viewModel.populatedBookCount.collectAsStateWithLifecycle()

    var showBookPicker by remember { mutableStateOf(false) }
    var showVersionPicker by remember { mutableStateOf(false) }
    var actionVerse by remember { mutableStateOf<BibleVerseEntity?>(null) }
    var noteDialogTarget by remember { mutableStateOf<NoteDialogTarget?>(null) }

    LaunchedEffect(Unit) {
        viewModel.snackbarEvents.collect { msg ->
            snackbarHostState.showSnackbar(msg)
        }
    }

    val currentBookName = remember(books, currentBookId) {
        books.find { it.id == currentBookId }?.nameId ?: "Mazmur"
    }
    val currentVersionName = remember(versions, prefs.selectedVersion) {
        versions.find { it.code == prefs.selectedVersion }?.name ?: prefs.selectedVersion
    }

    SabdaTheme(themeMode = prefs.themeMode) {
        Crossfade(
            targetState = isDbReady,
            animationSpec = tween(durationMillis = 650),
            label = "splash_to_home"
        ) { ready ->
            if (!ready) {
                SplashLoadingScreen(
                    loadingProgress = loadingProgress,
                    loadingMessage = loadingMessage
                )
            } else {
            val isOverlayOpen = sharePayload != null || showSettings || activeDevotion != null

            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val useNavRail = maxWidth >= 600.dp && !isOverlayOpen

                Scaffold(
                    contentWindowInsets = WindowInsets.safeDrawing,
                    snackbarHost = { SnackbarHost(snackbarHostState) },
                    bottomBar = {
                        Column {
                            MiniAudioPlayerBar(
                                audioState = audioState,
                                onPrev = { viewModel.skipPreviousAudio() },
                                onStop = { viewModel.stopAudio() },
                                onNext = { viewModel.skipNextAudio() }
                            )
                            if (!isOverlayOpen && !useNavRail) {
                                NavigationBar(
                                    windowInsets = WindowInsets.navigationBars,
                                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                                ) {
                                    mainDestinations.forEach { dest ->
                                        val selected = activeTab == dest.tab
                                        NavigationBarItem(
                                            selected = selected,
                                            onClick = { viewModel.selectTab(dest.tab) },
                                            icon = {
                                                Icon(
                                                    imageVector = if (selected) dest.iconSelected else dest.iconUnselected,
                                                    contentDescription = stringResource(dest.labelRes)
                                                )
                                            },
                                            label = { Text(stringResource(dest.labelRes), maxLines = 1) },
                                            modifier = Modifier.testTag(dest.testTag)
                                        )
                                    }
                                }
                            }
                        }
                    }
                ) { innerPadding ->
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        if (useNavRail) {
                            NavigationRail(
                                containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                                modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)
                            ) {
                                mainDestinations.forEach { dest ->
                                    val selected = activeTab == dest.tab
                                    NavigationRailItem(
                                        selected = selected,
                                        onClick = { viewModel.selectTab(dest.tab) },
                                        icon = {
                                            Icon(
                                                imageVector = if (selected) dest.iconSelected else dest.iconUnselected,
                                                contentDescription = stringResource(dest.labelRes)
                                            )
                                        },
                                        label = { Text(stringResource(dest.labelRes), maxLines = 1) }
                                    )
                                }
                            }
                        }

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxSize(),
                            contentAlignment = Alignment.TopCenter
                        ) {
                            when {
                                sharePayload != null -> {
                                    val payload = sharePayload!!
                                    ShareCardScreen(
                                        payload = payload,
                                        onBack = { viewModel.closeShareCard() },
                                        onFeedback = { viewModel.emitMessage(it) }
                                    )
                                }

                                showSettings -> {
                                    SettingsScreen(
                                        prefs = prefs,
                                        totalVerses = totalVerses,
                                        populatedBooks = populatedBooks,
                                        versionCount = versions.size,
                                        onBack = { viewModel.closeSettings() },
                                        onSetThemeMode = { viewModel.setThemeMode(it) },
                                        onSetFontSize = { viewModel.setFontSize(it) },
                                        onSetAudioRate = { viewModel.setAudioRate(it) },
                                        onOpenVersionPicker = { showVersionPicker = true },
                                        onUpdateReminder = { enabled, h, m ->
                                            viewModel.updateReminder(context, enabled, h, m)
                                        },
                                        onFeedback = { viewModel.emitMessage(it) }
                                    )
                                }

                                activeDevotion != null -> {
                                    val dev = activeDevotion!!
                                    val devBookName = viewModel.bookNameById(dev.bookId)
                                    val refLabel = if (dev.verseStart == dev.verseEnd) {
                                        "$devBookName ${dev.chapter}:${dev.verseStart}"
                                    } else {
                                        "$devBookName ${dev.chapter}:${dev.verseStart}-${dev.verseEnd}"
                                    }
                                    DevotionDetailScreen(
                                        devotion = dev,
                                        bookName = devBookName,
                                        verses = activeDevotionVerses,
                                        onBack = { viewModel.closeDevotion() },
                                        onToggleRead = { viewModel.markDevotionRead(dev.id, !dev.isRead) },
                                        onOpenPassage = { viewModel.navigateToPassage(dev.bookId, dev.chapter) },
                                        onListenDevotion = {
                                            viewModel.playSingleVerse(
                                                title = dev.title,
                                                versionCode = "TB",
                                                verseNumber = dev.verseStart,
                                                text = "${dev.title}. ${dev.reflectionBody}"
                                            )
                                        },
                                        onShareCard = {
                                            val first = activeDevotionVerses.firstOrNull()
                                            viewModel.openShareCard(
                                                ShareCardPayload(
                                                    verseText = first?.text ?: dev.reflectionBody.take(160),
                                                    reference = refLabel,
                                                    versionCode = first?.versionCode ?: prefs.selectedVersion
                                                )
                                            )
                                        }
                                    )
                                }

                                else -> when (activeTab) {
                                    MainTab.HOME -> {
                                        val vodFav = verseOfDay?.let { v ->
                                            val key = makeReferenceKey(v.bookId, v.chapter, v.verse)
                                            favorites.any { it.referenceKey == key }
                                        } ?: false
                                        val firstPlan = plans.firstOrNull()
                                        val firstPlanDays = firstPlan?.let { p ->
                                            allPlanDays.filter { it.planId == p.id }
                                        }.orEmpty()
                                        val lastReadBookName = viewModel.bookNameById(prefs.lastReadBookId)

                                        HomeScreen(
                                            themeMode = prefs.themeMode,
                                            selectedVersion = prefs.selectedVersion,
                                            lastReadLabel = "$lastReadBookName ${prefs.lastReadChapter}",
                                            verseOfDay = verseOfDay,
                                            isVerseOfDayFavorite = vodFav,
                                            todayDevotion = todayDevotion,
                                            featuredPrayers = prayers,
                                            firstPlan = firstPlan,
                                            firstPlanDays = firstPlanDays,
                                            onToggleTheme = { viewModel.cycleQuickTheme() },
                                            onOpenSettings = { viewModel.openSettings() },
                                            onOpenLastRead = {
                                                viewModel.navigateToPassage(prefs.lastReadBookId, prefs.lastReadChapter)
                                            },
                                            onOpenDevotion = { viewModel.openDevotion(it) },
                                            onOpenPrayers = { viewModel.selectTab(MainTab.PLANS) },
                                            onListenVerseOfDay = {
                                                verseOfDay?.let { v ->
                                                    viewModel.playSingleVerse(
                                                        "${v.bookName} ${v.chapter}:${v.verse}",
                                                        v.versionCode,
                                                        v.verse,
                                                        v.text
                                                    )
                                                }
                                            },
                                            onToggleFavoriteVerseOfDay = {
                                                verseOfDay?.let { v ->
                                                    viewModel.toggleFavoriteByTarget(
                                                        VerseRefTarget(v.bookId, v.bookName, v.chapter, v.verse, v.versionCode, v.text)
                                                    )
                                                }
                                            },
                                            onCompareVerseOfDay = {
                                                verseOfDay?.let { v ->
                                                    viewModel.openCompare(
                                                        VerseRefTarget(v.bookId, v.bookName, v.chapter, v.verse, v.versionCode, v.text)
                                                    )
                                                }
                                            },
                                            onShareVerseOfDayCard = {
                                                verseOfDay?.let { v ->
                                                    viewModel.openShareCard(
                                                        ShareCardPayload(
                                                            verseText = v.text,
                                                            reference = "${v.bookName} ${v.chapter}:${v.verse}",
                                                            versionCode = v.versionCode
                                                        )
                                                    )
                                                }
                                            },
                                            onSelectVersionAndRead = { code ->
                                                viewModel.navigateToPassage(19, 23, code)
                                            },
                                            onExploreTopic = { topic -> viewModel.exploreTopicFromHome(topic) },
                                            onOpenPlans = { viewModel.selectTab(MainTab.PLANS) }
                                        )
                                    }

                                    MainTab.BIBLE -> {
                                        BibleReaderScreen(
                                            bookName = currentBookName,
                                            chapter = currentChapter,
                                            versionCode = prefs.selectedVersion,
                                            versionName = currentVersionName,
                                            verses = currentVerses,
                                            chapterMarks = chapterMarks,
                                            chapterNotes = chapterNotes,
                                            isChapterBookmarked = viewModel.isCurrentChapterBookmarked(bookmarks),
                                            fontSizeSp = prefs.fontSizeSp,
                                            themeMode = prefs.themeMode,
                                            audioState = audioState,
                                            onOpenBookPicker = { showBookPicker = true },
                                            onOpenVersionPicker = { showVersionPicker = true },
                                            onToggleChapterBookmark = { viewModel.toggleChapterBookmark(currentBookName) },
                                            onToggleAudio = {
                                                if (audioState.isPlaying) viewModel.stopAudio()
                                                else viewModel.playCurrentChapter(currentBookName)
                                            },
                                            onAdjustFontSize = { delta -> viewModel.adjustFontSize(delta) },
                                            onVerseTap = { verse -> actionVerse = verse },
                                            onPrevChapter = { viewModel.goAdjacentChapter(-1) },
                                            onNextChapter = { viewModel.goAdjacentChapter(1) },
                                            onSwitchToTb = { viewModel.setSelectedVersion("TB") }
                                        )
                                    }

                                    MainTab.SEARCH -> {
                                        SearchScreen(
                                            query = searchQuery,
                                            versionFilter = searchFilter,
                                            selectedTopic = selectedTopic,
                                            results = searchResults,
                                            onQueryChange = { viewModel.updateSearchQuery(it) },
                                            onVersionFilterChange = { viewModel.updateSearchVersionFilter(it) },
                                            onTopicSelect = { viewModel.selectTopic(it) },
                                            onOpenResult = { result ->
                                                viewModel.navigateToPassage(result.bookId, result.chapter, result.versionCode)
                                            }
                                        )
                                    }

                                    MainTab.PLANS -> {
                                        PlansScreen(
                                            prayers = prayers,
                                            plans = plans,
                                            allPlanDays = allPlanDays,
                                            devotions = devotions,
                                            onTogglePrayerFavorite = { viewModel.togglePrayerFavorite(it) },
                                            onSayAmen = { viewModel.sayAmen(it) },
                                            onListenPrayer = { p ->
                                                viewModel.playSingleVerse(p.title, "TB", 1, "${p.title}. ${p.body}")
                                            },
                                            onCopyPrayer = { p ->
                                                viewModel.copyVerseText(context, p.body, p.title, p.category)
                                            },
                                            onSharePrayerCard = { p ->
                                                viewModel.openShareCard(
                                                    ShareCardPayload(
                                                        verseText = p.body,
                                                        reference = p.title,
                                                        versionCode = p.verseRef.ifBlank { p.category }
                                                    )
                                                )
                                            },
                                            onAddCustomPrayer = { title, cat, ref, body ->
                                                viewModel.addCustomPrayer(title, cat, ref, body)
                                            },
                                            onDeleteCustomPrayer = { viewModel.deleteCustomPrayer(it) },
                                            onToggleDayCompleted = { viewModel.togglePlanDayCompleted(it) },
                                            onOpenPassage = { bId, ch -> viewModel.navigateToPassage(bId, ch) },
                                            onOpenDevotion = { viewModel.openDevotion(it) }
                                        )
                                    }

                                    MainTab.SAVED -> {
                                        SavedScreen(
                                            favorites = favorites,
                                            notes = notes,
                                            bookmarks = bookmarks,
                                            history = history,
                                            bookNameLookup = { viewModel.bookNameById(it) },
                                            onOpenPassage = { bId, ch, ver -> viewModel.navigateToPassage(bId, ch, ver) },
                                            onShareFavorite = { fav, bName ->
                                                viewModel.openShareCard(
                                                    ShareCardPayload(
                                                        verseText = fav.snippetText,
                                                        reference = "$bName ${fav.chapter}:${fav.verse}",
                                                        versionCode = fav.versionCode
                                                    )
                                                )
                                            },
                                            onRemoveFavorite = { viewModel.removeFavorite(it) },
                                            onEditNote = { note, bName ->
                                                noteDialogTarget = NoteDialogTarget(
                                                    bookId = note.bookId,
                                                    bookName = bName,
                                                    chapter = note.chapter,
                                                    verse = note.verse,
                                                    versionCode = note.versionCode,
                                                    initialText = note.noteText
                                                )
                                            },
                                            onDeleteNote = { viewModel.deleteNote(it) },
                                            onDeleteBookmark = { viewModel.deleteBookmark(it) },
                                            onClearHistory = { viewModel.clearHistory() }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Modal Sheets & Dialogs
            if (showVersionPicker) {
                VersionPickerSheet(
                    versions = versions,
                    selectedVersionCode = prefs.selectedVersion,
                    onSelect = { viewModel.setSelectedVersion(it) },
                    onDismiss = { showVersionPicker = false }
                )
            }

            if (showBookPicker) {
                BookChapterPickerSheet(
                    books = books,
                    availableChapters = availableChapters,
                    selectedBookId = currentBookId,
                    selectedChapter = currentChapter,
                    onSelectChapter = { bId, ch -> viewModel.navigateToPassage(bId, ch) },
                    onDismiss = { showBookPicker = false }
                )
            }

            actionVerse?.let { verse ->
                val mark = chapterMarks[verse.verse]
                val existingNote = chapterNotes[verse.verse]?.noteText
                val refTitle = "$currentBookName ${verse.chapter}:${verse.verse}"
                VerseActionSheet(
                    verse = verse,
                    bookName = currentBookName,
                    isFavorite = mark?.isFavorite == true,
                    currentHighlight = mark?.highlightColor ?: HighlightColors.NONE,
                    existingNote = existingNote,
                    onToggleFavorite = { viewModel.toggleFavorite(verse, currentBookName) },
                    onSelectHighlight = { colorKey -> viewModel.setHighlight(verse, colorKey) },
                    onOpenNote = {
                        noteDialogTarget = NoteDialogTarget(
                            bookId = verse.bookId,
                            bookName = currentBookName,
                            chapter = verse.chapter,
                            verse = verse.verse,
                            versionCode = verse.versionCode,
                            initialText = existingNote.orEmpty()
                        )
                    },
                    onToggleBookmark = { viewModel.toggleVerseBookmark(verse, currentBookName) },
                    onCompare = {
                        viewModel.openCompare(
                            VerseRefTarget(verse.bookId, currentBookName, verse.chapter, verse.verse, verse.versionCode, verse.text)
                        )
                    },
                    onListen = {
                        viewModel.playSingleVerse(refTitle, verse.versionCode, verse.verse, verse.text)
                    },
                    onCopy = { viewModel.copyVerseText(context, verse.text, refTitle, verse.versionCode) },
                    onShareCard = {
                        viewModel.openShareCard(
                            ShareCardPayload(verse.text, refTitle, verse.versionCode)
                        )
                    },
                    onShareText = {
                        VerseCardExporter.sharePlainText(context, verse.text, refTitle, verse.versionCode)
                    },
                    onDismiss = { actionVerse = null }
                )
            }

            compareTarget?.let { target ->
                CompareVersionsSheet(
                    referenceTitle = "${target.bookName} ${target.chapter}:${target.verse}",
                    parallelVerses = parallelVerses,
                    versions = versions,
                    onUseVersion = { verCode -> viewModel.navigateToPassage(target.bookId, target.chapter, verCode) },
                    onDismiss = { viewModel.closeCompare() }
                )
            }

            noteDialogTarget?.let { target ->
                NoteEditorDialog(
                    referenceTitle = "${target.bookName} ${target.chapter}:${target.verse}",
                    initialNote = target.initialText,
                    onSave = { text ->
                        viewModel.saveNote(target.bookId, target.chapter, target.verse, target.versionCode, text)
                    },
                    onDismiss = { noteDialogTarget = null }
                )
            }
        }
        }
    }
}
