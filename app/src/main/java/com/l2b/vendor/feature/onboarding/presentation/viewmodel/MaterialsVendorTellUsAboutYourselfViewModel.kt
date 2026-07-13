package com.l2b.vendor.feature.onboarding.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.onboarding.data.session.MaterialsOnboardingSession
import com.l2b.vendor.feature.onboarding.domain.model.CompanyType
import com.l2b.vendor.feature.onboarding.presentation.state.MaterialsVendorTellUsAboutYourselfUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class MaterialsVendorTellUsAboutYourselfViewModel @Inject constructor(
    private val materialsOnboardingSession: MaterialsOnboardingSession,
) : ViewModel() {

    private val _uiState = MutableStateFlow(MaterialsVendorTellUsAboutYourselfUiState())
    val uiState: StateFlow<MaterialsVendorTellUsAboutYourselfUiState> = _uiState.asStateFlow()

    fun onNameChange(value: String) {
        _uiState.update { it.copy(name = value) }
    }

    fun onEmailChange(value: String) {
        _uiState.update { it.copy(email = value) }
    }

    fun onProfilePhotoClick() {
        // TODO: open Materials Vendor Profile Photo Capture (FR-MAT-002).
        _uiState.update { it.copy(hasProfilePhoto = true) }
    }

    fun onCompanyTypeMenuExpandedChange(expanded: Boolean) {
        _uiState.update { it.copy(companyTypeMenuExpanded = expanded) }
    }

    fun onCompanyTypeSelected(companyType: CompanyType) {
        _uiState.update {
            it.copy(
                companyType = companyType,
                companyTypeMenuExpanded = false,
            )
        }
    }

    fun onContinue() {
        val state = _uiState.value
        val companyType = state.companyType ?: return
        if (!state.canContinue) return

        materialsOnboardingSession.saveTellUsAboutYourself(
            name = state.name,
            email = state.email,
            hasProfilePhoto = state.hasProfilePhoto,
            companyType = companyType,
        )
        _uiState.update { it.copy(showKycPromptDialog = true) }
    }

    fun onDismissKycPromptDialog() {
        _uiState.update { it.copy(showKycPromptDialog = false) }
    }

    fun onSkipKyc(onNavigate: () -> Unit) {
        materialsOnboardingSession.markKycSkipped()
        _uiState.update { it.copy(showKycPromptDialog = false) }
        onNavigate()
    }

    fun onCompleteKyc(onNavigate: () -> Unit) {
        _uiState.update { it.copy(showKycPromptDialog = false) }
        onNavigate()
    }
}
