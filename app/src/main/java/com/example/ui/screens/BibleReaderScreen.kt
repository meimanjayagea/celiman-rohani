package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FormatSize
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import kotlinx.coroutines.delay
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.BaselineShift
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.audio.AudioPlaybackState
import com.example.data.local.BibleVerseEntity
import com.example.data.local.FavoriteVerseEntity
import com.example.data.local.HighlightColors
import com.example.data.local.VerseNoteEntity
import com.example.ui.components.ChapterLoadingSkeleton
import com.example.ui.components.SelectorPillButton
import com.example.ui.components.highlightBrushColor
import com.example.ui.theme.LoraFontFamily
import com.example.ui.theme.ThemeMode

@Composable
fun BibleReaderScreen(
    bookName: String,
    chapter: Int,
    versionCode: String,
    versionName: String,
    verses: List<BibleVerseEntity>,
    chapterMarks: Map<Int, FavoriteVerseEntity>,
    chapterNotes: Map<Int, VerseNoteEntity>,
    isChapterBookmarked: Boolean,
    fontSizeSp: Float,
    themeMode: ThemeMode,
    audioState: AudioPlaybackState,
    onOpenBookPicker: () -> Unit,
    onOpenVersionPicker: () -> Unit,
    onToggleChapterBookmark: () -> Unit,
    onToggleAudio: () -> Unit,
    onAdjustFontSize: (Float) -> Unit,
    onVerseTap: (BibleVerseEntity) -> Unit,
    onPrevChapter: () -> Unit,
    onNextChapter: () -> Unit,
    onSwitchToTb: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showFontMenu by remember { mutableStateOf(false) }
    var showShimmer by remember { mutableStateOf(false) }

    LaunchedEffect(bookName, chapter, versionCode) {
        showShimmer = true
        delay(220)
        showShimmer = false
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .widthIn(max = 720.dp)
            .testTag("bible_reader_screen")
    ) {
        // Reader top toolbar
        Surface(
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 1.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SelectorPillButton(
                    label = "$bookName $chapter",
                    onClick = onOpenBookPicker,
                    testTag = "reader_book_picker_button",
                    modifier = Modifier.weight(1f, fill = false)
                )
                SelectorPillButton(
                    label = versionCode,
                    onClick = onOpenVersionPicker,
                    testTag = "reader_version_picker_button"
                )
                Spacer(Modifier.weight(1f))
                IconButton(
                    onClick = onToggleAudio,
                    modifier = Modifier.testTag("reader_audio_button")
                ) {
                    Icon(
                        imageVector = if (audioState.isPlaying) Icons.Rounded.Stop
                        else Icons.AutoMirrored.Rounded.VolumeUp,
                        contentDescription = stringResource(R.string.reader_audio_chapter),
                        tint = if (audioState.isPlaying) MaterialTheme.colorScheme.tertiary
                        else MaterialTheme.colorScheme.onSurface
                    )
                }
                IconButton(
                    onClick = onToggleChapterBookmark,
                    modifier = Modifier.testTag("reader_bookmark_button")
                ) {
                    Icon(
                        imageVector = if (isChapterBookmarked) Icons.Rounded.Bookmark
                        else Icons.Outlined.BookmarkBorder,
                        contentDescription = stringResource(R.string.action_bookmark),
                        tint = if (isChapterBookmarked) MaterialTheme.colorScheme.secondary
                        else MaterialTheme.colorScheme.onSurface
                    )
                }
                Box {
                    IconButton(
                        onClick = { showFontMenu = true },
                        modifier = Modifier.testTag("reader_font_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.FormatSize,
                            contentDescription = stringResource(R.string.reader_font_size),
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    DropdownMenu(
                        expanded = showFontMenu,
                        onDismissRequest = { showFontMenu = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("Perbesar Huruf (A+)") },
                            onClick = {
                                onAdjustFontSize(2f)
                                showFontMenu = false
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Perkecil Huruf (A−)") },
                            onClick = {
                                onAdjustFontSize(-2f)
                                showFontMenu = false
                            }
                        )
                    }
                }
            }
        }
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

        if (showShimmer) {
            ChapterLoadingSkeleton()
        } else if (verses.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.MenuBook,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(48.dp)
                    )
                    Text(
                        text = "$bookName $chapter ($versionCode)",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "Pasal ini belum tersedia di paket offline $versionCode. Anda dapat membuka pasal bertanda titik hijau di pemilih kitab atau beralih ke versi TB.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedButton(
                            onClick = onOpenBookPicker,
                            modifier = Modifier.heightIn(min = 48.dp)
                        ) {
                            Text("Pilih Pasal Siap")
                        }
                        if (versionCode != "TB") {
                            Button(
                                onClick = onSwitchToTb,
                                modifier = Modifier.heightIn(min = 48.dp)
                            ) {
                                Text("Buka TB")
                            }
                        }
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 22.dp, vertical = 20.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Chapter title header
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = versionName.uppercase(),
                            style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.2.sp),
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = "$bookName $chapter",
                            style = MaterialTheme.typography.displayMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(6.dp))
                        Box(
                            modifier = Modifier
                                .width(40.dp)
                                .height(2.dp)
                                .background(MaterialTheme.colorScheme.secondary.copy(alpha = 0.55f))
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = "Ketuk ayat untuk favorit, catatan, sorotan, bandingkan 8 versi, atau kartu berbagi.",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                // Verses list
                items(verses, key = { "${it.versionCode}_${it.bookId}_${it.chapter}_${it.verse}" }) { verse ->
                    val mark = chapterMarks[verse.verse]
                    val note = chapterNotes[verse.verse]
                    val isAudioActive = audioState.isPlaying &&
                        audioState.activeVerseNumber == verse.verse &&
                        audioState.activeTitle.startsWith("$bookName $chapter")
                    val bgColor = when {
                        isAudioActive -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f)
                        mark != null && mark.highlightColor != HighlightColors.NONE ->
                            highlightBrushColor(mark.highlightColor, themeMode)
                        else -> MaterialTheme.colorScheme.surface
                    }
                    val hasIndicators = (mark?.isFavorite == true) || (note != null)

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(bgColor)
                            .clickable { onVerseTap(verse) }
                            .padding(horizontal = 10.dp, vertical = 8.dp)
                            .testTag("verse_row_${verse.verse}")
                    ) {
                        Text(
                            text = buildAnnotatedString {
                                withStyle(
                                    SpanStyle(
                                        fontSize = (fontSizeSp * 0.68f).sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.secondary,
                                        baselineShift = BaselineShift.Superscript
                                    )
                                ) {
                                    append("${verse.verse} ")
                                }
                                append(verse.text)
                            },
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontFamily = LoraFontFamily,
                                fontSize = fontSizeSp.sp,
                                lineHeight = (fontSizeSp * 1.62f).sp
                            ),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (hasIndicators) {
                            Spacer(Modifier.height(4.dp))
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                if (mark?.isFavorite == true) {
                                    Icon(
                                        imageVector = Icons.Rounded.Favorite,
                                        contentDescription = "Favorit",
                                        tint = MaterialTheme.colorScheme.tertiary,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                                if (note != null) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Outlined.EditNote,
                                            contentDescription = "Catatan",
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(15.dp)
                                        )
                                        Text(
                                            text = note.noteText,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 1
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Chapter Navigation Footer
                item {
                    Spacer(Modifier.height(16.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Surface(
                            onClick = onPrevChapter,
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 50.dp)
                                .testTag("reader_prev_chapter")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp),
                                    tint = MaterialTheme.colorScheme.onSurface
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = "Sebelumnya",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                        Surface(
                            onClick = onNextChapter,
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 50.dp)
                                .testTag("reader_next_chapter")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = "Berikutnya",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onPrimary
                                )
                                Spacer(Modifier.width(6.dp))
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp),
                                    tint = MaterialTheme.colorScheme.onPrimary
                                )
                            }
                        }
                    }
                    Spacer(Modifier.height(92.dp))
                }
            }
        }
    }
}
