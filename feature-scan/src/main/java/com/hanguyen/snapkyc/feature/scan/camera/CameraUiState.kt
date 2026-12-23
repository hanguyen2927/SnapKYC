package com.hanguyen.snapkyc.feature.scan.camera

import androidx.camera.core.SurfaceRequest
import com.hanguyen.snapkyc.feature.scan.domain.OcrResult

data class CameraUiState(
    val surfaceRequest: SurfaceRequest? = null,
    val frameInfo: FrameInfo? = null,
    val ocr: OcrResult? = null
)
