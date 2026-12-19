package com.hanguyen.snapkyc.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.hanguyen.feature_face.navigation.FACE_ROUTE
import com.hanguyen.feature_face.navigation.faceScreen
import com.hanguyen.feature_scan.navigation.SCAN_ROUTE
import com.hanguyen.feature_scan.navigation.scanScreen

@Composable
fun SnapKycNavHost(navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = SCAN_ROUTE) {
        scanScreen(onContinue = { navController.navigate(FACE_ROUTE) { launchSingleTop = true } })
        faceScreen(onBack = { navController.popBackStack() })
    }
}