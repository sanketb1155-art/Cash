// ai-agent-app/app/src/main/java/com/aiagent/data/db/dao/UserPreferencesDao.kt
package com.aiagent.data.db.dao

import androidx.room.*
import com.aiagent.data.db.entity.UserPreferences
import kotlinx.coroutines.flow.Flow

@Dao
interface UserPreferencesDao {
    @Query("SELECT * FROM user_preferences WHERE id = 1")
    fun observe(): Flow<UserPreferences?>

    @Query("SELECT * FROM user_preferences WHERE id = 1")
    suspend fun get(): UserPreferences?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdate(prefs: UserPreferences)
}