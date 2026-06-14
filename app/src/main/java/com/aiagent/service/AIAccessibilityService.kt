// ai-agent-app/app/src/main/java/com/aiagent/service/AIAccessibilityService.kt
package com.aiagent.service

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/**
 * Accessibility service enabled only with explicit user consent.
 * It does NOT perform any autonomous actions. It only provides
 * screen content upon user request for the AI to analyze.
 */
class AIAccessibilityService : AccessibilityService() {

    companion object {
        val screenContentFlow = MutableStateFlow<AccessibilityNodeInfo?>(null)
        val instance: AIAccessibilityService? get() = _instance
        private var _instance: AIAccessibilityService? = null
    }

    override fun onServiceConnected() {
        super.onServiceConnected()
        _instance = this
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // Only update when window state changes
        if (event?.eventType == AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) {
            rootInActiveWindow?.let {
                screenContentFlow.value = it
            }
        }
    }

    override fun onInterrupt() {
        _instance = null
    }

    override fun onDestroy() {
        super.onDestroy()
        _instance = null
    }

    /**
     * Retrieves a fresh snapshot of the current window's accessibility tree.
     * Used only when the user explicitly requests screen reading.
     */
    fun getCurrentRoot(): AccessibilityNodeInfo? {
        return rootInActiveWindow
    }
}