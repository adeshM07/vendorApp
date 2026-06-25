package com.l2b.vendor.feature.onboarding.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.l2b.vendor.feature.onboarding.data.session.OperatorOnboardingSession
import com.l2b.vendor.feature.onboarding.domain.model.OperatorAffiliationMode
import com.l2b.vendor.feature.onboarding.domain.model.StoredOperatorAffiliation
import com.l2b.vendor.feature.onboarding.domain.repository.VendorSessionRepository
import com.l2b.vendor.feature.onboarding.presentation.state.OperatorTellUsAboutYourselfUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OperatorTellUsAboutYourselfViewModel @Inject constructor(
    private val operatorOnboardingSession: OperatorOnboardingSession,
    private val vendorSessionRepository: VendorSessionRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(OperatorTellUsAboutYourselfUiState())
    val uiState: StateFlow<OperatorTellUsAboutYourselfUiState> = _uiState.asStateFlow()

    fun onNameChange(value: String) {
        _uiState.update { it.copy(name = value) }
    }

    fun onEmailChange(value: String) {
        _uiState.update { it.copy(email = value) }
    }

    fun onProfilePhotoClick() {
        // TODO: open Driver/Operator Profile Photo Capture (FR-DRV-002).
        _uiState.update { it.copy(hasProfilePhoto = true) }
    }

    fun onTpiDocumentUploaded() {
        // TODO: open document picker / camera capture.
        _uiState.update { it.copy(hasTpiDocument = true) }
    }

    fun onAssociatedWithCompanyChange(checked: Boolean) {
        _uiState.update {
            it.copy(
                isAssociatedWithCompany = checked,
                companyId = if (checked) it.companyId else "",
                companyIdError = null,
            )
        }
    }

    fun onCompanyIdChange(value: String) {
        _uiState.update {
            it.copy(
                companyId = value,
                companyIdError = null,
            )
        }
    }

    fun onCompanyIdFocusLost() {
        validateCompanyIdIfNeeded()
    }

    fun onContinue(onSuccess: () -> Unit) {
        if (_uiState.value.isAssociatedWithCompany) {
            validateCompanyIdIfNeeded()
        } else {
            _uiState.update { it.copy(companyIdError = null) }
        }
        val state = _uiState.value
        if (!state.canContinue) return

        val mode = if (state.isAssociatedWithCompany) {
            OperatorAffiliationMode.UnderVendor
        } else {
            OperatorAffiliationMode.Independent
        }
        val companyId = state.companyId.takeIf { state.isAssociatedWithCompany }
        viewModelScope.launch {
            operatorOnboardingSession.saveAffiliation(
                mode = mode,
                companyId = companyId,
            )
            vendorSessionRepository.saveOperatorAffiliation(
                StoredOperatorAffiliation(
                    mode = mode,
                    companyId = companyId,
                ),
            )
            onSuccess()
        }
    }

    private fun validateCompanyIdIfNeeded() {
        _uiState.update { state ->
            if (!state.isAssociatedWithCompany) {
                return@update state.copy(companyIdError = null)
            }
            val error = when {
                state.companyId.isBlank() -> null
                isValidCompanyId(state.companyId) -> null
                else -> "Company Id not found. Please check with your vendor admin."
            }
            state.copy(companyIdError = error)
        }
    }

    private fun isValidCompanyId(companyId: String): Boolean =
        companyId.trim() == MOCK_VALID_COMPANY_ID

    companion object {
        /** Mock vendor Company Id from Rental Vendor Profile Menu badge. */
        private const val MOCK_VALID_COMPANY_ID = "10298"
    }
}
