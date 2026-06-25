package com.l2b.vendor.core.navigation.graph

import androidx.navigation.NavHostController
import com.l2b.vendor.core.navigation.routes.OnboardingRoutes
import com.l2b.vendor.feature.onboarding.domain.model.ProfileVerificationPersona
import com.l2b.vendor.feature.onboarding.domain.model.RentalProfileVerificationSection

internal fun NavHostController.navigateProfileVerificationEdit(
    persona: ProfileVerificationPersona,
    rejectedSections: List<RentalProfileVerificationSection>,
) {
    when (rejectedSections.firstOrNull()) {
        RentalProfileVerificationSection.ProfileDetails -> {
            when (persona) {
                ProfileVerificationPersona.Operator ->
                    navigate(OnboardingRoutes.OPERATOR_TELL_US_ABOUT_YOURSELF) {
                        launchSingleTop = true
                    }
                ProfileVerificationPersona.RentalVendor ->
                    navigate(OnboardingRoutes.RENTAL_VENDOR_BASIC_INFO) {
                        launchSingleTop = true
                    }
            }
        }
        RentalProfileVerificationSection.YourMachine ->
            navigate(OnboardingRoutes.rentalMachineListing(machineCount = 1, isCompany = false)) {
                launchSingleTop = true
            }
        RentalProfileVerificationSection.YourSkills -> {
            when (persona) {
                ProfileVerificationPersona.Operator ->
                    navigate(OnboardingRoutes.OPERATOR_SKILLS_LISTING) {
                        launchSingleTop = true
                    }
                ProfileVerificationPersona.RentalVendor ->
                    navigate(OnboardingRoutes.rentalVendorSkillsListing(isCompany = false)) {
                        launchSingleTop = true
                    }
            }
        }
        RentalProfileVerificationSection.KycPaymentDetails -> {
            when (persona) {
                ProfileVerificationPersona.Operator ->
                    navigate(OnboardingRoutes.OPERATOR_KYC) {
                        launchSingleTop = true
                    }
                ProfileVerificationPersona.RentalVendor ->
                    navigate(OnboardingRoutes.RENTAL_VENDOR_KYC) {
                        launchSingleTop = true
                    }
            }
        }
        null -> Unit
    }
}
