package com.l2b.vendor.feature.onboarding.presentation.state

import com.l2b.vendor.feature.onboarding.domain.model.ProfileVerificationStatus
import com.l2b.vendor.feature.onboarding.domain.model.RentalProfileVerificationSection
import com.l2b.vendor.feature.onboarding.domain.model.RentalProfileVerificationSectionState

data class RentalVendorProfileVerificationUiState(
    val instruction: String =
        "We are currently verifying your profile and documents. This process usually takes 24 hours.",
    val sections: List<RentalProfileVerificationSectionState> = emptyList(),
) {
    val hasAnyRejection: Boolean
        get() = sections.any { it.status == ProfileVerificationStatus.Rejected }

    val allApproved: Boolean
        get() = sections.isNotEmpty() &&
            sections.all { it.status == ProfileVerificationStatus.Approved }

    val showRejectionRecovery: Boolean
        get() = hasAnyRejection

    val showContinue: Boolean
        get() = sections.isNotEmpty() && !hasAnyRejection

    val rejectedSections: List<RentalProfileVerificationSection>
        get() = sections
            .filter { it.status == ProfileVerificationStatus.Rejected }
            .map { it.section }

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
                        section = RentalProfileVerificationSection.YourSkills,
                        status = ProfileVerificationStatus.Approved,
                    ),
                    RentalProfileVerificationSectionState(
                        section = RentalProfileVerificationSection.KycPaymentDetails,
                        status = ProfileVerificationStatus.Pending,
                    ),
                ),
            )

        fun previewAllRejectedOperator(): RentalVendorProfileVerificationUiState =
            RentalVendorProfileVerificationUiState(
                sections = listOf(
                    RentalProfileVerificationSectionState(
                        section = RentalProfileVerificationSection.ProfileDetails,
                        status = ProfileVerificationStatus.Rejected,
                        detailNote = "Your profile photo doesn't match with the DL/ PAN. " +
                            "Your name is not as per your pan / DL.",
                    ),
                    RentalProfileVerificationSectionState(
                        section = RentalProfileVerificationSection.YourSkills,
                        status = ProfileVerificationStatus.Rejected,
                        detailNote = "Your DL not approved.",
                    ),
                    RentalProfileVerificationSectionState(
                        section = RentalProfileVerificationSection.KycPaymentDetails,
                        status = ProfileVerificationStatus.Rejected,
                        detailNote = "Error in your KYC / bank details.",
                    ),
                ),
            )
    }
}
