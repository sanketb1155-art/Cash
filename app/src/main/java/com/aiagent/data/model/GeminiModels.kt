// ai-agent-app/app/src/main/java/com/aiagent/data/model/GeminiModels.kt
package com.aiagent.data.model

data class GeminiResponse(
    val candidates: List<Candidate>
) {
    data class Candidate(
        val content: Content
    )
    data class Content(
        val parts: List<Part>
    )
    data class Part(
        val text: String
    )
}