package com.l2b.vendor.feature.rental.presentation.screen.starttask

import android.Manifest
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.ImageCapture
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import android.graphics.BitmapFactory
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.painter.BitmapPainter
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.input.L2BOutlinedTextField
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.ui.camera.L2BOdometerCameraPreview
import com.l2b.vendor.core.ui.camera.OdometerDashedCircleOverlay
import com.l2b.vendor.core.ui.camera.captureOdometerPhoto
import com.l2b.vendor.feature.rental.presentation.state.OperatorStartTaskUiState
import com.l2b.vendor.feature.rental.presentation.state.StartTaskCaptureStep
import com.l2b.vendor.feature.rental.presentation.viewmodel.OperatorStartTaskViewModel
import java.io.File

@Composable
fun OperatorStartTaskScreen(
    onCloseClick: () -> Unit,
    onOtpVerified: (bookingId: String) -> Unit = {},
    modifier: Modifier = Modifier,
    viewModel: OperatorStartTaskViewModel = hiltViewModel(),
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

    OperatorStartTaskContent(
        uiState = uiState,
        onCloseClick = onCloseClick,
        onPhotoCaptured = viewModel::onPhotoCaptured,
        onConfirmPhoto = viewModel::onConfirmPhoto,
        onRetakePhoto = viewModel::onRetakePhoto,
        onManualReadingChange = viewModel::onManualReadingChange,
        onContinueClick = viewModel::onContinueFromManualReading,
        onDismissStartOtpDialog = viewModel::onDismissStartOtpDialog,
        onOtpDigitChange = viewModel::onOtpDigitChange,
        onSubmitStartOtp = {
            viewModel.onSubmitStartOtp(onOtpVerified)
        },
        modifier = modifier,
    )
}

@Composable
private fun OperatorStartTaskContent(
    uiState: OperatorStartTaskUiState,
    onCloseClick: () -> Unit,
    onPhotoCaptured: (Uri) -> Unit,
    onConfirmPhoto: () -> Unit,
    onRetakePhoto: () -> Unit,
    onManualReadingChange: (String) -> Unit,
    onContinueClick: () -> Unit,
    onDismissStartOtpDialog: () -> Unit,
    onOtpDigitChange: (Int, String) -> Unit,
    onSubmitStartOtp: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    var imageCapture by remember { mutableStateOf<ImageCapture?>(null) }
    val showLiveCamera = uiState.step == StartTaskCaptureStep.LiveCapture &&
        uiState.cameraPermissionGranted

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black),
    ) {
        if (showLiveCamera) {
            L2BOdometerCameraPreview(
                enabled = true,
                onImageCaptureReady = { imageCapture = it },
            )
        } else {
            uiState.capturedImageUri?.let { uri ->
                val painter = remember(uri) {
                    val bitmap = context.contentResolver.openInputStream(uri)?.use { stream ->
                        BitmapFactory.decodeStream(stream)
                    }
                    if (bitmap != null) {
                        BitmapPainter(bitmap.asImageBitmap())
                    } else {
                        null
                    }
                }
                if (painter != null) {
                    Image(
                        painter = painter,
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop,
                    )
                }
            } ?: Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(L2BColors.Neutral1),
            )
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.35f)),
        )

        if (uiState.step != StartTaskCaptureStep.ManualReading) {
            OdometerDashedCircleOverlay()
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding(),
        ) {
            StartTaskHeader(
                onCloseClick = onCloseClick,
                modifier = Modifier.fillMaxWidth(),
            )

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.BottomCenter,
            ) {
                when (uiState.step) {
                    StartTaskCaptureStep.LiveCapture -> {
                        StartTaskShutterButton(
                            enabled = uiState.cameraPermissionGranted && imageCapture != null,
                            onClick = {
                                val capture = imageCapture ?: return@StartTaskShutterButton
                                val outputFile = File(
                                    context.cacheDir,
                                    "start_task_odometer_${System.currentTimeMillis()}.jpg",
                                )
                                captureOdometerPhoto(
                                    imageCapture = capture,
                                    outputFile = outputFile,
                                    executor = ContextCompat.getMainExecutor(context),
                                    onSuccess = onPhotoCaptured,
                                    onError = {},
                                )
                            },
                            modifier = Modifier.padding(bottom = L2BDimens.spacingXl),
                        )
                    }
                    StartTaskCaptureStep.PhotoReview -> {
                        StartTaskReviewControls(
                            onRetakeClick = onRetakePhoto,
                            onConfirmClick = onConfirmPhoto,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(
                                    horizontal = L2BDimens.screenPadding,
                                    vertical = L2BDimens.spacingXl,
                                ),
                        )
                    }
                    StartTaskCaptureStep.ManualReading -> Unit
                }
            }
        }

        if (uiState.step == StartTaskCaptureStep.ManualReading && !uiState.showStartOtpDialog) {
            StartTaskManualReadingPanel(
                manualReading = uiState.manualReading,
                onManualReadingChange = onManualReadingChange,
                onContinueClick = onContinueClick,
                continueEnabled = uiState.isManualReadingValid,
                modifier = Modifier.align(Alignment.BottomCenter),
            )
        }

        if (uiState.showStartOtpDialog) {
            StartTaskOtpDialog(
                otpDigits = uiState.otpDigits,
                onDigitChange = onOtpDigitChange,
                onStartTaskClick = onSubmitStartOtp,
                onDismiss = onDismissStartOtpDialog,
                startTaskEnabled = uiState.isStartOtpComplete && !uiState.isVerifyingOtp,
                isLoading = uiState.isVerifyingOtp,
                errorMessage = uiState.otpError,
            )
        }
    }
}

@Composable
private fun StartTaskHeader(
    onCloseClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier.padding(L2BDimens.screenPadding)) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(end = 48.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = "Start the Task",
                style = L2BTheme.typography.title.copy(fontSize = 22.sp),
                color = L2BColors.White,
                textAlign = TextAlign.Center,
            )
            Text(
                text = "Take a photo of the odometer reading before starting.",
                style = L2BTheme.typography.subTitle,
                color = L2BColors.White.copy(alpha = 0.9f),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = L2BDimens.spacingSm),
            )
        }
        Surface(
            onClick = onCloseClick,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .size(40.dp),
            shape = CircleShape,
            color = Color.White.copy(alpha = 0.25f),
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Close",
                    tint = L2BColors.White,
                    modifier = Modifier.size(L2BDimens.iconSize),
                )
            }
        }
    }
}

@Composable
private fun StartTaskShutterButton(
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier.size(72.dp),
        shape = CircleShape,
        color = L2BColors.White,
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = Icons.Default.CameraAlt,
                contentDescription = "Capture photo",
                tint = L2BColors.Neutral1,
                modifier = Modifier.size(28.dp),
            )
        }
    }
}

@Composable
private fun StartTaskReviewControls(
    onRetakeClick: () -> Unit,
    onConfirmClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        StartTaskCircleActionButton(
            icon = Icons.Default.Close,
            contentDescription = "Retake",
            onClick = onRetakeClick,
        )
        StartTaskCircleActionButton(
            icon = Icons.Default.Check,
            contentDescription = "Confirm",
            onClick = onConfirmClick,
        )
    }
}

@Composable
private fun StartTaskCircleActionButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
) {
    Surface(
        onClick = onClick,
        modifier = Modifier.size(52.dp),
        shape = CircleShape,
        color = Color.White.copy(alpha = 0.3f),
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = L2BColors.White,
                modifier = Modifier.size(L2BDimens.iconSize),
            )
        }
    }
}

@Composable
private fun StartTaskManualReadingPanel(
    manualReading: String,
    onManualReadingChange: (String) -> Unit,
    onContinueClick: () -> Unit,
    continueEnabled: Boolean,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(
            topStart = L2BDimens.spacingMd,
            topEnd = L2BDimens.spacingMd,
        ),
        color = L2BColors.White,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(
                    horizontal = L2BDimens.screenPadding,
                    vertical = L2BDimens.spacingLg,
                ),
        ) {
            Text(
                text = "Please provide manual reading.",
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral2,
            )
            L2BOutlinedTextField(
                value = manualReading,
                onValueChange = onManualReadingChange,
                placeholder = "Give Reading",
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.padding(top = L2BDimens.spacingMd),
            )
            L2BPrimaryButton(
                text = "Continue",
                onClick = onContinueClick,
                enabled = continueEnabled,
                containerColor = L2BColors.Primary2,
                contentColor = L2BColors.Neutral2,
                modifier = Modifier.padding(top = L2BDimens.spacingLg),
            )
        }
    }
}
