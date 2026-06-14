// ai-agent-app/app/src/main/java/com/aiagent/ui/MainScreen.kt
package com.aiagent.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun MainScreen(
    onRequestOverlayPermission: () -> Unit,
    onRequestAccessibility: () -> Unit,
    onRequestBatteryOptimization: () -> Unit,
    viewModel: MainViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    var showCommandDialog by remember { mutableStateOf(false) }
    var showSettings by remember { mutableStateOf(false) }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { showCommandDialog = true }) {
                Icon(Icons.Default.Settings, contentDescription = "Command")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(onClick = onRequestOverlayPermission) {
                Text("Enable Overlay")
            }
            Button(onClick = onRequestAccessibility) {
                Text("Enable Accessibility")
            }
            Button(onClick = onRequestBatteryOptimization) {
                Text("Ignore Battery Optimizations")
            }

            if (state.isProcessing) {
                CircularProgressIndicator()
            } else {
                Text(text = state.responseText.ifEmpty { "No response yet" })
                state.suggestedAction.let { action ->
                    if (action !is com.aiagent.data.model.AgentAction.None) {
                        Text("Suggested action: $action")
                        Button(onClick = { /* confirm action */ }) {
                            Text("Execute")
                        }
                    }
                }
            }
        }
    }

    if (showCommandDialog) {
        CommandDialog(
            onDismiss = { showCommandDialog = false },
            onCommand = { command ->
                viewModel.processCommand(command)
                showCommandDialog = false
            }
        )
    }
}