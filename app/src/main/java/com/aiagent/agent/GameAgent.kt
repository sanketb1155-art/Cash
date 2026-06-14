// ai-agent-app/app/src/main/java/com/aiagent/agent/GameAgent.kt
package com.aiagent.agent

import com.aiagent.data.model.VisionAnalysisResult
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Educational game analysis only. No automation.
 */
@Singleton
class GameAgent @Inject constructor() {

    data class GameAnalysis(
        val explanation: String,
        val suggestion: String
    )

    fun analyzeGameState(screen: VisionAnalysisResult): GameAnalysis {
        // Simplified heuristic: if "chess" appears, give a basic analysis
        val text = screen.fullText.lowercase()
        return if (text.contains("chess")) {
            GameAnalysis(
                explanation = "I see a chess board. Based on the OCR, the current position seems balanced.",
                suggestion = "Consider developing your knights early."
            )
        } else {
            GameAnalysis(
                explanation = "Detected a game interface. Providing general advice.",
                suggestion = "Focus on controlling the center."
            )
        }
    }
}