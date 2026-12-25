package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.ui.theme.LoraFontFamily
import kotlinx.coroutines.delay
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

private val ObsidianTop = Color(0xFF0A1426)
private val ObsidianMid = Color(0xFF070B14)
private val ObsidianDeep = Color(0xFF04070D)
private val NeonCyan = Color(0xFF00D4FF)
private val ElectricBlue = Color(0xFF4F8BFF)
private val IceWhite = Color(0xFFECF4FF)
private val SilverBlue = Color(0xFF94B2DB)

private val openingQuotes = listOf(
    "“TUHAN adalah gembalaku, takkan kekurangan aku.”" to "Mazmur 23:1",
    "“Kasih setia TUHAN selalu baru tiap pagi.”" to "Ratapan 3:22–23",
    "“Terang itu bercahaya di dalam kegelapan.”" to "Yohanes 1:5"
)

@Composable
fun SplashLoadingScreen(
    loadingProgress: Float,
    loadingMessage: String,
    modifier: Modifier = Modifier
) {
    var showContent by remember { mutableStateOf(false) }
    var quoteIndex by remember { mutableIntStateOf(0) }

    LaunchedEffect(Unit) {
        delay(120)
        showContent = true
    }

    LaunchedEffect(Unit) {
        while (true) {
            delay(1800)
            quoteIndex = (quoteIndex + 1) % openingQuotes.size
        }
    }

    val infinite = rememberInfiniteTransition(label = "splash_neon_ambient")
    val breathScale by infinite.animateFloat(
        initialValue = 0.92f,
        targetValue = 1.09f,
        animationSpec = infiniteRepeatable(
            animation = tween(2400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "breath_scale"
    )
    val ripplePhase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "ripple_phase"
    )
    val driftAngle by infinite.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(8500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "drift_angle"
    )

    val animatedProgress by animateFloatAsState(
        targetValue = loadingProgress.coerceIn(0.05f, 1f),
        animationSpec = tween(durationMillis = 480, easing = FastOutSlowInEasing),
        label = "progress_bar"
    )

    val emblemScale by animateFloatAsState(
        targetValue = if (showContent) 1f else 0.78f,
        animationSpec = spring(dampingRatio = 0.72f, stiffness = 220f),
        label = "emblem_pop"
    )
    val emblemAlpha by animateFloatAsState(
        targetValue = if (showContent) 1f else 0f,
        animationSpec = tween(550, easing = FastOutSlowInEasing),
        label = "emblem_alpha"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(ObsidianTop, ObsidianMid, ObsidianDeep)
                )
            )
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .testTag("splash_loading_screen")
    ) {
        // Ambient neon blue halo & drifting light particles
        Canvas(modifier = Modifier.fillMaxSize()) {
            val center = Offset(size.width / 2f, size.height * 0.42f)
            val maxHalo = size.minDimension * 0.62f * breathScale

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        NeonCyan.copy(alpha = 0.24f),
                        ElectricBlue.copy(alpha = 0.14f),
                        Color.Transparent
                    ),
                    center = center,
                    radius = maxHalo
                ),
                radius = maxHalo,
                center = center
            )

            // Expanding neon pulse rings
            for (i in 0..1) {
                val p = (ripplePhase + i * 0.5f) % 1f
                val ringRadius = size.minDimension * (0.19f + p * 0.26f)
                val ringAlpha = (1f - p) * 0.42f
                drawCircle(
                    color = if (i == 0) NeonCyan.copy(alpha = ringAlpha) else ElectricBlue.copy(alpha = ringAlpha),
                    radius = ringRadius,
                    center = center,
                    style = androidx.compose.ui.graphics.drawscope.Stroke(width = 2.0f)
                )
            }

            // Floating neon dust motes
            val moteCount = 10
            for (idx in 0 until moteCount) {
                val baseAngle = driftAngle * (if (idx % 2 == 0) 1f else -0.75f) + idx * 0.72f
                val dist = size.minDimension * (0.25f + (idx % 3) * 0.095f)
                val x = center.x + cos(baseAngle) * dist
                val y = center.y + sin(baseAngle * 1.1f) * (dist * 0.92f)
                val alpha = 0.22f + 0.30f * (0.5f + 0.5f * sin(driftAngle * 2f + idx))
                drawCircle(
                    color = if (idx % 2 == 0) NeonCyan.copy(alpha = alpha) else ElectricBlue.copy(alpha = alpha),
                    radius = if (idx % 3 == 0) 4.4f else 2.8f,
                    center = Offset(x, y)
                )
            }
        }

        // Center Brand Identity
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(bottom = 84.dp)
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            val previewPainter = if (LocalInspectionMode.current) {
                painterResource(R.drawable.ic_sabda_logo_1798199952950)
            } else null

            Box(
                modifier = Modifier
                    .size(126.dp)
                    .scale(emblemScale)
                    .alpha(emblemAlpha)
                    .clip(CircleShape)
                    .border(
                        width = 2.dp,
                        brush = Brush.linearGradient(listOf(NeonCyan, ElectricBlue)),
                        shape = CircleShape
                    )
                    .background(ObsidianTop)
                    .padding(10.dp),
                contentAlignment = Alignment.Center
            ) {
                AsyncImage(
                    model = R.drawable.ic_sabda_logo_1798199952950,
                    contentDescription = "Logo Sabda",
                    placeholder = previewPainter,
                    error = previewPainter,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(CircleShape)
                )
            }

            Spacer(Modifier.height(26.dp))

            AnimatedVisibility(
                visible = showContent,
                enter = fadeIn(tween(600, delayMillis = 120)) +
                    slideInVertically(tween(600, delayMillis = 120)) { it / 2 }
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "Sabda",
                        style = MaterialTheme.typography.displayLarge.copy(
                            fontFamily = LoraFontFamily,
                            fontSize = 46.sp,
                            fontWeight = FontWeight.Medium,
                            letterSpacing = 1.6.sp
                        ),
                        color = IceWhite
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = "FIRMAN • DOA • KISAH ALKITAB",
                        style = MaterialTheme.typography.labelSmall.copy(
                            letterSpacing = 2.3.sp,
                            fontWeight = FontWeight.SemiBold
                        ),
                        color = NeonCyan
                    )
                    Spacer(Modifier.height(14.dp))
                    Box(
                        modifier = Modifier
                            .width(44.dp)
                            .height(2.dp)
                            .background(Brush.horizontalGradient(listOf(ElectricBlue, NeonCyan)))
                    )
                    Spacer(Modifier.height(14.dp))
                    Text(
                        text = "TB • TL • BIS • KJV • Nias • Jawa • Sunda • Batak",
                        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.6.sp),
                        color = SilverBlue.copy(alpha = 0.9f),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        // Bottom Inspirational Quote + Glowing Neon Blue Progress Bar
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .widthIn(max = 420.dp)
                .padding(horizontal = 32.dp)
                .padding(bottom = 42.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AnimatedContent(
                targetState = openingQuotes[quoteIndex],
                transitionSpec = {
                    fadeIn(tween(500)) togetherWith fadeOut(tween(400))
                },
                label = "opening_quote"
            ) { (verse, ref) ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = verse,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontFamily = LoraFontFamily,
                            fontStyle = FontStyle.Italic,
                            lineHeight = 22.sp
                        ),
                        color = IceWhite.copy(alpha = 0.9f),
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "— $ref",
                        style = MaterialTheme.typography.labelSmall,
                        color = NeonCyan.copy(alpha = 0.9f)
                    )
                }
            }

            Spacer(Modifier.height(26.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth(0.76f)
                    .height(5.dp)
                    .clip(RoundedCornerShape(999.dp))
                    .background(Color(0xFF1A2942))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(animatedProgress)
                        .height(5.dp)
                        .clip(RoundedCornerShape(999.dp))
                        .background(
                            Brush.horizontalGradient(
                                listOf(ElectricBlue, NeonCyan, Color(0xFFBDF5FF))
                            )
                        )
                )
            }

            Spacer(Modifier.height(10.dp))

            AnimatedContent(
                targetState = loadingMessage,
                transitionSpec = { fadeIn(tween(260)) togetherWith fadeOut(tween(200)) },
                label = "loading_status"
            ) { status ->
                Text(
                    text = status,
                    style = MaterialTheme.typography.labelSmall,
                    color = SilverBlue,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
