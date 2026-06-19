package com.l2b.vendor.feature.onboarding.domain.model

enum class ProfileVerificationStatus {
    Approved,
    Pending,
    Rejected,
}

enum class RentalProfileVerificationSection {
    ProfileDetails,
    YourMachine,
    KycPaymentDetails,
}

data class RentalProfileVerificationSectionState(
    val section: RentalProfileVerificationSection,
    val status: ProfileVerificationStatus,
    val detailNote: String? = null,
)
