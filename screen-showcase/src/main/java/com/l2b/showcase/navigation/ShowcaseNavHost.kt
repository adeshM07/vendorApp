package com.l2b.showcase.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.l2b.showcase.catalog.ScreenCatalog
import com.l2b.showcase.screens.helplegal.presentation.screen.FaqScreen
import com.l2b.showcase.screens.helplegal.presentation.screen.HelpSupportScreen
import com.l2b.showcase.screens.helplegal.presentation.screen.LiveChatSubmitQueryScreen
import com.l2b.showcase.screens.helplegal.presentation.screen.PoliciesScreen
import com.l2b.showcase.screens.helplegal.presentation.screen.RaiseSupportTicketScreen
import com.l2b.showcase.screens.helplegal.presentation.screen.ReferAndEarnScreen
import com.l2b.showcase.screens.helplegal.presentation.screen.TermsAndServicesScreen
import com.l2b.showcase.screens.helplegal.presentation.screen.TicketHistoryScreen
import com.l2b.showcase.screens.materials.presentation.screen.MaterialsVendorHomeScreen
import com.l2b.showcase.screens.materials.presentation.screen.MaterialsVendorInventoryScreen
import com.l2b.showcase.screens.materials.presentation.screen.completed.MaterialsVendorCompletedOrderDetailScreen
import com.l2b.showcase.screens.materials.presentation.screen.earning.MaterialsVendorEarningScreen
import com.l2b.showcase.screens.materials.presentation.screen.lifecycle.MaterialsVendorOrderLifecycleScreen
import com.l2b.showcase.screens.materials.presentation.screen.quickbooking.MaterialsVendorQuickBookingScreen
import com.l2b.showcase.screens.materials.presentation.screen.taxation.MaterialsVendorTaxationScreen
import com.l2b.showcase.screens.onboarding.presentation.screen.language.LanguageSelectionScreen
import com.l2b.showcase.screens.onboarding.presentation.screen.materials.MaterialsVendorKycScreen
import com.l2b.showcase.screens.onboarding.presentation.screen.materials.MaterialsVendorProfileVerificationScreen
import com.l2b.showcase.screens.onboarding.presentation.screen.materials.MaterialsVendorTellUsAboutYourselfScreen
import com.l2b.showcase.screens.onboarding.presentation.screen.operator.OperatorSkillsListingScreen
import com.l2b.showcase.screens.onboarding.presentation.screen.operator.OperatorTellUsAboutYourselfScreen
import com.l2b.showcase.screens.onboarding.presentation.screen.otp.OtpVerificationScreen
import com.l2b.showcase.screens.onboarding.presentation.screen.rental.RentalMachineListingScreen
import com.l2b.showcase.screens.onboarding.presentation.screen.rental.RentalVendorBasicInfoScreen
import com.l2b.showcase.screens.onboarding.presentation.screen.rental.RentalVendorCompanyKycScreen
import com.l2b.showcase.screens.onboarding.presentation.screen.rental.RentalVendorKycScreen
import com.l2b.showcase.screens.onboarding.presentation.screen.rental.RentalVendorProfileVerificationScreen
import com.l2b.showcase.screens.onboarding.presentation.screen.rental.RentalVendorSkillsListingScreen
import com.l2b.showcase.screens.onboarding.presentation.screen.role.RoleSelectionScreen
import com.l2b.showcase.screens.onboarding.presentation.screen.signup.SignUpScreen
import com.l2b.showcase.screens.onboarding.presentation.screen.splash.SplashScreen
import com.l2b.showcase.screens.onboarding.presentation.screen.vendorcategory.VendorCategorySelectionScreen
import com.l2b.showcase.screens.onboarding.presentation.screen.walkthrough.OnboardingWalkthroughScreen
import com.l2b.showcase.screens.rental.presentation.screen.account.RentalVendorAccountScreen
import com.l2b.showcase.screens.rental.presentation.screen.account.RentalVendorEditProfileScreen
import com.l2b.showcase.screens.rental.presentation.screen.completed.RentalVendorCompletedBookingDetailScreen
import com.l2b.showcase.screens.rental.presentation.screen.earning.RentalVendorAddMoneyScreen
import com.l2b.showcase.screens.rental.presentation.screen.earning.RentalVendorEarningIncentiveScreen
import com.l2b.showcase.screens.rental.presentation.screen.earning.RentalVendorTransferMoneyScreen
import com.l2b.showcase.screens.rental.presentation.screen.earning.RentalVendorWithdrawMoneyScreen
import com.l2b.showcase.screens.rental.presentation.screen.fleet.RentalVendorFleetScreen
import com.l2b.showcase.screens.rental.presentation.screen.home.RentalVendorHomeScreen
import com.l2b.showcase.screens.rental.presentation.screen.home.operator.OperatorAssignedMachineScreen
import com.l2b.showcase.screens.rental.presentation.screen.home.operator.OperatorHomeScreen
import com.l2b.showcase.screens.rental.presentation.screen.home.operator.skills.OperatorYourSkillsScreen
import com.l2b.showcase.screens.rental.presentation.screen.kyc.RentalVendorKycViewScreen
import com.l2b.showcase.screens.rental.presentation.screen.language.RentalVendorLanguageScreen
import com.l2b.showcase.screens.rental.presentation.screen.notification.RentalVendorNotificationScreen
import com.l2b.showcase.screens.rental.presentation.screen.quickbooking.QuickBookingScreen
import com.l2b.showcase.screens.rental.presentation.screen.settings.RentalVendorSettingsScreen
import com.l2b.showcase.screens.rental.presentation.screen.team.InviteTeamMemberScreen
import com.l2b.showcase.screens.rental.presentation.screen.team.ManageTeamScreen
import com.l2b.showcase.screens.rental.presentation.screen.team.TeamMemberDetailScreen
import com.l2b.showcase.screens.rental.presentation.screen.upcoming.RentalVendorUpcomingBookingListScreen

@Composable
fun ShowcaseNavHost() {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "catalog") {
        composable("catalog") { ScreenCatalog(navController::navigate) }
        composable("helplegal/presentation/screen/FaqScreen") {
            FaqScreen()
        }
        composable("helplegal/presentation/screen/HelpSupportScreen") {
            HelpSupportScreen()
        }
        composable("helplegal/presentation/screen/LiveChatSubmitQueryScreen") {
            LiveChatSubmitQueryScreen()
        }
        composable("helplegal/presentation/screen/PoliciesScreen") {
            PoliciesScreen()
        }
        composable("helplegal/presentation/screen/RaiseSupportTicketScreen") {
            RaiseSupportTicketScreen()
        }
        composable("helplegal/presentation/screen/ReferAndEarnScreen") {
            ReferAndEarnScreen()
        }
        composable("helplegal/presentation/screen/TermsAndServicesScreen") {
            TermsAndServicesScreen()
        }
        composable("helplegal/presentation/screen/TicketHistoryScreen") {
            TicketHistoryScreen()
        }
        composable("materials/presentation/screen/completed/MaterialsVendorCompletedOrderDetailScreen") {
            MaterialsVendorCompletedOrderDetailScreen()
        }
        composable("materials/presentation/screen/earning/MaterialsVendorEarningScreen") {
            MaterialsVendorEarningScreen()
        }
        composable("materials/presentation/screen/lifecycle/MaterialsVendorOrderLifecycleScreen") {
            MaterialsVendorOrderLifecycleScreen()
        }
        composable("materials/presentation/screen/MaterialsVendorHomeScreen") {
            MaterialsVendorHomeScreen()
        }
        composable("materials/presentation/screen/MaterialsVendorInventoryScreen") {
            MaterialsVendorInventoryScreen()
        }
        composable("materials/presentation/screen/quickbooking/MaterialsVendorQuickBookingScreen") {
            MaterialsVendorQuickBookingScreen()
        }
        composable("materials/presentation/screen/taxation/MaterialsVendorTaxationScreen") {
            MaterialsVendorTaxationScreen()
        }
        composable("onboarding/presentation/screen/language/LanguageSelectionScreen") {
            LanguageSelectionScreen()
        }
        composable("onboarding/presentation/screen/materials/MaterialsVendorKycScreen") {
            MaterialsVendorKycScreen()
        }
        composable("onboarding/presentation/screen/materials/MaterialsVendorProfileVerificationScreen") {
            MaterialsVendorProfileVerificationScreen()
        }
        composable("onboarding/presentation/screen/materials/MaterialsVendorTellUsAboutYourselfScreen") {
            MaterialsVendorTellUsAboutYourselfScreen()
        }
        composable("onboarding/presentation/screen/operator/OperatorSkillsListingScreen") {
            OperatorSkillsListingScreen()
        }
        composable("onboarding/presentation/screen/operator/OperatorTellUsAboutYourselfScreen") {
            OperatorTellUsAboutYourselfScreen()
        }
        composable("onboarding/presentation/screen/otp/OtpVerificationScreen") {
            OtpVerificationScreen()
        }
        composable("onboarding/presentation/screen/rental/RentalMachineListingScreen") {
            RentalMachineListingScreen()
        }
        composable("onboarding/presentation/screen/rental/RentalVendorBasicInfoScreen") {
            RentalVendorBasicInfoScreen()
        }
        composable("onboarding/presentation/screen/rental/RentalVendorCompanyKycScreen") {
            RentalVendorCompanyKycScreen()
        }
        composable("onboarding/presentation/screen/rental/RentalVendorKycScreen") {
            RentalVendorKycScreen()
        }
        composable("onboarding/presentation/screen/rental/RentalVendorProfileVerificationScreen") {
            RentalVendorProfileVerificationScreen()
        }
        composable("onboarding/presentation/screen/rental/RentalVendorSkillsListingScreen") {
            RentalVendorSkillsListingScreen()
        }
        composable("onboarding/presentation/screen/role/RoleSelectionScreen") {
            RoleSelectionScreen()
        }
        composable("onboarding/presentation/screen/signup/SignUpScreen") {
            SignUpScreen()
        }
        composable("onboarding/presentation/screen/splash/SplashScreen") {
            SplashScreen()
        }
        composable("onboarding/presentation/screen/vendorcategory/VendorCategorySelectionScreen") {
            VendorCategorySelectionScreen()
        }
        composable("onboarding/presentation/screen/walkthrough/OnboardingWalkthroughScreen") {
            OnboardingWalkthroughScreen()
        }
        composable("rental/presentation/screen/account/RentalVendorAccountScreen") {
            RentalVendorAccountScreen()
        }
        composable("rental/presentation/screen/account/RentalVendorEditProfileScreen") {
            RentalVendorEditProfileScreen()
        }
        composable("rental/presentation/screen/completed/RentalVendorCompletedBookingDetailScreen") {
            RentalVendorCompletedBookingDetailScreen()
        }
        composable("rental/presentation/screen/earning/RentalVendorAddMoneyScreen") {
            RentalVendorAddMoneyScreen()
        }
        composable("rental/presentation/screen/earning/RentalVendorEarningIncentiveScreen") {
            RentalVendorEarningIncentiveScreen()
        }
        composable("rental/presentation/screen/earning/RentalVendorTransferMoneyScreen") {
            RentalVendorTransferMoneyScreen()
        }
        composable("rental/presentation/screen/earning/RentalVendorWithdrawMoneyScreen") {
            RentalVendorWithdrawMoneyScreen()
        }
        composable("rental/presentation/screen/fleet/RentalVendorFleetScreen") {
            RentalVendorFleetScreen()
        }
        composable("rental/presentation/screen/home/operator/OperatorAssignedMachineScreen") {
            OperatorAssignedMachineScreen()
        }
        composable("rental/presentation/screen/home/operator/OperatorHomeScreen") {
            OperatorHomeScreen()
        }
        composable("rental/presentation/screen/home/operator/skills/OperatorYourSkillsScreen") {
            OperatorYourSkillsScreen()
        }
        composable("rental/presentation/screen/home/RentalVendorHomeScreen") {
            RentalVendorHomeScreen()
        }
        composable("rental/presentation/screen/kyc/RentalVendorKycViewScreen") {
            RentalVendorKycViewScreen()
        }
        composable("rental/presentation/screen/language/RentalVendorLanguageScreen") {
            RentalVendorLanguageScreen()
        }
        composable("rental/presentation/screen/notification/RentalVendorNotificationScreen") {
            RentalVendorNotificationScreen()
        }
        composable("rental/presentation/screen/quickbooking/RentalVendorQuickBookingScreen") {
            QuickBookingScreen()
        }
        composable("rental/presentation/screen/settings/RentalVendorSettingsScreen") {
            RentalVendorSettingsScreen()
        }
        composable("rental/presentation/screen/team/InviteTeamMemberScreen") {
            InviteTeamMemberScreen()
        }
        composable("rental/presentation/screen/team/ManageTeamScreen") {
            ManageTeamScreen()
        }
        composable("rental/presentation/screen/team/TeamMemberDetailScreen") {
            TeamMemberDetailScreen()
        }
        composable("rental/presentation/screen/upcoming/RentalVendorUpcomingBookingListScreen") {
            RentalVendorUpcomingBookingListScreen()
        }
    }
}
