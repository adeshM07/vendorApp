package com.l2b.vendor.feature.rental.presentation.screen.pausetask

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
import com.l2b.vendor.feature.rental.presentation.viewmodel.OperatorPauseTaskViewModel

@Composable
fun OperatorPauseTaskScreen(
    onCloseClick: () -> Unit,
    onPauseCompleted: (bookingId: String) -> Unit = {},
    modifier: Modifier = Modifier,
    viewModel: OperatorPauseTaskViewModel = hiltViewModel(),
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
            title = "Pause the Task",
            instruction = "Take a photo of the odometer reading before pause.",
            captureFilePrefix = "pause_task_odometer",
        ),
        step = uiState.step,
        capturedImageUri = uiState.capturedImageUri,
        cameraPermissionGranted = uiState.cameraPermissionGranted,
        manualReading = uiState.manualReading,
        showManualReadingPanel = uiState.step == OdometerCaptureStep.ManualReading &&
            !uiState.showReasonDialog,
        onCloseClick = onCloseClick,
        onPhotoCaptured = viewModel::onPhotoCaptured,
        onConfirmPhoto = viewModel::onConfirmPhoto,
        onRetakePhoto = viewModel::onRetakePhoto,
        onManualReadingChange = viewModel::onManualReadingChange,
        onContinueFromManualReading = viewModel::onContinueFromManualReading,
        continueEnabled = uiState.isManualReadingValid,
        overlayContent = {
            if (uiState.showReasonDialog) {
                PauseTaskReasonDialog(
                    selectedReason = uiState.selectedReason,
                    reasonDropdownExpanded = uiState.reasonDropdownExpanded,
                    pleaseSpecify = uiState.pleaseSpecify,
                    pauseNowEnabled = uiState.isPauseNowEnabled,
                    onReasonDropdownExpandedChange = viewModel::onReasonDropdownExpandedChange,
                    onReasonSelected = viewModel::onReasonSelected,
                    onPleaseSpecifyChange = viewModel::onPleaseSpecifyChange,
                    onPauseNowClick = {
                        viewModel.onPauseNow(onPauseCompleted)
                    },
                    onDismiss = viewModel::onDismissReasonDialog,
                )
            }
        },
        modifier = modifier,
    )
}
