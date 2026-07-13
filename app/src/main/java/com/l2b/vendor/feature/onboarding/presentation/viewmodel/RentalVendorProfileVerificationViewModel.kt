package com.l2b.vendor.feature.onboarding.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.l2b.vendor.feature.onboarding.data.session.RentalVendorOnboardingSession
import com.l2b.vendor.feature.onboarding.domain.model.ProfileVerificationPersona
import com.l2b.vendor.feature.onboarding.domain.model.ProfileVerificationStatus
import com.l2b.vendor.feature.onboarding.domain.model.RentalProfileVerificationSection
import com.l2b.vendor.feature.onboarding.domain.model.RentalProfileVerificationSectionState
import com.l2b.vendor.feature.onboarding.domain.repository.VendorSessionRepository
import com.l2b.vendor.feature.onboarding.presentation.state.RentalVendorProfileVerificationUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RentalVendorProfileVerificationViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val rentalOnboardingSession: RentalVendorOnboardingSession,
    private val vendorSessionRepository: VendorSessionRepository,
) : ViewModel() {

    private val kycSkipped: Boolean = savedStateHandle.get<Boolean>("kycSkipped") ?: false
    private val persona: ProfileVerificationPersona =
        ProfileVerificationPersona.fromRouteValue(savedStateHandle.get<String>("persona"))

    private val _uiState = MutableStateFlow(buildInitialState())
    val uiState: StateFlow<RentalVendorProfileVerificationUiState> = _uiState.asStateFlow()

    fun onContinue(onSuccess: () -> Unit) {
        if (_uiState.value.showRejectionRecovery) return
        viewModelScope.launch {
            when (persona) {
                ProfileVerificationPersona.RentalVendor ->
                    vendorSessionRepository.saveRentalOnboardingComplete(true)
                ProfileVerificationPersona.Operator ->
                    vendorSessionRepository.saveOperatorOnboardingComplete(true)
            }
            onSuccess()
        }
    }

    fun onEdit(onNavigate: (List<RentalProfileVerificationSection>) -> Unit) {
        val rejected = _uiState.value.rejectedSections
        if (rejected.isEmpty()) return
        onNavigate(rejected)
    }

    private fun buildInitialState(): RentalVendorProfileVerificationUiState =
        when (persona) {
            ProfileVerificationPersona.Operator -> buildOperatorState()
            ProfileVerificationPersona.RentalVendor -> buildRentalVendorState()
        }

    private fun buildOperatorState(): RentalVendorProfileVerificationUiState {
        // TODO: replace with backend verification statuses (FR-DRV-005).
        return RentalVendorProfileVerificationUiState(
            sections = listOf(
                RentalProfileVerificationSectionState(
                    section = RentalProfileVerificationSection.ProfileDetails,
                    status = ProfileVerificationStatus.Approved,
                ),
                RentalProfileVerificationSectionState(
                    section = RentalProfileVerificationSection.YourSkills,
                    status = ProfileVerificationStatus.Approved,
                ),
                RentalProfileVerificationSectionState(
                    section = RentalProfileVerificationSection.KycPaymentDetails,
                    status = if (kycSkipped) {
                        ProfileVerificationStatus.Pending
                    } else {
                        ProfileVerificationStatus.Approved
                    },
                    detailNote = if (kycSkipped) {
                        "KYC skipped — complete from profile to receive orders."
                    } else {
                        null
                    },
                ),
            ),
        )
    }

    private fun buildRentalVendorState(): RentalVendorProfileVerificationUiState {
        val hasListedSkills = rentalOnboardingSession.listedSkills.value.isNotEmpty()

        return RentalVendorProfileVerificationUiState(
            sections = buildList {
                add(
                    RentalProfileVerificationSectionState(
                        section = RentalProfileVerificationSection.ProfileDetails,
                        status = ProfileVerificationStatus.Approved,
                    ),
                )
                add(
                    RentalProfileVerificationSectionState(
                        section = RentalProfileVerificationSection.YourMachine,
                        status = ProfileVerificationStatus.Approved,
                        detailNote = "Your RC not approved.",
                    ),
                )
                if (hasListedSkills) {
                    add(
                        RentalProfileVerificationSectionState(
                            section = RentalProfileVerificationSection.YourSkills,
                            status = ProfileVerificationStatus.Approved,
                        ),
                    )
                }
                add(
                    RentalProfileVerificationSectionState(
                        section = RentalProfileVerificationSection.KycPaymentDetails,
                        status = ProfileVerificationStatus.Pending,
                        detailNote = if (kycSkipped) {
                            "KYC skipped — complete from profile to receive orders."
                        } else {
                            null
                        },
                    ),
                )
            },
        )
    }
}
