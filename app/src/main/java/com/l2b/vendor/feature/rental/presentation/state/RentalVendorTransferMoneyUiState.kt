package com.l2b.vendor.feature.rental.presentation.state

data class TransferTeamMember(
    val id: String,
    val displayName: String,
)

data class RentalVendorTransferMoneyUiState(
    val walletUsageNote: String = "",
    val availableBalance: Long = 0L,
    val teamMembers: List<TransferTeamMember> = emptyList(),
    val selectedTeamMemberId: String? = null,
    val amount: String = "",
    val selectedQuickAmount: String? = null,
    val quickAmountOptions: List<String> = emptyList(),
    val noteItems: List<String> = emptyList(),
    val isSubmitting: Boolean = false,
) {
    val selectedTeamMember: TransferTeamMember?
        get() = teamMembers.find { it.id == selectedTeamMemberId }

    val isSubmitEnabled: Boolean
        get() {
            val entered = amount.toLongOrNull() ?: return false
            return selectedTeamMemberId != null &&
                entered > 0 &&
                entered <= availableBalance &&
                !isSubmitting
        }
}
