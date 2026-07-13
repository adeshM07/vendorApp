package com.l2b.vendor.feature.rental.presentation.viewmodel

import android.net.Uri
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.rental.presentation.state.OperatorEndTaskUiState
import com.l2b.vendor.feature.rental.presentation.state.StartTaskCaptureStep
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class OperatorEndTaskViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val bookingId: String = savedStateHandle.get<String>("bookingId").orEmpty()

    private val _uiState = MutableStateFlow(
        OperatorEndTaskUiState(bookingId = bookingId),
    )
    val uiState: StateFlow<OperatorEndTaskUiState> = _uiState.asStateFlow()

    fun onCameraPermissionResult(granted: Boolean) {
        _uiState.update { it.copy(cameraPermissionGranted = granted) }
    }

    fun onPhotoCaptured(uri: Uri) {
        _uiState.update {
            it.copy(
                capturedImageUri = uri,
                step = StartTaskCaptureStep.PhotoReview,
            )
        }
    }

    fun onConfirmPhoto() {
        _uiState.update { it.copy(step = StartTaskCaptureStep.ManualReading) }
    }

    fun onRetakePhoto() {
        _uiState.update {
            it.copy(
                capturedImageUri = null,
                step = StartTaskCaptureStep.LiveCapture,
                manualReading = "",
            )
        }
    }

    fun onManualReadingChange(value: String) {
        _uiState.update { it.copy(manualReading = value) }
    }

    fun onContinueFromManualReading() {
        if (!_uiState.value.isManualReadingValid) return
        _uiState.update {
            it.copy(
                showEndOtpDialog = true,
                otpError = null,
            )
        }
    }

    fun onDismissEndOtpDialog() {
        _uiState.update {
            it.copy(
                showEndOtpDialog = false,
                otpDigits = List(OperatorEndTaskUiState.OTP_DIGIT_COUNT) { "" },
                otpError = null,
            )
        }
    }

    fun onOtpDigitChange(index: Int, value: String) {
        _uiState.update { state ->
            val digits = state.otpDigits.toMutableList()
            digits[index] = value.take(1)
            state.copy(otpDigits = digits, otpError = null)
        }
    }

    fun onSubmitEndOtp(onVerified: (String) -> Unit) {
        val state = _uiState.value
        if (!state.isEndOtpComplete || state.isVerifyingOtp) return

        _uiState.update { it.copy(isVerifyingOtp = true, otpError = null) }

        // TODO(FR-DRV-013): Verify end OTP with backend for booking/customer.
        val otp = state.otpDigits.joinToString("")
        if (otp.length == OperatorEndTaskUiState.OTP_DIGIT_COUNT) {
            _uiState.update { it.copy(isVerifyingOtp = false, showEndOtpDialog = false) }
            onVerified(state.bookingId)
        } else {
            _uiState.update {
                it.copy(
                    isVerifyingOtp = false,
                    otpError = "Invalid OTP. Please try again.",
                )
            }
        }
    }
}
