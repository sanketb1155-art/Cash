// ai-agent-app/app/src/main/java/com/aiagent/data/db/dao/ConversationHistoryDao.kt
package com.aiagent.data.db.dao

import androidx.room.*
import com.aiagent.data.db.entity.ConversationHistory
import kotlinx.coroutines.flow.Flow

@Dao
interface ConversationHistoryDao {
    @Query("SELECT * FROM conversation_history ORDER BY timestamp DESC")
    fun getAll(): Flow<List<ConversationHistory>>

    @Insert
    suspend fun insert(entry: ConversationHistory)

    @Delete
    suspend fun delete(entry: ConversationHistory)
}