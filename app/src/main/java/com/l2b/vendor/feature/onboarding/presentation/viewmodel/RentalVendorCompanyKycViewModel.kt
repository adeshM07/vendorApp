package com.l2b.vendor.feature.onboarding.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.onboarding.presentation.state.RentalKycDropdownField
import com.l2b.vendor.feature.onboarding.presentation.state.RentalVendorCompanyKycUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class RentalVendorCompanyKycViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(RentalVendorCompanyKycUiState())
    val uiState: StateFlow<RentalVendorCompanyKycUiState> = _uiState.asStateFlow()

    fun onCompanyPanNumberChange(value: String) {
        _uiState.update { it.copy(companyPanNumber = value.uppercase().take(10)) }
    }

    fun onPanCardUploaded() {
        _uiState.update { it.copy(hasPanCard = true) }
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
        _uiState.update { it.copy(hasCancelledCheque = true) }
    }

    fun onUpiIdChange(value: String) {
        _uiState.update { it.copy(upiId = value) }
    }

    fun onContinue(onSuccess: () -> Unit) {
        if (!_uiState.value.canContinue) return
        onSuccess()
    }
}
