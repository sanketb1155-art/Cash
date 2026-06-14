// ai-agent-app/app/src/main/java/com/aiagent/data/db/dao/CustomWorkflowDao.kt
package com.aiagent.data.db.dao

import androidx.room.*
import com.aiagent.data.db.entity.CustomWorkflow
import kotlinx.coroutines.flow.Flow

@Dao
interface CustomWorkflowDao {
    @Query("SELECT * FROM custom_workflows")
    fun getAll(): Flow<List<CustomWorkflow>>

    @Insert
    suspend fun insert(workflow: CustomWorkflow)

    @Update
    suspend fun update(workflow: CustomWorkflow)

    @Delete
    suspend fun delete(workflow: CustomWorkflow)
}