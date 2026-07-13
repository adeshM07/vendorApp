package com.l2b.showcase.screens.rental.presentation.screen.home

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.zIndex
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import android.app.Activity
import com.l2b.showcase.R
import com.l2b.showcase.foundation.components.button.L2BAcceptDeclineRow
import com.l2b.showcase.foundation.components.navigation.L2BBottomNavBar
import com.l2b.showcase.foundation.components.navigation.L2BBottomNavEntry
import com.l2b.showcase.foundation.icons.L2BInfoIcon
import com.l2b.showcase.foundation.theme.AppTheme
import com.l2b.showcase.foundation.theme.ExoFontFamily
import com.l2b.showcase.foundation.theme.L2BColors
import com.l2b.showcase.foundation.theme.L2BDimens
import com.l2b.showcase.ui.dialog.LogoutConfirmationDialog
import com.l2b.showcase.ui.drawer.ProfileMenuDrawer
import com.l2b.showcase.ui.drawer.ProfileMenuHeaderCard
import com.l2b.showcase.ui.layout.SectionHeader
import com.l2b.showcase.screens.rental.data.mock.ProfileMenuMockData
import com.l2b.showcase.screens.rental.presentation.screen.earning.RentalVendorEarningIncentiveScreen
import com.l2b.showcase.screens.rental.presentation.screen.fleet.RentalVendorFleetScreen
import com.l2b.showcase.screens.rental.presentation.screen.schedule.RentalVendorScheduleScreen
import com.l2b.showcase.screens.rental.presentation.screen.home.shared.BookingProductCardDivider
import com.l2b.showcase.screens.rental.presentation.screen.home.shared.BookingProductCardHeader
import com.l2b.showcase.screens.rental.presentation.screen.home.shared.BookingProductCardShell
import com.l2b.showcase.screens.rental.presentation.screen.home.shared.BookingRouteAddresses
import com.l2b.showcase.screens.rental.presentation.screen.home.shared.BookingSingleSiteLocationRow
import com.l2b.showcase.screens.rental.presentation.screen.home.shared.HomeBookingCardTypography
import com.l2b.showcase.screens.rental.presentation.state.RentalHomeBookingOrder
import com.l2b.showcase.screens.rental.presentation.state.RentalHomeFleetItem
import com.l2b.showcase.screens.rental.presentation.state.RentalHomeKpiCard
import com.l2b.showcase.screens.rental.presentation.state.RentalHomePeriodFilter
import com.l2b.showcase.screens.rental.presentation.state.RentalHomeUpcomingBooking
import com.l2b.showcase.screens.rental.presentation.state.RentalVendorHomeForm
import kotlinx.coroutines.launch

private object HomeLayout {
    val screenPadding = 16.dp
    /** Figma header frame: 360×206, bottom radius 12. */
    val headerHeight = 206.dp
    val headerBottomRadius = 12.dp
    val headerGradientEnd = Color(0xFFFFE5B8)
    val headerBottomShape = RoundedCornerShape(
        bottomStart = headerBottomRadius,
        bottomEnd = headerBottomRadius,
    )
    /** KPI cards overlap the bottom of the gradient header per mock. */
    val kpiHeaderOverlap = 56.dp
    /** Min space between earning amount and KPI cards (Figma 10px). */
    val earningToKpiMinGap = 10.dp
    val avatarSize = 40.dp
    val kpiGridGap = 12.dp
    /** Min card height — width is responsive (50% of row minus gap). */
    val kpiCardHeight = 78.dp
    val kpiCardPadding = 8.dp
    val fleetThumbSize = 28.dp
    val activeFleetThumbSize = 32.dp
    val activeFleetProgressStroke = 2.dp
    val activeFleetImageSize = 26.dp
    /**
     * M3 carousel-style width: ~85% of viewport so the next card peeks (see
     * [androidx.compose.foundation.lazy.LazyItemScope.fillParentMaxWidth]).
     */
    val upcomingCardWidthFraction = 0.85f
    val upcomingCardPadding = 12.dp
    val upcomingMachineThumbSize = 40.dp
    val upcomingSectionGap = 8.dp
    val upcomingTitleToCardsGap = 4.dp
    val upcomingLocationIconSize = 20.dp
    val machineThumbSize = 72.dp
    val sectionGap = 24.dp
    val routeDotSize = 10.dp
    val routeLineWidth = 2.dp
    val periodMenuWidth = 120.dp
    val periodMenuGap = 4.dp
    val periodMenuCorner = 12.dp
}

/** Overlaps content above while collapsing layout height (avoids phantom gap from [Modifier.offset]). */
private fun Modifier.overlapPrevious(overlap: Dp): Modifier = layout { measurable, constraints ->
    val placeable = measurable.measure(constraints)
    val overlapPx = overlap.roundToPx()
    layout(placeable.width, (placeable.height - overlapPx).coerceAtLeast(0)) {
        placeable.placeRelative(0, -overlapPx)
    }
}

private object HomeTypography {
    val greeting = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 18.sp,
    )
    val periodFilter = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    )
    val earningLabel = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    )
    val earningAmount = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp,
        lineHeight = 28.sp,
    )
    val kpiLabel = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    )
    val kpiValue = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
        lineHeight = 22.sp,
    )
    val kpiTrend = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 10.sp,
        lineHeight = 12.sp,
    )
    val kpiAction = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 10.sp,
        lineHeight = 12.sp,
    )
    val activeFleetCount = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 18.sp,
    )
    val activeFleetTotal = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 11.sp,
        lineHeight = 14.sp,
    )
    val cardTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 18.sp,
    )
    val cardSubtitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    )
    val cardAction = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    )
    val location = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 11.sp,
        lineHeight = 14.sp,
    )
    val upcomingBookingFor = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 11.sp,
        lineHeight = 14.sp,
    )
}

private val bottomNavItems = listOf(
    L2BBottomNavEntry("Calendar", Icons.Default.CalendarMonth),
    L2BBottomNavEntry("Home", Icons.Default.Home),
    L2BBottomNavEntry("Earning", Icons.Outlined.AccountBalanceWallet),
    L2BBottomNavEntry("Fleet", Icons.Default.LocalShipping),
)

/**
 * Rental Vendor Home Dashboard — Company (FR-VENDOR-008).
 * Shared layout with Individual; mock data until API is wired.
 */
@Composable
fun RentalVendorHomeScreen(
    onSeeAllUpcomingBookings: () -> Unit = {},
    onAddMoneyClick: () -> Unit = {},
    onWithdrawClick: () -> Unit = {},
    onTransferClick: () -> Unit = {},
    onNotificationClick: () -> Unit = {},
    onAccountClick: () -> Unit = {},
    onKycClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {},
    onLanguageClick: () -> Unit = {},
    onHelpClick: () -> Unit = {},
    onReferClick: () -> Unit = {},
    onManageTeamClick: () -> Unit = {},
    onAddMachineClick: () -> Unit = {},
    onPoliciesClick: () -> Unit = {},
    onTermsClick: () -> Unit = {},
    onFaqClick: () -> Unit = {},
    onUpcomingBookingAssignClick: (bookingId: String, bookingTitle: String) -> Unit = { _,
    _ -> },
    onLogoutClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    RentalVendorHomeContent(
        uiState = RentalVendorHomeForm(
                greeting = "Good Morning!",
                notificationCount = 6,
                currentEarning = "₹ 6,00,000",
                kpiCards = listOf(
                    RentalHomeKpiCard(
                        label = "Active Fleet",
                        value = "10 / 20",
                        actionLabel = "See all",
                        fleetItems = listOf(
                            RentalHomeFleetItem(R.drawable.ic_fleet_machine_excavator, 0.85f),
                            RentalHomeFleetItem(R.drawable.ic_fleet_machine_loader, 1f),
                            RentalHomeFleetItem(R.drawable.ic_fleet_machine_backhoe, 0.25f),
                        ),
                    ),
                    RentalHomeKpiCard("Total Completed Task", "12", "+14% Last Months", true),
                ),
                upcomingBookings = listOf(
                    RentalHomeUpcomingBooking(
                        id = "1",
                        title = "BullDozer · Dozer · Small",
                        dateRange = "10 Jan - 13 Jan 2025 (3 days)",
                        location = "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094 TS IND",
                        machineImageRes = R.drawable.ic_upcoming_machine_bulldozer,
                    ),
                    RentalHomeUpcomingBooking(
                        id = "2",
                        title = "Excavator · 10 Tonnes · 14-16 ft",
                        dateRange = "15 Jan - 18 Jan 2025 (3 days)",
                        location = "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094 TS IND",
                        dropAddress = "9th Cross Road MG Road Bengaluru 560001 KA IND",
                        machineImageRes = R.drawable.ic_fleet_machine_excavator,
                    ),
                    RentalHomeUpcomingBooking(
                        id = "3",
                        title = "Tipper · 6 wheel",
                        dateRange = "20 Jan - 22 Jan 2025 (2 days)",
                        location = "Plot 22 HITEC City Madhapur Hyderabad 500081 TS IND",
                        machineImageRes = R.drawable.ic_fleet_machine_loader,
                    ),
                ),
                bookingOrders = listOf(
                    RentalHomeBookingOrder(
                        id = "1",
                        title = "Tipper · 6 wheel",
                        dateRange = "10 Jan - 13 Jan 2025 (3 days)",
                        amountLabel = "Amount · Online Mode ₹20,000",
                        pickupAddress = "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094 TS IND",
                        dropAddress = "9th Cross Road MG Road Bengaluru 560001 KA IND",
                        machineImageRes = R.drawable.ic_fleet_machine_loader,
                    ),
                    RentalHomeBookingOrder(
                        id = "2",
                        title = "Excavator · 10 Tonnes · 14-16 ft",
                        dateRange = "14 Jan - 17 Jan 2025 (3 days)",
                        amountLabel = "Amount · Cash Mode ₹35,500",
                        pickupAddress = "Plot 22 HITEC City Madhapur Hyderabad 500081 TS IND",
                        dropAddress = "Sector 62 Noida Gautam Buddha Nagar 201309 UP IND",
                        machineImageRes = R.drawable.ic_fleet_machine_excavator,
                    ),
                    RentalHomeBookingOrder(
                        id = "3",
                        title = "Backhoe · Standard",
                        dateRange = "18 Jan - 20 Jan 2025 (2 days)",
                        amountLabel = "Amount · Online Mode ₹18,750",
                        pickupAddress = "DLF Cyber City Phase 2 Gurugram 122002 HR IND",
                        dropAddress = "NH-48 Manesar Industrial Area Gurugram 122051 HR IND",
                        machineImageRes = R.drawable.ic_fleet_machine_backhoe,
                    ),
                    RentalHomeBookingOrder(
                        id = "4",
                        title = "Loader · 2 Tonnes",
                        dateRange = "22 Jan - 25 Jan 2025 (3 days)",
                        amountLabel = "Amount · Online Mode ₹24,000",
                        pickupAddress = "Whitefield Main Road Bengaluru 560066 KA IND",
                        dropAddress = "Electronic City Phase 1 Bengaluru 560100 KA IND",
                        machineImageRes = R.drawable.ic_fleet_machine_loader,
                    ),
                    RentalHomeBookingOrder(
                        id = "5",
                        title = "Excavator · 20 Tonnes",
                        dateRange = "28 Jan - 1 Feb 2025 (4 days)",
                        amountLabel = "Amount · Cash Mode ₹52,000",
                        pickupAddress = "Gachibowli Financial District Hyderabad 500032 TS IND",
                        dropAddress = "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094 TS IND",
                        machineImageRes = R.drawable.ic_fleet_machine_excavator,
                    ),
                ),
                selectedBottomNavIndex = 1,
            ),
        onBottomNavSelected = { _ -> },
        onPeriodFilterSelected = { _ -> },
        onSeeAllUpcomingBookings = onSeeAllUpcomingBookings,
        onAddMoneyClick = onAddMoneyClick,
        onWithdrawClick = onWithdrawClick,
        onTransferClick = onTransferClick,
        onNotificationClick = onNotificationClick,
        onAccountClick = onAccountClick,
        onKycClick = onKycClick,
        onSettingsClick = onSettingsClick,
        onLanguageClick = onLanguageClick,
        onHelpClick = onHelpClick,
        onReferClick = onReferClick,
        onManageTeamClick = onManageTeamClick,
        onAddMachineClick = onAddMachineClick,
        onPoliciesClick = onPoliciesClick,
        onTermsClick = onTermsClick,
        onFaqClick = onFaqClick,
        onUpcomingBookingAssignClick = onUpcomingBookingAssignClick,
        onLogoutClick = onLogoutClick,
    )
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun RentalVendorHomeContent(
    uiState: RentalVendorHomeForm,
    onBottomNavSelected: (Int) -> Unit,
    onPeriodFilterSelected: (RentalHomePeriodFilter) -> Unit,
    onSeeAllUpcomingBookings: () -> Unit,
    onAddMoneyClick: () -> Unit,
    onWithdrawClick: () -> Unit,
    onTransferClick: () -> Unit,
    onNotificationClick: () -> Unit,
    onAccountClick: () -> Unit,
    onKycClick: () -> Unit,
    onSettingsClick: () -> Unit,
    onLanguageClick: () -> Unit,
    onHelpClick: () -> Unit,
    onReferClick: () -> Unit,
    onManageTeamClick: () -> Unit,
    onAddMachineClick: () -> Unit,
    onPoliciesClick: () -> Unit,
    onTermsClick: () -> Unit,
    onFaqClick: () -> Unit,
    onUpcomingBookingAssignClick: (bookingId: String, bookingTitle: String) -> Unit,
    onLogoutClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val layoutDirection = LocalLayoutDirection.current
    val view = LocalView.current
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var showLogoutDialog by remember { mutableStateOf(false) }
    val closeDrawer: () -> Unit = {
        scope.launch { drawerState.close() }
    }

    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = uiState.selectedBottomNavIndex != 1
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
    ProfileMenuDrawer(
        drawerState = drawerState,
        menuItems = ProfileMenuMockData.menuItems(
            onAccountClick = {
                closeDrawer()
                onAccountClick()
            },
            onKycClick = {
                closeDrawer()
                onKycClick()
            },
            onSettingsClick = {
                closeDrawer()
                onSettingsClick()
            },
            onLanguageClick = {
                closeDrawer()
                onLanguageClick()
            },
            onHelpClick = {
                closeDrawer()
                onHelpClick()
            },
            onReferClick = {
                closeDrawer()
                onReferClick()
            },
            onManageTeamClick = {
                closeDrawer()
                onManageTeamClick()
            },
            onPoliciesClick = {
                closeDrawer()
                onPoliciesClick()
            },
            onTermsClick = {
                closeDrawer()
                onTermsClick()
            },
            onFaqClick = {
                closeDrawer()
                onFaqClick()
            },
            onYourMachinesClick = {
                closeDrawer()
                onBottomNavSelected(3)
            },
            onItemClick = { closeDrawer() },
        ),
        onLogout = { showLogoutDialog = true },
        header = {
            ProfileMenuHeaderCard(
                name = uiState.vendorName,
                companyId = uiState.companyId,
                photoRes = R.drawable.ic_vendor_profile_photo,
            )
        },
    ) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = L2BColors.Neutral7,
            bottomBar = {
                Column(modifier = Modifier.navigationBarsPadding()) {
                    L2BBottomNavBar(
                        items = bottomNavItems,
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
                1 -> RentalVendorHomeDashboard(
                    uiState = uiState,
                    onPeriodFilterSelected = onPeriodFilterSelected,
                    onSeeAllUpcomingBookings = onSeeAllUpcomingBookings,
                    onSeeAllFleetClick = { onBottomNavSelected(3) },
                    onNotificationClick = onNotificationClick,
                    onProfileClick = { scope.launch { drawerState.open() } },
                    onUpcomingBookingAssignClick = onUpcomingBookingAssignClick,
                    modifier = Modifier.padding(
                        start = innerPadding.calculateLeftPadding(layoutDirection),
                        end = innerPadding.calculateRightPadding(layoutDirection),
                        bottom = innerPadding.calculateBottomPadding(),
                    ),
                )
                2 -> RentalVendorEarningIncentiveScreen(
                    onBackClick = { onBottomNavSelected(1) },
                    onWithdrawClick = onWithdrawClick,
                    onTransferClick = onTransferClick,
                    onAddMoneyClick = onAddMoneyClick,
                    modifier = Modifier.padding(
                        start = innerPadding.calculateLeftPadding(layoutDirection),
                        end = innerPadding.calculateRightPadding(layoutDirection),
                        bottom = innerPadding.calculateBottomPadding(),
                    ),
                )
                3 -> RentalVendorFleetScreen(
                    onBackClick = { onBottomNavSelected(1) },
                    onAddMachineClick = onAddMachineClick,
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
}

@Composable
private fun RentalVendorHomeDashboard(
    uiState: RentalVendorHomeForm,
    onPeriodFilterSelected: (RentalHomePeriodFilter) -> Unit,
    onSeeAllUpcomingBookings: () -> Unit,
    onSeeAllFleetClick: () -> Unit,
    onNotificationClick: () -> Unit,
    onProfileClick: () -> Unit,
    onUpcomingBookingAssignClick: (bookingId: String, bookingTitle: String) -> Unit,
    modifier: Modifier = Modifier,
) {
        LazyColumn(
            modifier = modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = HomeLayout.sectionGap),
        ) {
            item {
                Column {
                HomeHeaderSection(
                    greeting = uiState.greeting,
                    periodFilter = uiState.periodFilter,
                    onPeriodFilterSelected = onPeriodFilterSelected,
                    notificationCount = uiState.notificationCount,
                    currentEarning = uiState.currentEarning,
                    onNotificationClick = onNotificationClick,
                    onProfileClick = onProfileClick,
                )
                    Spacer(modifier = Modifier.height(HomeLayout.earningToKpiMinGap))
                    KpiGrid(
                        cards = uiState.kpiCards,
                        onSeeAllFleetClick = onSeeAllFleetClick,
                        modifier = Modifier
                            .overlapPrevious(HomeLayout.kpiHeaderOverlap)
                            .padding(horizontal = HomeLayout.screenPadding),
                    )
                    Spacer(modifier = Modifier.height(HomeLayout.upcomingSectionGap))
                }
            }
            item {
                SectionHeader(
                    title = "Upcoming Booking",
                    actionLabel = "See all",
                    onActionClick = onSeeAllUpcomingBookings,
                    modifier = Modifier.padding(horizontal = HomeLayout.screenPadding),
                )
            }
            item {
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = HomeLayout.upcomingTitleToCardsGap),
                    contentPadding = PaddingValues(horizontal = HomeLayout.screenPadding),
                    horizontalArrangement = Arrangement.spacedBy(HomeLayout.kpiGridGap),
                ) {
                    items(uiState.upcomingBookings, key = { it.id }) { booking ->
                        UpcomingBookingCard(
                            booking = booking,
                            onAssignClick = {
                                onUpcomingBookingAssignClick(booking.id, booking.title)
                            },
                            modifier = Modifier.fillParentMaxWidth(HomeLayout.upcomingCardWidthFraction),
                        )
                    }
                }
            }
            item {
                SectionHeader(
                    title = "Booking Orders",
                    modifier = Modifier.padding(
                        start = HomeLayout.screenPadding,
                        end = HomeLayout.screenPadding,
                        top = HomeLayout.sectionGap,
                    ),
                )
            }
            items(uiState.bookingOrders, key = { it.id }) { order ->
                BookingOrderCard(
                    order = order,
                    onDecline = {},
                    onAccept = {},
                    modifier = Modifier.padding(
                        horizontal = HomeLayout.screenPadding,
                        vertical = HomeLayout.kpiGridGap / 2,
                    ),
                )
            }
        }
}

@Composable
private fun HomeHeaderSection(
    greeting: String,
    periodFilter: RentalHomePeriodFilter,
    onPeriodFilterSelected: (RentalHomePeriodFilter) -> Unit,
    notificationCount: Int,
    currentEarning: String,
    onNotificationClick: () -> Unit,
    onProfileClick: () -> Unit,
) {
    val statusBarTop = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(HomeLayout.headerHeight + statusBarTop),
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .clip(HomeLayout.headerBottomShape)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(L2BColors.Primary1, HomeLayout.headerGradientEnd),
                    ),
                    shape = HomeLayout.headerBottomShape,
                ),
        )
        Column(
            modifier = Modifier
                .matchParentSize()
                .statusBarsPadding()
                .padding(
                    start = HomeLayout.screenPadding,
                    end = HomeLayout.screenPadding,
                    top = HomeLayout.screenPadding,
                    bottom = HomeLayout.screenPadding,
                ),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(HomeLayout.avatarSize)
                        .clip(CircleShape)
                        .border(1.dp, L2BColors.White.copy(alpha = 0.5f), CircleShape)
                        .clickable(onClick = onProfileClick),
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_vendor_profile_photo),
                        contentDescription = "Profile",
                        modifier = Modifier.matchParentSize(),
                        contentScale = ContentScale.Crop,
                    )
                }
                Text(
                    text = greeting,
                    style = HomeTypography.greeting,
                    color = L2BColors.White,
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = HomeLayout.kpiGridGap),
                )
                PeriodFilterChip(
                    selectedFilter = periodFilter,
                    onOptionSelected = onPeriodFilterSelected,
                )
                Spacer(modifier = Modifier.width(HomeLayout.kpiGridGap))
                NotificationBell(
                    count = notificationCount,
                    onClick = onNotificationClick,
                )
            }
            Text(
                text = "Current Earning",
                style = HomeTypography.earningLabel,
                color = L2BColors.White.copy(alpha = 0.9f),
                modifier = Modifier.padding(top = 12.dp),
            )
            Text(
                text = currentEarning,
                style = HomeTypography.earningAmount,
                color = L2BColors.White,
                modifier = Modifier.padding(top = 4.dp),
            )
        }
    }
}

private object PeriodFilterMenuMotion {
    /** Align chevron with M3 menu FastSpatial / FastEffects (~120ms). */
    const val durationMs = 120
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PeriodFilterChip(
    selectedFilter: RentalHomePeriodFilter,
    onOptionSelected: (RentalHomePeriodFilter) -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }
    val chevronRotation by animateFloatAsState(
        targetValue = if (expanded) 180f else 0f,
        animationSpec = tween(
            durationMillis = PeriodFilterMenuMotion.durationMs,
            easing = FastOutSlowInEasing,
        ),
        label = "periodFilterChevron",
    )

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it },
        modifier = Modifier.zIndex(1f),
    ) {
        Row(
            modifier = Modifier
                .menuAnchor(MenuAnchorType.PrimaryNotEditable, enabled = true)
                .clip(RoundedCornerShape(20.dp))
                .background(L2BColors.Primary4)
                .padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = selectedFilter.label,
                style = HomeTypography.periodFilter,
                color = L2BColors.Neutral1,
            )
            Icon(
                imageVector = Icons.Default.KeyboardArrowDown,
                contentDescription = "Select period",
                tint = L2BColors.Neutral1,
                modifier = Modifier
                    .size(16.dp)
                    .rotate(chevronRotation),
            )
        }
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier
                .width(HomeLayout.periodMenuWidth)
                .offset(y = HomeLayout.periodMenuGap),
            containerColor = L2BColors.White,
            tonalElevation = 0.dp,
            shadowElevation = 4.dp,
            shape = RoundedCornerShape(HomeLayout.periodMenuCorner),
        ) {
            RentalHomePeriodFilter.entries.forEach { option ->
                val isSelected = option == selectedFilter
                DropdownMenuItem(
                    text = {
                        Text(
                            text = option.label,
                            style = HomeTypography.periodFilter,
                            color = L2BColors.Neutral1,
                            fontWeight = if (isSelected) {
                                FontWeight.SemiBold
                            } else {
                                FontWeight.Medium
                            },
                        )
                    },
                    onClick = {
                        onOptionSelected(option)
                        expanded = false
                    },
                    colors = MenuDefaults.itemColors(
                        textColor = L2BColors.Neutral1,
                        leadingIconColor = L2BColors.Neutral1,
                        trailingIconColor = L2BColors.Neutral1,
                    ),
                    contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding,
                    modifier = Modifier.background(
                        if (isSelected) L2BColors.Neutral7 else Color.Transparent,
                    ),
                )
            }
        }
    }
}

@Composable
private fun NotificationBell(
    count: Int,
    onClick: () -> Unit,
) {
    BadgedBox(
        modifier = Modifier.clickable(onClick = onClick),
        badge = {
            if (count > 0) {
                Badge(containerColor = L2BColors.Danger1) {
                    Text(
                        text = count.toString(),
                        color = L2BColors.White,
                        fontSize = 10.sp,
                    )
                }
            }
        },
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(L2BColors.White.copy(alpha = 0.9f)),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.Default.NotificationsNone,
                contentDescription = "Notifications",
                tint = L2BColors.Neutral1,
                modifier = Modifier.size(22.dp),
            )
        }
    }
}

@Composable
private fun KpiGrid(
    cards: List<RentalHomeKpiCard>,
    onSeeAllFleetClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(HomeLayout.kpiGridGap),
    ) {
        cards.chunked(2).forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(HomeLayout.kpiGridGap),
            ) {
                row.forEach { card ->
                    KpiCard(
                        card = card,
                        onSeeAllFleetClick = onSeeAllFleetClick,
                        modifier = Modifier
                            .weight(1f)
                            .height(HomeLayout.kpiCardHeight),
                    )
                }
                if (row.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun KpiCard(
    card: RentalHomeKpiCard,
    onSeeAllFleetClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    if (card.label == "Active Fleet") {
        ActiveFleetKpiCard(
            card = card,
            onSeeAllClick = onSeeAllFleetClick,
            modifier = modifier,
        )
        return
    }

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(L2BDimens.spacingMd),
        color = L2BColors.White,
        shadowElevation = 2.dp,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(HomeLayout.kpiCardPadding),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = card.label,
                    style = HomeTypography.kpiLabel,
                    color = L2BColors.Neutral1,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f),
                )
                L2BInfoIcon(modifier = Modifier.padding(start = 4.dp))
            }
            Column {
                Text(
                    text = card.value,
                    style = HomeTypography.kpiValue,
                    color = L2BColors.Neutral1,
                )
                card.trendLabel?.let { trend ->
                    Text(
                        text = trend,
                        style = HomeTypography.kpiTrend,
                        color = if (card.trendPositive == true) {
                            L2BColors.Success1
                        } else {
                            L2BColors.Danger1
                        },
                        modifier = Modifier.padding(top = 2.dp),
                    )
                }
                card.actionLabel?.let { action ->
                    Text(
                        text = action,
                        style = HomeTypography.kpiAction,
                        color = L2BColors.Success1,
                        modifier = Modifier
                            .padding(top = 2.dp)
                            .clickable { },
                    )
                }
            }
        }
    }
}

@Composable
private fun ActiveFleetKpiCard(
    card: RentalHomeKpiCard,
    onSeeAllClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val valueParts = card.value.split(" / ", limit = 2)
    val activeCount = valueParts.getOrElse(0) { card.value }
    val totalCount = valueParts.getOrNull(1)?.let { "/$it" }.orEmpty()

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(L2BDimens.spacingMd),
        color = L2BColors.White,
        shadowElevation = 2.dp,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(HomeLayout.kpiCardPadding),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = card.label,
                        style = HomeTypography.kpiLabel,
                        color = L2BColors.Neutral1,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = activeCount,
                        style = HomeTypography.activeFleetCount,
                        color = L2BColors.Neutral1,
                        modifier = Modifier.padding(start = 4.dp),
                    )
                    if (totalCount.isNotEmpty()) {
                        Text(
                            text = totalCount,
                            style = HomeTypography.activeFleetTotal,
                            color = L2BColors.Neutral1,
                        )
                    }
                }
                L2BInfoIcon(modifier = Modifier.padding(start = 4.dp))
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                card.fleetItems.forEach { item ->
                    FleetMachineThumbnail(
                        item = item,
                        modifier = Modifier.size(HomeLayout.activeFleetThumbSize),
                    )
                }
                card.actionLabel?.let { action ->
                    Text(
                        text = action,
                        style = HomeTypography.kpiAction,
                        color = L2BColors.Neutral4,
                        modifier = Modifier.clickable(onClick = onSeeAllClick),
                    )
                }
            }
        }
    }
}

@Composable
private fun FleetMachineThumbnail(
    item: RentalHomeFleetItem,
    modifier: Modifier = Modifier,
) {
    val progress = item.progress.coerceIn(0f, 1f)
    val strokeWidth = HomeLayout.activeFleetProgressStroke

    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokePx = strokeWidth.toPx()
            val arcSize = Size(size.width - strokePx, size.height - strokePx)
            val topLeft = Offset(strokePx / 2f, strokePx / 2f)
            val arcStyle = Stroke(width = strokePx, cap = StrokeCap.Round)

            drawArc(
                color = L2BColors.Neutral6,
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = arcStyle,
            )
            if (progress > 0f) {
                drawArc(
                    color = L2BColors.Success1,
                    startAngle = -90f,
                    sweepAngle = 360f * progress,
                    useCenter = false,
                    topLeft = topLeft,
                    size = arcSize,
                    style = arcStyle,
                )
            }
        }
        Box(
            modifier = Modifier
                .size(HomeLayout.activeFleetImageSize)
                .clip(CircleShape)
                .background(L2BColors.White),
            contentAlignment = Alignment.Center,
        ) {
            Image(
                painter = painterResource(item.imageRes),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Fit,
            )
        }
    }
}

@Composable
private fun UpcomingBookingCard(
    booking: RentalHomeUpcomingBooking,
    onAssignClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BookingProductCardShell(modifier = modifier) {
        BookingProductCardHeader(
            title = booking.title,
            machineImageRes = booking.machineImageRes ?: R.drawable.ic_upcoming_machine_bulldozer,
            belowTitle = {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = booking.dateRange,
                        style = HomeBookingCardTypography.cardSubtitle,
                        color = L2BColors.Neutral3,
                        modifier = Modifier.weight(1f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = booking.assignLabel,
                        style = HomeBookingCardTypography.cardAction,
                        color = L2BColors.Success1,
                        modifier = Modifier
                            .padding(start = 8.dp)
                            .clickable(onClick = onAssignClick),
                    )
                }
            },
        )
        BookingProductCardDivider()
        if (booking.dropAddress != null) {
            BookingRouteAddresses(
                pickup = booking.location,
                drop = booking.dropAddress,
            )
        } else {
            BookingSingleSiteLocationRow(
                bookingForLabel = booking.bookingForLabel,
                location = booking.location,
            )
        }
    }
}

@Composable
private fun BookingOrderCard(
    order: RentalHomeBookingOrder,
    onDecline: () -> Unit,
    onAccept: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BookingProductCardShell(modifier = modifier.fillMaxWidth()) {
        BookingProductCardHeader(
            title = order.title,
            machineImageRes = order.machineImageRes ?: R.drawable.ic_fleet_machine_loader,
            belowTitle = {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = order.dateRange,
                        style = HomeBookingCardTypography.cardSubtitle,
                        color = L2BColors.Neutral3,
                        modifier = Modifier.weight(1f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = order.amountLabel,
                        style = HomeBookingCardTypography.cardSubtitle,
                        color = L2BColors.Neutral2,
                        modifier = Modifier.padding(start = 8.dp),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            },
        )
        BookingProductCardDivider()
        BookingRouteAddresses(
            pickup = order.pickupAddress,
            drop = order.dropAddress,
        )
        L2BAcceptDeclineRow(
            onDecline = onDecline,
            onAccept = onAccept,
            modifier = Modifier.padding(top = HomeLayout.kpiGridGap),
        )
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun RentalVendorHomeScreenPreview() {
    AppTheme {
        RentalVendorHomeContent(
            uiState = RentalVendorHomeForm(
                greeting = "Good Morning!",
                notificationCount = 6,
                currentEarning = "₹ 6,00,000",
                kpiCards = listOf(
                    RentalHomeKpiCard(
                        label = "Active Fleet",
                        value = "10 / 20",
                        actionLabel = "See all",
                        fleetItems = listOf(
                            RentalHomeFleetItem(R.drawable.ic_fleet_machine_excavator, 0.85f),
                            RentalHomeFleetItem(R.drawable.ic_fleet_machine_loader, 1f),
                            RentalHomeFleetItem(R.drawable.ic_fleet_machine_backhoe, 0.25f),
                        ),
                    ),
                    RentalHomeKpiCard("Total Completed Task", "12", "+14% Last Months", true),
                ),
                upcomingBookings = listOf(
                    RentalHomeUpcomingBooking(
                        id = "1",
                        title = "BullDozer · Dozer · Small",
                        dateRange = "10 Jan - 13 Jan 2025 (3 days)",
                        location = "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094 TS IND",
                        machineImageRes = R.drawable.ic_upcoming_machine_bulldozer,
                    ),
                    RentalHomeUpcomingBooking(
                        id = "2",
                        title = "Excavator · 10 Tonnes · 14-16 ft",
                        dateRange = "15 Jan - 18 Jan 2025 (3 days)",
                        location = "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094 TS IND",
                        dropAddress = "9th Cross Road MG Road Bengaluru 560001 KA IND",
                        machineImageRes = R.drawable.ic_fleet_machine_excavator,
                    ),
                    RentalHomeUpcomingBooking(
                        id = "3",
                        title = "Tipper · 6 wheel",
                        dateRange = "20 Jan - 22 Jan 2025 (2 days)",
                        location = "Plot 22 HITEC City Madhapur Hyderabad 500081 TS IND",
                        machineImageRes = R.drawable.ic_fleet_machine_loader,
                    ),
                ),
                bookingOrders = listOf(
                    RentalHomeBookingOrder(
                        id = "1",
                        title = "Tipper · 6 wheel",
                        dateRange = "10 Jan - 13 Jan 2025 (3 days)",
                        amountLabel = "Amount · Online Mode ₹20,000",
                        pickupAddress = "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094 TS IND",
                        dropAddress = "9th Cross Road MG Road Bengaluru 560001 KA IND",
                        machineImageRes = R.drawable.ic_fleet_machine_loader,
                    ),
                    RentalHomeBookingOrder(
                        id = "2",
                        title = "Excavator · 10 Tonnes · 14-16 ft",
                        dateRange = "14 Jan - 17 Jan 2025 (3 days)",
                        amountLabel = "Amount · Cash Mode ₹35,500",
                        pickupAddress = "Plot 22 HITEC City Madhapur Hyderabad 500081 TS IND",
                        dropAddress = "Sector 62 Noida Gautam Buddha Nagar 201309 UP IND",
                        machineImageRes = R.drawable.ic_fleet_machine_excavator,
                    ),
                    RentalHomeBookingOrder(
                        id = "3",
                        title = "Backhoe · Standard",
                        dateRange = "18 Jan - 20 Jan 2025 (2 days)",
                        amountLabel = "Amount · Online Mode ₹18,750",
                        pickupAddress = "DLF Cyber City Phase 2 Gurugram 122002 HR IND",
                        dropAddress = "NH-48 Manesar Industrial Area Gurugram 122051 HR IND",
                        machineImageRes = R.drawable.ic_fleet_machine_backhoe,
                    ),
                    RentalHomeBookingOrder(
                        id = "4",
                        title = "Loader · 2 Tonnes",
                        dateRange = "22 Jan - 25 Jan 2025 (3 days)",
                        amountLabel = "Amount · Online Mode ₹24,000",
                        pickupAddress = "Whitefield Main Road Bengaluru 560066 KA IND",
                        dropAddress = "Electronic City Phase 1 Bengaluru 560100 KA IND",
                        machineImageRes = R.drawable.ic_fleet_machine_loader,
                    ),
                    RentalHomeBookingOrder(
                        id = "5",
                        title = "Excavator · 20 Tonnes",
                        dateRange = "28 Jan - 1 Feb 2025 (4 days)",
                        amountLabel = "Amount · Cash Mode ₹52,000",
                        pickupAddress = "Gachibowli Financial District Hyderabad 500032 TS IND",
                        dropAddress = "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094 TS IND",
                        machineImageRes = R.drawable.ic_fleet_machine_excavator,
                    ),
                ),
                selectedBottomNavIndex = 1,
            ),
            onBottomNavSelected = {},
            onPeriodFilterSelected = {},
            onSeeAllUpcomingBookings = {},
            onAddMoneyClick = {},
            onWithdrawClick = {},
            onTransferClick = {},
            onNotificationClick = {},
            onAccountClick = {},
            onKycClick = {},
            onSettingsClick = {},
            onLanguageClick = {},
            onHelpClick = {},
            onReferClick = {},
            onManageTeamClick = {},
            onAddMachineClick = {},
            onPoliciesClick = {},
            onTermsClick = {},
            onFaqClick = {},
            onUpcomingBookingAssignClick = { _, _ -> },
            onLogoutClick = {},
        )
    }
}
