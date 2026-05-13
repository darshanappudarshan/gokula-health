package com.gokulahealth.ui.theme

import androidx.compose.ui.graphics.Color

// Background gradient — deep dark for liquid glass contrast
val BackgroundDark = Color(0xFF050A15)
val BackgroundDarkEnd = Color(0xFF0A1628)

// Liquid Glass surfaces
val GlassSurface = Color.White.copy(alpha = 0.06f)
val GlassBorder = Color.White.copy(alpha = 0.12f)
val GlassSurfaceLight = Color.White.copy(alpha = 0.10f)
val GlassHighlight = Color.White.copy(alpha = 0.18f)
val GlassInnerGlow = Color.White.copy(alpha = 0.04f)

// Accent colors — vivid for glass contrast
val IceBlue = Color(0xFF64D2FF)
val IceBlueDark = Color(0xFF0A84FF)
val IceBlueGlow = Color(0xFF64D2FF).copy(alpha = 0.35f)

val HealthGreen = Color(0xFF30D158)
val HealthGreenDark = Color(0xFF248A3D)

val AlertAmber = Color(0xFFFFD60A)
val AlertAmberDark = Color(0xFFC79200)

val DangerRed = Color(0xFFFF453A)
val DangerRedDark = Color(0xFFD70015)

// Text — Apple-style hierarchy
val TextPrimary = Color.White
val TextSecondary = Color.White.copy(alpha = 0.65f)
val TextTertiary = Color.White.copy(alpha = 0.40f)

// Surface variants
val SurfaceCard = Color(0xFF0F1A2E)
val SurfaceDim = Color(0xFF0A1020)

// Status colors
val StatusDone = Color(0xFF30D158)
val StatusUpcoming = Color(0xFFFFD60A)
val StatusOverdue = Color(0xFFFF453A)

// Chart colors
val ChartLine = IceBlue
val ChartFill = IceBlue.copy(alpha = 0.15f)
val ChartGrid = Color.White.copy(alpha = 0.06f)

// Liquid Glass specific
val LiquidGlassBg = Color(0xFF0D1B2A)
val LiquidGlassOverlay = Color.White.copy(alpha = 0.07f)
val LiquidGlassEdge = Color.White.copy(alpha = 0.14f)
val LiquidGlassRefraction = Color(0xFF64D2FF).copy(alpha = 0.06f)
