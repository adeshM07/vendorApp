package com.l2b.vendor.feature.helplegal.presentation.state

import com.l2b.vendor.feature.helplegal.domain.model.SupportTicketHistoryItem

data class TicketHistoryUiState(
    val recentTickets: List<SupportTicketHistoryItem> = emptyList(),
    val pastTickets: List<SupportTicketHistoryItem> = emptyList(),
) {
    val isEmpty: Boolean = recentTickets.isEmpty() && pastTickets.isEmpty()
}
