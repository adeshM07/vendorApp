package com.l2b.vendor.feature.rental.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.rental.presentation.state.RentalVendorKycUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class RentalVendorKycViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(mockKycState())
    val uiState: StateFlow<RentalVendorKycUiState> = _uiState.asStateFlow()

    private fun mockKycState() = RentalVendorKycUiState(
        documentType = "Company PAN card",
        documentNumber = "KPA57GP38",
        gstNumber = "#PMNMPB121212",
        bankName = "ICICI",
        accountNumber = "**********9294",
        ifscCode = "BKID0000618",
        branchAddress = "Bel road, Sanjay Nagar",
        mobileLinkedToBank = "********09",
        upiId = "Samadhan@okicici",
    )
}
