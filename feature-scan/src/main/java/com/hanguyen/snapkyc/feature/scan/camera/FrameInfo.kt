package com.hanguyen.snapkyc.feature.scan.camera

data class FrameInfo(
    val width: Int, // imageProxy.width
    val height: Int, // imageProxy.height
    val rotation: Int, // imageProxy.imageInfo.rotationDegrees (0/90/180/270)
    val fps: Float // from FpsCounter
)
