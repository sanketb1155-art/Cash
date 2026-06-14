// ai-agent-app/app/src/main/java/com/aiagent/di/OnnxModule.kt
package com.aiagent.di

import android.content.Context
import ai.onnxruntime.OrtEnvironment
import ai.onnxruntime.OrtSession
import com.aiagent.utils.Constants
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import java.nio.ByteBuffer
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object OnnxModule {

    @Provides
    @Singleton
    fun provideOrtSession(@ApplicationContext context: Context): OrtSession? {
        return try {
            val env = OrtEnvironment.getEnvironment()
            // Load model from assets; real implementation would handle this properly
            val modelBytes = context.assets.open(Constants.ONNX_MODEL_PATH).readBytes()
            env.createSession(ByteBuffer.wrap(modelBytes))
        } catch (e: Exception) {
            null
        }
    }
}