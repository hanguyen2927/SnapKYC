package com.hanguyen.snapkyc.feature.scan.camera

import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy

class FrameInfoAnalyzer(
    private val fpsCounter: FpsCounter = FpsCounter(),
    private val minEmitIntervalNanos: Long = 250_000_000L, // tối đa 4 lần/giây
    private val onFrameInfo: (FrameInfo) -> Unit,
) : ImageAnalysis.Analyzer {

    private var lastEmitNanos: Long? = null

    override fun analyze(image: ImageProxy) {
        try {
            val timestamp = image.imageInfo.timestamp
            val fps = fpsCounter.onFrame(timestamp)   // đếm MỌI frame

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
        } finally {
            image.close()   // luôn trả "khay" cho camera
        }
    }

    fun reset() {
        fpsCounter.reset()
        lastEmitNanos = null
    }
}
