package com.l2b.vendor.core.navigation.graph

import androidx.compose.runtime.Composable
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.l2b.vendor.core.navigation.routes.OnboardingRoutes
import com.l2b.vendor.feature.onboarding.domain.model.UserRole
import com.l2b.vendor.feature.onboarding.domain.model.VendorCategory
import com.l2b.vendor.feature.onboarding.presentation.screen.language.LanguageSelectionScreen
import com.l2b.vendor.feature.onboarding.presentation.screen.otp.OtpVerificationScreen
import com.l2b.vendor.feature.onboarding.presentation.screen.role.RoleSelectionScreen
import com.l2b.vendor.feature.onboarding.presentation.screen.signup.SignUpScreen
import com.l2b.vendor.feature.onboarding.presentation.screen.rental.RentalMachineListingScreen
import com.l2b.vendor.feature.onboarding.presentation.screen.rental.RentalVendorBasicInfoScreen
import com.l2b.vendor.feature.onboarding.presentation.screen.rental.RentalVendorCompanyKycScreen
import com.l2b.vendor.feature.onboarding.presentation.screen.rental.RentalVendorKycScreen
import com.l2b.vendor.feature.onboarding.presentation.screen.rental.RentalVendorProfileVerificationScreen
import com.l2b.vendor.feature.onboarding.presentation.screen.vendorcategory.VendorCategorySelectionScreen
import com.l2b.vendor.feature.onboarding.presentation.screen.walkthrough.OnboardingWalkthroughScreen

fun NavGraphBuilder.onboardingGraph(
    navController: NavHostController,
    onRentalVendorHome: () -> Unit = {},
    splashContent: @Composable (onFinished: () -> Unit) -> Unit,
    languageContent: @Composable (onGetStarted: () -> Unit) -> Unit = {
        LanguageSelectionScreen(onGetStarted = it)
    },
    walkthroughContent: @Composable (onComplete: () -> Unit) -> Unit = {
        OnboardingWalkthroughScreen(onComplete = it)
    },
    signUpContent: @Composable (onGetOtp: (String) -> Unit) -> Unit = {
        SignUpScreen(onGetOtp = it)
    },
    otpVerificationContent: @Composable (
        onContinue: () -> Unit,
        onEditNumber: () -> Unit,
    ) -> Unit = { onContinue, onEditNumber ->
        OtpVerificationScreen(
            onContinue = onContinue,
            onEditNumber = onEditNumber,
        )
    },
    roleSelectionContent: @Composable (onContinue: (UserRole) -> Unit) -> Unit = {
        RoleSelectionScreen(onContinue = it)
    },
    vendorCategorySelectionContent: @Composable (onContinue: (VendorCategory) -> Unit) -> Unit = {
        VendorCategorySelectionScreen(onContinue = it)
    },
    rentalVendorBasicInfoContent: @Composable (
        onBack: () -> Unit,
        onContinue: (machineCount: Int, isCompany: Boolean) -> Unit,
    ) -> Unit = { onBack, onContinue ->
        RentalVendorBasicInfoScreen(
            onBack = onBack,
            onContinue = onContinue,
            onContactUsToRegister = {},
        )
    },
    rentalMachineListingContent: @Composable (
        onBack: () -> Unit,
        onSkipKyc: () -> Unit,
        onCompleteKyc: () -> Unit,
    ) -> Unit = { onBack, onSkipKyc, onCompleteKyc ->
        RentalMachineListingScreen(
            onBack = onBack,
            onSkipKyc = onSkipKyc,
            onCompleteKyc = onCompleteKyc,
            onContactUsToRegister = {},
        )
    },
    rentalVendorKycContent: @Composable (
        onBack: () -> Unit,
        onContinue: () -> Unit,
    ) -> Unit = { onBack, onContinue ->
        RentalVendorKycScreen(
            onBack = onBack,
            onContinue = onContinue,
        )
    },
    rentalVendorCompanyKycContent: @Composable (
        onBack: () -> Unit,
        onContinue: () -> Unit,
    ) -> Unit = { onBack, onContinue ->
        RentalVendorCompanyKycScreen(
            onBack = onBack,
            onContinue = onContinue,
        )
    },
    rentalVendorProfileVerificationContent: @Composable (onContinue: () -> Unit) -> Unit = { onContinue ->
        RentalVendorProfileVerificationScreen(onContinue = onContinue)
    },
) {
    navigation(
        route = OnboardingRoutes.GRAPH,
        startDestination = OnboardingRoutes.SPLASH,
    ) {
        composable(OnboardingRoutes.SPLASH) {
            splashContent {
                navController.navigate(OnboardingRoutes.LANGUAGE) {
                    popUpTo(OnboardingRoutes.SPLASH) { inclusive = true }
                }
            }
        }
        composable(OnboardingRoutes.LANGUAGE) {
            languageContent {
                navController.navigate(OnboardingRoutes.WALKTHROUGH) {
                    popUpTo(OnboardingRoutes.LANGUAGE) { inclusive = true }
                }
            }
        }
        composable(OnboardingRoutes.WALKTHROUGH) {
            walkthroughContent {
                navController.navigate(OnboardingRoutes.SIGN_UP) {
                    popUpTo(OnboardingRoutes.WALKTHROUGH) { inclusive = true }
                }
            }
        }
        composable(OnboardingRoutes.SIGN_UP) {
            signUpContent { mobileNumber ->
                navController.navigate(OnboardingRoutes.otpVerification(mobileNumber))
            }
        }
        composable(
            route = OnboardingRoutes.OTP_VERIFICATION,
            arguments = listOf(
                navArgument("mobileNumber") { type = NavType.StringType },
            ),
        ) {
            otpVerificationContent(
                {
                    navController.navigate(OnboardingRoutes.ROLE_SELECTION) {
                        popUpTo(OnboardingRoutes.OTP_VERIFICATION) { inclusive = true }
                    }
                },
                {
                    navController.popBackStack(OnboardingRoutes.SIGN_UP, inclusive = false)
                },
            )
        }
        composable(OnboardingRoutes.ROLE_SELECTION) {
            roleSelectionContent { role ->
                when (role) {
                    UserRole.VendorOwner ->
                        navController.navigate(OnboardingRoutes.VENDOR_CATEGORY_SELECTION)
                    UserRole.OperatorDriver -> {
                        // Driver/Operator onboarding — next step (not implemented yet)
                    }
                }
            }
        }
        composable(OnboardingRoutes.VENDOR_CATEGORY_SELECTION) {
            vendorCategorySelectionContent { category ->
                when (category) {
                    VendorCategory.Rental ->
                        navController.navigate(OnboardingRoutes.RENTAL_VENDOR_BASIC_INFO)
                    VendorCategory.Materials -> {
                        // Materials Tell Us About Yourself — not implemented yet
                    }
                }
            }
        }
        composable(OnboardingRoutes.RENTAL_VENDOR_BASIC_INFO) {
            rentalVendorBasicInfoContent(
                { navController.popBackStack() },
                { machineCount, isCompany ->
                    navController.navigate(
                        OnboardingRoutes.rentalMachineListing(
                            machineCount = machineCount,
                            isCompany = isCompany,
                        ),
                    )
                },
            )
        }
        composable(
            route = OnboardingRoutes.RENTAL_MACHINE_LISTING,
            arguments = listOf(
                navArgument("machineCount") { type = NavType.IntType },
                navArgument("isCompany") { type = NavType.BoolType },
            ),
        ) { backStackEntry ->
            val isCompany = backStackEntry.arguments?.getBoolean("isCompany") ?: false
            rentalMachineListingContent(
                { navController.popBackStack() },
                {
                    navController.navigate(
                        OnboardingRoutes.rentalVendorProfileVerification(kycSkipped = true),
                    ) {
                        launchSingleTop = true
                    }
                },
                {
                    if (isCompany) {
                        navController.navigate(OnboardingRoutes.RENTAL_VENDOR_COMPANY_KYC) {
                            launchSingleTop = true
                        }
                    } else {
                        navController.navigate(OnboardingRoutes.RENTAL_VENDOR_KYC) {
                            launchSingleTop = true
                        }
                    }
                },
            )
        }
        composable(route = OnboardingRoutes.RENTAL_VENDOR_KYC) {
            rentalVendorKycContent(
                { navController.popBackStack() },
                {
                    navController.navigate(
                        OnboardingRoutes.rentalVendorProfileVerification(kycSkipped = false),
                    ) {
                        launchSingleTop = true
                    }
                },
            )
        }
        composable(route = OnboardingRoutes.RENTAL_VENDOR_COMPANY_KYC) {
            rentalVendorCompanyKycContent(
                { navController.popBackStack() },
                {
                    navController.navigate(
                        OnboardingRoutes.rentalVendorProfileVerification(kycSkipped = false),
                    ) {
                        launchSingleTop = true
                    }
                },
            )
        }
        composable(
            route = OnboardingRoutes.RENTAL_VENDOR_PROFILE_VERIFICATION,
            arguments = listOf(
                navArgument("kycSkipped") {
                    type = NavType.BoolType
                    defaultValue = false
                },
            ),
        ) {
            rentalVendorProfileVerificationContent(onRentalVendorHome)
        }
    }
}
