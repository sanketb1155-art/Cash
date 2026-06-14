// ai-agent-app/app/src/main/java/com/aiagent/ui/SettingsScreen.kt
package com.aiagent.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SettingsScreen(
    onNavigateBack: () -> Unit,
    onRequestOverlayPermission: () -> Unit,
    onRequestAccessibility: () -> Unit,
    onRequestBatteryOptimization: () -> Unit
) {
    Scaffold {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Settings", style = MaterialTheme.typography.headlineSmall)
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = onRequestOverlayPermission) {
                Text("Grant Overlay Permission")
            }
            Button(onClick = onRequestAccessibility) {
                Text("Enable Accessibility Service")
            }
            Button(onClick = onRequestBatteryOptimization) {
                Text("Disable Battery Optimization")
            }
        }
    }
}