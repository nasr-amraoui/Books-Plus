package com.app.booksplus.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBackIosNew
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.app.booksplus.ui.components.*

@Composable
fun SettingsScreen(onBack: () -> Unit) {
    var darkMode by remember { mutableStateOf(false) }
    var sepiaMode by remember { mutableStateOf(false) }
    var fontSize by remember { mutableFloatStateOf(16f) }
    var dailyGoal by remember { mutableIntStateOf(20) }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            FolioTopBar(
                title = "Settings",
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.Outlined.ArrowBackIosNew,
                            contentDescription = "Back",
                            modifier = Modifier.size(18.dp),
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            // ── Reading ────────────────────────────────────────────────────
            SettingsSection(title = "Reading") {
                SettingsRow(label = "Font size", value = "${fontSize.toInt()}px") {
                    Slider(
                        value = fontSize,
                        onValueChange = { fontSize = it },
                        valueRange = 12f..24f,
                        steps = 5,
                        modifier = Modifier.width(120.dp),
                        colors = SliderDefaults.colors(
                            thumbColor       = MaterialTheme.colorScheme.primary,
                            activeTrackColor = MaterialTheme.colorScheme.primary
                        )
                    )
                }
                FolioDivider()
                SettingsRow(label = "Line spacing", value = "Comfortable")
                FolioDivider()
                SettingsToggleRow(label = "Dark mode", checked = darkMode) { darkMode = it }
                FolioDivider()
                SettingsToggleRow(label = "Sepia tone", checked = sepiaMode) { sepiaMode = it }
            }

            Spacer(Modifier.height(24.dp))

            // ── Goals ──────────────────────────────────────────────────────
            SettingsSection(title = "Goals") {
                SettingsRow(label = "Daily reading goal", value = "$dailyGoal min") {
                    Slider(
                        value = dailyGoal.toFloat(),
                        onValueChange = { dailyGoal = it.toInt() },
                        valueRange = 5f..60f,
                        steps = 10,
                        modifier = Modifier.width(120.dp),
                        colors = SliderDefaults.colors(
                            thumbColor       = MaterialTheme.colorScheme.primary,
                            activeTrackColor = MaterialTheme.colorScheme.primary
                        )
                    )
                }
                FolioDivider()
                SettingsRow(label = "Current streak", value = "7 days")
            }

            Spacer(Modifier.height(24.dp))

            // ── Storage ────────────────────────────────────────────────────
            SettingsSection(title = "Storage") {
                SettingsRow(label = "Books stored", value = "3 books")
                FolioDivider()
                SettingsRow(label = "Storage used", value = "42 MB")
                FolioDivider()
                SettingsRow(label = "Clear cache", value = "") {
                    TextButton(
                        onClick = { },
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Text(
                            text = "Clear",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Spacer(Modifier.height(40.dp))
        }
    }
}

@Composable
fun SettingsSection(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column {
        SectionLabel(
            text = title,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
        )
        FolioDivider()
        content()
    }
}

@Composable
fun SettingsRow(
    label: String,
    value: String,
    control: (@Composable () -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.weight(1f)
        )
        if (control != null) {
            control()
        } else {
            Text(
                text = value,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun SettingsToggleRow(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onBackground
        )
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor  = MaterialTheme.colorScheme.onPrimary,
                checkedTrackColor  = MaterialTheme.colorScheme.primary,
                uncheckedThumbColor = MaterialTheme.colorScheme.onSurfaceVariant,
                uncheckedTrackColor = MaterialTheme.colorScheme.surfaceVariant,
                uncheckedBorderColor = MaterialTheme.colorScheme.outline
            ),
            modifier = Modifier.size(width = 44.dp, height = 26.dp)
        )
    }
}
