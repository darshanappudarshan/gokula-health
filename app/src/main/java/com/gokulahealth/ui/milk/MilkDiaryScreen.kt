package com.gokulahealth.ui.milk

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.gokulahealth.data.entity.MilkEntryEntity
import com.gokulahealth.ui.cattle.DatePickerField
import com.gokulahealth.ui.cattle.GlassTextField
import com.gokulahealth.ui.cattle.glassTextFieldColors
import com.gokulahealth.ui.components.*
import com.gokulahealth.ui.theme.*
import com.gokulahealth.util.DateUtils

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MilkDiaryScreen(viewModel: MilkViewModel) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    var cattleDropdownExpanded by remember { mutableStateOf(false) }
    val selectedCattle = state.cattle.find { it.id == state.selectedCattleId }
    var showDeleteDialog by remember { mutableStateOf(false) }

    Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(BackgroundDark, BackgroundDarkEnd)))) {
        Column(Modifier.fillMaxSize().padding(horizontal = 16.dp).verticalScroll(rememberScrollState())) {
            Spacer(Modifier.height(20.dp))
            Text("Milk Diary", style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.ExtraBold))
            Text("Daily milk yield tracker", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
            Spacer(Modifier.height(16.dp))

            if (state.cattle.isEmpty()) {
                EmptyStateView(Icons.Rounded.WaterDrop, "No Cattle", "Add cattle first to log milk")
            } else {
                LiquidGlassCard {
                    ExposedDropdownMenuBox(expanded = cattleDropdownExpanded, onExpandedChange = { cattleDropdownExpanded = it }) {
                        OutlinedTextField(
                            value = selectedCattle?.let { "${it.name} (${it.earTagId})" } ?: "Select Cattle",
                            onValueChange = {}, readOnly = true, label = { Text("Select Cattle") },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(cattleDropdownExpanded) },
                            modifier = Modifier.fillMaxWidth().menuAnchor(), colors = glassTextFieldColors()
                        )
                        ExposedDropdownMenu(expanded = cattleDropdownExpanded, onDismissRequest = { cattleDropdownExpanded = false }) {
                            state.cattle.forEach { c ->
                                DropdownMenuItem(text = { Text("${c.name} (${c.earTagId})") }, onClick = { viewModel.selectCattle(c.id); cattleDropdownExpanded = false })
                            }
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                    DatePickerField(label = "Date", value = state.selectedDate, onDateSelected = { viewModel.updateDate(it) })
                    Spacer(Modifier.height(12.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Column(Modifier.weight(1f)) {
                            GlassTextField(state.morningLiters, { viewModel.updateMorning(it) }, "Morning (L)", Icons.Rounded.WbSunny)
                        }
                        Column(Modifier.weight(1f)) {
                            GlassTextField(state.eveningLiters, { viewModel.updateEvening(it) }, "Evening (L)", Icons.Rounded.NightsStay)
                        }
                    }
                    Spacer(Modifier.height(16.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        GlowingButton(onClick = { viewModel.saveMilkEntry() }, modifier = Modifier.weight(1f)) {
                            if (state.isSaving) CircularProgressIndicator(Modifier.size(20.dp), color = Color.Black, strokeWidth = 2.dp)
                            else {
                                Icon(Icons.Rounded.Save, null, tint = Color.Black)
                                Spacer(Modifier.width(8.dp))
                                Text(if (state.existingEntry != null) "Update" else "Save", color = Color.Black, fontWeight = FontWeight.Bold)
                            }
                        }
                        // Delete button for existing entry
                        if (state.existingEntry != null) {
                            GlowingButton(onClick = { showDeleteDialog = true }, modifier = Modifier.weight(0.5f), glowColor = DangerRed.copy(alpha = 0.3f)) {
                                Icon(Icons.Rounded.DeleteOutline, null, tint = Color.Black)
                            }
                        }
                    }
                    if (state.saveSuccess) {
                        Spacer(Modifier.height(8.dp))
                        Text("✅ Saved successfully!", color = HealthGreen, style = MaterialTheme.typography.bodySmall)
                    }
                }

                Spacer(Modifier.height(16.dp))
                StatChip(Icons.Rounded.Analytics, "Monthly Average", "%.1f L/day".format(state.monthlyAverage), HealthGreen, Modifier.fillMaxWidth())

                Spacer(Modifier.height(16.dp))
                if (state.chartEntries.isNotEmpty()) {
                    LiquidGlassCard {
                        Text("30-Day Yield", style = MaterialTheme.typography.titleLarge, color = IceBlue)
                        Spacer(Modifier.height(8.dp))
                        MilkChart(entries = state.chartEntries, modifier = Modifier.fillMaxWidth().height(200.dp))
                    }
                }
            }
            Spacer(Modifier.height(100.dp))
        }
    }

    if (showDeleteDialog && state.existingEntry != null) {
        LiquidGlassDeleteDialog(
            title = "Delete Entry?",
            message = "This milk entry for ${DateUtils.formatDate(state.selectedDate)} will be removed.",
            onConfirm = { state.existingEntry?.let { viewModel.deleteEntry(it) } },
            onDismiss = { showDeleteDialog = false }
        )
    }
}

@Composable
fun MilkChart(entries: List<MilkEntryEntity>, modifier: Modifier = Modifier) {
    if (entries.isEmpty()) return
    val maxYield = entries.maxOf { it.totalLiters }.coerceAtLeast(1f)
    Canvas(modifier = modifier) {
        val w = size.width; val h = size.height
        val step = w / (entries.size - 1).coerceAtLeast(1)
        // Grid
        for (i in 0..4) {
            val y = h * i / 4f
            drawLine(ChartGrid, Offset(0f, y), Offset(w, y), strokeWidth = 1f)
        }
        // Line + Fill
        val path = Path(); val fillPath = Path()
        entries.forEachIndexed { i, e ->
            val x = step * i; val y = h - (e.totalLiters / maxYield * h)
            if (i == 0) { path.moveTo(x, y); fillPath.moveTo(x, h); fillPath.lineTo(x, y) }
            else { path.lineTo(x, y); fillPath.lineTo(x, y) }
        }
        fillPath.lineTo(step * (entries.size - 1), h); fillPath.close()
        drawPath(fillPath, Brush.verticalGradient(listOf(ChartFill, Color.Transparent)))
        drawPath(path, ChartLine, style = Stroke(width = 2.5f))
        // Dots
        entries.forEachIndexed { i, e ->
            val x = step * i; val y = h - (e.totalLiters / maxYield * h)
            drawCircle(ChartLine, radius = 3.5f, center = Offset(x, y))
        }
    }
}
