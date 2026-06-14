// ai-agent-app/app/src/main/java/com/aiagent/di/AppModule.kt
package com.aiagent.di

import android.content.Context
import com.aiagent.service.ScreenCaptureHelper
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideScreenCaptureHelper(@ApplicationContext context: Context): ScreenCaptureHelper {
        return ScreenCaptureHelper(context)
    }
}