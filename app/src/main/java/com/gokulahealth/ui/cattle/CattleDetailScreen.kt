package com.gokulahealth.ui.cattle

import androidx.compose.foundation.background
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
import coil.request.ImageRequest
import com.gokulahealth.ui.components.*
import com.gokulahealth.ui.theme.*
import com.gokulahealth.util.DateUtils
import java.io.File

@Composable
fun CattleDetailScreen(viewModel: CattleViewModel, cattleId: Int, onBack: () -> Unit) {
    LaunchedEffect(cattleId) { viewModel.loadDetail(cattleId) }
    val cattle by viewModel.detail.collectAsStateWithLifecycle()
    var showDelete by remember { mutableStateOf(false) }

    Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(BackgroundDark, BackgroundDarkEnd)))) {
        cattle?.let { c ->
            Column(Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                    LiquidGlassCircleButton(icon = Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back", onClick = onBack, iconTint = TextPrimary, size = 40.dp)
                    Spacer(Modifier.width(12.dp))
                    Text(c.name, style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold), modifier = Modifier.weight(1f))
                    LiquidGlassCircleButton(icon = Icons.Rounded.DeleteOutline, contentDescription = "Delete", onClick = { showDelete = true }, iconTint = DangerRed, size = 40.dp)
                }
                Spacer(Modifier.height(20.dp))

                // Photo
                Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    if (c.photoPath != null && File(c.photoPath).exists()) {
                        AsyncImage(
                            model = ImageRequest.Builder(LocalContext.current).data(File(c.photoPath)).crossfade(true).build(),
                            contentDescription = c.name, modifier = Modifier.size(120.dp).clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Box(
                            Modifier.size(120.dp).clip(CircleShape)
                                .background(Brush.radialGradient(listOf(IceBlue.copy(alpha = 0.18f), IceBlue.copy(alpha = 0.05f)))),
                            contentAlignment = Alignment.Center
                        ) { Icon(Icons.Rounded.Pets, c.name, tint = IceBlue, modifier = Modifier.size(52.dp)) }
                    }
                }
                Spacer(Modifier.height(24.dp))

                // Info card
                LiquidGlassCard {
                    Text("Details", style = MaterialTheme.typography.titleLarge, color = IceBlue)
                    Spacer(Modifier.height(14.dp))
                    DetailRow("Ear Tag", c.earTagId)
                    DetailRow("Breed", c.breed)
                    DetailRow("Date of Birth", DateUtils.formatDate(c.dob))
                    DetailRow("Age", DateUtils.ageFromDob(c.dob))
                    DetailRow("Weight", "${c.weightKg} kg")
                    c.purchaseDate?.let { DetailRow("Purchase Date", DateUtils.formatDate(it)) }
                }
                Spacer(Modifier.height(16.dp))

                // Health card
                LiquidGlassCard {
                    Text("Health Status", style = MaterialTheme.typography.titleLarge, color = HealthGreen)
                    Spacer(Modifier.height(14.dp))
                    DetailRow("Last Heat", c.lastHeatDate?.let { DateUtils.formatDate(it) } ?: "Not set")
                    c.lastHeatDate?.let { DetailRow("Next Heat (est)", DateUtils.formatDate(DateUtils.nextHeatDate(it))) }
                    DetailRow("Last Calving", c.lastCalvingDate?.let { DateUtils.formatDate(it) } ?: "Not set")
                    c.lastCalvingDate?.let { DetailRow("Next Calving (est)", DateUtils.formatDate(DateUtils.nextCalvingDate(it))) }
                }
                Spacer(Modifier.height(100.dp))
            }
        } ?: Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(color = IceBlue)
        }
    }

    if (showDelete && cattle != null) {
        LiquidGlassDeleteDialog(
            title = "Delete ${cattle!!.name}?",
            message = "This will permanently remove this cattle and all associated data.",
            onConfirm = { viewModel.deleteCattle(cattle!!); onBack() },
            onDismiss = { showDelete = false }
        )
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
    Row(Modifier.fillMaxWidth().padding(vertical = 6.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = TextTertiary)
        Text(value, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium), color = TextPrimary)
    }
}
