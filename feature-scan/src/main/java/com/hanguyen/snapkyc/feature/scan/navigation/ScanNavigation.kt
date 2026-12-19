package com.hanguyen.snapkyc.feature.scan.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.hanguyen.snapkyc.feature.scan.ScanRoute

const val SCAN_ROUTE = "scan"

fun NavGraphBuilder.scanScreen(onContinue: () -> Unit) {
    composable(SCAN_ROUTE) { ScanRoute(onContinue = onContinue) }
}
