package com.l2b.vendor.feature.onboarding.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.onboarding.domain.model.ProfileVerificationStatus
import com.l2b.vendor.feature.onboarding.domain.model.RentalProfileVerificationSection
import com.l2b.vendor.feature.onboarding.domain.model.RentalProfileVerificationSectionState
import com.l2b.vendor.feature.onboarding.presentation.state.RentalVendorProfileVerificationUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class RentalVendorProfileVerificationViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val kycSkipped: Boolean = savedStateHandle.get<Boolean>("kycSkipped") ?: false

    private val _uiState = MutableStateFlow(buildInitialState())
    val uiState: StateFlow<RentalVendorProfileVerificationUiState> = _uiState.asStateFlow()

    fun onContinue(onSuccess: () -> Unit) {
        onSuccess()
    }

    private fun buildInitialState(): RentalVendorProfileVerificationUiState {
        return RentalVendorProfileVerificationUiState(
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
                    detailNote = if (kycSkipped) {
                        "KYC skipped — complete from profile to receive orders."
                    } else {
                        null
                    },
                ),
            ),
        )
    }
}
