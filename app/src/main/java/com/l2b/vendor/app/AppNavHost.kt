package com.l2b.vendor.app

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.l2b.vendor.core.navigation.graph.onboardingGraph
import com.l2b.vendor.core.navigation.routes.AppRoutes
import com.l2b.vendor.core.navigation.routes.OnboardingRoutes
import com.l2b.vendor.feature.materials.presentation.screen.MaterialsVendorHomeScreen
import com.l2b.vendor.feature.materials.presentation.screen.MaterialsVendorInventoryScreen
import com.l2b.vendor.feature.materials.presentation.screen.lifecycle.MaterialsVendorOrderLifecycleScreen
import com.l2b.vendor.feature.materials.presentation.screen.completed.MaterialsVendorCompletedOrderDetailScreen
import com.l2b.vendor.feature.materials.presentation.screen.taxation.MaterialsVendorTaxationScreen
import com.l2b.vendor.feature.onboarding.presentation.screen.splash.SplashScreen
import com.l2b.vendor.feature.rental.presentation.screen.completed.RentalVendorCompletedBookingDetailScreen
import com.l2b.vendor.feature.rental.presentation.screen.earning.RentalVendorAddMoneyScreen
import com.l2b.vendor.feature.rental.presentation.screen.earning.RentalVendorEarningIncentiveScreen
import com.l2b.vendor.feature.rental.presentation.screen.earning.RentalVendorTransferMoneyScreen
import com.l2b.vendor.feature.rental.presentation.screen.earning.RentalVendorWithdrawMoneyScreen
import com.l2b.vendor.feature.rental.presentation.screen.home.RentalVendorHomeScreen
import com.l2b.vendor.feature.rental.data.session.OperatorStartTaskSession
import com.l2b.vendor.feature.rental.presentation.state.EarningWalletQuickActionsMode
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.operator.OperatorBookingLifecycleScreen
import com.l2b.vendor.feature.rental.presentation.screen.pausetask.OperatorPauseTaskScreen
import com.l2b.vendor.feature.rental.presentation.screen.resumetask.OperatorResumeTaskScreen
import com.l2b.vendor.feature.rental.presentation.screen.starttask.OperatorStartTaskScreen
import com.l2b.vendor.feature.rental.data.session.OperatorPauseTaskSession
import com.l2b.vendor.feature.rental.data.session.OperatorResumeTaskSession
import com.l2b.vendor.feature.onboarding.presentation.screen.operator.OperatorSkillsListingScreen
import com.l2b.vendor.feature.rental.presentation.screen.home.operator.skills.OperatorYourSkillsScreen
import com.l2b.vendor.feature.rental.presentation.screen.home.operator.OperatorHomeScreen
import com.l2b.vendor.feature.rental.presentation.screen.account.RentalVendorAccountScreen
import com.l2b.vendor.feature.rental.presentation.screen.account.RentalVendorEditProfileScreen
import com.l2b.vendor.feature.helplegal.presentation.screen.HelpSupportScreen
import com.l2b.vendor.feature.helplegal.presentation.screen.LiveChatSubmitQueryScreen
import com.l2b.vendor.feature.helplegal.presentation.screen.FaqScreen
import com.l2b.vendor.feature.helplegal.presentation.screen.PoliciesScreen
import com.l2b.vendor.feature.helplegal.presentation.screen.TermsAndServicesScreen
import com.l2b.vendor.feature.helplegal.presentation.screen.ReferAndEarnScreen
import com.l2b.vendor.feature.helplegal.presentation.screen.RaiseSupportTicketScreen
import com.l2b.vendor.feature.helplegal.presentation.screen.TicketHistoryScreen
import com.l2b.vendor.feature.rental.presentation.screen.kyc.RentalVendorKycScreen
import com.l2b.vendor.feature.rental.presentation.screen.language.RentalVendorLanguageScreen
import com.l2b.vendor.feature.rental.presentation.screen.notification.RentalVendorNotificationScreen
import com.l2b.vendor.feature.rental.presentation.screen.settings.RentalVendorSettingsScreen
import com.l2b.vendor.feature.rental.presentation.screen.team.InviteTeamMemberScreen
import com.l2b.vendor.feature.rental.presentation.screen.team.ManageTeamScreen
import com.l2b.vendor.feature.rental.presentation.screen.team.TeamMemberDetailScreen
import com.l2b.vendor.feature.rental.presentation.screen.upcoming.RentalVendorUpcomingBookingListScreen

/** Short splash before Home for returning logged-in vendors. */
private const val RETURNING_USER_SPLASH_ROUTE = "session/splash"

@Composable
fun AppNavHost(
    onRentalHomeVisible: () -> Unit = {},
    onOperatorHomeVisible: () -> Unit = {},
    onMaterialsHomeVisible: () -> Unit = {},
    onUpcomingBookingAssignClick: (bookingId: String, bookingTitle: String) -> Unit = { _, _ -> },
    onSessionEnded: () -> Unit = {},
    navigationViewModel: AppNavigationViewModel = hiltViewModel(),
) {
    val startDestination by navigationViewModel.startDestination.collectAsStateWithLifecycle()
    val onboardingStartRoute by navigationViewModel.onboardingStartRoute.collectAsStateWithLifecycle()
    val navHostKey by navigationViewModel.navHostKey.collectAsStateWithLifecycle()

    if (startDestination == null) {
        SplashScreen(onFinished = {})
        return
    }

    val initialRoute = when (startDestination) {
        AppStartDestination.ReturningUser,
        AppStartDestination.ReturningOperator,
        AppStartDestination.ReturningMaterials -> RETURNING_USER_SPLASH_ROUTE
        AppStartDestination.Onboarding -> OnboardingRoutes.GRAPH
        null -> return
    }

    val postSplashHomeRoute = when (startDestination) {
        AppStartDestination.ReturningOperator -> AppRoutes.OPERATOR_HOME
        AppStartDestination.ReturningMaterials -> AppRoutes.MATERIALS_VENDOR_HOME
        else -> AppRoutes.RENTAL_VENDOR_HOME
    }

    key(startDestination, onboardingStartRoute, navHostKey) {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = initialRoute,
    ) {
        composable(RETURNING_USER_SPLASH_ROUTE) {
            SplashScreen(
                onFinished = {
                    navController.navigate(postSplashHomeRoute) {
                        popUpTo(RETURNING_USER_SPLASH_ROUTE) { inclusive = true }
                        launchSingleTop = true
                    }
                },
            )
        }
        onboardingGraph(
            navController = navController,
            startDestination = onboardingStartRoute,
            splashContent = { onFinished -> SplashScreen(onFinished = onFinished) },
            onContactUsToRegister = {
                navController.navigate(AppRoutes.HELP_SUPPORT)
            },
            onRentalVendorHome = {
                navController.navigate(AppRoutes.RENTAL_VENDOR_HOME) {
                    popUpTo(OnboardingRoutes.GRAPH) {
                        inclusive = true
                        saveState = false
                    }
                    launchSingleTop = true
                    restoreState = false
                }
            },
            onOperatorHome = {
                navController.navigate(AppRoutes.OPERATOR_HOME) {
                    popUpTo(OnboardingRoutes.GRAPH) {
                        inclusive = true
                        saveState = false
                    }
                    launchSingleTop = true
                    restoreState = false
                }
            },
            onMaterialsVendorHome = {
                navController.navigate(AppRoutes.MATERIALS_VENDOR_HOME) {
                    popUpTo(OnboardingRoutes.GRAPH) {
                        inclusive = true
                        saveState = false
                    }
                    launchSingleTop = true
                    restoreState = false
                }
            },
            onMaterialsVendorInventory = {
                navController.navigate(AppRoutes.MATERIALS_VENDOR_INVENTORY) {
                    popUpTo(OnboardingRoutes.GRAPH) {
                        inclusive = true
                        saveState = false
                    }
                    launchSingleTop = true
                    restoreState = false
                }
            },
        )
        composable(AppRoutes.MATERIALS_VENDOR_HOME) {
            LaunchedEffect(Unit) {
                onMaterialsHomeVisible()
            }
            MaterialsVendorHomeScreen(
                onSeeAllUpcomingOrders = {
                    navController.navigate(AppRoutes.materialsOrderLifecycle())
                },
                onAccountClick = {
                    navController.navigate(AppRoutes.RENTAL_ACCOUNT)
                },
                onKycClick = {
                    navController.navigate(AppRoutes.RENTAL_KYC)
                },
                onTaxationClick = {
                    navController.navigate(AppRoutes.MATERIALS_VENDOR_TAXATION)
                },
                onHelpClick = {
                    navController.navigate(AppRoutes.HELP_SUPPORT)
                },
                onNotificationClick = {
                    navController.navigate(AppRoutes.RENTAL_NOTIFICATIONS)
                },
                onLanguageClick = {
                    navController.navigate(AppRoutes.RENTAL_LANGUAGE)
                },
                onReferClick = {
                    navController.navigate(AppRoutes.REFER_AND_EARN)
                },
                onFaqClick = {
                    navController.navigate(AppRoutes.FAQ)
                },
                onTermsClick = {
                    navController.navigate(AppRoutes.TERMS_AND_SERVICES)
                },
                onPoliciesClick = {
                    navController.navigate(AppRoutes.POLICIES)
                },
                onSettingsClick = {
                    navController.navigate(AppRoutes.RENTAL_SETTINGS)
                },
                onWithdrawClick = {
                    navController.navigate(AppRoutes.RENTAL_WITHDRAW_MONEY)
                },
                onLogoutClick = {
                    navigationViewModel.onLogout(onSessionEnded)
                },
            )
        }
        composable(
            route = AppRoutes.MATERIALS_ORDER_LIFECYCLE,
            arguments = listOf(
                navArgument("orderId") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                },
            ),
        ) {
            MaterialsVendorOrderLifecycleScreen(
                onBackClick = { navController.popBackStack() },
                onHelpClick = { navController.navigate(AppRoutes.HELP_SUPPORT) },
                onCompletedOrderClick = { orderId ->
                    navController.navigate(AppRoutes.materialsCompletedOrderDetail(orderId))
                },
            )
        }
        composable(
            route = AppRoutes.MATERIALS_COMPLETED_ORDER_DETAIL,
            arguments = listOf(
                navArgument("orderId") { type = NavType.StringType },
            ),
        ) {
            MaterialsVendorCompletedOrderDetailScreen(
                onBackClick = { navController.popBackStack() },
                onHelpClick = { navController.navigate(AppRoutes.HELP_SUPPORT) },
            )
        }
        composable(AppRoutes.MATERIALS_VENDOR_INVENTORY) {
            MaterialsVendorInventoryScreen(
                onBack = {
                    navController.navigate(AppRoutes.MATERIALS_VENDOR_HOME) {
                        launchSingleTop = true
                    }
                },
                onSaveChanges = {
                    navController.navigate(AppRoutes.MATERIALS_VENDOR_HOME) {
                        launchSingleTop = true
                    }
                },
            )
        }
        composable(AppRoutes.MATERIALS_VENDOR_TAXATION) {
            MaterialsVendorTaxationScreen(
                onBackClick = { navController.popBackStack() },
            )
        }
        composable(AppRoutes.RENTAL_VENDOR_HOME) {
            LaunchedEffect(Unit) {
                onRentalHomeVisible()
            }
            RentalVendorHomeScreen(
                onSeeAllUpcomingBookings = {
                    navController.navigate(AppRoutes.upcomingBookings())
                },
                onAddMoneyClick = {
                    navController.navigate(AppRoutes.RENTAL_ADD_MONEY)
                },
                onWithdrawClick = {
                    navController.navigate(AppRoutes.RENTAL_WITHDRAW_MONEY)
                },
                onTransferClick = {
                    navController.navigate(AppRoutes.RENTAL_TRANSFER_MONEY)
                },
                onNotificationClick = {
                    navController.navigate(AppRoutes.RENTAL_NOTIFICATIONS)
                },
                onAccountClick = {
                    navController.navigate(AppRoutes.RENTAL_ACCOUNT)
                },
                onKycClick = {
                    navController.navigate(AppRoutes.RENTAL_KYC)
                },
                onSettingsClick = {
                    navController.navigate(AppRoutes.RENTAL_SETTINGS)
                },
                onLanguageClick = {
                    navController.navigate(AppRoutes.RENTAL_LANGUAGE)
                },
                onHelpClick = {
                    navController.navigate(AppRoutes.HELP_SUPPORT)
                },
                onReferClick = {
                    navController.navigate(AppRoutes.REFER_AND_EARN)
                },
                onManageTeamClick = {
                    navController.navigate(AppRoutes.RENTAL_MANAGE_TEAM)
                },
                onPoliciesClick = {
                    navController.navigate(AppRoutes.POLICIES)
                },
                onTermsClick = {
                    navController.navigate(AppRoutes.TERMS_AND_SERVICES)
                },
                onFaqClick = {
                    navController.navigate(AppRoutes.FAQ)
                },
                onUpcomingBookingAssignClick = onUpcomingBookingAssignClick,
                onLogoutClick = {
                    navigationViewModel.onLogout(onSessionEnded)
                },
            )
        }
        composable(AppRoutes.OPERATOR_HOME) {
            LaunchedEffect(Unit) {
                onOperatorHomeVisible()
            }
            OperatorHomeScreen(
                onSeeAllUpcomingOrders = {
                    navController.navigate(AppRoutes.operatorBookingLifecycle())
                },
                onViewOrderDetails = { orderId ->
                    navController.navigate(AppRoutes.operatorBookingLifecycle(expandedBookingId = orderId))
                },
                onAccountClick = { navController.navigate(AppRoutes.RENTAL_ACCOUNT) },
                onKycClick = { navController.navigate(AppRoutes.RENTAL_KYC) },
                onYourSkillsClick = { navController.navigate(AppRoutes.OPERATOR_YOUR_SKILLS) },
                onEarningsClick = { navController.navigate(AppRoutes.OPERATOR_EARNINGS) },
                onSettingsClick = { navController.navigate(AppRoutes.RENTAL_SETTINGS) },
                onLanguageClick = { navController.navigate(AppRoutes.RENTAL_LANGUAGE) },
                onHelpClick = { navController.navigate(AppRoutes.HELP_SUPPORT) },
                onWithdrawClick = {
                    navController.navigate(AppRoutes.RENTAL_WITHDRAW_MONEY)
                },
                onReferClick = { navController.navigate(AppRoutes.REFER_AND_EARN) },
                onPoliciesClick = { navController.navigate(AppRoutes.POLICIES) },
                onTermsClick = { navController.navigate(AppRoutes.TERMS_AND_SERVICES) },
                onFaqClick = { navController.navigate(AppRoutes.FAQ) },
                onNotificationClick = { navController.navigate(AppRoutes.RENTAL_NOTIFICATIONS) },
                onLogoutClick = {
                    navigationViewModel.onLogout(onSessionEnded)
                },
            )
        }
        composable(
            route = AppRoutes.OPERATOR_BOOKING_LIFECYCLE,
            arguments = listOf(
                navArgument("bookingId") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                },
            ),
        ) {
            OperatorBookingLifecycleScreen(
                onBackClick = { navController.popBackStack() },
                onHelpClick = { navController.navigate(AppRoutes.HELP_SUPPORT) },
                onCompletedBookingClick = { bookingId ->
                    navController.navigate(AppRoutes.completedBookingDetail(bookingId))
                },
                onStartTaskClick = { bookingId ->
                    navController.navigate(AppRoutes.operatorStartTask(bookingId))
                },
                onPauseTaskClick = { bookingId ->
                    navController.navigate(AppRoutes.operatorPauseTask(bookingId))
                },
                onResumeTaskClick = { bookingId ->
                    navController.navigate(AppRoutes.operatorResumeTask(bookingId))
                },
            )
        }
        composable(
            route = AppRoutes.OPERATOR_START_TASK,
            arguments = listOf(
                navArgument("bookingId") { type = NavType.StringType },
            ),
        ) {
            OperatorStartTaskScreen(
                onCloseClick = { navController.popBackStack() },
                onOtpVerified = { bookingId ->
                    OperatorStartTaskSession.publishStartTaskSuccess(bookingId)
                    navController.popBackStack()
                },
            )
        }
        composable(
            route = AppRoutes.OPERATOR_PAUSE_TASK,
            arguments = listOf(
                navArgument("bookingId") { type = NavType.StringType },
            ),
        ) {
            OperatorPauseTaskScreen(
                onCloseClick = { navController.popBackStack() },
                onPauseCompleted = { bookingId ->
                    OperatorPauseTaskSession.publishPauseCompleted(bookingId)
                    navController.popBackStack()
                },
            )
        }
        composable(
            route = AppRoutes.OPERATOR_RESUME_TASK,
            arguments = listOf(
                navArgument("bookingId") { type = NavType.StringType },
            ),
        ) {
            OperatorResumeTaskScreen(
                onCloseClick = { navController.popBackStack() },
                onResumeCompleted = { bookingId ->
                    OperatorResumeTaskSession.publishResumeCompleted(bookingId)
                    navController.popBackStack()
                },
            )
        }
        composable(AppRoutes.RENTAL_MANAGE_TEAM) {
            ManageTeamScreen(
                onBackClick = { navController.popBackStack() },
                onAddMemberClick = {
                    navController.navigate(AppRoutes.RENTAL_INVITE_TEAM_MEMBER)
                },
                onTeamMemberClick = { memberId ->
                    navController.navigate(AppRoutes.teamMemberDetail(memberId))
                },
            )
        }
        composable(
            route = AppRoutes.RENTAL_TEAM_MEMBER_DETAIL,
            arguments = listOf(
                navArgument("memberId") { type = NavType.StringType },
            ),
        ) {
            TeamMemberDetailScreen(
                onBackClick = { navController.popBackStack() },
            )
        }
        composable(AppRoutes.RENTAL_INVITE_TEAM_MEMBER) {
            InviteTeamMemberScreen(
                onBackClick = { navController.popBackStack() },
            )
        }
        composable(AppRoutes.POLICIES) {
            PoliciesScreen(
                onBackClick = { navController.popBackStack() },
            )
        }
        composable(AppRoutes.FAQ) {
            FaqScreen(
                onBackClick = { navController.popBackStack() },
            )
        }
        composable(AppRoutes.TERMS_AND_SERVICES) {
            TermsAndServicesScreen(
                onBackClick = { navController.popBackStack() },
            )
        }
        composable(AppRoutes.REFER_AND_EARN) {
            ReferAndEarnScreen(
                onBackClick = { navController.popBackStack() },
            )
        }
        composable(AppRoutes.HELP_SUPPORT) {
            HelpSupportScreen(
                onBackClick = { navController.popBackStack() },
                onRaiseTicketClick = {
                    navController.navigate(AppRoutes.HELP_RAISE_TICKET)
                },
                onTicketHistoryClick = {
                    navController.navigate(AppRoutes.HELP_TICKET_HISTORY)
                },
                onLiveChatClick = {
                    navController.navigate(AppRoutes.HELP_LIVE_CHAT)
                },
            )
        }
        composable(AppRoutes.HELP_LIVE_CHAT) {
            LiveChatSubmitQueryScreen(
                onBackClick = { navController.popBackStack() },
            )
        }
        composable(AppRoutes.HELP_TICKET_HISTORY) {
            TicketHistoryScreen(
                onBackClick = { navController.popBackStack() },
            )
        }
        composable(AppRoutes.HELP_RAISE_TICKET) {
            RaiseSupportTicketScreen(
                onBackClick = { navController.popBackStack() },
                onTicketRaised = {
                    navController.popBackStack()
                },
            )
        }
        composable(AppRoutes.OPERATOR_YOUR_SKILLS) {
            OperatorYourSkillsScreen(
                onBackClick = { navController.popBackStack() },
                onAddSkillsClick = { navController.navigate(AppRoutes.operatorAddSkills()) },
            )
        }
        composable(AppRoutes.OPERATOR_EARNINGS) {
            RentalVendorEarningIncentiveScreen(
                onBackClick = { navController.popBackStack() },
                onHelpClick = { navController.navigate(AppRoutes.HELP_SUPPORT) },
                onWithdrawClick = { navController.navigate(AppRoutes.RENTAL_WITHDRAW_MONEY) },
                walletQuickActionsMode = EarningWalletQuickActionsMode.OperatorWithdrawOnly,
            )
        }
        composable(
            route = AppRoutes.OPERATOR_ADD_SKILLS,
            arguments = listOf(
                navArgument("fromProfile") {
                    type = NavType.BoolType
                    defaultValue = true
                },
            ),
        ) {
            OperatorSkillsListingScreen(
                onBack = { navController.popBackStack() },
                onSkipKyc = { navController.popBackStack() },
                onCompleteKyc = { navController.popBackStack() },
                onProfileSkillsSaved = { navController.popBackStack() },
            )
        }
        composable(AppRoutes.RENTAL_LANGUAGE) {
            RentalVendorLanguageScreen(
                onBackClick = { navController.popBackStack() },
            )
        }
        composable(AppRoutes.RENTAL_KYC) {
            RentalVendorKycScreen(
                onBackClick = { navController.popBackStack() },
            )
        }
        composable(AppRoutes.RENTAL_ACCOUNT) {
            RentalVendorAccountScreen(
                onBackClick = { navController.popBackStack() },
                onEditProfileClick = {
                    navController.navigate(AppRoutes.RENTAL_EDIT_PROFILE)
                },
            )
        }
        composable(AppRoutes.RENTAL_EDIT_PROFILE) {
            RentalVendorEditProfileScreen(
                onBackClick = { navController.popBackStack() },
            )
        }
        composable(AppRoutes.RENTAL_NOTIFICATIONS) {
            RentalVendorNotificationScreen(
                onBackClick = { navController.popBackStack() },
            )
        }
        composable(AppRoutes.RENTAL_SETTINGS) {
            RentalVendorSettingsScreen(
                onBackClick = { navController.popBackStack() },
            )
        }
        composable(AppRoutes.RENTAL_ADD_MONEY) {
            RentalVendorAddMoneyScreen(
                onBackClick = { navController.popBackStack() },
            )
        }
        composable(AppRoutes.RENTAL_WITHDRAW_MONEY) {
            RentalVendorWithdrawMoneyScreen(
                onBackClick = { navController.popBackStack() },
                onHelpClick = { navController.navigate(AppRoutes.HELP_SUPPORT) },
            )
        }
        composable(AppRoutes.RENTAL_TRANSFER_MONEY) {
            RentalVendorTransferMoneyScreen(
                onBackClick = { navController.popBackStack() },
            )
        }
        composable(
            route = AppRoutes.RENTAL_UPCOMING_BOOKINGS,
            arguments = listOf(
                navArgument("bookingId") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                },
            ),
        ) {
            RentalVendorUpcomingBookingListScreen(
                onBackClick = { navController.popBackStack() },
                onHelpClick = { navController.navigate(AppRoutes.HELP_SUPPORT) },
                onCompletedBookingClick = { bookingId ->
                    navController.navigate(AppRoutes.completedBookingDetail(bookingId))
                },
            )
        }
        composable(
            route = AppRoutes.RENTAL_COMPLETED_BOOKING_DETAIL,
            arguments = listOf(
                navArgument("bookingId") { type = NavType.StringType },
            ),
        ) {
            RentalVendorCompletedBookingDetailScreen(
                onBackClick = { navController.popBackStack() },
            )
        }
    }
    }
}
