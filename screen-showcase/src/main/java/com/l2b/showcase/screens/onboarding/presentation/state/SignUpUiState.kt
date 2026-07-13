package com.l2b.showcase.screens.onboarding.presentation.state



data class SignUpForm(

    val mobileNumber: String = "",

    val termsAccepted: Boolean = false,

    val isLoading: Boolean = false,

) {

    val canGetOtp: Boolean

        get() = mobileNumber.length == MOBILE_NUMBER_LENGTH && termsAccepted



    companion object {

        const val MOBILE_NUMBER_LENGTH = 10

    }

}


