package com.l2b.vendor.feature.onboarding.presentation.state

import com.l2b.vendor.core.domain.validation.UpiIdValidator

/** Materials vendor KYC capture — FR-MAT-003 / FR-MAT-004. */
data class MaterialsVendorKycUiState(
    val aadharNumber: String = "",
    val aadharFileName: String? = null,
    val panNumber: String = "",
    val panFileName: String? = null,
    val companyGstNumber: String = "",
    val bankName: String? = null,
    val bankBranchName: String? = null,
    val expandedDropdown: RentalKycDropdownField? = null,
    val ifscCode: String = "",
    val bankLinkedMobile: String = "",
    val cancelledChequeFileName: String? = null,
    val upiId: String = "",
) {
    val hasAadharCard: Boolean get() = aadharFileName != null
    val hasPanCard: Boolean get() = panFileName != null
    val hasCancelledCheque: Boolean get() = cancelledChequeFileName != null

    val canContinue: Boolean
        get() {
            if (aadharNumber.isBlank() || !hasAadharCard) return false
            if (panNumber.isBlank() || !hasPanCard) return false
            if (companyGstNumber.isBlank()) return false
            if (bankName.isNullOrBlank() || bankBranchName.isNullOrBlank()) return false
            if (ifscCode.isBlank() || bankLinkedMobile.isBlank()) return false
            if (!hasCancelledCheque) return false
            if (!UpiIdValidator.isValid(upiId)) return false
            return true
        }
}
