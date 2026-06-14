// ai-agent-app/app/src/main/java/com/aiagent/ui/MainViewModel.kt
package com.aiagent.ui

import android.app.Application
import android.graphics.Bitmap
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.aiagent.data.model.AgentAction
import com.aiagent.data.model.VisionAnalysisResult
import com.aiagent.data.repository.AppRepository
import com.aiagent.agent.AgentOrchestrator
import com.aiagent.service.ScreenCaptureHelper
import com.aiagent.vision.VisionAnalyzer
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    application: Application,
    private val orchestrator: AgentOrchestrator,
    private val visionAnalyzer: VisionAnalyzer,
    private val repository: AppRepository,
    private val screenCaptureHelper: ScreenCaptureHelper
) : AndroidViewModel(application) {

    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    fun processCommand(command: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isProcessing = true) }
            // Capture screen if permission granted (demo: use empty result)
            val screenBitmap: Bitmap? = try {
                screenCaptureHelper.captureScreen()
            } catch (e: Exception) { null }
            val visionResult: VisionAnalysisResult? = screenBitmap?.let {
                visionAnalyzer.analyze(it)
            }
            val (response, action) = orchestrator.process(command, visionResult)
            _uiState.update {
                it.copy(
                    isProcessing = false,
                    responseText = response,
                    suggestedAction = action
                )
            }
            // Save to history
            repository.addConversation(
                com.aiagent.data.db.entity.ConversationHistory(
                    userMessage = command,
                    agentResponse = response
                )
            )
        }
    }

    fun clearState() {
        _uiState.update { MainUiState() }
    }
}

data class MainUiState(
    val isProcessing: Boolean = false,
    val responseText: String = "",
    val suggestedAction: AgentAction = AgentAction.None
)