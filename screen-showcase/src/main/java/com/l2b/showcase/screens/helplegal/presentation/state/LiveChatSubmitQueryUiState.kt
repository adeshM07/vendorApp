package com.l2b.showcase.screens.helplegal.presentation.state

import com.l2b.showcase.screens.helplegal.domain.model.SupportTicketConcern

data class LiveChatSubmitQueryForm(
    val concerns: List<SupportTicketConcern> = SupportTicketConcern.entries,
    val selectedConcern: SupportTicketConcern? = null,
    val isConcernExpanded: Boolean = false,
    val orderId: String = "",
    val isStartingChat: Boolean = false,
) {
    val canChatNow: Boolean =
        selectedConcern != null &&
            orderId.isNotBlank() &&
            !isStartingChat
}
