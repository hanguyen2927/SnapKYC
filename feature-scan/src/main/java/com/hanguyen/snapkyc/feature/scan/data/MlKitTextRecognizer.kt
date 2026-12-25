package com.hanguyen.snapkyc.feature.scan.data

import androidx.annotation.OptIn
import androidx.camera.core.ExperimentalGetImage
import androidx.camera.core.ImageProxy
import com.hanguyen.snapkyc.feature.scan.domain.OcrResult
import com.hanguyen.snapkyc.feature.scan.domain.TextRecognizer
import javax.inject.Inject
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.Text
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import com.hanguyen.snapkyc.feature.scan.domain.RecognizedLine
import com.hanguyen.snapkyc.feature.scan.domain.TextBox
import java.util.concurrent.Executor

class MlKitTextRecognizer @Inject constructor() : TextRecognizer<ImageProxy> {
    private val client = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)

    // Runs the callback on whichever thread calls it, instead of the main thread.
    private val directExecutor = Executor { it.run() }

    @OptIn(ExperimentalGetImage::class)
    override fun recognize(
        frame: ImageProxy,
        onResult: (Result<OcrResult>) -> Unit
    ) {
        // 1. Get the camera image
        val mediaImage = frame.image
        if (mediaImage == null) {
            onResult(Result.failure(IllegalStateException("Frame has no image")))
            return
        }
        // 2. Work out the upright size
        val rotation = frame.imageInfo.rotationDegrees
        val isSideways = rotation == 90 || rotation == 270
        val uprightWidth = if (isSideways) frame.height else frame.width
        val uprightHeight = if (isSideways) frame.width else frame.height

        // 3. Start OCR
        val task = try {
            client.process(InputImage.fromMediaImage(mediaImage, rotation))
        } catch (e: Exception) {
            onResult(Result.failure(e))
            return
        }

        // 4. Report success or failure, exactly once
        task.addOnCompleteListener(directExecutor) { done ->
            onResult(runCatching { done.result.toOcrResult(uprightWidth, uprightHeight) })
        }
    }

    override fun close() {
        client.close()
    }

    private fun Text.toOcrResult(imageWidth: Int, imageHeight: Int) = OcrResult(
        lines = textBlocks
            .flatMap { block -> block.lines }
            .mapNotNull { line ->
                val rect = line.boundingBox ?: return@mapNotNull null
                RecognizedLine(
                    text = line.text,
                    box = TextBox(
                        left = rect.left.toFloat(),
                        top = rect.top.toFloat(),
                        right = rect.right.toFloat(),
                        bottom = rect.bottom.toFloat(),
                    ),
                    confidence = line.confidence,
                )
            },
        imageWidth = imageWidth,
        imageHeight = imageHeight,
    )
}
