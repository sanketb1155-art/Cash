// ai-agent-app/app/src/main/java/com/aiagent/data/model/AgentAction.kt
package com.aiagent.data.model

/**
 * Represents a suggested action for the user to approve.
 * No automation happens without user confirmation.
 */
sealed class AgentAction {
    data class OpenApp(val packageName: String) : AgentAction()
    data class Navigate(val destination: String) : AgentAction()
    data class SetReminder(val title: String, val delayMinutes: Long) : AgentAction()
    data class SummarizeContent(val content: String) : AgentAction()
    data class GameSuggestion(val suggestion: String) : AgentAction()
    object None : AgentAction()
}