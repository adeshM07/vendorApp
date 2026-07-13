package com.l2b.showcase.screens.onboarding.presentation.state

data class OtpVerificationForm(
    val mobileNumber: String = "",
    val otpDigits: List<String> = List(OTP_DIGIT_COUNT) { "" },
    val resendSecondsRemaining: Int = RESEND_COUNTDOWN_SECONDS,
    val isLoading: Boolean = false,
) {
    val formattedMobile: String
        get() = if (mobileNumber.length == 10) {
            "+91 $mobileNumber"
        } else {
            mobileNumber
        }

    val canContinue: Boolean
        get() = otpDigits.all { it.length == 1 }

    val resendLabel: String
        get() = if (resendSecondsRemaining > 0) {
            "OTP Resend in ${resendSecondsRemaining}s"
        } else {
            "Resend OTP"
        }

    companion object {
        const val OTP_DIGIT_COUNT = 4
        const val RESEND_COUNTDOWN_SECONDS = 60
    }
}
