// ai-agent-app/app/src/main/java/com/aiagent/ui/CommandDialog.kt
package com.aiagent.ui

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.window.Dialog

@Composable
fun CommandDialog(
    onDismiss: () -> Unit,
    onCommand: (String) -> Unit
) {
    var text by remember { mutableStateOf(TextFieldValue("")) }

    Dialog(onDismissRequest = onDismiss) {
        Card {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Enter command (English or Hindi)")
                OutlinedTextField(
                    value = text,
                    onValueChange = { text = it },
                    label = { Text("Command") }
                )
                Row {
                    TextButton(onClick = onDismiss) { Text("Cancel") }
                    TextButton(onClick = {
                        if (text.text.isNotBlank()) {
                            onCommand(text.text)
                        }
                    }) { Text("Send") }
                }
            }
        }
    }
}