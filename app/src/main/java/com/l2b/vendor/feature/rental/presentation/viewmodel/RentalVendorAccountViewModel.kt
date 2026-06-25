package com.l2b.vendor.feature.rental.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.rental.presentation.state.RentalVendorAccountUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class RentalVendorAccountViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(mockAccountState())
    val uiState: StateFlow<RentalVendorAccountUiState> = _uiState.asStateFlow()

    fun onUpdateCompanyClick() {
        // Company update flow will be wired when backend is available.
    }

    fun onProfilePhotoClick() {
        // Photo picker will be wired when backend is available.
    }

    private fun mockAccountState() = RentalVendorAccountUiState(
        fullName = "Adesh malegaon",
        phoneNumber = "+91 9292929292",
        companyName = "Vedapixel Tech Solutions Pvt Ltd.",
        companyEmail = "Shruti@vedapixel.com",
    )
}
