package com.l2b.showcase.screens.onboarding.presentation.state

import com.l2b.showcase.common.validation.UpiIdValidator

/**
 * Company rental vendor KYC — for vendors who selected "Yes, it's a company".
 */
data class RentalVendorCompanyKycForm(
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

