package com.hanguyen.feature_scan.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.hanguyen.feature_scan.ScanRoute

const val SCAN_ROUTE = "scan"

fun NavGraphBuilder.scanScreen(onContinue: () -> Unit) {
    composable(SCAN_ROUTE) { ScanRoute(onContinue = onContinue) }
}
