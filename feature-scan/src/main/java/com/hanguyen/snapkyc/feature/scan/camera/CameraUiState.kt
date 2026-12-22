package com.hanguyen.snapkyc.feature.scan.camera

import androidx.camera.core.SurfaceRequest

data class CameraUiState(
    val surfaceRequest: SurfaceRequest? = null,
    val frameInfo: FrameInfo? = null
)
