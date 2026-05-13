package com.gokulahealth.ui.heatcycle

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.gokulahealth.alarm.AlarmScheduler
import com.gokulahealth.data.entity.CattleEntity
import com.gokulahealth.ui.cattle.CattleViewModel
import com.gokulahealth.ui.cattle.DatePickerField
import com.gokulahealth.ui.components.*
import com.gokulahealth.ui.theme.*
import com.gokulahealth.util.DateUtils

@Composable
fun HeatCycleScreen(viewModel: CattleViewModel) {
    val state by viewModel.listState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val scheduler = remember { AlarmScheduler(context) }
    var editingCattle by remember { mutableStateOf<CattleEntity?>(null) }
    var heatDate by remember { mutableStateOf<Long?>(null) }
    var calvingDate by remember { mutableStateOf<Long?>(null) }

    Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(BackgroundDark, BackgroundDarkEnd)))) {
        Column(Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
            Spacer(Modifier.height(20.dp))
            Text("Heat Cycle", style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.ExtraBold))
            Text("Reproductive tracking", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
            Spacer(Modifier.height(16.dp))

            if (state.cattle.isEmpty()) {
                EmptyStateView(Icons.Rounded.FavoriteBorder, "No Cattle", "Add cattle first")
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.weight(1f)) {
                    items(state.cattle, key = { it.id }) { cattle ->
                        val nextHeat = cattle.lastHeatDate?.let { DateUtils.nextHeatDate(it) }
                        val isAlert = nextHeat != null && DateUtils.isWithinDays(nextHeat, 3)

                        AnimatedEntryCard(index = state.cattle.indexOf(cattle)) {
                            LiquidGlassCard(glowColor = if (isAlert) DangerRed.copy(alpha = 0.25f) else null) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Column(Modifier.weight(1f)) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Text(cattle.name, style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                                            if (isAlert) { Spacer(Modifier.width(8.dp)); StatusChip("🔴 Heat Soon", DangerRed) }
                                        }
                                        Spacer(Modifier.height(4.dp))
                                        Text("Tag: ${cattle.earTagId}", style = MaterialTheme.typography.bodySmall, color = TextTertiary)
                                        Spacer(Modifier.height(4.dp))
                                        Text("Last Heat: ${cattle.lastHeatDate?.let { DateUtils.formatDate(it) } ?: "Not set"}", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                                        nextHeat?.let { Text("Next Expected: ${DateUtils.formatDate(it)}", style = MaterialTheme.typography.bodyMedium, color = if (isAlert) DangerRed else IceBlue) }
                                        Spacer(Modifier.height(2.dp))
                                        Text("Last Calving: ${cattle.lastCalvingDate?.let { DateUtils.formatDate(it) } ?: "Not set"}", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                                        cattle.lastCalvingDate?.let { Text("Next Calving (est): ${DateUtils.formatDate(DateUtils.nextCalvingDate(it))}", style = MaterialTheme.typography.bodySmall, color = TextTertiary) }
                                    }
                                    LiquidGlassCircleButton(icon = Icons.Rounded.Edit, contentDescription = "Edit", onClick = { editingCattle = cattle; heatDate = cattle.lastHeatDate; calvingDate = cattle.lastCalvingDate }, iconTint = IceBlue, size = 40.dp)
                                }
                            }
                        }
                    }
                    item { Spacer(Modifier.height(80.dp)) }
                }
            }
        }

        if (editingCattle != null) {
            AlertDialog(
                onDismissRequest = { editingCattle = null },
                title = { Text("Update ${editingCattle!!.name}", color = TextPrimary) },
                text = {
                    Column {
                        DatePickerField(label = "Last Heat Date", value = heatDate, onDateSelected = { heatDate = it })
                        Spacer(Modifier.height(12.dp))
                        DatePickerField(label = "Last Calving Date", value = calvingDate, onDateSelected = { calvingDate = it })
                    }
                },
                confirmButton = {
                    TextButton(onClick = {
                        val c = editingCattle!!
                        heatDate?.let { viewModel.updateHeatDate(c.id, it); scheduler.scheduleHeatCycleAlarm(c.id, DateUtils.nextHeatDate(it), c.name, c.id) }
                        calvingDate?.let { viewModel.updateCalvingDate(c.id, it) }
                        editingCattle = null
                    }) { Text("Save", color = IceBlue) }
                },
                dismissButton = { TextButton(onClick = { editingCattle = null }) { Text("Cancel", color = TextTertiary) } },
                containerColor = SurfaceCard,
                shape = androidx.compose.foundation.shape.RoundedCornerShape(24.dp)
            )
        }
    }
}
