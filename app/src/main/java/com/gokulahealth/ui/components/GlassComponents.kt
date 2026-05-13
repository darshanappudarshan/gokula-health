package com.gokulahealth.ui.components

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gokulahealth.ui.theme.*

/**
 * Core Liquid Glass Card — the primary container for all content.
 * Simulates Apple's liquid glass with multi-layer transparency,
 * edge highlights, and subtle refraction gradients.
 */
@Composable
fun LiquidGlassCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 24.dp,
    onClick: (() -> Unit)? = null,
    glowColor: Color? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val shape = RoundedCornerShape(cornerRadius)
    // Animate a subtle shimmer for the refraction effect
    val infiniteTransition = rememberInfiniteTransition(label = "glass_refraction")
    val refractionOffset by infiniteTransition.animateFloat(
        initialValue = -0.3f, targetValue = 1.3f,
        animationSpec = infiniteRepeatable(tween(6000, easing = LinearEasing), RepeatMode.Reverse),
        label = "refraction_offset"
    )

    Box(
        modifier = modifier.then(
            if (glowColor != null) Modifier.graphicsLayer {
                shadowElevation = 20f; this.shape = shape; clip = false
                ambientShadowColor = glowColor; spotShadowColor = glowColor
            } else Modifier
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .graphicsLayer { alpha = 0.99f }
                .clip(shape)
                // Base glass layer
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.08f),
                            Color.White.copy(alpha = 0.03f),
                            Color.White.copy(alpha = 0.05f)
                        )
                    )
                )
                // Refraction overlay — subtle moving gradient
                .drawBehind {
                    drawRoundRect(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                Color.Transparent,
                                LiquidGlassRefraction,
                                Color.Transparent
                            ),
                            start = Offset(size.width * refractionOffset, 0f),
                            end = Offset(size.width * (refractionOffset + 0.4f), size.height)
                        ),
                        cornerRadius = CornerRadius(cornerRadius.toPx())
                    )
                }
                // Top edge highlight — simulates light hitting glass edge
                .drawBehind {
                    drawRoundRect(
                        brush = Brush.verticalGradient(
                            colors = listOf(GlassHighlight, Color.Transparent),
                            startY = 0f, endY = 3.dp.toPx()
                        ),
                        cornerRadius = CornerRadius(cornerRadius.toPx())
                    )
                }
                .border(0.5.dp, LiquidGlassEdge, shape)
                .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
                .padding(18.dp),
            content = content
        )
    }
}

/** Backward-compatible alias */
@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 24.dp,
    onClick: (() -> Unit)? = null,
    glowColor: Color? = null,
    content: @Composable ColumnScope.() -> Unit
) = LiquidGlassCard(modifier, cornerRadius, onClick, glowColor, content)

/**
 * Smaller liquid glass card for compact items.
 */
@Composable
fun GlassCardSmall(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 20.dp,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val shape = RoundedCornerShape(cornerRadius)
    Column(
        modifier = modifier
            .graphicsLayer { alpha = 0.99f }
            .clip(shape)
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color.White.copy(alpha = 0.07f), Color.White.copy(alpha = 0.03f))
                )
            )
            .drawBehind {
                drawRoundRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(GlassHighlight.copy(alpha = 0.12f), Color.Transparent),
                        startY = 0f, endY = 2.dp.toPx()
                    ),
                    cornerRadius = CornerRadius(cornerRadius.toPx())
                )
            }
            .border(0.5.dp, LiquidGlassEdge, shape)
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
            .padding(14.dp),
        content = content
    )
}

/**
 * Liquid Glass Bottom Bar — pill/oval shaped, floating.
 */
@Composable
fun LiquidGlassBottomBar(
    modifier: Modifier = Modifier,
    content: @Composable RowScope.() -> Unit
) {
    val shape = RoundedCornerShape(32.dp)
    Box(
        modifier = modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .graphicsLayer {
                    shadowElevation = 24f; this.shape = shape
                    ambientShadowColor = Color.Black.copy(alpha = 0.4f)
                    spotShadowColor = Color.Black.copy(alpha = 0.3f)
                }
                .clip(shape)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.12f),
                            Color.White.copy(alpha = 0.06f),
                            Color.White.copy(alpha = 0.08f)
                        )
                    )
                )
                .drawBehind {
                    // Top highlight
                    drawRoundRect(
                        brush = Brush.verticalGradient(
                            colors = listOf(Color.White.copy(alpha = 0.20f), Color.Transparent),
                            startY = 0f, endY = 2.dp.toPx()
                        ),
                        cornerRadius = CornerRadius(32.dp.toPx())
                    )
                }
                .border(0.5.dp, Color.White.copy(alpha = 0.15f), shape)
                .padding(vertical = 6.dp, horizontal = 4.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,
            content = content
        )
    }
}

/** Backward-compatible alias */
@Composable
fun GlassBottomBar(
    modifier: Modifier = Modifier,
    content: @Composable RowScope.() -> Unit
) = LiquidGlassBottomBar(modifier, content)

/**
 * Circular Liquid Glass Button — for header action buttons.
 */
@Composable
fun LiquidGlassCircleButton(
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    iconTint: Color = IceBlue,
    size: Dp = 44.dp,
    badgeCount: Int = 0
) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Box(
            modifier = Modifier
                .size(size)
                .graphicsLayer {
                    shadowElevation = 12f; shape = CircleShape
                    ambientShadowColor = iconTint.copy(alpha = 0.2f)
                    spotShadowColor = iconTint.copy(alpha = 0.15f)
                }
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.12f),
                            Color.White.copy(alpha = 0.05f)
                        )
                    )
                )
                .drawBehind {
                    drawCircle(
                        brush = Brush.verticalGradient(
                            colors = listOf(Color.White.copy(alpha = 0.22f), Color.Transparent),
                            startY = 0f, endY = this.size.height * 0.4f
                        )
                    )
                }
                .border(0.5.dp, Color.White.copy(alpha = 0.18f), CircleShape)
                .clickable(onClick = onClick),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription, tint = iconTint, modifier = Modifier.size(22.dp))
        }
        if (badgeCount > 0) {
            AlertBadge(badgeCount, modifier = Modifier.align(Alignment.TopEnd).offset(x = 2.dp, y = (-2).dp))
        }
    }
}

/**
 * Animated entry card with slide+fade.
 */
@Composable
fun AnimatedEntryCard(
    index: Int,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(350, delayMillis = index * 50, easing = EaseOut)) +
                slideInVertically(tween(350, delayMillis = index * 50, easing = EaseOut)) { it / 4 },
        modifier = modifier
    ) { content() }
}

/**
 * Shimmer loading placeholder.
 */
@Composable
fun ShimmerBox(modifier: Modifier = Modifier, cornerRadius: Dp = 16.dp) {
    val transition = rememberInfiniteTransition(label = "shimmer")
    val shimmerOffset by transition.animateFloat(
        initialValue = -300f, targetValue = 300f,
        animationSpec = infiniteRepeatable(tween(1400, easing = LinearEasing), RepeatMode.Restart),
        label = "shimmerOffset"
    )
    Box(
        modifier = modifier.clip(RoundedCornerShape(cornerRadius)).background(
            Brush.linearGradient(
                colors = listOf(Color.White.copy(alpha = 0.04f), Color.White.copy(alpha = 0.10f), Color.White.copy(alpha = 0.04f)),
                start = Offset(shimmerOffset, 0f), end = Offset(shimmerOffset + 200f, 0f)
            )
        )
    )
}

/**
 * Glowing action button — primary CTA.
 */
@Composable
fun GlowingButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    glowColor: Color = IceBlueGlow,
    content: @Composable RowScope.() -> Unit
) {
    val shape = RoundedCornerShape(20.dp)
    Row(
        modifier = modifier
            .graphicsLayer {
                shadowElevation = 28f; this.shape = shape
                ambientShadowColor = glowColor; spotShadowColor = glowColor
            }
            .clip(shape)
            .background(Brush.horizontalGradient(listOf(IceBlue, IceBlueDark)))
            .clickable(onClick = onClick)
            .padding(horizontal = 28.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
        content = content
    )
}

/**
 * Delete confirmation dialog with liquid glass styling.
 */
@Composable
fun LiquidGlassDeleteDialog(
    title: String,
    message: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    androidx.compose.material3.AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title, color = TextPrimary, fontWeight = FontWeight.Bold) },
        text = { Text(message, color = TextSecondary) },
        confirmButton = {
            androidx.compose.material3.TextButton(onClick = { onConfirm(); onDismiss() }) {
                Text("Delete", color = DangerRed, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            androidx.compose.material3.TextButton(onClick = onDismiss) {
                Text("Cancel", color = TextTertiary)
            }
        },
        containerColor = SurfaceCard,
        shape = RoundedCornerShape(24.dp),
        tonalElevation = 0.dp
    )
}
