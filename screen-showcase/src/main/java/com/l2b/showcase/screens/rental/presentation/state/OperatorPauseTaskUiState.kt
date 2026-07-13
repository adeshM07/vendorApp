package com.l2b.showcase.screens.rental.presentation.state

import android.net.Uri

data class OperatorPauseTaskForm(
    val bookingId: String = "",
    val step: OdometerCaptureStep = OdometerCaptureStep.LiveCapture,
    val capturedImageUri: Uri? = null,
    val manualReading: String = "",
    val cameraPermissionGranted: Boolean = false,
    val showReasonDialog: Boolean = false,
    val selectedReason: PauseTaskReason = PauseTaskReason.LunchBreak,
    val reasonDropdownExpanded: Boolean = false,
    val pleaseSpecify: String = "",
) {
    val isManualReadingValid: Boolean
        get() = manualReading.trim().isNotEmpty()

    val isPauseNowEnabled: Boolean
        get() = !selectedReason.requiresPleaseSpecify || pleaseSpecify.trim().isNotEmpty()
}
