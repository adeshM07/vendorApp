package com.l2b.vendor.feature.helplegal.presentation.state

import com.l2b.vendor.feature.helplegal.domain.model.SupportTicketConcern

data class LiveChatSubmitQueryUiState(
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
