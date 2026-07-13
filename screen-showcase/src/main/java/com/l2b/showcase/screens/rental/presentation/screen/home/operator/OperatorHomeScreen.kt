package com.l2b.showcase.screens.rental.presentation.screen.home.operator

import android.app.Activity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import com.l2b.showcase.R
import com.l2b.showcase.foundation.components.navigation.L2BBottomNavBar
import com.l2b.showcase.foundation.theme.AppTheme
import com.l2b.showcase.foundation.theme.L2BColors
import com.l2b.showcase.ui.dialog.LogoutConfirmationDialog
import com.l2b.showcase.ui.drawer.ProfileMenuDrawer
import com.l2b.showcase.ui.drawer.ProfileMenuHeaderCard
import com.l2b.showcase.ui.layout.SectionHeader
import com.l2b.showcase.screens.rental.data.mock.OperatorProfileMenuMockData
import com.l2b.showcase.screens.rental.presentation.screen.earning.RentalVendorEarningIncentiveScreen
import com.l2b.showcase.screens.rental.presentation.screen.home.HomePersona
import com.l2b.showcase.screens.rental.presentation.screen.home.HomeShellConfig
import com.l2b.showcase.screens.rental.presentation.screen.home.shared.HomeDashboardHeader
import com.l2b.showcase.screens.rental.presentation.screen.home.shared.HomeKpiGrid
import com.l2b.showcase.screens.rental.presentation.screen.home.shared.SharedHomeLayout
import com.l2b.showcase.screens.rental.presentation.screen.home.shared.overlapPrevious
import com.l2b.showcase.screens.rental.presentation.screen.notification.RentalVendorNotificationScreen
import com.l2b.showcase.screens.rental.presentation.screen.schedule.RentalVendorScheduleScreen
import com.l2b.showcase.screens.rental.presentation.state.EarningWalletQuickActionsMode
import com.l2b.showcase.screens.rental.presentation.state.OperatorHomeForm
import com.l2b.showcase.screens.rental.presentation.state.RentalHomeKpiCard
import com.l2b.showcase.screens.rental.presentation.state.RentalHomePeriodFilter
import kotlinx.coroutines.launch

private val sectionGap = 24.dp
private val upcomingCardWidthFraction = 0.85f

/**
 * Driver/Operator Home Dashboard — Under Vendor and Independent L2B (FR-DRV-006).
 * Shared shell pattern; config-driven deltas per affiliation mode.
 */
@Composable
fun OperatorHomeScreen(
    onSeeAllUpcomingOrders: () -> Unit = {},
    onViewOrderDetails: (orderId: String) -> Unit = {},
    onAccountClick: () -> Unit = {},
    onKycClick: () -> Unit = {},
    onYourSkillsClick: () -> Unit = {},
    onEarningsClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {},
    onLanguageClick: () -> Unit = {},
    onHelpClick: () -> Unit = {},
    onWithdrawClick: () -> Unit = {},
    onReferClick: () -> Unit = {},
    onPoliciesClick: () -> Unit = {},
    onTermsClick: () -> Unit = {},
    onFaqClick: () -> Unit = {},
    onNotificationClick: () -> Unit = {},
    onLogoutClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    OperatorHomeContent(
        uiState = OperatorHomeForm(
                greeting = "Good Morning!",
                operatorName = "Samadhan",
                l2bId = "10298",
            ),
        shellConfig = HomeShellConfig.OperatorUnderVendor,
        onBottomNavSelected = { _ -> },
        onPeriodFilterSelected = { _ -> },
        onBookingOrderAccept = { _ -> },
        onBookingOrderDecline = { _ -> },
        onSeeAllUpcomingOrders = onSeeAllUpcomingOrders,
        onViewOrderDetails = onViewOrderDetails,
        onAccountClick = onAccountClick,
        onKycClick = onKycClick,
        onYourSkillsClick = onYourSkillsClick,
        onEarningsClick = onEarningsClick,
        onSettingsClick = onSettingsClick,
        onLanguageClick = onLanguageClick,
        onHelpClick = onHelpClick,
        onWithdrawClick = onWithdrawClick,
        onReferClick = onReferClick,
        onPoliciesClick = onPoliciesClick,
        onTermsClick = onTermsClick,
        onFaqClick = onFaqClick,
        onNotificationClick = onNotificationClick,
        onLogoutClick = onLogoutClick,
    )
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun OperatorHomeContent(
    uiState: OperatorHomeForm,
    shellConfig: HomeShellConfig,
    onBottomNavSelected: (Int) -> Unit,
    onPeriodFilterSelected: (RentalHomePeriodFilter) -> Unit,
    onBookingOrderAccept: (String) -> Unit,
    onBookingOrderDecline: (String) -> Unit,
    onSeeAllUpcomingOrders: () -> Unit,
    onViewOrderDetails: (orderId: String) -> Unit,
    onAccountClick: () -> Unit,
    onKycClick: () -> Unit,
    onYourSkillsClick: () -> Unit,
    onEarningsClick: () -> Unit,
    onSettingsClick: () -> Unit,
    onLanguageClick: () -> Unit,
    onHelpClick: () -> Unit,
    onWithdrawClick: () -> Unit,
    onReferClick: () -> Unit,
    onPoliciesClick: () -> Unit,
    onTermsClick: () -> Unit,
    onFaqClick: () -> Unit,
    onNotificationClick: () -> Unit,
    onLogoutClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val layoutDirection = LocalLayoutDirection.current
    val view = LocalView.current
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var showLogoutDialog by remember { mutableStateOf(false) }
    val closeDrawer: () -> Unit = { scope.launch { drawerState.close() } }

    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = uiState.selectedBottomNavIndex != 1
        }
    }

    ProfileMenuDrawer(
        drawerState = drawerState,
        menuItems = OperatorProfileMenuMockData.menuItems(
            onAccountClick = { closeDrawer(); onAccountClick() },
            onKycClick = { closeDrawer(); onKycClick() },
            onYourSkillsClick = { closeDrawer(); onYourSkillsClick() },
            onEarningsClick = { closeDrawer(); onEarningsClick() },
            showEarnings = shellConfig.persona == HomePersona.OperatorUnderVendor,
            onSettingsClick = { closeDrawer(); onSettingsClick() },
            onLanguageClick = { closeDrawer(); onLanguageClick() },
            onHelpClick = { closeDrawer(); onHelpClick() },
            onReferClick = { closeDrawer(); onReferClick() },
            onPoliciesClick = { closeDrawer(); onPoliciesClick() },
            onTermsClick = { closeDrawer(); onTermsClick() },
            onFaqClick = { closeDrawer(); onFaqClick() },
        ),
        onLogout = { showLogoutDialog = true },
        header = {
            ProfileMenuHeaderCard(
                name = uiState.operatorName,
                companyId = uiState.l2bId,
                idLabel = "L2B Id",
                photoRes = R.drawable.ic_vendor_profile_photo,
            )
        },
    ) {
        Scaffold(
            modifier = modifier.fillMaxSize(),
            containerColor = L2BColors.White,
            bottomBar = {
                Column(modifier = Modifier.navigationBarsPadding()) {
                    L2BBottomNavBar(
                        items = shellConfig.bottomNavItems,
                        selectedIndex = uiState.selectedBottomNavIndex,
                        onItemClick = onBottomNavSelected,
                    )
                }
            },
        ) { innerPadding ->
            when (uiState.selectedBottomNavIndex) {
                0 -> RentalVendorScheduleScreen(
                    modifier = Modifier.padding(
                        start = innerPadding.calculateLeftPadding(layoutDirection),
                        end = innerPadding.calculateRightPadding(layoutDirection),
                        bottom = innerPadding.calculateBottomPadding(),
                    ),
                    onBackClick = { onBottomNavSelected(1) },
                )
                1 -> OperatorHomeDashboard(
                    uiState = uiState,
                    shellConfig = HomeShellConfig.OperatorUnderVendor,
                    onPeriodFilterSelected = onPeriodFilterSelected,
                    onBookingOrderAccept = onBookingOrderAccept,
                    onBookingOrderDecline = onBookingOrderDecline,
                    onSeeAllUpcomingOrders = onSeeAllUpcomingOrders,
                    onViewOrderDetails = onViewOrderDetails,
                    onProfileClick = { scope.launch { drawerState.open() } },
                    onNotificationClick = onNotificationClick,
                    modifier = Modifier.padding(
                        start = innerPadding.calculateLeftPadding(layoutDirection),
                        end = innerPadding.calculateRightPadding(layoutDirection),
                        bottom = innerPadding.calculateBottomPadding(),
                    ),
                )
                2 -> when (shellConfig.persona) {
                    HomePersona.OperatorIndependent -> RentalVendorEarningIncentiveScreen(
                        onBackClick = { onBottomNavSelected(1) },
                        onHelpClick = onHelpClick,
                        onWithdrawClick = onWithdrawClick,
                        walletQuickActionsMode = EarningWalletQuickActionsMode.OperatorWithdrawOnly,
                        modifier = Modifier.padding(
                            start = innerPadding.calculateLeftPadding(layoutDirection),
                            end = innerPadding.calculateRightPadding(layoutDirection),
                            bottom = innerPadding.calculateBottomPadding(),
                        ),
                    )
                    else -> OperatorAssignedMachineScreen(
                        onBackClick = { onBottomNavSelected(1) },
                        modifier = Modifier.padding(
                            start = innerPadding.calculateLeftPadding(layoutDirection),
                            end = innerPadding.calculateRightPadding(layoutDirection),
                            bottom = innerPadding.calculateBottomPadding(),
                        ),
                    )
                }
                3 -> RentalVendorNotificationScreen(
                    onBackClick = { onBottomNavSelected(1) },
                    modifier = Modifier.padding(
                        start = innerPadding.calculateLeftPadding(layoutDirection),
                        end = innerPadding.calculateRightPadding(layoutDirection),
                        bottom = innerPadding.calculateBottomPadding(),
                    ),
                )
            }
        }
    }

    if (showLogoutDialog) {
        LogoutConfirmationDialog(
            onDismiss = { showLogoutDialog = false },
            onConfirm = {
                showLogoutDialog = false
                closeDrawer()
                onLogoutClick()
            },
        )
    }
}

@Composable
private fun OperatorHomeDashboard(
    uiState: OperatorHomeForm,
    shellConfig: HomeShellConfig,
    onPeriodFilterSelected: (RentalHomePeriodFilter) -> Unit,
    onBookingOrderAccept: (String) -> Unit,
    onBookingOrderDecline: (String) -> Unit,
    onSeeAllUpcomingOrders: () -> Unit,
    onViewOrderDetails: (orderId: String) -> Unit,
    onProfileClick: () -> Unit,
    onNotificationClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    if (shellConfig.showBookingOrdersQueue) {
        OperatorIndependentHomeDashboard(
            uiState = uiState,
            shellConfig = HomeShellConfig.OperatorUnderVendor,
            onPeriodFilterSelected = onPeriodFilterSelected,
            onBookingOrderAccept = onBookingOrderAccept,
            onBookingOrderDecline = onBookingOrderDecline,
            onSeeAllUpcomingOrders = onSeeAllUpcomingOrders,
            onViewOrderDetails = onViewOrderDetails,
            onNotificationClick = onNotificationClick,
            onProfileClick = onProfileClick,
            modifier = modifier,
        )
    } else {
        OperatorUnderVendorHomeDashboard(
            uiState = uiState,
            shellConfig = HomeShellConfig.OperatorUnderVendor,
            onPeriodFilterSelected = onPeriodFilterSelected,
            onSeeAllUpcomingOrders = onSeeAllUpcomingOrders,
            onViewOrderDetails = onViewOrderDetails,
            onNotificationClick = onNotificationClick,
            onProfileClick = onProfileClick,
            modifier = modifier,
        )
    }
}

@Composable
private fun OperatorUnderVendorHomeDashboard(
    uiState: OperatorHomeForm,
    shellConfig: HomeShellConfig,
    onPeriodFilterSelected: (RentalHomePeriodFilter) -> Unit,
    onSeeAllUpcomingOrders: () -> Unit,
    onViewOrderDetails: (orderId: String) -> Unit,
    onNotificationClick: () -> Unit,
    onProfileClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = sectionGap),
    ) {
        item {
            Column {
                HomeDashboardHeader(
                    config = shellConfig,
                    greeting = uiState.greeting,
                    periodFilter = uiState.periodFilter,
                    onPeriodFilterSelected = onPeriodFilterSelected,
                    notificationCount = uiState.notificationCount,
                    currentEarning = uiState.currentEarning,
                    onNotificationClick = onNotificationClick,
                    onProfileClick = onProfileClick,
                )
                HomeKpiGrid(
                    cards = uiState.kpiCards,
                    modifier = Modifier
                        .overlapPrevious(SharedHomeLayout.kpiHeaderOverlap)
                        .padding(horizontal = SharedHomeLayout.screenPadding),
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
        item {
            SectionHeader(
                title = shellConfig.upcomingSectionTitle,
                actionLabel = "See all",
                onActionClick = onSeeAllUpcomingOrders,
                modifier = Modifier.padding(horizontal = SharedHomeLayout.screenPadding),
            )
        }
        items(uiState.upcomingOrders, key = { it.id }) { order ->
            OperatorUpcomingOrderCard(
                order = order,
                onViewMoreClick = { onViewOrderDetails(order.id) },
                modifier = Modifier.padding(
                    horizontal = SharedHomeLayout.screenPadding,
                    vertical = 6.dp,
                ),
            )
        }
    }
}

@Composable
private fun OperatorIndependentHomeDashboard(
    uiState: OperatorHomeForm,
    shellConfig: HomeShellConfig,
    onPeriodFilterSelected: (RentalHomePeriodFilter) -> Unit,
    onBookingOrderAccept: (String) -> Unit,
    onBookingOrderDecline: (String) -> Unit,
    onSeeAllUpcomingOrders: () -> Unit,
    onViewOrderDetails: (orderId: String) -> Unit,
    onNotificationClick: () -> Unit,
    onProfileClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = sectionGap),
    ) {
        item {
            Column {
                HomeDashboardHeader(
                    config = shellConfig,
                    greeting = uiState.greeting,
                    periodFilter = uiState.periodFilter,
                    onPeriodFilterSelected = onPeriodFilterSelected,
                    notificationCount = uiState.notificationCount,
                    currentEarning = uiState.currentEarning,
                    onNotificationClick = onNotificationClick,
                    onProfileClick = onProfileClick,
                )
                HomeKpiGrid(
                    cards = uiState.kpiCards,
                    modifier = Modifier
                        .overlapPrevious(SharedHomeLayout.kpiHeaderOverlap)
                        .padding(horizontal = SharedHomeLayout.screenPadding),
                )
                Spacer(modifier = Modifier.height(sectionGap))
            }
        }
        item {
            SectionHeader(
                title = shellConfig.upcomingSectionTitle,
                actionLabel = "See all",
                onActionClick = onSeeAllUpcomingOrders,
                modifier = Modifier.padding(horizontal = SharedHomeLayout.screenPadding),
            )
        }
        item {
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),
                contentPadding = PaddingValues(horizontal = SharedHomeLayout.screenPadding),
                horizontalArrangement = Arrangement.spacedBy(SharedHomeLayout.kpiGridGap),
            ) {
                items(uiState.upcomingBookings, key = { it.id }) { booking ->
                    OperatorIndependentUpcomingCard(
                        booking = booking,
                        onClick = { onViewOrderDetails(booking.id) },
                        modifier = Modifier.fillParentMaxWidth(upcomingCardWidthFraction),
                    )
                }
            }
        }
        item {
            SectionHeader(
                title = "Booking Orders",
                modifier = Modifier.padding(
                    start = SharedHomeLayout.screenPadding,
                    end = SharedHomeLayout.screenPadding,
                    top = sectionGap,
                ),
            )
        }
        items(uiState.bookingOrders, key = { it.id }) { order ->
            OperatorBookingOrderCard(
                order = order,
                onDecline = { onBookingOrderDecline(order.id) },
                onAccept = { onBookingOrderAccept(order.id) },
                modifier = Modifier.padding(
                    horizontal = SharedHomeLayout.screenPadding,
                    vertical = SharedHomeLayout.kpiGridGap / 2,
                ),
            )
        }
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun OperatorHomeUnderVendorPreview() {
    AppTheme {
        OperatorHomeContent(
            uiState = OperatorHomeForm(
                greeting = "Good Morning!",
                operatorName = "Samadhan",
                l2bId = "10298",
            ),
            shellConfig = HomeShellConfig.OperatorUnderVendor,
            onBottomNavSelected = {},
            onPeriodFilterSelected = {},
            onBookingOrderAccept = {},
            onBookingOrderDecline = {},
            onSeeAllUpcomingOrders = {},
            onViewOrderDetails = {},
            onAccountClick = {},
            onKycClick = {},
            onYourSkillsClick = {},
            onEarningsClick = {},
            onSettingsClick = {},
            onLanguageClick = {},
            onHelpClick = {},
            onWithdrawClick = {},
            onReferClick = {},
            onPoliciesClick = {},
            onTermsClick = {},
            onFaqClick = {},
            onNotificationClick = {},
            onLogoutClick = {},
        )
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun OperatorHomeIndependentPreview() {
    AppTheme {
        OperatorIndependentHomeDashboard(
            uiState = OperatorHomeForm(
                greeting = "Good Morning!",
                currentEarning = "₹ 6,00,000",
                kpiCards = listOf(
                    RentalHomeKpiCard(
                        label = "Total Completed Task",
                        value = "1223 (1090 hrs)",
                        trendLabel = "+14% Last Months",
                        trendPositive = true,
                    ),
                    RentalHomeKpiCard(
                        label = "Incentive",
                        value = "₹ 1,000",
                        trendLabel = "-12% Last Months",
                        trendPositive = false,
                    ),
                    RentalHomeKpiCard(
                        label = "Upcoming Booking",
                        value = "0",
                        trendLabel = "-8% Last Months",
                        trendPositive = false,
                    ),
                    RentalHomeKpiCard(
                        label = "Earning Projected",
                        value = "₹ 1,00,000",
                        trendLabel = "-8% Last Months",
                        trendPositive = false,
                    ),
                ),
            ),
            shellConfig = HomeShellConfig.forOperator(
                com.l2b.showcase.screens.onboarding.domain.model.OperatorAffiliationMode.Independent,
            ),
            onPeriodFilterSelected = {},
            onBookingOrderAccept = {},
            onBookingOrderDecline = {},
            onSeeAllUpcomingOrders = {},
            onViewOrderDetails = {},
            onNotificationClick = {},
            onProfileClick = {},
        )
    }
}
