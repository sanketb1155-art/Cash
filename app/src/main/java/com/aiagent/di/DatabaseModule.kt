// ai-agent-app/app/src/main/java/com/aiagent/di/DatabaseModule.kt
package com.aiagent.di

import android.content.Context
import androidx.room.Room
import com.aiagent.data.db.AppDatabase
import com.aiagent.data.db.dao.ConversationHistoryDao
import com.aiagent.data.db.dao.CustomWorkflowDao
import com.aiagent.data.db.dao.UserPreferencesDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "ai_agent_db"
        ).build()
    }

    @Provides
    fun provideUserPreferencesDao(db: AppDatabase): UserPreferencesDao = db.userPreferencesDao()

    @Provides
    fun provideConversationHistoryDao(db: AppDatabase): ConversationHistoryDao = db.conversationHistoryDao()

    @Provides
    fun provideCustomWorkflowDao(db: AppDatabase): CustomWorkflowDao = db.customWorkflowDao()
}