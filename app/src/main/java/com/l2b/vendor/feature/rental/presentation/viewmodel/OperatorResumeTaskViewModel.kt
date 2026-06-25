package com.l2b.vendor.feature.rental.presentation.viewmodel

import android.net.Uri
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.rental.presentation.state.OdometerCaptureStep
import com.l2b.vendor.feature.rental.presentation.state.OperatorResumeTaskUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class OperatorResumeTaskViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val bookingId: String = savedStateHandle.get<String>("bookingId").orEmpty()

    private val _uiState = MutableStateFlow(OperatorResumeTaskUiState(bookingId = bookingId))
    val uiState: StateFlow<OperatorResumeTaskUiState> = _uiState.asStateFlow()

    fun onCameraPermissionResult(granted: Boolean) {
        _uiState.update { it.copy(cameraPermissionGranted = granted) }
    }

    fun onPhotoCaptured(uri: Uri) {
        _uiState.update {
            it.copy(
                capturedImageUri = uri,
                step = OdometerCaptureStep.PhotoReview,
            )
        }
    }

    fun onConfirmPhoto() {
        _uiState.update { it.copy(step = OdometerCaptureStep.ManualReading) }
    }

    fun onRetakePhoto() {
        _uiState.update {
            it.copy(
                capturedImageUri = null,
                step = OdometerCaptureStep.LiveCapture,
                manualReading = "",
            )
        }
    }

    fun onManualReadingChange(value: String) {
        _uiState.update { it.copy(manualReading = value) }
    }

    fun onContinueFromManualReading(onCompleted: (String) -> Unit) {
        if (!_uiState.value.isManualReadingValid) return
        onCompleted(_uiState.value.bookingId)
    }
}
