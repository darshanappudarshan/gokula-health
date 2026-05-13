package com.gokulahealth.ui.cattle

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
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
import com.gokulahealth.data.entity.CattleEntity
import com.gokulahealth.ui.components.*
import com.gokulahealth.ui.theme.*
import com.gokulahealth.util.DateUtils
import java.io.File

@Composable
fun CattleListScreen(viewModel: CattleViewModel, onCattleClick: (Int) -> Unit, onAddCattle: () -> Unit) {
    val state by viewModel.listState.collectAsStateWithLifecycle()
    var deleteTarget by remember { mutableStateOf<CattleEntity?>(null) }

    Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(BackgroundDark, BackgroundDarkEnd)))) {
        Column(Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
            Spacer(Modifier.height(20.dp))
            Text("My Cattle", style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.ExtraBold))
            Text("${state.cattle.size} registered", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
            Spacer(Modifier.height(16.dp))
            if (state.cattle.isEmpty()) {
                EmptyStateView(Icons.Rounded.Pets, "No Cattle Yet", "Tap + to add your first cow")
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.weight(1f)) {
                    items(state.cattle, key = { it.id }) { cattle ->
                        AnimatedEntryCard(index = state.cattle.indexOf(cattle)) {
                            CattleCard(cattle, onClick = { onCattleClick(cattle.id) }, onDelete = { deleteTarget = cattle })
                        }
                    }
                    item { Spacer(Modifier.height(80.dp)) }
                }
            }
        }
        FloatingActionButton(
            onClick = onAddCattle,
            modifier = Modifier.align(Alignment.BottomEnd).padding(24.dp),
            containerColor = IceBlue, contentColor = Color.Black,
            shape = CircleShape
        ) { Icon(Icons.Rounded.Add, "Add Cattle") }
    }

    // Delete confirmation dialog
    deleteTarget?.let { cattle ->
        LiquidGlassDeleteDialog(
            title = "Delete ${cattle.name}?",
            message = "This will permanently remove this cattle and all associated milk entries and vaccinations.",
            onConfirm = { viewModel.deleteCattle(cattle) },
            onDismiss = { deleteTarget = null }
        )
    }
}

@Composable
fun CattleCard(cattle: CattleEntity, onClick: () -> Unit, onDelete: () -> Unit) {
    LiquidGlassCard(onClick = onClick) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (cattle.photoPath != null && File(cattle.photoPath).exists()) {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current).data(File(cattle.photoPath)).crossfade(true).build(),
                    contentDescription = cattle.name, modifier = Modifier.size(56.dp).clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
            } else {
                Box(
                    Modifier.size(56.dp).clip(CircleShape)
                        .background(Brush.radialGradient(listOf(IceBlue.copy(alpha = 0.18f), IceBlue.copy(alpha = 0.05f)))),
                    contentAlignment = Alignment.Center
                ) { Icon(Icons.Rounded.Pets, cattle.name, tint = IceBlue, modifier = Modifier.size(28.dp)) }
            }
            Spacer(Modifier.width(16.dp))
            Column(Modifier.weight(1f)) {
                Text(cattle.name, style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                Text("Tag: ${cattle.earTagId} • ${cattle.breed}", style = MaterialTheme.typography.bodySmall, color = TextTertiary)
                Text("Age: ${DateUtils.ageFromDob(cattle.dob)} • ${cattle.weightKg} kg", style = MaterialTheme.typography.bodySmall, color = TextTertiary)
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Rounded.DeleteOutline, "Delete", tint = DangerRed.copy(alpha = 0.7f), modifier = Modifier.size(20.dp))
            }
            Icon(Icons.Rounded.ChevronRight, null, tint = TextTertiary)
        }
    }
}
