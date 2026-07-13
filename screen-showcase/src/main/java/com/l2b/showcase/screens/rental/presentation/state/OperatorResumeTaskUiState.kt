package com.l2b.showcase.screens.rental.presentation.state

import android.net.Uri

data class OperatorResumeTaskForm(
    val bookingId: String = "",
    val step: OdometerCaptureStep = OdometerCaptureStep.LiveCapture,
    val capturedImageUri: Uri? = null,
    val manualReading: String = "",
    val cameraPermissionGranted: Boolean = false,
) {
    val isManualReadingValid: Boolean
        get() = manualReading.trim().isNotEmpty()
}
