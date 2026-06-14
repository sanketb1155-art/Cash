// ai-agent-app/app/src/main/java/com/aiagent/service/ScreenCaptureHelper.kt
package com.aiagent.service

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.PixelFormat
import android.hardware.display.DisplayManager
import android.hardware.display.VirtualDisplay
import android.media.ImageReader
import android.media.projection.MediaProjection
import android.media.projection.MediaProjectionManager
import android.os.Handler
import android.os.Looper
import android.util.DisplayMetrics
import android.view.WindowManager
import com.aiagent.utils.Constants
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume

/**
 * Helper to request and handle MediaProjection for user-approved screen capture.
 * Only captures a single screenshot on demand.
 */
class ScreenCaptureHelper(private val context: Context) {

    private var mediaProjection: MediaProjection? = null

    suspend fun requestScreenCapture(activity: Activity): MediaProjection? =
        suspendCancellableCoroutine { cont ->
            val manager = context.getSystemService(Context.MEDIA_PROJECTION_SERVICE) as MediaProjectionManager
            activity.startActivityForResult(
                manager.createScreenCaptureIntent(),
                Constants.MEDIA_PROJECTION_REQUEST_CODE
            )
            // The result will be delivered to the Activity; we need to handle it there.
            // For simplicity, we assume the Activity will call onCaptureResult.
            // This is not a fully suspendable approach, but kept for brevity.
            // In production, use a callback or ActivityResultLauncher.
            cont.resume(null)
        }

    fun onActivityResult(resultCode: Int, data: Intent?) {
        if (resultCode == Activity.RESULT_OK && data != null) {
            val manager = context.getSystemService(Context.MEDIA_PROJECTION_SERVICE) as MediaProjectionManager
            mediaProjection = manager.getMediaProjection(resultCode, data)
        }
    }

    suspend fun captureScreen(): Bitmap? {
        val projection = mediaProjection ?: return null
        val metrics = DisplayMetrics()
        val wm = context.getSystemService(Context.WINDOW_SERVICE) as WindowManager
        wm.defaultDisplay.getMetrics(metrics)
        val width = metrics.widthPixels
        val height = metrics.heightPixels
        val density = metrics.densityDpi

        val imageReader = ImageReader.newInstance(width, height, PixelFormat.RGBA_8888, 2)
        val virtualDisplay: VirtualDisplay = projection.createVirtualDisplay(
            "ScreenCapture",
            width, height, density,
            DisplayManager.VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR,
            imageReader.surface, null, Handler(Looper.getMainLooper())
        )

        return suspendCancellableCoroutine { cont ->
            imageReader.setOnImageAvailableListener({ reader ->
                val image = reader.acquireLatestImage()
                if (image != null) {
                    val planes = image.planes
                    val buffer = planes[0].buffer
                    val pixelStride = planes[0].pixelStride
                    val rowStride = planes[0].rowStride
                    val rowPadding = rowStride - pixelStride * width
                    val bitmap = Bitmap.createBitmap(
                        width + rowPadding / pixelStride, height, Bitmap.Config.ARGB_8888
                    )
                    bitmap.copyPixelsFromBuffer(buffer)
                    image.close()
                    cont.resume(bitmap)
                } else {
                    cont.resume(null)
                }
                reader.close()
                virtualDisplay.release()
            }, Handler(Looper.getMainLooper()))
        }
    }

    fun release() {
        mediaProjection?.stop()
        mediaProjection = null
    }
}