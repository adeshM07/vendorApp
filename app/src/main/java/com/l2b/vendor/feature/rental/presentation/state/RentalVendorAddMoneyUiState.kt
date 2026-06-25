package com.l2b.vendor.feature.rental.presentation.state

data class RentalVendorAddMoneyUiState(
    val walletUsageNote: String = "",
    val amount: String = "",
    val selectedQuickAmount: String? = null,
    val quickAmountOptions: List<String> = emptyList(),
    val noteItems: List<String> = emptyList(),
    val isSubmitting: Boolean = false,
) {
    val isSubmitEnabled: Boolean
        get() = amount.toLongOrNull()?.let { it > 0 } == true && !isSubmitting
}
