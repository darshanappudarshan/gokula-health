package com.gokulahealth.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gokulahealth.ui.theme.*

@Composable
fun StatChip(
    icon: ImageVector,
    label: String,
    value: String,
    iconTint: Color = IceBlue,
    modifier: Modifier = Modifier
) {
    GlassCardSmall(modifier = modifier) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(
                        Brush.radialGradient(
                            colors = listOf(iconTint.copy(alpha = 0.20f), iconTint.copy(alpha = 0.06f))
                        )
                    )
                    .border(0.5.dp, iconTint.copy(alpha = 0.15f), RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, label, tint = iconTint, modifier = Modifier.size(22.dp))
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(label, style = MaterialTheme.typography.bodySmall, color = TextTertiary)
                Spacer(Modifier.height(2.dp))
                Text(value, style = MaterialTheme.typography.labelLarge.copy(fontSize = 18.sp), color = TextPrimary)
            }
        }
    }
}

@Composable
fun StatusChip(text: String, color: Color, modifier: Modifier = Modifier) {
    val shape = RoundedCornerShape(10.dp)
    Box(
        modifier = modifier
            .clip(shape)
            .background(
                Brush.horizontalGradient(
                    colors = listOf(color.copy(alpha = 0.18f), color.copy(alpha = 0.08f))
                )
            )
            .border(0.5.dp, color.copy(alpha = 0.25f), shape)
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(text, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold, color = color))
    }
}

@Composable
fun AlertBadge(count: Int, color: Color = DangerRed, modifier: Modifier = Modifier) {
    if (count <= 0) return
    Box(
        modifier = modifier.size(20.dp).clip(RoundedCornerShape(10.dp))
            .background(Brush.radialGradient(listOf(color, color.copy(alpha = 0.8f)))),
        contentAlignment = Alignment.Center
    ) {
        Text(
            if (count > 9) "9+" else count.toString(),
            style = MaterialTheme.typography.bodySmall.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.White)
        )
    }
}

@Composable
fun EmptyStateView(icon: ImageVector, title: String, subtitle: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth().padding(48.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier.size(80.dp).clip(RoundedCornerShape(24.dp))
                .background(Brush.radialGradient(listOf(Color.White.copy(alpha = 0.08f), Color.White.copy(alpha = 0.02f))))
                .border(0.5.dp, LiquidGlassEdge, RoundedCornerShape(24.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, null, modifier = Modifier.size(40.dp), tint = TextTertiary)
        }
        Spacer(Modifier.height(20.dp))
        Text(title, style = MaterialTheme.typography.headlineSmall, color = TextSecondary)
        Spacer(Modifier.height(8.dp))
        Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = TextTertiary)
    }
}
