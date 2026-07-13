package com.l2b.showcase.screens.rental.presentation.state

data class RentalVendorEditProfileForm(
    val fullName: String = "",
    val phoneNumber: String = "",
    val companyName: String = "",
    val companyEmail: String = "",
) {
    val isSaveEnabled: Boolean
        get() = fullName.isNotBlank() && phoneNumber.isNotBlank()
}
