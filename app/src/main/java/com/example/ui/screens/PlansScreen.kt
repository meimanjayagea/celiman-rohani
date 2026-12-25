package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Palette
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.VolunteerActivism
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.DevotionEntity
import com.example.data.local.PrayerEntity
import com.example.data.local.ReadingPlanDayEntity
import com.example.data.local.ReadingPlanEntity
import com.example.ui.theme.LoraFontFamily

@Composable
fun PlansScreen(
    prayers: List<PrayerEntity>,
    plans: List<ReadingPlanEntity>,
    allPlanDays: List<ReadingPlanDayEntity>,
    devotions: List<DevotionEntity>,
    onTogglePrayerFavorite: (PrayerEntity) -> Unit,
    onSayAmen: (PrayerEntity) -> Unit,
    onListenPrayer: (PrayerEntity) -> Unit,
    onCopyPrayer: (PrayerEntity) -> Unit,
    onSharePrayerCard: (PrayerEntity) -> Unit,
    onAddCustomPrayer: (title: String, category: String, verseRef: String, body: String) -> Unit,
    onDeleteCustomPrayer: (Long) -> Unit,
    onToggleDayCompleted: (ReadingPlanDayEntity) -> Unit,
    onOpenPassage: (bookId: Int, chapter: Int) -> Unit,
    onOpenDevotion: (DevotionEntity) -> Unit,
    initialTab: Int = 0,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember(initialTab) { mutableIntStateOf(initialTab) }
    var selectedPrayerCategory by remember { mutableStateOf("Semua") }
    var selectedStoryTheme by remember { mutableStateOf("Semua") }
    var expandedPrayerId by remember { mutableStateOf<Long?>(1L) }
    var expandedPlanId by remember(plans) { mutableStateOf(plans.firstOrNull()?.id) }
    var showAddPrayerDialog by remember { mutableStateOf(false) }

    val daysByPlan = remember(allPlanDays) { allPlanDays.groupBy { it.planId } }

    val prayerCategories = remember(prayers) {
        listOf("Semua", "Favorit") + prayers.map { it.category }.distinct()
    }
    val filteredPrayers = remember(prayers, selectedPrayerCategory) {
        when (selectedPrayerCategory) {
            "Semua" -> prayers
            "Favorit" -> prayers.filter { it.isFavorite }
            else -> prayers.filter { it.category == selectedPrayerCategory }
        }
    }
    val storyThemes = remember(devotions) {
        listOf("Semua") + devotions.map { it.themeTag }.distinct()
    }
    val filteredStories = remember(devotions, selectedStoryTheme) {
        if (selectedStoryTheme == "Semua") devotions
        else devotions.filter { it.themeTag == selectedStoryTheme }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .widthIn(max = 680.dp)
            .testTag("plans_screen")
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 14.dp)) {
                Text(
                    text = when (selectedTab) {
                        0 -> "Kumpulan Doa"
                        1 -> "Kisah Alkitab"
                        else -> "Rencana Bacaan"
                    },
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = when (selectedTab) {
                        0 -> "${prayers.size} doa pilihan & pribadi siap dibacakan offline"
                        1 -> "${devotions.size} renungan mendalam dari kisah tokoh Alkitab"
                        else -> "Panduan membaca firman setiap hari"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 2.dp)
                )
                Spacer(Modifier.height(10.dp))
                TabRow(selectedTabIndex = selectedTab) {
                    Tab(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        text = { Text("Doa", maxLines = 1) },
                        modifier = Modifier.testTag("hub_tab_prayers")
                    )
                    Tab(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        text = { Text("Kisah", maxLines = 1) },
                        modifier = Modifier.testTag("hub_tab_stories")
                    )
                    Tab(
                        selected = selectedTab == 2,
                        onClick = { selectedTab = 2 },
                        text = { Text("Rencana", maxLines = 1) },
                        modifier = Modifier.testTag("hub_tab_plans")
                    )
                }
            }

            when (selectedTab) {
                0 -> {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(prayerCategories, key = { it }) { cat ->
                            FilterChip(
                                selected = selectedPrayerCategory == cat,
                                onClick = { selectedPrayerCategory = cat },
                                label = { Text(cat) },
                                modifier = Modifier.heightIn(min = 48.dp)
                            )
                        }
                    }

                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(filteredPrayers, key = { it.id }) { prayer ->
                            val expanded = expandedPrayerId == prayer.id
                            val glowBrush = Brush.linearGradient(
                                colors = listOf(
                                    MaterialTheme.colorScheme.primary.copy(alpha = if (expanded) 0.7f else 0.25f),
                                    MaterialTheme.colorScheme.secondary.copy(alpha = if (expanded) 0.55f else 0.12f)
                                )
                            )
                            Surface(
                                onClick = {
                                    expandedPrayerId = if (expanded) null else prayer.id
                                },
                                shape = RoundedCornerShape(20.dp),
                                color = MaterialTheme.colorScheme.surfaceContainerLow,
                                border = BorderStroke(if (expanded) 1.4.dp else 1.dp, glowBrush),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("prayer_card_${prayer.id}")
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Surface(
                                            color = if (prayer.isCustom) {
                                                MaterialTheme.colorScheme.tertiaryContainer
                                            } else MaterialTheme.colorScheme.primaryContainer,
                                            shape = RoundedCornerShape(999.dp)
                                        ) {
                                            Text(
                                                text = prayer.category.uppercase(),
                                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                color = if (prayer.isCustom) {
                                                    MaterialTheme.colorScheme.onTertiaryContainer
                                                } else MaterialTheme.colorScheme.onPrimaryContainer,
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                            )
                                        }
                                        if (prayer.verseRef.isNotBlank()) {
                                            Spacer(Modifier.width(8.dp))
                                            Text(
                                                text = prayer.verseRef,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.secondary
                                            )
                                        }
                                        Spacer(Modifier.weight(1f))
                                        IconButton(onClick = { onTogglePrayerFavorite(prayer) }) {
                                            Icon(
                                                imageVector = if (prayer.isFavorite) Icons.Rounded.Favorite
                                                else Icons.Outlined.FavoriteBorder,
                                                contentDescription = stringResource(R.string.action_favorite),
                                                tint = if (prayer.isFavorite) MaterialTheme.colorScheme.primary
                                                else MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }

                                    Text(
                                        text = prayer.title,
                                        style = MaterialTheme.typography.titleLarge.copy(fontFamily = LoraFontFamily),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Spacer(Modifier.height(6.dp))
                                    Text(
                                        text = prayer.body,
                                        style = MaterialTheme.typography.bodyMedium.copy(
                                            fontStyle = if (expanded) FontStyle.Italic else FontStyle.Normal,
                                            lineHeight = 23.sp
                                        ),
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = if (expanded) Int.MAX_VALUE else 2,
                                        overflow = TextOverflow.Ellipsis
                                    )

                                    AnimatedVisibility(visible = expanded) {
                                        Column {
                                            Spacer(Modifier.height(12.dp))
                                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                                            Spacer(Modifier.height(10.dp))
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.SpaceBetween
                                            ) {
                                                Surface(
                                                    onClick = { onSayAmen(prayer) },
                                                    shape = RoundedCornerShape(999.dp),
                                                    color = MaterialTheme.colorScheme.primary,
                                                    modifier = Modifier
                                                        .heightIn(min = 48.dp)
                                                        .testTag("prayer_amen_${prayer.id}")
                                                ) {
                                                    Row(
                                                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                                                        verticalAlignment = Alignment.CenterVertically,
                                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                                    ) {
                                                        Icon(
                                                            imageVector = Icons.Rounded.VolunteerActivism,
                                                            contentDescription = null,
                                                            tint = MaterialTheme.colorScheme.onPrimary,
                                                            modifier = Modifier.size(18.dp)
                                                        )
                                                        Text(
                                                            text = if (prayer.amenCount > 0) "Amin (${prayer.amenCount})" else "Amin",
                                                            style = MaterialTheme.typography.labelLarge,
                                                            color = MaterialTheme.colorScheme.onPrimary
                                                        )
                                                    }
                                                }
                                                Row {
                                                    IconButton(onClick = { onListenPrayer(prayer) }) {
                                                        Icon(
                                                            Icons.AutoMirrored.Rounded.VolumeUp,
                                                            contentDescription = stringResource(R.string.action_listen),
                                                            tint = MaterialTheme.colorScheme.primary
                                                        )
                                                    }
                                                    IconButton(onClick = { onCopyPrayer(prayer) }) {
                                                        Icon(
                                                            Icons.Outlined.ContentCopy,
                                                            contentDescription = stringResource(R.string.action_copy),
                                                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                                                        )
                                                    }
                                                    IconButton(onClick = { onSharePrayerCard(prayer) }) {
                                                        Icon(
                                                            Icons.Outlined.Palette,
                                                            contentDescription = stringResource(R.string.action_share_card),
                                                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                                                        )
                                                    }
                                                    if (prayer.isCustom) {
                                                        IconButton(onClick = { onDeleteCustomPrayer(prayer.id) }) {
                                                            Icon(
                                                                Icons.Outlined.DeleteOutline,
                                                                contentDescription = stringResource(R.string.action_delete),
                                                                tint = MaterialTheme.colorScheme.error
                                                            )
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        item { Spacer(Modifier.height(100.dp)) }
                    }
                }

                1 -> {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(storyThemes, key = { it }) { theme ->
                            FilterChip(
                                selected = selectedStoryTheme == theme,
                                onClick = { selectedStoryTheme = theme },
                                label = { Text(theme) },
                                modifier = Modifier.heightIn(min = 48.dp)
                            )
                        }
                    }

                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(filteredStories, key = { it.id }) { story ->
                            Surface(
                                onClick = { onOpenDevotion(story) },
                                shape = RoundedCornerShape(20.dp),
                                color = MaterialTheme.colorScheme.surfaceContainerLow,
                                border = BorderStroke(
                                    1.dp,
                                    Brush.linearGradient(
                                        listOf(
                                            MaterialTheme.colorScheme.primary.copy(alpha = 0.48f),
                                            MaterialTheme.colorScheme.tertiary.copy(alpha = 0.35f)
                                        )
                                    )
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("story_card_${story.id}")
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Surface(
                                            color = MaterialTheme.colorScheme.secondaryContainer,
                                            shape = RoundedCornerShape(999.dp)
                                        ) {
                                            Text(
                                                text = story.themeTag.uppercase(),
                                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                            )
                                        }
                                        if (story.referenceLabel.isNotBlank()) {
                                            Text(
                                                text = story.referenceLabel,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                        }
                                        Spacer(Modifier.weight(1f))
                                        Icon(
                                            imageVector = if (story.isRead) Icons.Rounded.CheckCircle
                                            else Icons.Outlined.AutoStories,
                                            contentDescription = null,
                                            tint = if (story.isRead) MaterialTheme.colorScheme.primary
                                            else MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                    Spacer(Modifier.height(8.dp))
                                    Text(
                                        text = story.title,
                                        style = MaterialTheme.typography.headlineSmall.copy(fontFamily = LoraFontFamily),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    if (story.storyCharacter.isNotBlank()) {
                                        Text(
                                            text = "Tokoh: ${story.storyCharacter}",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.tertiary,
                                            modifier = Modifier.padding(top = 2.dp)
                                        )
                                    }
                                    Spacer(Modifier.height(6.dp))
                                    if (story.moralLesson.isNotBlank()) {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clip(RoundedCornerShape(12.dp))
                                                .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f))
                                                .padding(horizontal = 12.dp, vertical = 8.dp)
                                        ) {
                                            Text(
                                                text = "“${story.moralLesson}”",
                                                style = MaterialTheme.typography.bodySmall.copy(
                                                    fontStyle = FontStyle.Italic,
                                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                                )
                                            )
                                        }
                                    } else {
                                        Text(
                                            text = story.reflectionBody,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                            }
                        }
                        item { Spacer(Modifier.height(92.dp)) }
                    }
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        items(plans, key = { it.id }) { plan ->
                            val days = daysByPlan[plan.id].orEmpty()
                            val done = days.count { it.isCompleted }
                            val total = days.size.coerceAtLeast(1)
                            val expanded = expandedPlanId == plan.id

                            Surface(
                                shape = RoundedCornerShape(20.dp),
                                color = MaterialTheme.colorScheme.surfaceContainerLow,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = plan.categoryTag.uppercase(),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.secondary
                                            )
                                            Text(
                                                text = plan.title,
                                                style = MaterialTheme.typography.titleLarge,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                        }
                                        IconButton(onClick = {
                                            expandedPlanId = if (expanded) null else plan.id
                                        }) {
                                            Icon(
                                                imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                                                contentDescription = if (expanded) "Tutup detail" else "Buka detail"
                                            )
                                        }
                                    }
                                    Text(
                                        text = plan.description,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Spacer(Modifier.height(10.dp))
                                    LinearProgressIndicator(
                                        progress = { done.toFloat() / total.toFloat() },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(7.dp)
                                            .clip(RoundedCornerShape(999.dp)),
                                        color = MaterialTheme.colorScheme.primary,
                                        trackColor = MaterialTheme.colorScheme.surfaceContainerHigh
                                    )
                                    Spacer(Modifier.height(6.dp))
                                    Text(
                                        text = stringResource(R.string.plans_progress, done, total),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )

                                    AnimatedVisibility(visible = expanded) {
                                        Column(modifier = Modifier.padding(top = 12.dp)) {
                                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                                            Spacer(Modifier.height(8.dp))
                                            days.forEach { day ->
                                                Row(
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .padding(vertical = 4.dp),
                                                    verticalAlignment = Alignment.CenterVertically
                                                ) {
                                                    IconButton(onClick = { onToggleDayCompleted(day) }) {
                                                        Icon(
                                                            imageVector = if (day.isCompleted) Icons.Rounded.CheckCircle
                                                            else Icons.Rounded.RadioButtonUnchecked,
                                                            contentDescription = stringResource(R.string.plans_mark_done),
                                                            tint = if (day.isCompleted) MaterialTheme.colorScheme.primary
                                                            else MaterialTheme.colorScheme.onSurfaceVariant
                                                        )
                                                    }
                                                    Surface(
                                                        onClick = { onOpenPassage(day.bookId, day.chapter) },
                                                        shape = RoundedCornerShape(12.dp),
                                                        color = MaterialTheme.colorScheme.surfaceContainer,
                                                        modifier = Modifier.weight(1f)
                                                    ) {
                                                        Column(
                                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                                                        ) {
                                                            Text(
                                                                text = "Hari ${day.dayNumber} • ${day.summaryText}",
                                                                style = MaterialTheme.typography.labelMedium,
                                                                color = MaterialTheme.colorScheme.primary
                                                            )
                                                            Text(
                                                                text = day.title,
                                                                style = MaterialTheme.typography.bodyMedium,
                                                                color = MaterialTheme.colorScheme.onSurface
                                                            )
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        item { Spacer(Modifier.height(92.dp)) }
                    }
                }
            }
        }

        if (selectedTab == 0) {
            FloatingActionButton(
                onClick = { showAddPrayerDialog = true },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(end = 20.dp, bottom = 20.dp)
                    .testTag("add_prayer_fab")
            ) {
                Icon(Icons.Rounded.Add, contentDescription = "Tulis doa pribadi")
            }
        }
    }

    if (showAddPrayerDialog) {
        AddPrayerDialog(
            onSave = { title, cat, ref, body ->
                onAddCustomPrayer(title, cat, ref, body)
                showAddPrayerDialog = false
            },
            onDismiss = { showAddPrayerDialog = false }
        )
    }
}

@Composable
private fun AddPrayerDialog(
    onSave: (title: String, category: String, verseRef: String, body: String) -> Unit,
    onDismiss: () -> Unit
) {
    var title by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Pribadi") }
    var verseRef by remember { mutableStateOf("") }
    var body by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Tulis Doa Pribadi", style = MaterialTheme.typography.titleLarge) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Judul Doa") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = category,
                        onValueChange = { category = it },
                        label = { Text("Kategori") },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = verseRef,
                        onValueChange = { verseRef = it },
                        label = { Text("Ayat (opsional)") },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                }
                OutlinedTextField(
                    value = body,
                    onValueChange = { body = it },
                    label = { Text("Isi Doa") },
                    minLines = 3,
                    maxLines = 6,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onSave(title, category, verseRef, body) },
                enabled = title.isNotBlank() && body.isNotBlank()
            ) {
                Text(stringResource(R.string.action_save))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.action_cancel))
            }
        }
    )
}
