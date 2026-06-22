package com.l2b.vendor.app

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.l2b.vendor.core.navigation.graph.onboardingGraph
import com.l2b.vendor.core.navigation.routes.AppRoutes
import com.l2b.vendor.core.navigation.routes.OnboardingRoutes
import com.l2b.vendor.feature.onboarding.presentation.screen.splash.SplashScreen
import com.l2b.vendor.feature.rental.presentation.screen.completed.RentalVendorCompletedBookingDetailScreen
import com.l2b.vendor.feature.rental.presentation.screen.home.RentalVendorHomeScreen
import com.l2b.vendor.feature.rental.presentation.screen.upcoming.RentalVendorUpcomingBookingListScreen

/** Set to `false` when reconnecting the full onboarding flow. */
private const val START_ON_RENTAL_HOME_FOR_TESTING = true

/** Short-lived splash before Home while [START_ON_RENTAL_HOME_FOR_TESTING] is enabled. */
private const val DEV_SPLASH_ROUTE = "dev/splash"

@Composable
fun AppNavHost(
    onRentalHomeVisible: () -> Unit = {},
) {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = if (START_ON_RENTAL_HOME_FOR_TESTING) {
            DEV_SPLASH_ROUTE
        } else {
            OnboardingRoutes.GRAPH
        },
    ) {
        composable(DEV_SPLASH_ROUTE) {
            SplashScreen(
                onFinished = {
                    navController.navigate(AppRoutes.RENTAL_VENDOR_HOME) {
                        popUpTo(DEV_SPLASH_ROUTE) { inclusive = true }
                        launchSingleTop = true
                    }
                },
            )
        }
        onboardingGraph(
            navController = navController,
            splashContent = { onFinished -> SplashScreen(onFinished = onFinished) },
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
        )
        composable(AppRoutes.RENTAL_VENDOR_HOME) {
            LaunchedEffect(Unit) {
                onRentalHomeVisible()
            }
            RentalVendorHomeScreen(
                onSeeAllUpcomingBookings = {
                    navController.navigate(AppRoutes.RENTAL_UPCOMING_BOOKINGS)
                },
            )
        }
        composable(AppRoutes.RENTAL_UPCOMING_BOOKINGS) {
            RentalVendorUpcomingBookingListScreen(
                onBackClick = { navController.popBackStack() },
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
