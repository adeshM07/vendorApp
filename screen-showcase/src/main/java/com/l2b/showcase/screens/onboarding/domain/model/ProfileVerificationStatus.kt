package com.l2b.showcase.screens.onboarding.domain.model

enum class ProfileVerificationStatus {
    Approved,
    Pending,
    Rejected,
}

enum class ProfileVerificationPersona {
    RentalVendor,
    Operator,
    ;

    companion object {
        fun fromRouteValue(value: String?): ProfileVerificationPersona =
            if (value == "operator") Operator else RentalVendor
    }
}

enum class RentalProfileVerificationSection {
    ProfileDetails,
    YourMachine,
    YourSkills,
    KycPaymentDetails,
}

data class RentalProfileVerificationSectionState(
    val section: RentalProfileVerificationSection,
    val status: ProfileVerificationStatus,
    val detailNote: String? = null,
)

enum class MaterialsProfileVerificationSection {
    ProfileDetails,
    KycPaymentDetails,
}

data class MaterialsProfileVerificationSectionState(
    val section: MaterialsProfileVerificationSection,
    val status: ProfileVerificationStatus,
    val detailNote: String? = null,
)
