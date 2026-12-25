package com.hanguyen.snapkyc.feature.scan.camera

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings
import androidx.activity.compose.LocalActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.compose.CameraXViewfinder
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hanguyen.snapkyc.feature.scan.R
import kotlin.math.roundToInt

@Composable
fun CameraScreen(viewModel: CameraViewModel = hiltViewModel()) {
    val context = LocalContext.current
    val activity = LocalActivity.current

    var permission by rememberSaveable {
        mutableStateOf(
            if (context.hasCameraPermission()) CameraPermission.Granted
            else CameraPermission.NotAsked
        )
    }

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        permission = when {
            granted -> CameraPermission.Granted
            activity != null && ActivityCompat.shouldShowRequestPermissionRationale(
                activity, Manifest.permission.CAMERA
            ) -> CameraPermission.Denied

            else -> CameraPermission.PermanentlyDenied
        }
    }
    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) {
        if (context.hasCameraPermission()) permission = CameraPermission.Granted
    }

    when (permission) {
        CameraPermission.Granted -> CameraContent(viewModel)
        CameraPermission.NotAsked,
        CameraPermission.Denied -> PermissionContent(
            message = stringResource(
                if (permission == CameraPermission.NotAsked)
                    R.string.camera_permission_rationale_initial
                else
                    R.string.camera_permission_rationale_denied
            ),
            buttonText = stringResource(
                if (permission == CameraPermission.NotAsked)
                    R.string.camera_permission_allow
                else
                    R.string.camera_permission_retry
            ),
            onClick = { launcher.launch(Manifest.permission.CAMERA) },
        )

        CameraPermission.PermanentlyDenied -> PermissionContent(
            message = stringResource(R.string.camera_permission_permanently_denied),
            buttonText = stringResource(R.string.camera_permission_open_settings),
            onClick = { context.openAppSettings() },
        )
    }
}

@Composable
private fun CameraContent(viewModel: CameraViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current   // androidx.lifecycle.compose

    LaunchedEffect(lifecycleOwner) {
        viewModel.bindToCamera(context.applicationContext, lifecycleOwner)
    }

    CameraPreview(uiState = uiState)
}

@Composable
internal fun CameraPreview(uiState: CameraUiState, modifier: Modifier = Modifier) {
    Box(
        modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        uiState.surfaceRequest?.let {
            CameraXViewfinder(surfaceRequest = it, modifier = Modifier.fillMaxSize())
        }
        uiState.ocr?.let {
            OcrOverlay(ocr = it, modifier = Modifier.fillMaxSize())
        }
        uiState.frameInfo?.let { info ->
            Text(
                text = stringResource(
                    R.string.camera_frame_info,
                    info.width,
                    info.height,
                    info.rotation,
                    info.fps.roundToInt(),
                ),
                color = Color.White,
                style = MaterialTheme.typography.labelMedium,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .statusBarsPadding()
                    .padding(12.dp)
                    .background(Color.Black.copy(alpha = 0.6f), RoundedCornerShape(6.dp))
                    .padding(horizontal = 8.dp, vertical = 4.dp),
            )
        }
    }
}

@Composable
private fun PermissionContent(message: String, buttonText: String, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(message, textAlign = TextAlign.Center)
        Spacer(Modifier.height(16.dp))
        Button(onClick = onClick) { Text(buttonText) }
    }
}

private fun Context.hasCameraPermission() =
    ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) ==
            PackageManager.PERMISSION_GRANTED

private fun Context.openAppSettings() {
    startActivity(
        Intent(
            Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
            Uri.fromParts("package", packageName, null)
        )
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    )
}
