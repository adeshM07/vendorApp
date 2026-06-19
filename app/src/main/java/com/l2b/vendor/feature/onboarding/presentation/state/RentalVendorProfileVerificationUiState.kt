package com.l2b.vendor.feature.onboarding.presentation.state

import com.l2b.vendor.feature.onboarding.domain.model.ProfileVerificationStatus
import com.l2b.vendor.feature.onboarding.domain.model.RentalProfileVerificationSection
import com.l2b.vendor.feature.onboarding.domain.model.RentalProfileVerificationSectionState

data class RentalVendorProfileVerificationUiState(
    val instruction: String =
        "We are currently verifying your profile and documents. This process usually takes 24 hours.",
    val sections: List<RentalProfileVerificationSectionState> = emptyList(),
) {
    companion object {
        fun preview(): RentalVendorProfileVerificationUiState =
            RentalVendorProfileVerificationUiState(
                sections = listOf(
                    RentalProfileVerificationSectionState(
                        section = RentalProfileVerificationSection.ProfileDetails,
                        status = ProfileVerificationStatus.Approved,
                    ),
                    RentalProfileVerificationSectionState(
                        section = RentalProfileVerificationSection.YourMachine,
                        status = ProfileVerificationStatus.Approved,
                        detailNote = "Your RC not approved.",
                    ),
                    RentalProfileVerificationSectionState(
                        section = RentalProfileVerificationSection.KycPaymentDetails,
                        status = ProfileVerificationStatus.Pending,
                    ),
                ),
            )
    }
}
