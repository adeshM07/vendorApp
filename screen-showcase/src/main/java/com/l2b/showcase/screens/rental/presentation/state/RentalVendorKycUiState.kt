package com.l2b.showcase.screens.rental.presentation.state

data class RentalVendorKycForm(
    val documentType: String = "",
    val documentNumber: String = "",
    val gstNumber: String = "",
    val bankName: String = "",
    val accountNumber: String = "",
    val ifscCode: String = "",
    val branchAddress: String = "",
    val mobileLinkedToBank: String = "",
    val upiId: String = "",
)
