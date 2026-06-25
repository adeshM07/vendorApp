package com.l2b.vendor.feature.rental.presentation.screen.resumetask

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.feature.rental.presentation.screen.odometer.OdometerTaskCaptureLabels
import com.l2b.vendor.feature.rental.presentation.screen.odometer.OdometerTaskCaptureScreen
import com.l2b.vendor.feature.rental.presentation.state.OdometerCaptureStep
import com.l2b.vendor.feature.rental.presentation.viewmodel.OperatorResumeTaskViewModel

@Composable
fun OperatorResumeTaskScreen(
    onCloseClick: () -> Unit,
    onResumeCompleted: (bookingId: String) -> Unit = {},
    modifier: Modifier = Modifier,
    viewModel: OperatorResumeTaskViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
    ) { granted ->
        viewModel.onCameraPermissionResult(granted)
    }

    LaunchedEffect(Unit) {
        permissionLauncher.launch(Manifest.permission.CAMERA)
    }

    OdometerTaskCaptureScreen(
        labels = OdometerTaskCaptureLabels(
            title = "Resume the Task",
            instruction = "Take a photo of the odometer reading before resuming.",
            captureFilePrefix = "resume_task_odometer",
        ),
        step = uiState.step,
        capturedImageUri = uiState.capturedImageUri,
        cameraPermissionGranted = uiState.cameraPermissionGranted,
        manualReading = uiState.manualReading,
        showManualReadingPanel = uiState.step == OdometerCaptureStep.ManualReading,
        onCloseClick = onCloseClick,
        onPhotoCaptured = viewModel::onPhotoCaptured,
        onConfirmPhoto = viewModel::onConfirmPhoto,
        onRetakePhoto = viewModel::onRetakePhoto,
        onManualReadingChange = viewModel::onManualReadingChange,
        onContinueFromManualReading = {
            viewModel.onContinueFromManualReading(onResumeCompleted)
        },
        continueEnabled = uiState.isManualReadingValid,
        modifier = modifier,
    )
}
