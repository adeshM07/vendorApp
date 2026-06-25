package com.l2b.vendor.feature.rental.presentation.state

import android.net.Uri

data class OperatorResumeTaskUiState(
    val bookingId: String = "",
    val step: OdometerCaptureStep = OdometerCaptureStep.LiveCapture,
    val capturedImageUri: Uri? = null,
    val manualReading: String = "",
    val cameraPermissionGranted: Boolean = false,
) {
    val isManualReadingValid: Boolean
        get() = manualReading.trim().isNotEmpty()
}
