package com.gokulahealth.ui.splash

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import com.gokulahealth.ui.components.GlowingButton
import com.gokulahealth.ui.theme.*
import com.gokulahealth.util.Constants
import com.gokulahealth.util.dataStore
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

@Composable
fun SplashScreen(onFinished: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var showSplash by remember { mutableStateOf(true) }
    var showOnboarding by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        val prefs = context.dataStore.data.first()
        val completed = prefs[booleanPreferencesKey(Constants.PREF_ONBOARDING_COMPLETED)] ?: false
        delay(2200)
        if (completed) {
            onFinished()
        } else {
            showSplash = false
            showOnboarding = true
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(BackgroundDark, BackgroundDarkEnd)))
    ) {
        if (showSplash) SplashContent()
        if (showOnboarding) OnboardingContent {
            scope.launch {
                context.dataStore.edit { it[booleanPreferencesKey(Constants.PREF_ONBOARDING_COMPLETED)] = true }
                onFinished()
            }
        }
    }
}

@Composable
private fun SplashContent() {
    val infiniteTransition = rememberInfiniteTransition(label = "hb")
    val pulseScale by infiniteTransition.animateFloat(1f, 1.08f, infiniteRepeatable(tween(800, easing = EaseInOut), RepeatMode.Reverse), label = "p")
    val heartbeat by infiniteTransition.animateFloat(0f, 1f, infiniteRepeatable(tween(1500, easing = LinearEasing), RepeatMode.Restart), label = "h")

    Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Canvas(Modifier.width(200.dp).height(60.dp)) {
            val w = size.width; val h = size.height; val midY = h / 2
            val path = Path().apply {
                moveTo(0f, midY); lineTo(w * 0.3f, midY); lineTo(w * 0.38f, midY - h * 0.4f)
                lineTo(w * 0.45f, midY + h * 0.3f); lineTo(w * 0.52f, midY - h * 0.5f)
                lineTo(w * 0.58f, midY); lineTo(w, midY)
            }
            drawPath(path, IceBlue, style = Stroke(width = 3f, cap = StrokeCap.Round))
            drawCircle(IceBlue, 6f, center = androidx.compose.ui.geometry.Offset(w * heartbeat, midY))
        }
        Spacer(Modifier.height(8.dp))
        Icon(Icons.Rounded.Pets, "Cow", modifier = Modifier.size((64 * pulseScale).dp), tint = IceBlue)
        Spacer(Modifier.height(20.dp))
        Text("Gokula-Health", style = MaterialTheme.typography.displayLarge.copy(fontWeight = FontWeight.ExtraBold, fontSize = 34.sp))
        Spacer(Modifier.height(8.dp))
        Text("ನಿಮ್ಮ ಹಸುವಿನ ಆರೋಗ್ಯ ದಾಖಲೆ", style = MaterialTheme.typography.bodyLarge, color = TextSecondary)
        Text("Your Cattle's Health Record", style = MaterialTheme.typography.bodyMedium, color = TextTertiary)
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun OnboardingContent(onGetStarted: () -> Unit) {
    val pages = listOf(
        Triple(Icons.Rounded.Pets, "Track Your Cattle" to "Add profiles for each cow with photo, breed, ear tag ID and health details", IceBlue),
        Triple(Icons.Rounded.WaterDrop, "Milk Diary" to "Log daily morning & evening milk yield. See 30-day trends with beautiful charts", HealthGreen),
        Triple(Icons.Rounded.Vaccines, "Vaccination Alerts" to "Never miss a vaccination. Get offline reminders for FMD, HS, BQ and more", AlertAmber)
    )
    val pagerState = rememberPagerState(pageCount = { pages.size })

    Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(Modifier.height(80.dp))
        HorizontalPager(state = pagerState, modifier = Modifier.weight(1f).fillMaxWidth()) { page ->
            val (icon, texts, color) = pages[page]
            Column(Modifier.fillMaxSize().padding(horizontal = 48.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                Box(Modifier.size(120.dp).clip(RoundedCornerShape(32.dp)).background(color.copy(alpha = 0.12f)), contentAlignment = Alignment.Center) {
                    Icon(icon, texts.first, modifier = Modifier.size(56.dp), tint = color)
                }
                Spacer(Modifier.height(40.dp))
                Text(texts.first, style = MaterialTheme.typography.headlineLarge, textAlign = TextAlign.Center)
                Spacer(Modifier.height(16.dp))
                Text(texts.second, style = MaterialTheme.typography.bodyLarge, textAlign = TextAlign.Center, color = TextSecondary)
            }
        }
        Row(horizontalArrangement = Arrangement.Center, modifier = Modifier.padding(16.dp)) {
            repeat(pages.size) { i ->
                Box(Modifier.padding(horizontal = 4.dp).size(if (pagerState.currentPage == i) 10.dp else 8.dp).clip(CircleShape).background(if (pagerState.currentPage == i) IceBlue else TextTertiary))
            }
        }
        Spacer(Modifier.height(24.dp))
        if (pagerState.currentPage == pages.size - 1) {
            GlowingButton(onClick = onGetStarted, modifier = Modifier.padding(horizontal = 48.dp)) {
                Text("Get Started", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = Color.Black))
                Spacer(Modifier.width(8.dp))
                Icon(Icons.AutoMirrored.Rounded.ArrowForward, null, tint = Color.Black)
            }
        }
        Spacer(Modifier.height(48.dp))
    }
}
