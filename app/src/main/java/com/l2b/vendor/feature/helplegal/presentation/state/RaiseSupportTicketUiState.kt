package com.l2b.vendor.feature.helplegal.presentation.state

import com.l2b.vendor.feature.helplegal.domain.model.SupportTicketConcern

data class RaiseSupportTicketUiState(
    val concerns: List<SupportTicketConcern> = SupportTicketConcern.entries,
    val selectedConcern: SupportTicketConcern? = null,
    val isConcernExpanded: Boolean = false,
    val orderId: String = "",
    val description: String = "",
    val isSubmitting: Boolean = false,
    val showSuccessDialog: Boolean = false,
) {
    val canSubmit: Boolean =
        selectedConcern != null &&
            orderId.isNotBlank() &&
            description.isNotBlank() &&
            !isSubmitting
}
