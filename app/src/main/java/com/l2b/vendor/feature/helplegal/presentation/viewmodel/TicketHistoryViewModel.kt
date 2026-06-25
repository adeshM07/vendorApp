package com.l2b.vendor.feature.helplegal.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.helplegal.data.mock.TicketHistoryMockData
import com.l2b.vendor.feature.helplegal.presentation.state.TicketHistoryUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class TicketHistoryViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(
        TicketHistoryUiState(
            recentTickets = TicketHistoryMockData.recentTickets(),
            pastTickets = TicketHistoryMockData.pastTickets(),
        ),
    )
    val uiState: StateFlow<TicketHistoryUiState> = _uiState.asStateFlow()

    fun onTicketClick(ticketId: String) {
        // Ticket detail/thread — TBD
    }

    fun onSectionSeeAllClick(sectionId: String) {
        // Full section list — TBD
    }
}
