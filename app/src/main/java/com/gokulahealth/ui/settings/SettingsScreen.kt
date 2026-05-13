package com.gokulahealth.ui.settings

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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import com.gokulahealth.ui.cattle.GlassTextField
import com.gokulahealth.ui.components.LiquidGlassCard
import com.gokulahealth.ui.theme.*
import com.gokulahealth.util.Constants
import com.gokulahealth.util.dataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

@Composable
fun SettingsScreen() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var farmName by remember { mutableStateOf("") }
    var milkPrice by remember { mutableStateOf("") }
    var notificationsEnabled by remember { mutableStateOf(true) }
    var language by remember { mutableStateOf("English") }
    var loaded by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        val prefs = context.dataStore.data.first()
        farmName = prefs[stringPreferencesKey(Constants.PREF_FARM_NAME)] ?: ""
        milkPrice = (prefs[floatPreferencesKey(Constants.PREF_MILK_PRICE)] ?: Constants.DEFAULT_MILK_PRICE).toString()
        notificationsEnabled = prefs[booleanPreferencesKey(Constants.PREF_NOTIFICATIONS_ENABLED)] ?: true
        language = prefs[stringPreferencesKey(Constants.PREF_LANGUAGE)] ?: "English"
        loaded = true
    }

    fun save() {
        scope.launch {
            context.dataStore.edit { prefs ->
                prefs[stringPreferencesKey(Constants.PREF_FARM_NAME)] = farmName
                prefs[floatPreferencesKey(Constants.PREF_MILK_PRICE)] = milkPrice.toFloatOrNull() ?: Constants.DEFAULT_MILK_PRICE
                prefs[booleanPreferencesKey(Constants.PREF_NOTIFICATIONS_ENABLED)] = notificationsEnabled
                prefs[stringPreferencesKey(Constants.PREF_LANGUAGE)] = language
            }
        }
    }

    Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(BackgroundDark, BackgroundDarkEnd)))) {
        if (!loaded) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = IceBlue) }
        } else {
            Column(Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())) {
                Spacer(Modifier.height(20.dp))
                Text("Settings", style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.ExtraBold))
                Spacer(Modifier.height(20.dp))

                LiquidGlassCard {
                    Text("Farm Settings", style = MaterialTheme.typography.titleLarge, color = IceBlue)
                    Spacer(Modifier.height(12.dp))
                    GlassTextField(farmName, { farmName = it; save() }, "Farm Name", Icons.Rounded.Home)
                    Spacer(Modifier.height(12.dp))
                    GlassTextField(milkPrice, { milkPrice = it; save() }, "Milk Price (₹/liter)", Icons.Rounded.CurrencyRupee)
                }
                Spacer(Modifier.height(16.dp))

                LiquidGlassCard {
                    Text("Notifications", style = MaterialTheme.typography.titleLarge, color = IceBlue)
                    Spacer(Modifier.height(8.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("Enable Reminders", style = MaterialTheme.typography.bodyLarge, color = TextPrimary)
                        Switch(checked = notificationsEnabled, onCheckedChange = { notificationsEnabled = it; save() }, colors = SwitchDefaults.colors(checkedTrackColor = IceBlue))
                    }
                }
                Spacer(Modifier.height(16.dp))

                LiquidGlassCard {
                    Text("Language", style = MaterialTheme.typography.titleLarge, color = IceBlue)
                    Spacer(Modifier.height(8.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        listOf("English", "ಕನ್ನಡ").forEach { lang ->
                            FilterChip(
                                selected = language == lang, onClick = { language = lang; save() },
                                label = { Text(lang) },
                                colors = FilterChipDefaults.filterChipColors(selectedContainerColor = IceBlue.copy(alpha = 0.2f), selectedLabelColor = IceBlue)
                            )
                        }
                    }
                }
                Spacer(Modifier.height(16.dp))

                LiquidGlassCard {
                    Text("About", style = MaterialTheme.typography.titleLarge, color = IceBlue)
                    Spacer(Modifier.height(8.dp))
                    Text("Gokula-Health v1.0.0", style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
                    Text("Digital cattle health management for Indian dairy farmers", style = MaterialTheme.typography.bodySmall, color = TextTertiary)
                    Spacer(Modifier.height(4.dp))
                    Text("Made with ❤️ for rural India", style = MaterialTheme.typography.bodySmall, color = TextTertiary)
                }
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}
