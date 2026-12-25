package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.share.ShareCardStyle
import com.example.share.VerseCardExporter
import com.example.ui.ShareCardPayload
import com.example.ui.theme.LoraFontFamily

@Composable
fun ShareCardScreen(
    payload: ShareCardPayload,
    onBack: () -> Unit,
    onFeedback: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }

    val context = LocalContext.current
    var selectedStyle by remember { mutableStateOf(ShareCardStyle.DAWN) }
    val shareErrorMsg = stringResource(R.string.share_error)

    Column(
        modifier = modifier
            .fillMaxSize()
            .widthIn(max = 600.dp)
            .verticalScroll(rememberScrollState())
            .testTag("share_card_screen")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.testTag("share_back_button")) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = stringResource(R.string.action_back)
                )
            }
            Text(
                text = stringResource(R.string.share_title),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        // Live 3:4 Verse Card Preview
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 8.dp)
                .aspectRatio(3f / 4f)
                .clip(RoundedCornerShape(24.dp))
                .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(24.dp))
        ) {
            val drawableRes = selectedStyle.drawableRes
            if (drawableRes != null) {
                val previewPainter = if (LocalInspectionMode.current) painterResource(drawableRes) else null
                AsyncImage(
                    model = drawableRes,
                    contentDescription = stringResource(selectedStyle.labelRes),
                    placeholder = previewPainter,
                    error = previewPainter,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(selectedStyle.scrimColor))
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.linearGradient(
                                listOf(Color(0xFFFBF7EE), Color(0xFFEFE5D2), Color(0xFFE6D7BC))
                            )
                        )
                        .padding(18.dp)
                        .border(1.dp, Color(0x669E7234))
                )
            }

            val inkColor = if (selectedStyle.isDarkText) Color(0xFF1E2822) else Color(0xFFF8F4EC)
            val accentColor = if (selectedStyle.isDarkText) Color(0xFF8A622B) else Color(0xFFE2BE83)
            val mutedColor = if (selectedStyle.isDarkText) Color(0xFF4B473F) else Color(0xFFD5CEC2)

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 28.dp, vertical = 26.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "“",
                    fontFamily = LoraFontFamily,
                    fontSize = 46.sp,
                    color = accentColor,
                    lineHeight = 36.sp
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = payload.verseText,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontFamily = LoraFontFamily,
                        fontWeight = FontWeight.Normal,
                        fontSize = when {
                            payload.verseText.length > 220 -> 15.sp
                            payload.verseText.length > 130 -> 17.sp
                            else -> 20.sp
                        },
                        lineHeight = when {
                            payload.verseText.length > 220 -> 23.sp
                            payload.verseText.length > 130 -> 26.sp
                            else -> 30.sp
                        }
                    ),
                    color = inkColor,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(16.dp))
                Box(
                    modifier = Modifier
                        .width(34.dp)
                        .height(1.5.dp)
                        .background(accentColor)
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    text = "${payload.reference} • ${payload.versionCode}".uppercase(),
                    style = MaterialTheme.typography.labelMedium.copy(letterSpacing = 1.sp),
                    color = mutedColor,
                    textAlign = TextAlign.Center
                )
            }

            Text(
                text = "SABDA • ALKITAB DIGITAL",
                style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.6.sp),
                color = accentColor,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 18.dp)
            )
        }

        // Background picker
        Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)) {
            Text(
                text = stringResource(R.string.share_background),
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(Modifier.height(10.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                ShareCardStyle.entries.forEach { style ->
                    val isSelected = selectedStyle == style
                    Column(
                        modifier = Modifier
                            .width(76.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .clickable { selectedStyle = style }
                            .testTag("share_bg_${style.id}"),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(0.9f)
                                .clip(RoundedCornerShape(14.dp))
                                .border(
                                    width = if (isSelected) 2.5.dp else 1.dp,
                                    color = if (isSelected) MaterialTheme.colorScheme.primary
                                    else MaterialTheme.colorScheme.outlineVariant,
                                    shape = RoundedCornerShape(14.dp)
                                )
                        ) {
                            if (style.drawableRes != null) {
                                val p = if (LocalInspectionMode.current) painterResource(style.drawableRes) else null
                                AsyncImage(
                                    model = style.drawableRes,
                                    contentDescription = stringResource(style.labelRes),
                                    placeholder = p,
                                    error = p,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                            } else if (style == ShareCardStyle.NEON) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(
                                            Brush.linearGradient(
                                                listOf(Color(0xFF04070E), Color(0xFF0B2A4A))
                                            )
                                        )
                                )
                            } else {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(
                                            Brush.linearGradient(
                                                listOf(Color(0xFFFBF7EE), Color(0xFFE6D7BC))
                                            )
                                        )
                                )
                            }
                        }
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = stringResource(style.labelRes),
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isSelected) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1
                        )
                    }
                }
            }

            Spacer(Modifier.height(20.dp))
            Button(
                onClick = {
                    val ok = VerseCardExporter.renderAndShareCard(
                        context = context,
                        verseText = payload.verseText,
                        reference = payload.reference,
                        versionCode = payload.versionCode,
                        style = selectedStyle
                    )
                    if (!ok) onFeedback(shareErrorMsg)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 52.dp)
                    .testTag("share_send_image_button")
            ) {
                Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text(stringResource(R.string.share_send_image))
            }
            Spacer(Modifier.height(10.dp))
            OutlinedButton(
                onClick = {
                    VerseCardExporter.sharePlainText(
                        context = context,
                        verseText = payload.verseText,
                        reference = payload.reference,
                        versionCode = payload.versionCode
                    )
                },
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 50.dp)
                    .testTag("share_send_text_button")
            ) {
                Text(stringResource(R.string.action_share_text))
            }
            Spacer(Modifier.height(28.dp))
        }
    }
}
