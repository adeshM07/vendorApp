package com.l2b.vendor.feature.rental.presentation.state

data class RentalVendorEditProfileUiState(
    val fullName: String = "",
    val phoneNumber: String = "",
    val companyName: String = "",
    val companyEmail: String = "",
) {
    val isSaveEnabled: Boolean
        get() = fullName.isNotBlank() && phoneNumber.isNotBlank()
}
