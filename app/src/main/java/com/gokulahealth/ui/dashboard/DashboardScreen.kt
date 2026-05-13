package com.gokulahealth.ui.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.gokulahealth.ui.components.*
import com.gokulahealth.ui.theme.*
import com.gokulahealth.util.DateUtils

@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel,
    onNavigateToCattle: () -> Unit,
    onNavigateToMilk: () -> Unit,
    onNavigateToVaccines: () -> Unit,
    onNavigateToHeatCycle: () -> Unit,
    onNavigateToSettings: () -> Unit
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    Box(
        modifier = Modifier.fillMaxSize()
            .background(Brush.verticalGradient(listOf(BackgroundDark, BackgroundDarkEnd)))
    ) {
        Column(Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
            Spacer(Modifier.height(20.dp))
            // Header with liquid glass circular buttons
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column {
                    Text("Gokula-Health", style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.ExtraBold))
                    Text("Farm Dashboard", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    LiquidGlassCircleButton(
                        icon = Icons.Rounded.Notifications, contentDescription = "Alerts",
                        onClick = onNavigateToHeatCycle, iconTint = AlertAmber,
                        badgeCount = state.heatCycleCattle.size
                    )
                    LiquidGlassCircleButton(
                        icon = Icons.Rounded.Settings, contentDescription = "Settings",
                        onClick = onNavigateToSettings, iconTint = TextSecondary
                    )
                }
            }
            Spacer(Modifier.height(24.dp))
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                // Stat cards
                item(key = "cattle") {
                    AnimatedEntryCard(0) {
                        LiquidGlassCard(onClick = onNavigateToCattle) {
                            DashStatContent(Icons.Rounded.Pets, "Total Cattle", "${state.cattleCount}", IceBlue)
                        }
                    }
                }
                item(key = "milk") {
                    AnimatedEntryCard(1) {
                        LiquidGlassCard(onClick = onNavigateToMilk) {
                            val t = state.todayMilkYield - state.yesterdayMilkYield
                            DashStatContent(Icons.Rounded.WaterDrop, "Today's Yield",
                                "%.1f L%s".format(state.todayMilkYield, if (t > 0) " ↑" else if (t < 0) " ↓" else ""), HealthGreen)
                        }
                    }
                }
                item(key = "vaccine") {
                    AnimatedEntryCard(2) {
                        LiquidGlassCard(onClick = onNavigateToVaccines) {
                            DashStatContent(Icons.Rounded.Vaccines, "Next Vaccine",
                                if (state.nextVaccine != null) DateUtils.formatDate(state.nextVaccine!!.nextDueDate) else "None", AlertAmber)
                        }
                    }
                }
                item(key = "heat") {
                    AnimatedEntryCard(3) {
                        val n = state.heatCycleCattle.size
                        LiquidGlassCard(onClick = onNavigateToHeatCycle, glowColor = if (n > 0) DangerRed.copy(alpha = 0.2f) else null) {
                            DashStatContent(Icons.Rounded.FavoriteBorder, "Heat Cycle",
                                if (n > 0) "$n Alert(s)" else "No alerts", DangerRed)
                        }
                    }
                }
                // Quick actions
                item(key = "add_cattle") { AnimatedEntryCard(4) { QuickAction(Icons.Rounded.AddCircle, "Add Cattle", IceBlue, onNavigateToCattle) } }
                item(key = "log_milk") { AnimatedEntryCard(5) { QuickAction(Icons.Rounded.EditNote, "Log Milk", HealthGreen, onNavigateToMilk) } }
                item(key = "schedule_vaccine") { AnimatedEntryCard(6) { QuickAction(Icons.Rounded.Vaccines, "Vaccines", AlertAmber, onNavigateToVaccines) } }
                item(key = "heat_cycle") { AnimatedEntryCard(7) { QuickAction(Icons.Rounded.FavoriteBorder, "Heat Cycle", DangerRed, onNavigateToHeatCycle) } }
            }
        }
    }
}

@Composable
private fun DashStatContent(icon: ImageVector, label: String, value: String, color: Color) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier.size(42.dp).clip(RoundedCornerShape(14.dp))
                .background(Brush.radialGradient(listOf(color.copy(alpha = 0.20f), color.copy(alpha = 0.06f)))),
            contentAlignment = Alignment.Center
        ) { Icon(icon, label, tint = color, modifier = Modifier.size(22.dp)) }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(label, style = MaterialTheme.typography.bodySmall, color = TextTertiary)
            Spacer(Modifier.height(2.dp))
            Text(value, style = MaterialTheme.typography.labelLarge, color = TextPrimary)
        }
    }
}

@Composable
private fun QuickAction(icon: ImageVector, label: String, color: Color, onClick: () -> Unit) {
    GlassCardSmall(onClick = onClick) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
            Icon(icon, label, tint = color, modifier = Modifier.size(32.dp))
            Spacer(Modifier.height(8.dp))
            Text(label, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold), color = TextPrimary)
        }
    }
}
