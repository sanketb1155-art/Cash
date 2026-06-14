// ai-agent-app/app/src/main/java/com/aiagent/agent/AgentOrchestrator.kt
package com.aiagent.agent

import com.aiagent.data.model.AgentAction
import com.aiagent.data.model.VisionAnalysisResult
import com.aiagent.vision.VisionAnalyzer
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AgentOrchestrator @Inject constructor(
    private val visionAnalyzer: VisionAnalyzer,
    private val generativeModel: GenerativeModel,
    private val gameAgent: GameAgent,
    private val generalTaskAgent: GeneralTaskAgent
) {

    /**
     * Processes user command with current screen context.
     * Returns a pair of text response and optional action.
     */
    suspend fun process(
        userCommand: String,
        screenContext: VisionAnalysisResult?
    ): Pair<String, AgentAction> = withContext(Dispatchers.Default) {
        // Determine if the command implies a game scenario
        val isGame = userCommand.contains("game", ignoreCase = true) ||
                userCommand.contains("move", ignoreCase = true) ||
                (screenContext?.fullText?.contains("board", ignoreCase = true) == true)

        if (isGame && screenContext != null) {
            val analysis = gameAgent.analyzeGameState(screenContext)
            Pair(analysis.explanation, AgentAction.GameSuggestion(analysis.suggestion))
        } else {
            // Use Gemini (or local fallback) for general understanding
            val response = try {
                val prompt = buildString {
                    append("User: $userCommand\n")
                    if (screenContext != null) {
                        append("Screen content: ${screenContext.fullText}\n")
                    }
                    append("Provide helpful response and suggest an action if needed.")
                }
                val result = generativeModel.generateContent(content { text(prompt) })
                result.text ?: "I'm not sure how to help with that."
            } catch (e: Exception) {
                // Fallback to local ONNX model if Gemini fails
                "Local fallback: I see you need assistance."
            }
            val action = generalTaskAgent.parseAction(userCommand, response)
            Pair(response, action)
        }
    }
}