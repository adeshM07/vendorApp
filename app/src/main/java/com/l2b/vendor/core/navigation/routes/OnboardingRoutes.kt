package com.l2b.vendor.core.navigation.routes

object OnboardingRoutes {
    const val GRAPH = "onboarding"
    const val SPLASH = "onboarding/splash"
    const val LANGUAGE = "onboarding/language"
    const val WALKTHROUGH = "onboarding/walkthrough"
    const val SIGN_UP = "onboarding/sign_up"
    const val OTP_VERIFICATION = "onboarding/otp_verification/{mobileNumber}"
    const val ROLE_SELECTION = "onboarding/role_selection"
    const val OPERATOR_TELL_US_ABOUT_YOURSELF = "onboarding/operator/tell_us"
    const val OPERATOR_SKILLS_LISTING = "onboarding/operator/skills"
    const val OPERATOR_KYC = "onboarding/operator/kyc"
    const val OPERATOR_PROFILE_VERIFICATION =
        "onboarding/operator/profile_verification?kycSkipped={kycSkipped}&persona={persona}"
    const val VENDOR_CATEGORY_SELECTION = "onboarding/vendor_category_selection"
    const val MATERIALS_VENDOR_TELL_US_ABOUT_YOURSELF = "onboarding/materials/tell_us"
    const val MATERIALS_VENDOR_KYC = "onboarding/materials/kyc"
    const val MATERIALS_VENDOR_PROFILE_VERIFICATION =
        "onboarding/materials/profile_verification?kycSkipped={kycSkipped}"
    const val RENTAL_VENDOR_BASIC_INFO = "onboarding/rental/basic_info"
    const val RENTAL_MACHINE_LISTING =
        "onboarding/rental/machine_listing/{machineCount}/{isCompany}"
    const val RENTAL_VENDOR_SKILLS_LISTING =
        "onboarding/rental/skills/{isCompany}"
    const val RENTAL_VENDOR_KYC = "onboarding/rental/kyc"
    const val RENTAL_VENDOR_COMPANY_KYC = "onboarding/rental/kyc/company"
    const val RENTAL_VENDOR_PROFILE_VERIFICATION =
        "onboarding/rental/profile_verification?kycSkipped={kycSkipped}"

    fun otpVerification(mobileNumber: String): String =
        "onboarding/otp_verification/$mobileNumber"

    fun rentalMachineListing(machineCount: Int, isCompany: Boolean): String =
        "onboarding/rental/machine_listing/$machineCount/$isCompany"

    fun rentalVendorSkillsListing(isCompany: Boolean): String =
        "onboarding/rental/skills/$isCompany"

    fun rentalVendorProfileVerification(kycSkipped: Boolean = false): String =
        "onboarding/rental/profile_verification?kycSkipped=$kycSkipped"

    fun operatorProfileVerification(kycSkipped: Boolean = false): String =
        "onboarding/operator/profile_verification?kycSkipped=$kycSkipped&persona=operator"

    fun materialsVendorProfileVerification(kycSkipped: Boolean = false): String =
        "onboarding/materials/profile_verification?kycSkipped=$kycSkipped"
}

