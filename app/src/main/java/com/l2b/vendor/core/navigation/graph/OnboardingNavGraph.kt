package com.l2b.vendor.core.navigation.graph

import androidx.compose.runtime.Composable
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.l2b.vendor.core.navigation.routes.OnboardingRoutes
import com.l2b.vendor.feature.onboarding.domain.model.MaterialsProfileVerificationSection
import com.l2b.vendor.feature.onboarding.domain.model.ProfileVerificationPersona
import com.l2b.vendor.feature.onboarding.domain.model.RentalProfileVerificationSection
import com.l2b.vendor.feature.onboarding.domain.model.UserRole
import com.l2b.vendor.feature.onboarding.domain.model.VendorCategory
import com.l2b.vendor.feature.onboarding.presentation.screen.language.LanguageSelectionScreen
import com.l2b.vendor.feature.onboarding.presentation.screen.otp.OtpVerificationScreen
import com.l2b.vendor.feature.onboarding.presentation.screen.role.RoleSelectionScreen
import com.l2b.vendor.feature.onboarding.presentation.screen.signup.SignUpScreen
import com.l2b.vendor.feature.onboarding.presentation.screen.materials.MaterialsVendorKycScreen
import com.l2b.vendor.feature.onboarding.presentation.screen.materials.MaterialsVendorProfileVerificationScreen
import com.l2b.vendor.feature.onboarding.presentation.screen.materials.MaterialsVendorTellUsAboutYourselfScreen
import com.l2b.vendor.feature.onboarding.presentation.screen.operator.OperatorSkillsListingScreen
import com.l2b.vendor.feature.onboarding.presentation.screen.operator.OperatorTellUsAboutYourselfScreen
import com.l2b.vendor.feature.onboarding.presentation.screen.rental.RentalMachineListingScreen
import com.l2b.vendor.feature.onboarding.presentation.screen.rental.RentalVendorBasicInfoScreen
import com.l2b.vendor.feature.onboarding.presentation.screen.rental.RentalVendorCompanyKycScreen
import com.l2b.vendor.feature.onboarding.presentation.screen.rental.RentalVendorKycScreen
import com.l2b.vendor.feature.onboarding.presentation.screen.rental.RentalVendorProfileVerificationScreen
import com.l2b.vendor.feature.onboarding.presentation.screen.rental.RentalVendorSkillsListingScreen
import com.l2b.vendor.feature.onboarding.presentation.screen.vendorcategory.VendorCategorySelectionScreen
import com.l2b.vendor.feature.onboarding.presentation.screen.walkthrough.OnboardingWalkthroughScreen

fun NavGraphBuilder.onboardingGraph(
    navController: NavHostController,
    startDestination: String = OnboardingRoutes.SPLASH,
    onRentalVendorHome: () -> Unit = {},
    onOperatorHome: () -> Unit = {},
    onMaterialsVendorHome: () -> Unit = {},
    onMaterialsVendorInventory: () -> Unit = {},
    onContactUsToRegister: () -> Unit = {},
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
    roleSelectionContent: @Composable (onContinue: (UserRole) -> Unit) -> Unit = { onContinue ->
        RoleSelectionScreen(
            onContinue = onContinue,
            onContactUsToRegister = onContactUsToRegister,
        )
    },
    operatorTellUsAboutYourselfContent: @Composable (
        onBack: () -> Unit,
        onContinue: () -> Unit,
    ) -> Unit = { onBack, onContinue ->
        OperatorTellUsAboutYourselfScreen(
            onBack = onBack,
            onContinue = onContinue,
        )
    },
    vendorCategorySelectionContent: @Composable (onContinue: (VendorCategory) -> Unit) -> Unit = {
        VendorCategorySelectionScreen(onContinue = it)
    },
    materialsVendorTellUsContent: @Composable (
        onBack: () -> Unit,
        onSkipKyc: () -> Unit,
        onCompleteKyc: () -> Unit,
    ) -> Unit = { onBack, onSkipKyc, onCompleteKyc ->
        MaterialsVendorTellUsAboutYourselfScreen(
            onBack = onBack,
            onSkipKyc = onSkipKyc,
            onCompleteKyc = onCompleteKyc,
        )
    },
    rentalVendorBasicInfoContent: @Composable (
        onBack: () -> Unit,
        onContinue: (machineCount: Int, isCompany: Boolean) -> Unit,
    ) -> Unit = { onBack, onContinue ->
        RentalVendorBasicInfoScreen(
            onBack = onBack,
            onContinue = onContinue,
            onContactUsToRegister = onContactUsToRegister,
        )
    },
    rentalMachineListingContent: @Composable (
        onBack: () -> Unit,
        onSkipKyc: () -> Unit,
        onCompleteKyc: () -> Unit,
        onNavigateToSkillsListing: () -> Unit,
    ) -> Unit = { onBack, onSkipKyc, onCompleteKyc, onNavigateToSkillsListing ->
        RentalMachineListingScreen(
            onBack = onBack,
            onSkipKyc = onSkipKyc,
            onCompleteKyc = onCompleteKyc,
            onNavigateToSkillsListing = onNavigateToSkillsListing,
            onContactUsToRegister = onContactUsToRegister,
        )
    },
    rentalVendorSkillsListingContent: @Composable (
        onBack: () -> Unit,
        onSkipKyc: () -> Unit,
        onCompleteKyc: () -> Unit,
    ) -> Unit = { onBack, onSkipKyc, onCompleteKyc ->
        RentalVendorSkillsListingScreen(
            onBack = onBack,
            onSkipKyc = onSkipKyc,
            onCompleteKyc = onCompleteKyc,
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
    rentalVendorProfileVerificationContent: @Composable (
        onContinue: () -> Unit,
        onContactUsToRegister: () -> Unit,
        onEdit: (List<RentalProfileVerificationSection>) -> Unit,
    ) -> Unit = { onContinue, onContactUsToRegister, onEdit ->
        RentalVendorProfileVerificationScreen(
            onContinue = onContinue,
            onContactUsToRegister = onContactUsToRegister,
            onEdit = onEdit,
        )
    },
    materialsVendorProfileVerificationContent: @Composable (
        onExploreApp: () -> Unit,
        onImportCsv: () -> Unit,
        onContactUsToRegister: () -> Unit,
        onEdit: (List<MaterialsProfileVerificationSection>) -> Unit,
    ) -> Unit = { onExploreApp, onImportCsv, onContactUsToRegister, onEdit ->
        MaterialsVendorProfileVerificationScreen(
            onExploreApp = onExploreApp,
            onImportCsv = onImportCsv,
            onContactUsToRegister = onContactUsToRegister,
            onEdit = onEdit,
        )
    },
) {
    navigation(
        route = OnboardingRoutes.GRAPH,
        startDestination = startDestination,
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
                    UserRole.OperatorDriver ->
                        navController.navigate(OnboardingRoutes.OPERATOR_TELL_US_ABOUT_YOURSELF)
                }
            }
        }
        composable(OnboardingRoutes.OPERATOR_TELL_US_ABOUT_YOURSELF) {
            operatorTellUsAboutYourselfContent(
                { navController.popBackStack() },
                {
                    navController.navigate(OnboardingRoutes.OPERATOR_SKILLS_LISTING) {
                        launchSingleTop = true
                    }
                },
            )
        }
        composable(OnboardingRoutes.OPERATOR_SKILLS_LISTING) {
            OperatorSkillsListingScreen(
                onBack = { navController.popBackStack() },
                onSkipKyc = {
                    navController.navigate(
                        OnboardingRoutes.operatorProfileVerification(kycSkipped = true),
                    ) {
                        launchSingleTop = true
                    }
                },
                onCompleteKyc = {
                    navController.navigate(OnboardingRoutes.OPERATOR_KYC) {
                        launchSingleTop = true
                    }
                },
            )
        }
        composable(route = OnboardingRoutes.OPERATOR_KYC) {
            rentalVendorKycContent(
                { navController.popBackStack() },
                {
                    navController.navigate(
                        OnboardingRoutes.operatorProfileVerification(kycSkipped = false),
                    ) {
                        launchSingleTop = true
                    }
                },
            )
        }
        composable(
            route = OnboardingRoutes.OPERATOR_PROFILE_VERIFICATION,
            arguments = listOf(
                navArgument("kycSkipped") {
                    type = NavType.BoolType
                    defaultValue = false
                },
                navArgument("persona") {
                    type = NavType.StringType
                    defaultValue = "operator"
                },
            ),
        ) {
            rentalVendorProfileVerificationContent(
                onOperatorHome,
                onContactUsToRegister,
                { rejectedSections ->
                    navController.navigateProfileVerificationEdit(
                        persona = ProfileVerificationPersona.Operator,
                        rejectedSections = rejectedSections,
                    )
                },
            )
        }
        composable(OnboardingRoutes.VENDOR_CATEGORY_SELECTION) {
            vendorCategorySelectionContent { category ->
                when (category) {
                    VendorCategory.Rental ->
                        navController.navigate(OnboardingRoutes.RENTAL_VENDOR_BASIC_INFO)
                    VendorCategory.Materials ->
                        navController.navigate(OnboardingRoutes.MATERIALS_VENDOR_TELL_US_ABOUT_YOURSELF)
                }
            }
        }
        composable(OnboardingRoutes.MATERIALS_VENDOR_TELL_US_ABOUT_YOURSELF) {
            materialsVendorTellUsContent(
                { navController.popBackStack() },
                {
                    navController.navigate(
                        OnboardingRoutes.materialsVendorProfileVerification(kycSkipped = true),
                    ) {
                        launchSingleTop = true
                    }
                },
                {
                    navController.navigate(OnboardingRoutes.MATERIALS_VENDOR_KYC) {
                        launchSingleTop = true
                    }
                },
            )
        }
        composable(OnboardingRoutes.MATERIALS_VENDOR_KYC) {
            MaterialsVendorKycScreen(
                onBack = { navController.popBackStack() },
                onContinue = {
                    navController.navigate(
                        OnboardingRoutes.materialsVendorProfileVerification(kycSkipped = false),
                    ) {
                        launchSingleTop = true
                    }
                },
                onSkipKyc = {
                    navController.navigate(
                        OnboardingRoutes.materialsVendorProfileVerification(kycSkipped = true),
                    ) {
                        launchSingleTop = true
                    }
                },
            )
        }
        composable(
            route = OnboardingRoutes.MATERIALS_VENDOR_PROFILE_VERIFICATION,
            arguments = listOf(
                navArgument("kycSkipped") {
                    type = NavType.BoolType
                    defaultValue = false
                },
            ),
        ) {
            materialsVendorProfileVerificationContent(
                onMaterialsVendorHome,
                onMaterialsVendorInventory,
                onContactUsToRegister,
            ) { rejectedSections ->
                    when (rejectedSections.firstOrNull()) {
                        MaterialsProfileVerificationSection.ProfileDetails ->
                            navController.navigate(OnboardingRoutes.MATERIALS_VENDOR_TELL_US_ABOUT_YOURSELF) {
                                launchSingleTop = true
                            }
                        MaterialsProfileVerificationSection.KycPaymentDetails ->
                            navController.navigate(OnboardingRoutes.MATERIALS_VENDOR_KYC) {
                                launchSingleTop = true
                            }
                        null -> Unit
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
                {
                    navController.navigate(OnboardingRoutes.rentalVendorSkillsListing(isCompany)) {
                        launchSingleTop = true
                    }
                },
            )
        }
        composable(
            route = OnboardingRoutes.RENTAL_VENDOR_SKILLS_LISTING,
            arguments = listOf(
                navArgument("isCompany") { type = NavType.BoolType },
            ),
        ) { backStackEntry ->
            val isCompany = backStackEntry.arguments?.getBoolean("isCompany") ?: false
            rentalVendorSkillsListingContent(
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
            rentalVendorProfileVerificationContent(
                onRentalVendorHome,
                onContactUsToRegister,
                { rejectedSections ->
                    navController.navigateProfileVerificationEdit(
                        persona = ProfileVerificationPersona.RentalVendor,
                        rejectedSections = rejectedSections,
                    )
                },
            )
        }
    }
}
