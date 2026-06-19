package com.l2b.vendor.core.navigation.routes

object OnboardingRoutes {
    const val GRAPH = "onboarding"
    const val SPLASH = "onboarding/splash"
    const val LANGUAGE = "onboarding/language"
    const val WALKTHROUGH = "onboarding/walkthrough"
    const val SIGN_UP = "onboarding/sign_up"
    const val OTP_VERIFICATION = "onboarding/otp_verification/{mobileNumber}"
    const val ROLE_SELECTION = "onboarding/role_selection"
    const val VENDOR_CATEGORY_SELECTION = "onboarding/vendor_category_selection"
    const val RENTAL_VENDOR_BASIC_INFO = "onboarding/rental/basic_info"
    const val RENTAL_MACHINE_LISTING =
        "onboarding/rental/machine_listing/{machineCount}/{isCompany}"
    const val RENTAL_VENDOR_KYC = "onboarding/rental/kyc"
    const val RENTAL_VENDOR_COMPANY_KYC = "onboarding/rental/kyc/company"
    const val RENTAL_VENDOR_PROFILE_VERIFICATION =
        "onboarding/rental/profile_verification?kycSkipped={kycSkipped}"

    fun otpVerification(mobileNumber: String): String =
        "onboarding/otp_verification/$mobileNumber"

    fun rentalMachineListing(machineCount: Int, isCompany: Boolean): String =
        "onboarding/rental/machine_listing/$machineCount/$isCompany"

    fun rentalVendorProfileVerification(kycSkipped: Boolean = false): String =
        "onboarding/rental/profile_verification?kycSkipped=$kycSkipped"
}

