// ai-agent-app/app/src/main/java/com/aiagent/agent/GeneralTaskAgent.kt
package com.aiagent.agent

import com.aiagent.data.model.AgentAction
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GeneralTaskAgent @Inject constructor() {

    fun parseAction(userCommand: String, aiResponse: String): AgentAction {
        val cmd = userCommand.lowercase()
        return when {
            cmd.contains("open app") -> {
                // Extract package name from context, simplified
                AgentAction.OpenApp("com.example.target")
            }
            cmd.contains("navigate") -> AgentAction.Navigate("destination")
            cmd.contains("remind") -> AgentAction.SetReminder("Reminder", 5)
            else -> AgentAction.None
        }
    }
}