package com.hanguyen.snapkyc.feature.scan.camera

import android.util.Log
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import com.hanguyen.snapkyc.feature.scan.domain.OcrResult
import com.hanguyen.snapkyc.feature.scan.domain.TextRecognizer

class OcrAnalyzer(
    private val onFrameInfo: (FrameInfo) -> Unit,
    private val recognizer: TextRecognizer<ImageProxy>,
    private val onOcrResult: (OcrResult) -> Unit,
    private val fpsCounter: FpsCounter = FpsCounter(),
    private val minEmitIntervalNanos: Long = 250_000_000L,
) : ImageAnalysis.Analyzer {

    private var lastEmitNanos: Long? = null

    override fun analyze(image: ImageProxy) {

        val timestamp = image.imageInfo.timestamp
        val fps = fpsCounter.onFrame(timestamp)

        val last = lastEmitNanos
        if (last == null || timestamp - last >= minEmitIntervalNanos) {
            lastEmitNanos = timestamp
            onFrameInfo(
                FrameInfo(
                    width = image.width,
                    height = image.height,
                    rotation = image.imageInfo.rotationDegrees,
                    fps = fps,
                )
            )
        }
        recognizer.recognize(image) { result ->
            image.close()
            result.onSuccess(onOcrResult)
                .onFailure {
                    Log.w("OcrAnalyzer", "OCR failed: ${(it.cause ?: it).javaClass.simpleName}")
                }
        }
    }

    fun reset() {
        fpsCounter.reset()
        lastEmitNanos = null
    }
}
