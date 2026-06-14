// ai-agent-app/app/src/main/java/com/aiagent/data/db/AppDatabase.kt
package com.aiagent.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.aiagent.data.db.dao.ConversationHistoryDao
import com.aiagent.data.db.dao.CustomWorkflowDao
import com.aiagent.data.db.dao.UserPreferencesDao
import com.aiagent.data.db.entity.ConversationHistory
import com.aiagent.data.db.entity.CustomWorkflow
import com.aiagent.data.db.entity.UserPreferences

@Database(
    entities = [UserPreferences::class, ConversationHistory::class, CustomWorkflow::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userPreferencesDao(): UserPreferencesDao
    abstract fun conversationHistoryDao(): ConversationHistoryDao
    abstract fun customWorkflowDao(): CustomWorkflowDao
}