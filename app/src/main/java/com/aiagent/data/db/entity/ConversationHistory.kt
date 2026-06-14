// ai-agent-app/app/src/main/java/com/aiagent/data/db/entity/ConversationHistory.kt
package com.aiagent.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "conversation_history")
data class ConversationHistory(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val timestamp: Long = System.currentTimeMillis(),
    val userMessage: String,
    val agentResponse: String
)