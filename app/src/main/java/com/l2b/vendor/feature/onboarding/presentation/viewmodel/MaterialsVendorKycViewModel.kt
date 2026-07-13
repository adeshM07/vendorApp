package com.l2b.vendor.feature.onboarding.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.onboarding.data.session.MaterialsOnboardingSession
import com.l2b.vendor.feature.onboarding.presentation.state.MaterialsVendorKycUiState
import com.l2b.vendor.feature.onboarding.presentation.state.RentalKycDropdownField
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class MaterialsVendorKycViewModel @Inject constructor(
    private val materialsOnboardingSession: MaterialsOnboardingSession,
) : ViewModel() {

    private val _uiState = MutableStateFlow(MaterialsVendorKycUiState())
    val uiState: StateFlow<MaterialsVendorKycUiState> = _uiState.asStateFlow()

    fun onAadharNumberChange(value: String) {
        _uiState.update { it.copy(aadharNumber = value.filter(Char::isDigit).take(12)) }
    }

    fun onAadharCardUploaded() {
        // TODO: document picker (FR-MAT-003).
        _uiState.update { it.copy(aadharFileName = MOCK_UPLOADED_FILE_NAME) }
    }

    fun onPanNumberChange(value: String) {
        _uiState.update { it.copy(panNumber = value.uppercase().take(10)) }
    }

    fun onPanCardUploaded() {
        _uiState.update { it.copy(panFileName = MOCK_UPLOADED_FILE_NAME) }
    }

    fun onCompanyGstNumberChange(value: String) {
        _uiState.update { it.copy(companyGstNumber = value.uppercase()) }
    }

    fun onDropdownExpandedChange(field: RentalKycDropdownField, expanded: Boolean) {
        _uiState.update { state ->
            state.copy(expandedDropdown = if (expanded) field else null)
        }
    }

    fun onBankNameSelected(value: String) {
        _uiState.update { it.copy(bankName = value, expandedDropdown = null) }
    }

    fun onBankBranchSelected(value: String) {
        _uiState.update { it.copy(bankBranchName = value, expandedDropdown = null) }
    }

    fun onIfscCodeChange(value: String) {
        _uiState.update { it.copy(ifscCode = value.uppercase()) }
    }

    fun onBankLinkedMobileChange(value: String) {
        _uiState.update { it.copy(bankLinkedMobile = value.filter(Char::isDigit).take(10)) }
    }

    fun onCancelledChequeUploaded() {
        _uiState.update { it.copy(cancelledChequeFileName = MOCK_UPLOADED_FILE_NAME) }
    }

    fun onUpiIdChange(value: String) {
        _uiState.update { it.copy(upiId = value) }
    }

    fun onContinue(onSuccess: () -> Unit) {
        val state = _uiState.value
        if (!state.canContinue) return
        materialsOnboardingSession.saveKyc(
            aadharNumber = state.aadharNumber,
            panNumber = state.panNumber,
            companyGstNumber = state.companyGstNumber,
            bankName = state.bankName.orEmpty(),
            bankBranchName = state.bankBranchName.orEmpty(),
            ifscCode = state.ifscCode,
            bankLinkedMobile = state.bankLinkedMobile,
            upiId = state.upiId.trim(),
        )
        materialsOnboardingSession.markKycCompleted()
        onSuccess()
    }

    fun onSkipKyc(onNavigate: () -> Unit) {
        materialsOnboardingSession.markKycSkipped()
        onNavigate()
    }

    companion object {
        private const val MOCK_UPLOADED_FILE_NAME = "File name .pdf"
    }
}
