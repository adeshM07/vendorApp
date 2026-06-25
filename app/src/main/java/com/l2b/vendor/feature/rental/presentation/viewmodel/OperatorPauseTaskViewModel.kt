package com.l2b.vendor.feature.rental.presentation.viewmodel

import android.net.Uri
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.rental.presentation.state.OdometerCaptureStep
import com.l2b.vendor.feature.rental.presentation.state.OperatorPauseTaskUiState
import com.l2b.vendor.feature.rental.presentation.state.PauseTaskReason
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class OperatorPauseTaskViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val bookingId: String = savedStateHandle.get<String>("bookingId").orEmpty()

    private val _uiState = MutableStateFlow(OperatorPauseTaskUiState(bookingId = bookingId))
    val uiState: StateFlow<OperatorPauseTaskUiState> = _uiState.asStateFlow()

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
                showReasonDialog = false,
            )
        }
    }

    fun onManualReadingChange(value: String) {
        _uiState.update { it.copy(manualReading = value) }
    }

    fun onContinueFromManualReading() {
        if (!_uiState.value.isManualReadingValid) return
        _uiState.update { it.copy(showReasonDialog = true) }
    }

    fun onDismissReasonDialog() {
        _uiState.update { it.copy(showReasonDialog = false, reasonDropdownExpanded = false) }
    }

    fun onReasonDropdownExpandedChange(expanded: Boolean) {
        _uiState.update { it.copy(reasonDropdownExpanded = expanded) }
    }

    fun onReasonSelected(reason: PauseTaskReason) {
        _uiState.update {
            it.copy(
                selectedReason = reason,
                reasonDropdownExpanded = false,
                pleaseSpecify = if (reason.requiresPleaseSpecify) it.pleaseSpecify else "",
            )
        }
    }

    fun onPleaseSpecifyChange(value: String) {
        _uiState.update { it.copy(pleaseSpecify = value) }
    }

    fun onPauseNow(onCompleted: (String) -> Unit) {
        val state = _uiState.value
        if (!state.isPauseNowEnabled) return
        // TODO(FR-DRV-014): Persist pause odometer log with photo, reading, and reason.
        onCompleted(state.bookingId)
    }
}
