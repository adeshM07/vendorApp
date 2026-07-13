package com.l2b.showcase.screens.helplegal.domain.model

data class SupportTicketHistoryItem(
    val id: String,
    val ticketId: String,
    val status: SupportTicketStatus,
    val dateLabel: String,
    val orderId: String,
    val topicOfConcern: String,
)
