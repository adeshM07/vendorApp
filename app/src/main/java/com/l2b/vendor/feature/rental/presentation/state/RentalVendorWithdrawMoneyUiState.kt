package com.l2b.vendor.feature.rental.presentation.state

data class RentalVendorWithdrawMoneyUiState(
    val walletUsageNote: String = "",
    val availableBalance: Long = 0L,
    val amount: String = "",
    val selectedQuickAmount: String? = null,
    val quickAmountOptions: List<String> = emptyList(),
    val noteItems: List<String> = emptyList(),
    val isSubmitting: Boolean = false,
) {
    val isSubmitEnabled: Boolean
        get() {
            val entered = amount.toLongOrNull() ?: return false
            return entered > 0 && entered <= availableBalance && !isSubmitting
        }
}
