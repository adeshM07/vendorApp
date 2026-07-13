package com.l2b.showcase.screens.helplegal.presentation.state

import com.l2b.showcase.screens.helplegal.domain.model.SupportTicketHistoryItem

data class TicketHistoryForm(
    val recentTickets: List<SupportTicketHistoryItem> = emptyList(),
    val pastTickets: List<SupportTicketHistoryItem> = emptyList(),
) {
    val isEmpty: Boolean = recentTickets.isEmpty() && pastTickets.isEmpty()
}
