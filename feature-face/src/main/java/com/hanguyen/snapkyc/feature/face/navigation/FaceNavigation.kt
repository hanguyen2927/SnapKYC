package com.hanguyen.snapkyc.feature.face.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.hanguyen.snapkyc.feature.face.FaceRoute

const val FACE_ROUTE = "face"

fun NavGraphBuilder.faceScreen(onBack: () -> Unit) {
    composable(FACE_ROUTE) { FaceRoute(onBack = onBack) }
}
