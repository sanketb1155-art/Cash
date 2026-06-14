// ai-agent-app/app/src/main/java/com/aiagent/data/db/entity/CustomWorkflow.kt
package com.aiagent.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "custom_workflows")
data class CustomWorkflow(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val stepsJson: String // JSON of workflow steps
)