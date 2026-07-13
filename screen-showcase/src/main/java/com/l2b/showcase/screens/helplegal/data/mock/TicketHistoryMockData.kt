package com.l2b.showcase.screens.helplegal.data.mock

import com.l2b.showcase.screens.helplegal.domain.model.SupportTicketConcern
import com.l2b.showcase.screens.helplegal.domain.model.SupportTicketHistoryItem
import com.l2b.showcase.screens.helplegal.domain.model.SupportTicketStatus

object TicketHistoryMockData {
    fun populatedHistory(): List<SupportTicketHistoryItem> = listOf(
        SupportTicketHistoryItem(
            id = "ticket-1",
            ticketId = "TKT-2451",
            status = SupportTicketStatus.PENDING,
            dateLabel = "14-11-2025",
            orderId = "#PMNMPB121212",
            topicOfConcern = SupportTicketConcern.PAYMENT_BILLING.label,
        ),
        SupportTicketHistoryItem(
            id = "ticket-2",
            ticketId = "TKT-2450",
            status = SupportTicketStatus.ON_HOLD,
            dateLabel = "12-11-2025",
            orderId = "#PMNMPB121211",
            topicOfConcern = SupportTicketConcern.RENTAL_MACHINE.label,
        ),
        SupportTicketHistoryItem(
            id = "ticket-3",
            ticketId = "TKT-2449",
            status = SupportTicketStatus.RESOLVED,
            dateLabel = "10-11-2025",
            orderId = "#PMNMPB121210",
            topicOfConcern = SupportTicketConcern.DOCUMENT_INVOICE.label,
        ),
        SupportTicketHistoryItem(
            id = "ticket-4",
            ticketId = "TKT-2448",
            status = SupportTicketStatus.RESOLVED,
            dateLabel = "08-11-2025",
            orderId = "#PMNMPB121209",
            topicOfConcern = SupportTicketConcern.ACCOUNT_PROFILE.label,
        ),
    )

    fun recentTickets(): List<SupportTicketHistoryItem> =
        populatedHistory().filter { it.status != SupportTicketStatus.RESOLVED }

    fun pastTickets(): List<SupportTicketHistoryItem> =
        populatedHistory().filter { it.status == SupportTicketStatus.RESOLVED }
}
