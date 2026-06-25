package com.l2b.vendor.feature.onboarding.presentation.state

import com.l2b.vendor.core.domain.validation.UpiIdValidator

/**
 * Company rental vendor KYC — for vendors who selected "Yes, it's a company".
 */
data class RentalVendorCompanyKycUiState(
    val companyPanNumber: String = "",
    val hasPanCard: Boolean = false,
    val companyGstNumber: String = "",
    val bankName: String? = null,
    val bankBranchName: String? = null,
    val expandedDropdown: RentalKycDropdownField? = null,
    val ifscCode: String = "",
    val bankLinkedMobile: String = "",
    val hasCancelledCheque: Boolean = false,
    val upiId: String = "",
) {
    val canContinue: Boolean
        get() {
            if (companyPanNumber.isBlank() || !hasPanCard) return false
            if (companyGstNumber.isBlank()) return false
            if (bankName.isNullOrBlank() || bankBranchName.isNullOrBlank()) return false
            if (ifscCode.isBlank() || bankLinkedMobile.isBlank()) return false
            if (!hasCancelledCheque) return false
            if (!UpiIdValidator.isValid(upiId)) return false
            return true
        }
}

