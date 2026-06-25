package com.l2b.vendor.feature.rental.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.rental.presentation.state.RentalVendorEditProfileUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class RentalVendorEditProfileViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(mockEditProfileState())
    val uiState: StateFlow<RentalVendorEditProfileUiState> = _uiState.asStateFlow()

    fun onFullNameChanged(value: String) {
        _uiState.update { it.copy(fullName = value) }
    }

    fun onPhoneNumberChanged(value: String) {
        _uiState.update { it.copy(phoneNumber = value) }
    }

    fun onUpdateCompanyClick() {
        // Company update flow will be wired when backend is available.
    }

    fun onProfilePhotoClick() {
        // Photo picker will be wired when backend is available.
    }

    fun onSaveClick() {
        if (!_uiState.value.isSaveEnabled) return
        // Profile save will be wired when backend is available.
    }

    private fun mockEditProfileState() = RentalVendorEditProfileUiState(
        fullName = "Adesh malegaon",
        phoneNumber = "+91 9292929292",
        companyName = "Vedapixel Tech Solutions Pvt Ltd.",
        companyEmail = "Shruti@vedapixel.com",
    )
}
