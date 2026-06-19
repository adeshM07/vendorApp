package com.l2b.vendor.app

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.l2b.vendor.core.navigation.graph.onboardingGraph
import com.l2b.vendor.core.navigation.routes.AppRoutes
import com.l2b.vendor.core.navigation.routes.OnboardingRoutes
import com.l2b.vendor.feature.onboarding.presentation.screen.splash.SplashScreen
import com.l2b.vendor.feature.rental.presentation.screen.home.RentalVendorHomeScreen

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = OnboardingRoutes.GRAPH,
    ) {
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
            RentalVendorHomeScreen()
        }
    }
}
