package com.l2b.vendor.feature.onboarding.presentation.state

import com.l2b.vendor.feature.onboarding.domain.model.MaterialsProfileVerificationSection
import com.l2b.vendor.feature.onboarding.domain.model.MaterialsProfileVerificationSectionState
import com.l2b.vendor.feature.onboarding.domain.model.ProfileVerificationStatus

data class MaterialsVendorProfileVerificationUiState(
    val instruction: String =
        "We are currently verifying your profile and documents. This process usually takes 24 hours.",
    val sections: List<MaterialsProfileVerificationSectionState> = emptyList(),
    val showGetStartedDialog: Boolean = false,
) {
    val hasAnyRejection: Boolean
        get() = sections.any { it.status == ProfileVerificationStatus.Rejected }

    val showRejectionRecovery: Boolean
        get() = hasAnyRejection

    val showContinue: Boolean
        get() = sections.isNotEmpty() && !hasAnyRejection

    val rejectedSections: List<MaterialsProfileVerificationSection>
        get() = sections
            .filter { it.status == ProfileVerificationStatus.Rejected }
            .map { it.section }

    companion object {
        fun preview(): MaterialsVendorProfileVerificationUiState =
            MaterialsVendorProfileVerificationUiState(
                sections = listOf(
                    MaterialsProfileVerificationSectionState(
                        section = MaterialsProfileVerificationSection.ProfileDetails,
                        status = ProfileVerificationStatus.Approved,
                    ),
                    MaterialsProfileVerificationSectionState(
                        section = MaterialsProfileVerificationSection.KycPaymentDetails,
                        status = ProfileVerificationStatus.Pending,
                    ),
                ),
            )
    }
}
