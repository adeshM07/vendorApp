package com.l2b.vendor.feature.onboarding.presentation.state

/**
 * Individual rental vendor KYC — for vendors who selected "No, it is not a company".
 */
data class RentalVendorKycUiState(
    val aadharNumber: String = "",
    val hasAadharCard: Boolean = false,
    val panNumber: String = "",
    val hasPanCard: Boolean = false,
    val bankName: String? = null,
    val bankBranchName: String? = null,
    val expandedDropdown: RentalKycDropdownField? = null,
    val ifscCode: String = "",
    val bankLinkedMobile: String = "",
    val hasCancelledCheque: Boolean = false,
    val upiMobile: String = "",
) {
    val canContinue: Boolean
        get() {
            if (aadharNumber.isBlank() || !hasAadharCard) return false
            if (panNumber.isBlank() || !hasPanCard) return false
            if (bankName.isNullOrBlank() || bankBranchName.isNullOrBlank()) return false
            if (ifscCode.isBlank() || bankLinkedMobile.isBlank()) return false
            if (!hasCancelledCheque || upiMobile.isBlank()) return false
            return true
        }
}
