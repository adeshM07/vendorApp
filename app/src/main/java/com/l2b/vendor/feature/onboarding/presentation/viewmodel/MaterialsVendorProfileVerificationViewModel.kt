package com.l2b.vendor.feature.onboarding.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.l2b.vendor.feature.onboarding.data.session.MaterialsOnboardingSession
import com.l2b.vendor.feature.onboarding.domain.model.MaterialsProfileVerificationSection
import com.l2b.vendor.feature.onboarding.domain.model.MaterialsProfileVerificationSectionState
import com.l2b.vendor.feature.onboarding.domain.model.ProfileVerificationStatus
import com.l2b.vendor.feature.onboarding.domain.model.VendorCategory
import com.l2b.vendor.feature.onboarding.domain.repository.VendorSessionRepository
import com.l2b.vendor.feature.onboarding.presentation.state.MaterialsVendorProfileVerificationUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MaterialsVendorProfileVerificationViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val materialsOnboardingSession: MaterialsOnboardingSession,
    private val vendorSessionRepository: VendorSessionRepository,
) : ViewModel() {

    private val kycSkipped: Boolean = savedStateHandle.get<Boolean>("kycSkipped") ?: false

    private val _uiState = MutableStateFlow(buildInitialState())
    val uiState: StateFlow<MaterialsVendorProfileVerificationUiState> = _uiState.asStateFlow()

    fun onContinue() {
        if (!_uiState.value.showContinue) return
        _uiState.update { it.copy(showGetStartedDialog = true) }
    }

    fun onDismissGetStartedDialog() {
        _uiState.update { it.copy(showGetStartedDialog = false) }
    }

    fun onExploreApp(onNavigate: () -> Unit) {
        completeOnboarding(onNavigate)
    }

    fun onImportCsv(onNavigate: () -> Unit) {
        completeOnboarding(onNavigate)
    }

    fun onEdit(onNavigate: (List<MaterialsProfileVerificationSection>) -> Unit) {
        val rejected = _uiState.value.rejectedSections
        if (rejected.isEmpty()) return
        onNavigate(rejected)
    }

    private fun completeOnboarding(onNavigate: () -> Unit) {
        viewModelScope.launch {
            materialsOnboardingSession.markOnboardingComplete()
            vendorSessionRepository.saveVendorCategory(VendorCategory.Materials)
            vendorSessionRepository.saveMaterialsOnboardingComplete(true)
            onNavigate()
        }
    }

    private fun buildInitialState(): MaterialsVendorProfileVerificationUiState {
        val skipped = kycSkipped || materialsOnboardingSession.isKycSkipped
        // TODO: replace with backend verification statuses (FR-MAT-005).
        val profileStatus = if (materialsOnboardingSession.hasProfilePhoto) {
            ProfileVerificationStatus.Approved
        } else {
            ProfileVerificationStatus.Pending
        }

        val kycStatus = if (skipped) {
            ProfileVerificationStatus.Pending
        } else if (materialsOnboardingSession.aadharNumber.isNotBlank()) {
            ProfileVerificationStatus.Pending
        } else {
            ProfileVerificationStatus.Pending
        }

        return MaterialsVendorProfileVerificationUiState(
            sections = listOf(
                MaterialsProfileVerificationSectionState(
                    section = MaterialsProfileVerificationSection.ProfileDetails,
                    status = profileStatus,
                ),
                MaterialsProfileVerificationSectionState(
                    section = MaterialsProfileVerificationSection.KycPaymentDetails,
                    status = kycStatus,
                    detailNote = if (skipped) {
                        "KYC skipped — complete from profile to receive orders."
                    } else {
                        null
                    },
                ),
            ),
        )
    }
}
