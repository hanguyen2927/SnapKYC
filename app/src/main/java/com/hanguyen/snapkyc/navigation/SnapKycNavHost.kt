package com.hanguyen.snapkyc.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.hanguyen.snapkyc.feature.face.navigation.FACE_ROUTE
import com.hanguyen.snapkyc.feature.face.navigation.faceScreen
import com.hanguyen.snapkyc.feature.scan.camera.navigation.CAMERA_ROUTE
import com.hanguyen.snapkyc.feature.scan.camera.navigation.cameraScreen
import com.hanguyen.snapkyc.feature.scan.navigation.scanScreen

@Composable
fun SnapKycNavHost(navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = CAMERA_ROUTE) {
        cameraScreen()
        // TODO(day 6): Scan → Camera → Face flow
        scanScreen(onContinue = { navController.navigate(FACE_ROUTE) { launchSingleTop = true } })
        faceScreen(onBack = { navController.popBackStack() })
    }
}