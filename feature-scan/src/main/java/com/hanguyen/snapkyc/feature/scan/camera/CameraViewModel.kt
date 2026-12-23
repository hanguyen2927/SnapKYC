package com.hanguyen.snapkyc.feature.scan.camera

import android.content.Context
import android.util.Size
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import androidx.camera.core.Preview
import androidx.camera.core.resolutionselector.AspectRatioStrategy
import androidx.camera.core.resolutionselector.ResolutionSelector
import androidx.camera.core.resolutionselector.ResolutionStrategy
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.lifecycle.awaitInstance
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ViewModel
import com.hanguyen.snapkyc.feature.scan.domain.TextRecognizer
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.concurrent.Executors
import javax.inject.Inject

@HiltViewModel
class CameraViewModel @Inject constructor(private val recognizer: TextRecognizer<ImageProxy>) :
    ViewModel() {
    private val _uiState = MutableStateFlow(CameraUiState())
    val uiState: StateFlow<CameraUiState> = _uiState.asStateFlow()

    private val analysisExecutor = Executors.newSingleThreadExecutor()

    private val analyzer = OcrAnalyzer(
        recognizer = recognizer,
        onFrameInfo = { info -> _uiState.update { it.copy(frameInfo = info) } },
        onOcrResult = { ocr -> _uiState.update { it.copy(ocr = ocr) } },
    )

    private val preview = Preview.Builder().setResolutionSelector(resolutionSelector().build()).build().apply {
        setSurfaceProvider { request ->
            _uiState.update { it.copy(surfaceRequest = request) }
        }
    }

    private val imageAnalysis = ImageAnalysis.Builder()
        .setResolutionSelector(
            resolutionSelector()                    // shape: 16:9
                .setResolutionStrategy(             // size: about 1280×720
                    ResolutionStrategy(
                        Size(1280, 720),
                        ResolutionStrategy.FALLBACK_RULE_CLOSEST_HIGHER_THEN_LOWER,
                    )
                )
                .build()
        )
        .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
        .build()
        .also { it.setAnalyzer(analysisExecutor, analyzer) }

    private fun resolutionSelector() = ResolutionSelector.Builder()
        .setAspectRatioStrategy(AspectRatioStrategy.RATIO_16_9_FALLBACK_AUTO_STRATEGY)

    suspend fun bindToCamera(appContext: Context, lifecycleOwner: LifecycleOwner) {
        val provider = ProcessCameraProvider.awaitInstance(appContext)
        provider.unbindAll()
        analyzer.reset()
        provider.bindToLifecycle(
            lifecycleOwner,
            CameraSelector.DEFAULT_BACK_CAMERA,
            preview,
            imageAnalysis,
        )
        try {
            awaitCancellation()
        } finally {
            provider.unbindAll()
            _uiState.update { it.copy(surfaceRequest = null, frameInfo = null, ocr = null) }
        }
    }

    override fun onCleared() {
        imageAnalysis.clearAnalyzer()
        recognizer.close()
        analysisExecutor.shutdown()
    }
}
