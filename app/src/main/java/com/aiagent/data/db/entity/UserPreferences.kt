// ai-agent-app/app/src/main/java/com/aiagent/data/db/entity/UserPreferences.kt
package com.aiagent.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_preferences")
data class UserPreferences(
    @PrimaryKey val id: Int = 1,
    val language: String = "en", // "en" or "hi"
    val voiceEnabled: Boolean = true,
    val batteryOptimizationIgnored: Boolean = false
)