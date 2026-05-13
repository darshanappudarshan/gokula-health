package com.gokulahealth.ui.vaccine

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Notes
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.gokulahealth.alarm.AlarmScheduler
import com.gokulahealth.data.entity.VaccineEntity
import com.gokulahealth.ui.cattle.DatePickerField
import com.gokulahealth.ui.cattle.GlassTextField
import com.gokulahealth.ui.cattle.glassTextFieldColors
import com.gokulahealth.ui.components.*
import com.gokulahealth.ui.theme.*
import com.gokulahealth.util.Constants
import com.gokulahealth.util.DateUtils

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VaccineListScreen(viewModel: VaccineViewModel, onAddVaccine: () -> Unit) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val today = DateUtils.todayEpoch()
    var deleteTarget by remember { mutableStateOf<VaccineEntity?>(null) }

    Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(BackgroundDark, BackgroundDarkEnd)))) {
        Column(Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
            Spacer(Modifier.height(20.dp))
            Text("Vaccinations", style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.ExtraBold))
            Text("Track & schedule vaccines", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
            Spacer(Modifier.height(16.dp))

            if (state.vaccines.isEmpty()) {
                EmptyStateView(Icons.Rounded.Vaccines, "No Vaccines", "Tap + to schedule a vaccination")
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.weight(1f)) {
                    items(state.vaccines, key = { it.vaccine.id }) { item ->
                        val v = item.vaccine
                        val status = when {
                            v.isCompleted -> "Done"
                            v.nextDueDate < today -> "Overdue"
                            else -> "Upcoming"
                        }
                        val statusColor = when (status) {
                            "Done" -> StatusDone; "Overdue" -> StatusOverdue; else -> StatusUpcoming
                        }
                        AnimatedEntryCard(index = state.vaccines.indexOf(item)) {
                            LiquidGlassCard {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Column(Modifier.weight(1f)) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Text(v.vaccineName, style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                                            Spacer(Modifier.width(8.dp))
                                            StatusChip(status, statusColor)
                                        }
                                        Spacer(Modifier.height(4.dp))
                                        Text("🐄 ${item.cattleName}", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                                        Text("Due: ${DateUtils.formatDate(v.nextDueDate)}", style = MaterialTheme.typography.bodySmall, color = TextTertiary)
                                        if (v.notes.isNotBlank()) Text("Note: ${v.notes}", style = MaterialTheme.typography.bodySmall, color = TextTertiary)
                                    }
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        if (!v.isCompleted) {
                                            IconButton(onClick = { viewModel.markCompleted(v) }) {
                                                Icon(Icons.Rounded.CheckCircle, "Mark Done", tint = HealthGreen)
                                            }
                                        }
                                        IconButton(onClick = { deleteTarget = v }) {
                                            Icon(Icons.Rounded.DeleteOutline, "Delete", tint = DangerRed.copy(alpha = 0.7f), modifier = Modifier.size(20.dp))
                                        }
                                    }
                                }
                            }
                        }
                    }
                    item { Spacer(Modifier.height(80.dp)) }
                }
            }
        }
        FloatingActionButton(onClick = onAddVaccine, modifier = Modifier.align(Alignment.BottomEnd).padding(24.dp), containerColor = AlertAmber, contentColor = Color.Black, shape = CircleShape) {
            Icon(Icons.Rounded.Add, "Add Vaccine")
        }
    }

    deleteTarget?.let { vaccine ->
        LiquidGlassDeleteDialog(
            title = "Delete ${vaccine.vaccineName}?",
            message = "This vaccination record will be permanently removed.",
            onConfirm = { viewModel.deleteVaccine(vaccine) },
            onDismiss = { deleteTarget = null }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddVaccineScreen(viewModel: VaccineViewModel, onBack: () -> Unit) {
    val form by viewModel.formState.collectAsStateWithLifecycle()
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val scheduler = remember { AlarmScheduler(context) }
    var cattleExpanded by remember { mutableStateOf(false) }
    var vaccineExpanded by remember { mutableStateOf(false) }
    val selectedCattle = state.cattle.find { it.id == form.selectedCattleId }

    LaunchedEffect(Unit) { viewModel.resetForm() }
    LaunchedEffect(form.savedOk) { if (form.savedOk) onBack() }

    Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(BackgroundDark, BackgroundDarkEnd)))) {
        Column(Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                LiquidGlassCircleButton(icon = Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back", onClick = onBack, iconTint = TextPrimary, size = 40.dp)
                Spacer(Modifier.width(12.dp))
                Text("Add Vaccine", style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold))
            }
            Spacer(Modifier.height(20.dp))
            LiquidGlassCard {
                ExposedDropdownMenuBox(expanded = cattleExpanded, onExpandedChange = { cattleExpanded = it }) {
                    OutlinedTextField(
                        value = selectedCattle?.let { "${it.name} (${it.earTagId})" } ?: "", onValueChange = {}, readOnly = true,
                        label = { Text("Select Cattle *") }, trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(cattleExpanded) },
                        modifier = Modifier.fillMaxWidth().menuAnchor(), colors = glassTextFieldColors(),
                        isError = form.cattleError != null, supportingText = form.cattleError?.let { { Text(it, color = DangerRed) } }
                    )
                    ExposedDropdownMenu(expanded = cattleExpanded, onDismissRequest = { cattleExpanded = false }) {
                        state.cattle.forEach { c -> DropdownMenuItem(text = { Text("${c.name} (${c.earTagId})") }, onClick = { viewModel.updateForm(form.copy(selectedCattleId = c.id, cattleError = null)); cattleExpanded = false }) }
                    }
                }
                Spacer(Modifier.height(12.dp))
                ExposedDropdownMenuBox(expanded = vaccineExpanded, onExpandedChange = { vaccineExpanded = it }) {
                    OutlinedTextField(
                        value = form.vaccineName, onValueChange = {}, readOnly = true, label = { Text("Vaccine Name *") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(vaccineExpanded) },
                        modifier = Modifier.fillMaxWidth().menuAnchor(), colors = glassTextFieldColors(),
                        isError = form.vaccineNameError != null, supportingText = form.vaccineNameError?.let { { Text(it, color = DangerRed) } }
                    )
                    ExposedDropdownMenu(expanded = vaccineExpanded, onDismissRequest = { vaccineExpanded = false }) {
                        Constants.VACCINE_NAMES.forEach { name ->
                            DropdownMenuItem(text = { Text(name) }, onClick = {
                                val nextDate = form.lastGivenDate?.let { viewModel.autoSuggestNextDate(name, it) }
                                viewModel.updateForm(form.copy(vaccineName = name, nextDueDate = nextDate ?: form.nextDueDate, vaccineNameError = null))
                                vaccineExpanded = false
                            })
                        }
                    }
                }
                Spacer(Modifier.height(12.dp))
                DatePickerField(label = "Last Given Date *", value = form.lastGivenDate, onDateSelected = { date ->
                    val nextDate = if (form.vaccineName.isNotBlank()) viewModel.autoSuggestNextDate(form.vaccineName, date) else null
                    viewModel.updateForm(form.copy(lastGivenDate = date, nextDueDate = nextDate ?: form.nextDueDate, lastGivenError = null))
                }, error = form.lastGivenError)
                Spacer(Modifier.height(12.dp))
                DatePickerField(label = "Next Due Date *", value = form.nextDueDate, onDateSelected = { viewModel.updateForm(form.copy(nextDueDate = it, nextDueError = null)) }, error = form.nextDueError)
                Spacer(Modifier.height(12.dp))
                GlassTextField(form.notes, { viewModel.updateForm(form.copy(notes = it)) }, "Notes (optional)", Icons.AutoMirrored.Rounded.Notes)
                Spacer(Modifier.height(16.dp))
                GlowingButton(onClick = {
                    viewModel.saveVaccine { code, due, name, vName, cId -> scheduler.scheduleVaccineAlarm(code, due, name, vName, cId) }
                }, modifier = Modifier.fillMaxWidth(), glowColor = AlertAmber.copy(alpha = 0.3f)) {
                    Icon(Icons.Rounded.Save, null, tint = Color.Black); Spacer(Modifier.width(8.dp))
                    Text("Schedule Vaccine", color = Color.Black, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(Modifier.height(32.dp))
        }
    }
}
