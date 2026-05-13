package com.gokulahealth.ui.cattle

import android.app.DatePickerDialog
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.gokulahealth.ui.components.GlowingButton
import com.gokulahealth.ui.components.LiquidGlassCard
import com.gokulahealth.ui.components.LiquidGlassCircleButton
import com.gokulahealth.ui.theme.*
import com.gokulahealth.util.Constants
import com.gokulahealth.util.DateUtils
import java.util.Calendar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddCattleScreen(viewModel: CattleViewModel, onBack: () -> Unit) {
    val form by viewModel.formState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    var breedExpanded by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) { viewModel.resetForm() }

    val imagePicker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let { viewModel.updateForm(form.copy(photoUri = it)) }
    }

    LaunchedEffect(form.savedSuccessfully) { if (form.savedSuccessfully) onBack() }

    Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(BackgroundDark, BackgroundDarkEnd)))) {
        Column(Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                LiquidGlassCircleButton(icon = Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back", onClick = onBack, iconTint = TextPrimary, size = 40.dp)
                Spacer(Modifier.width(12.dp))
                Text("Add Cattle", style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold))
            }
            Spacer(Modifier.height(20.dp))

            // Photo
            Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                Box(
                    Modifier.size(100.dp).clip(CircleShape)
                        .background(Brush.radialGradient(listOf(Color.White.copy(alpha = 0.10f), Color.White.copy(alpha = 0.03f))))
                        .clickable { imagePicker.launch("image/*") },
                    contentAlignment = Alignment.Center
                ) {
                    if (form.photoUri != null) {
                        AsyncImage(model = form.photoUri, contentDescription = "Photo", modifier = Modifier.fillMaxSize().clip(CircleShape), contentScale = ContentScale.Crop)
                    } else {
                        Icon(Icons.Rounded.CameraAlt, "Add Photo", tint = IceBlue, modifier = Modifier.size(36.dp))
                    }
                }
            }
            Spacer(Modifier.height(20.dp))

            LiquidGlassCard {
                GlassTextField(value = form.name, onValueChange = { viewModel.updateForm(form.copy(name = it, nameError = null)) }, label = "Cattle Name *", icon = Icons.Rounded.Pets, error = form.nameError)
                Spacer(Modifier.height(12.dp))
                GlassTextField(value = form.earTagId, onValueChange = { viewModel.updateForm(form.copy(earTagId = it, earTagError = null)) }, label = "Ear Tag ID *", icon = Icons.Rounded.Tag, error = form.earTagError)
                Spacer(Modifier.height(12.dp))

                ExposedDropdownMenuBox(expanded = breedExpanded, onExpandedChange = { breedExpanded = it }) {
                    OutlinedTextField(value = form.breed, onValueChange = {}, readOnly = true, label = { Text("Breed *") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = breedExpanded) },
                        modifier = Modifier.fillMaxWidth().menuAnchor(), colors = glassTextFieldColors(),
                        isError = form.breedError != null,
                        supportingText = form.breedError?.let { { Text(it, color = DangerRed) } })
                    ExposedDropdownMenu(expanded = breedExpanded, onDismissRequest = { breedExpanded = false }) {
                        Constants.BREED_LIST.forEach { breed ->
                            DropdownMenuItem(text = { Text(breed) }, onClick = { viewModel.updateForm(form.copy(breed = breed, breedError = null)); breedExpanded = false })
                        }
                    }
                }
                Spacer(Modifier.height(12.dp))

                DatePickerField(label = "Date of Birth *", value = form.dobEpoch, onDateSelected = { viewModel.updateForm(form.copy(dobEpoch = it, dobError = null)) }, error = form.dobError)
                Spacer(Modifier.height(12.dp))
                GlassTextField(value = form.weightKg, onValueChange = { viewModel.updateForm(form.copy(weightKg = it)) }, label = "Weight (kg)", icon = Icons.Rounded.MonitorWeight)
                Spacer(Modifier.height(12.dp))
                DatePickerField(label = "Purchase Date", value = form.purchaseDateEpoch, onDateSelected = { viewModel.updateForm(form.copy(purchaseDateEpoch = it)) })
            }

            Spacer(Modifier.height(24.dp))
            GlowingButton(onClick = { viewModel.saveCattle(context) }, modifier = Modifier.fillMaxWidth()) {
                if (form.isSaving) CircularProgressIndicator(Modifier.size(20.dp), color = Color.Black, strokeWidth = 2.dp)
                else { Icon(Icons.Rounded.Save, null, tint = Color.Black); Spacer(Modifier.width(8.dp)); Text("Save Cattle", color = Color.Black, fontWeight = FontWeight.Bold) }
            }
            Spacer(Modifier.height(32.dp))
        }
    }
}

@Composable
fun DatePickerField(label: String, value: Long?, onDateSelected: (Long) -> Unit, error: String? = null) {
    val context = LocalContext.current
    val cal = remember { Calendar.getInstance() }
    LaunchedEffect(value) { value?.let { cal.timeInMillis = it } }

    Box {
        OutlinedTextField(
            value = value?.let { DateUtils.formatDate(it) } ?: "",
            onValueChange = {}, readOnly = true, enabled = false,
            label = { Text(label) },
            trailingIcon = { Icon(Icons.Rounded.CalendarMonth, null, tint = IceBlue) },
            modifier = Modifier.fillMaxWidth(), colors = glassTextFieldColors(),
            isError = error != null,
            supportingText = error?.let { { Text(it, color = DangerRed) } }
        )
        Box(
            modifier = Modifier.matchParentSize().clickable {
                DatePickerDialog(context, { _, y, m, d ->
                    cal.set(y, m, d, 0, 0, 0); cal.set(Calendar.MILLISECOND, 0)
                    onDateSelected(cal.timeInMillis)
                }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show()
            }
        )
    }
}

@Composable
fun GlassTextField(value: String, onValueChange: (String) -> Unit, label: String, icon: androidx.compose.ui.graphics.vector.ImageVector, error: String? = null) {
    OutlinedTextField(
        value = value, onValueChange = onValueChange, label = { Text(label) },
        leadingIcon = { Icon(icon, null, tint = IceBlue) },
        isError = error != null, supportingText = error?.let { { Text(it, color = DangerRed) } },
        modifier = Modifier.fillMaxWidth(), colors = glassTextFieldColors(), singleLine = true
    )
}

@Composable
fun glassTextFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = IceBlue, unfocusedBorderColor = GlassBorder,
    focusedLabelColor = IceBlue, unfocusedLabelColor = TextTertiary,
    cursorColor = IceBlue, focusedTextColor = TextPrimary, unfocusedTextColor = TextPrimary,
    focusedContainerColor = Color.Transparent, unfocusedContainerColor = Color.Transparent,
    disabledTextColor = TextPrimary, disabledBorderColor = GlassBorder,
    disabledLabelColor = TextTertiary, disabledTrailingIconColor = IceBlue,
    disabledContainerColor = Color.Transparent
)
