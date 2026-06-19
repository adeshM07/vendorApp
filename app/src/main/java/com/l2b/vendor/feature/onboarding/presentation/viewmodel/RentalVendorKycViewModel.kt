package com.l2b.vendor.feature.onboarding.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.onboarding.presentation.state.RentalKycDropdownField
import com.l2b.vendor.feature.onboarding.presentation.state.RentalVendorKycUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class RentalVendorKycViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(RentalVendorKycUiState())
    val uiState: StateFlow<RentalVendorKycUiState> = _uiState.asStateFlow()

    fun onAadharNumberChange(value: String) {
        _uiState.update { it.copy(aadharNumber = value) }
    }

    fun onAadharCardUploaded() {
        _uiState.update { it.copy(hasAadharCard = true) }
    }

    fun onPanNumberChange(value: String) {
        _uiState.update { it.copy(panNumber = value) }
    }

    fun onPanCardUploaded() {
        _uiState.update { it.copy(hasPanCard = true) }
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

    fun onUpiMobileChange(value: String) {
        _uiState.update { it.copy(upiMobile = value.filter(Char::isDigit).take(10)) }
    }

    fun onContinue(onSuccess: () -> Unit) {
        if (!_uiState.value.canContinue) return
        onSuccess()
    }
}
