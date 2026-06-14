// ai-agent-app/app/src/main/java/com/aiagent/data/model/VisionAnalysisResult.kt
package com.aiagent.data.model

import android.graphics.Point
import android.graphics.Rect

data class VisionAnalysisResult(
    val fullText: String,
    val textBlocks: List<TextBlock>
) {
    data class TextBlock(
        val text: String,
        val boundingBox: Rect?,
        val cornerPoints: List<Point>?
    )
}