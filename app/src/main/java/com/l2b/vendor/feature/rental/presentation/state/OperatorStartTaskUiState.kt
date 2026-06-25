package com.l2b.vendor.feature.rental.presentation.state

import android.net.Uri

enum class StartTaskCaptureStep {
    LiveCapture,
    PhotoReview,
    ManualReading,
}

data class OperatorStartTaskUiState(
    val bookingId: String = "",
    val step: StartTaskCaptureStep = StartTaskCaptureStep.LiveCapture,
    val capturedImageUri: Uri? = null,
    val manualReading: String = "",
    val cameraPermissionGranted: Boolean = false,
    val showStartOtpDialog: Boolean = false,
    val otpDigits: List<String> = List(OTP_DIGIT_COUNT) { "" },
    val otpError: String? = null,
    val isVerifyingOtp: Boolean = false,
) {
    val isManualReadingValid: Boolean
        get() = manualReading.trim().isNotEmpty()

    val isStartOtpComplete: Boolean
        get() = otpDigits.size == OTP_DIGIT_COUNT && otpDigits.all { it.length == 1 }

    companion object {
        const val OTP_DIGIT_COUNT = 4
    }
}
