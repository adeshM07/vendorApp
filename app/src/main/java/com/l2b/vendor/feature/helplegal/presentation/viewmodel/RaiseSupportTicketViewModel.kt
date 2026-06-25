package com.l2b.vendor.feature.helplegal.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.helplegal.domain.model.SupportTicketConcern
import com.l2b.vendor.feature.helplegal.presentation.state.RaiseSupportTicketUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class RaiseSupportTicketViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(RaiseSupportTicketUiState())
    val uiState: StateFlow<RaiseSupportTicketUiState> = _uiState.asStateFlow()

    fun onConcernExpandedChange(expanded: Boolean) {
        _uiState.update { it.copy(isConcernExpanded = expanded) }
    }

    fun onConcernSelected(concern: SupportTicketConcern) {
        _uiState.update {
            it.copy(
                selectedConcern = concern,
                isConcernExpanded = false,
            )
        }
    }

    fun onOrderIdChanged(value: String) {
        _uiState.update { it.copy(orderId = value) }
    }

    fun onDescriptionChanged(value: String) {
        _uiState.update { it.copy(description = value) }
    }

    fun onSubmitClick() {
        if (!_uiState.value.canSubmit) return
        _uiState.update { it.copy(isSubmitting = true) }
        _uiState.update {
            it.copy(
                isSubmitting = false,
                showSuccessDialog = true,
            )
        }
    }

    fun onDismissSuccessDialog() {
        _uiState.update { it.copy(showSuccessDialog = false) }
    }
}
