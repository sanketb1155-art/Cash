// ai-agent-app/app/src/main/java/com/aiagent/data/repository/AppRepository.kt
package com.aiagent.data.repository

import com.aiagent.data.db.dao.ConversationHistoryDao
import com.aiagent.data.db.dao.CustomWorkflowDao
import com.aiagent.data.db.dao.UserPreferencesDao
import com.aiagent.data.db.entity.ConversationHistory
import com.aiagent.data.db.entity.CustomWorkflow
import com.aiagent.data.db.entity.UserPreferences
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppRepository @Inject constructor(
    private val userPreferencesDao: UserPreferencesDao,
    private val conversationHistoryDao: ConversationHistoryDao,
    private val customWorkflowDao: CustomWorkflowDao
) {
    // User preferences
    fun observePreferences(): Flow<UserPreferences?> = userPreferencesDao.observe()
    suspend fun updatePreferences(prefs: UserPreferences) = userPreferencesDao.insertOrUpdate(prefs)

    // Conversation
    fun observeHistory(): Flow<List<ConversationHistory>> = conversationHistoryDao.getAll()
    suspend fun addConversation(entry: ConversationHistory) = conversationHistoryDao.insert(entry)
    suspend fun deleteConversation(entry: ConversationHistory) = conversationHistoryDao.delete(entry)

    // Custom workflows
    fun observeWorkflows(): Flow<List<CustomWorkflow>> = customWorkflowDao.getAll()
    suspend fun addWorkflow(workflow: CustomWorkflow) = customWorkflowDao.insert(workflow)
    suspend fun updateWorkflow(workflow: CustomWorkflow) = customWorkflowDao.update(workflow)
    suspend fun deleteWorkflow(workflow: CustomWorkflow) = customWorkflowDao.delete(workflow)
}