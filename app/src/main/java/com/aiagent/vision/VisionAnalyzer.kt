// ai-agent-app/app/src/main/java/com/aiagent/vision/VisionAnalyzer.kt
package com.aiagent.vision

import android.graphics.Bitmap
import com.aiagent.data.model.VisionAnalysisResult
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Converts screenshots into structured UI descriptions using ML Kit OCR.
 */
@Singleton
class VisionAnalyzer @Inject constructor() {

    private val recognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)

    suspend fun analyze(screenshot: Bitmap): VisionAnalysisResult = withContext(Dispatchers.Default) {
        val image = InputImage.fromBitmap(screenshot, 0)
        val result = recognizer.process(image).await()
        val textBlocks = result.textBlocks.map { block ->
            VisionAnalysisResult.TextBlock(
                text = block.text,
                boundingBox = block.boundingBox,
                cornerPoints = block.cornerPoints?.map { it }
            )
        }
        VisionAnalysisResult(
            fullText = result.text,
            textBlocks = textBlocks
        )
    }

    private suspend fun <T> com.google.android.gms.tasks.Task<T>.await(): T =
        suspendCancellableCoroutine { cont ->
            addOnSuccessListener { cont.resume(it) }
            addOnFailureListener { cont.resumeWithException(it) }
        }
}