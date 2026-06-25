package com.l2b.vendor.feature.helplegal.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.helplegal.domain.model.SupportTicketConcern
import com.l2b.vendor.feature.helplegal.presentation.state.LiveChatSubmitQueryUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class LiveChatSubmitQueryViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(LiveChatSubmitQueryUiState())
    val uiState: StateFlow<LiveChatSubmitQueryUiState> = _uiState.asStateFlow()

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

    fun onChatNowClick(onSuccess: () -> Unit) {
        if (!_uiState.value.canChatNow) return
        _uiState.update { it.copy(isStartingChat = true) }
        _uiState.update { it.copy(isStartingChat = false) }
        onSuccess()
    }
}
