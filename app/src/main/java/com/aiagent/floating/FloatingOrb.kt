// ai-agent-app/app/src/main/java/com/aiagent/floating/FloatingOrb.kt
package com.aiagent.floating

import android.content.Context
import android.content.Intent
import android.graphics.PixelFormat
import android.view.Gravity
import android.view.WindowManager
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Android
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.unit.dp
import com.aiagent.MainActivity

/**
 * A floating orb overlay that the user can tap to open the AI command interface.
 */
class FloatingOrb(private val context: Context) {

    private val windowManager = context.getSystemService(Context.WINDOW_SERVICE) as WindowManager
    private var added = false

    private val params = WindowManager.LayoutParams(
        WindowManager.LayoutParams.WRAP_CONTENT,
        WindowManager.LayoutParams.WRAP_CONTENT,
        WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
        WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
        PixelFormat.TRANSLUCENT
    ).apply {
        gravity = Gravity.TOP or Gravity.START
        x = 100
        y = 200
    }

    private val composeView = ComposeView(context).apply {
        setContent {
            OrbContent()
        }
    }

    fun show() {
        if (!added) {
            windowManager.addView(composeView, params)
            added = true
        }
    }

    fun hide() {
        if (added) {
            windowManager.removeView(composeView)
            added = false
        }
    }

    @Composable
    private fun OrbContent() {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primary)
                .then(
                    Modifier.let { mod ->
                        // Make clickable; in a real overlay, we'd set a touch listener on the view
                        mod
                    }
                )
        ) {
            Icon(
                Icons.Default.Android,
                contentDescription = "AI Agent",
                tint = Color.White,
                modifier = Modifier.size(32.dp)
            )
        }
    }

    // In production, set OnTouchListener for drag & tap, here tap opens app.
    init {
        composeView.setOnClickListener {
            val intent = Intent(context, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK
            }
            context.startActivity(intent)
        }
    }
}