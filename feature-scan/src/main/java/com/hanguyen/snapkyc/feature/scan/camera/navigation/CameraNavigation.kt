package com.hanguyen.snapkyc.feature.scan.camera.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.hanguyen.snapkyc.feature.scan.ScanRoute
import com.hanguyen.snapkyc.feature.scan.camera.CameraScreen

const val CAMERA_ROUTE = "camera"

fun NavGraphBuilder.cameraScreen() {
    composable(CAMERA_ROUTE) { CameraScreen()  }
}
