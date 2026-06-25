package com.l2b.vendor.feature.rental.presentation.screen.home

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.components.navigation.L2BBottomNavEntry
import com.l2b.vendor.feature.onboarding.domain.model.OperatorAffiliationMode

enum class HomePersona {
    RentalVendor,
    OperatorUnderVendor,
    OperatorIndependent,
}

data class HomeShellConfig(
    val persona: HomePersona,
    val showEarningHero: Boolean,
    val showHeaderNotificationBell: Boolean,
    val showBookingOrdersQueue: Boolean,
    val upcomingSectionTitle: String,
    val bottomNavItems: List<L2BBottomNavEntry>,
    val headerHeight: androidx.compose.ui.unit.Dp,
) {
    companion object {
        private val vendorBottomNav = listOf(
            L2BBottomNavEntry("Calendar", Icons.Default.CalendarMonth),
            L2BBottomNavEntry("Home", Icons.Default.Home),
            L2BBottomNavEntry("Earning", Icons.Outlined.AccountBalanceWallet),
            L2BBottomNavEntry("Fleet", Icons.Default.LocalShipping),
        )

        private val operatorUnderVendorBottomNav = listOf(
            L2BBottomNavEntry("Calendar", Icons.Default.CalendarMonth),
            L2BBottomNavEntry("Home", Icons.Default.Home),
            L2BBottomNavEntry("Assigned", Icons.Default.LocalShipping),
            L2BBottomNavEntry("Notification", Icons.Default.NotificationsNone),
        )

        val RentalVendor = HomeShellConfig(
            persona = HomePersona.RentalVendor,
            showEarningHero = true,
            showHeaderNotificationBell = true,
            showBookingOrdersQueue = true,
            upcomingSectionTitle = "Upcoming Booking",
            bottomNavItems = vendorBottomNav,
            headerHeight = 206.dp,
        )

        val OperatorUnderVendor = HomeShellConfig(
            persona = HomePersona.OperatorUnderVendor,
            showEarningHero = false,
            showHeaderNotificationBell = false,
            showBookingOrdersQueue = false,
            upcomingSectionTitle = "Upcoming Order",
            bottomNavItems = operatorUnderVendorBottomNav,
            headerHeight = 148.dp,
        )

        fun forOperator(affiliation: OperatorAffiliationMode?): HomeShellConfig =
            when (affiliation) {
                OperatorAffiliationMode.Independent -> OperatorUnderVendor.copy(
                    persona = HomePersona.OperatorIndependent,
                    showEarningHero = true,
                    showBookingOrdersQueue = true,
                    upcomingSectionTitle = "Upcoming Booking",
                    bottomNavItems = listOf(
                        L2BBottomNavEntry("Calendar", Icons.Default.CalendarMonth),
                        L2BBottomNavEntry("Home", Icons.Default.Home),
                        L2BBottomNavEntry("Earning", Icons.Outlined.AccountBalanceWallet),
                        L2BBottomNavEntry("Notification", Icons.Default.NotificationsNone),
                    ),
                    headerHeight = 206.dp,
                )
                else -> OperatorUnderVendor
            }
    }
}
