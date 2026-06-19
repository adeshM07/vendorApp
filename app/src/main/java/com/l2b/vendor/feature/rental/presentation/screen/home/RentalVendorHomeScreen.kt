package com.l2b.vendor.feature.rental.presentation.screen.home

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.core.designsystem.components.button.L2BAcceptDeclineRow
import com.l2b.vendor.core.designsystem.components.navigation.L2BBottomNavBar
import com.l2b.vendor.core.designsystem.components.navigation.L2BBottomNavEntry
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.ui.layout.SectionHeader
import com.l2b.vendor.feature.rental.presentation.state.RentalHomeBookingOrder
import com.l2b.vendor.feature.rental.presentation.state.RentalHomeKpiCard
import com.l2b.vendor.feature.rental.presentation.state.RentalHomePeriodFilter
import com.l2b.vendor.feature.rental.presentation.state.RentalHomeUpcomingBooking
import com.l2b.vendor.feature.rental.presentation.state.RentalVendorHomeUiState
import com.l2b.vendor.feature.rental.presentation.viewmodel.RentalVendorHomeViewModel
import androidx.compose.ui.unit.IntOffset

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
    val avatarSize = 40.dp
    val kpiGridGap = 12.dp
    val kpiCardHeight = 120.dp
    val kpiInfoIconSize = 16.dp
    val fleetThumbSize = 28.dp
    val upcomingCardWidth = 300.dp
    val machineThumbSize = 72.dp
    val sectionGap = 24.dp
    val routeDotSize = 10.dp
    val routeLineWidth = 2.dp
    val periodMenuWidth = 120.dp
    val periodMenuGap = 4.dp
    val periodMenuCorner = 12.dp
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
        fontSize = 28.sp,
        lineHeight = 32.sp,
    )
    val kpiLabel = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 11.sp,
        lineHeight = 14.sp,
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
    modifier: Modifier = Modifier,
    viewModel: RentalVendorHomeViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    RentalVendorHomeContent(
        uiState = uiState,
        onBottomNavSelected = viewModel::onBottomNavSelected,
        onPeriodFilterSelected = viewModel::onPeriodFilterSelected,
        modifier = modifier,
    )
}

@Composable
private fun RentalVendorHomeContent(
    uiState: RentalVendorHomeUiState,
    onBottomNavSelected: (Int) -> Unit,
    onPeriodFilterSelected: (RentalHomePeriodFilter) -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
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
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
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
                )
                    KpiGrid(
                        cards = uiState.kpiCards,
                        modifier = Modifier
                            .offset(y = -HomeLayout.kpiHeaderOverlap)
                            .padding(horizontal = HomeLayout.screenPadding),
                    )
                    Spacer(
                        modifier = Modifier.height(
                            (HomeLayout.sectionGap - HomeLayout.kpiHeaderOverlap).coerceAtLeast(0.dp),
                        ),
                    )
                }
            }
            item {
                SectionHeader(
                    title = "Upcoming Booking",
                    actionLabel = "See all",
                    onActionClick = {},
                    modifier = Modifier.padding(horizontal = HomeLayout.screenPadding),
                )
            }
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(
                            start = HomeLayout.screenPadding,
                            top = HomeLayout.kpiGridGap,
                            end = HomeLayout.screenPadding,
                        ),
                    horizontalArrangement = Arrangement.spacedBy(HomeLayout.kpiGridGap),
                ) {
                    uiState.upcomingBookings.forEach { booking ->
                        UpcomingBookingCard(
                            booking = booking,
                            modifier = Modifier.width(HomeLayout.upcomingCardWidth),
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
}

@Composable
private fun HomeHeaderSection(
    greeting: String,
    periodFilter: RentalHomePeriodFilter,
    onPeriodFilterSelected: (RentalHomePeriodFilter) -> Unit,
    notificationCount: Int,
    currentEarning: String,
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(HomeLayout.headerHeight)
            .clip(HomeLayout.headerBottomShape)
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(L2BColors.Primary1, HomeLayout.headerGradientEnd),
                ),
                shape = HomeLayout.headerBottomShape,
            )
            .statusBarsPadding()
            .padding(
                start = HomeLayout.screenPadding,
                end = HomeLayout.screenPadding,
                top = HomeLayout.screenPadding,
                bottom = HomeLayout.screenPadding,
            ),
    ) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(HomeLayout.avatarSize)
                        .clip(CircleShape)
                        .background(L2BColors.Neutral5)
                        .border(1.dp, L2BColors.White.copy(alpha = 0.5f), CircleShape),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Profile",
                        tint = L2BColors.Neutral3,
                        modifier = Modifier.size(24.dp),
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
                NotificationBell(count = notificationCount)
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

private object PeriodFilterMenuAnimation {
    const val enterDurationMs = 280
    const val exitDurationMs = 240
    const val fadeDurationMs = 200
}

@Composable
private fun PeriodFilterChip(
    selectedFilter: RentalHomePeriodFilter,
    onOptionSelected: (RentalHomePeriodFilter) -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }
    var showPopup by remember { mutableStateOf(false) }
    var popupOffset by remember { mutableStateOf(IntOffset.Zero) }
    var anchorWidth by remember { mutableIntStateOf(0) }
    val menuVisibility = remember { MutableTransitionState(false) }
    val density = LocalDensity.current
    val menuGapPx = with(density) { HomeLayout.periodMenuGap.roundToPx() }

    LaunchedEffect(expanded) {
        if (expanded) {
            showPopup = true
        }
        menuVisibility.targetState = expanded
    }

    LaunchedEffect(menuVisibility.isIdle, menuVisibility.currentState) {
        if (menuVisibility.isIdle && !menuVisibility.currentState) {
            showPopup = false
        }
    }

    Box {
        Row(
            modifier = Modifier
                .onGloballyPositioned { coordinates ->
                    anchorWidth = coordinates.size.width
                    val bounds = coordinates.boundsInWindow()
                    popupOffset = IntOffset(
                        x = bounds.left.toInt() + anchorWidth - with(density) {
                            HomeLayout.periodMenuWidth.roundToPx()
                        },
                        y = bounds.bottom.toInt() + menuGapPx,
                    )
                }
                .clip(RoundedCornerShape(20.dp))
                .background(L2BColors.Primary4)
                .clickable { expanded = !expanded }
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
                modifier = Modifier.size(16.dp),
            )
        }

        if (showPopup) {
            Popup(
                offset = popupOffset,
                onDismissRequest = { expanded = false },
                properties = PopupProperties(focusable = true),
            ) {
                AnimatedVisibility(
                    visibleState = menuVisibility,
                    enter = slideInVertically(
                        initialOffsetY = { fullHeight -> -fullHeight },
                        animationSpec = tween(
                            durationMillis = PeriodFilterMenuAnimation.enterDurationMs,
                            easing = FastOutSlowInEasing,
                        ),
                    ) + fadeIn(
                        animationSpec = tween(durationMillis = PeriodFilterMenuAnimation.fadeDurationMs),
                    ),
                    exit = slideOutVertically(
                        targetOffsetY = { fullHeight -> -fullHeight },
                        animationSpec = tween(
                            durationMillis = PeriodFilterMenuAnimation.exitDurationMs,
                            easing = FastOutSlowInEasing,
                        ),
                    ) + fadeOut(
                        animationSpec = tween(durationMillis = PeriodFilterMenuAnimation.fadeDurationMs),
                    ),
                ) {
                    PeriodFilterDropdownList(
                        selectedFilter = selectedFilter,
                        onOptionSelected = { option ->
                            onOptionSelected(option)
                            expanded = false
                        },
                    )
                }
            }
        }
    }
}

@Composable
private fun PeriodFilterDropdownList(
    selectedFilter: RentalHomePeriodFilter,
    onOptionSelected: (RentalHomePeriodFilter) -> Unit,
) {
    Surface(
        modifier = Modifier.width(HomeLayout.periodMenuWidth),
        shape = RoundedCornerShape(HomeLayout.periodMenuCorner),
        color = L2BColors.White,
        shadowElevation = 4.dp,
    ) {
        Column {
            RentalHomePeriodFilter.entries.forEach { option ->
                val isSelected = option == selectedFilter
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOptionSelected(option) }
                        .background(
                            if (isSelected) L2BColors.Neutral7 else Color.Transparent,
                        )
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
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
                }
            }
        }
    }
}

@Composable
private fun NotificationBell(count: Int) {
    BadgedBox(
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
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(L2BDimens.spacingMd),
        color = L2BColors.White,
        shadowElevation = 2.dp,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(L2BDimens.spacingMd),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top,
            ) {
                Text(
                    text = card.label,
                    style = HomeTypography.kpiLabel,
                    color = L2BColors.Neutral3,
                    modifier = Modifier.weight(1f),
                )
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = null,
                    tint = L2BColors.Neutral4,
                    modifier = Modifier.size(HomeLayout.kpiInfoIconSize),
                )
            }
            Text(
                text = card.value,
                style = HomeTypography.kpiValue,
                color = L2BColors.Neutral1,
                modifier = Modifier.padding(top = 8.dp),
            )
            if (card.label == "Active Fleet") {
                Row(
                    modifier = Modifier.padding(top = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    repeat(3) {
                        Box(
                            modifier = Modifier
                                .size(HomeLayout.fleetThumbSize)
                                .clip(CircleShape)
                                .background(L2BColors.Neutral6),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocalShipping,
                                contentDescription = null,
                                tint = L2BColors.Neutral3,
                                modifier = Modifier.size(14.dp),
                            )
                        }
                    }
                }
            }
            card.trendLabel?.let { trend ->
                Text(
                    text = trend,
                    style = HomeTypography.kpiTrend,
                    color = if (card.trendPositive == true) {
                        L2BColors.Success1
                    } else {
                        L2BColors.Danger1
                    },
                    modifier = Modifier.padding(top = 8.dp),
                )
            }
            card.actionLabel?.let { action ->
                Text(
                    text = action,
                    style = HomeTypography.kpiAction,
                    color = L2BColors.Success1,
                    modifier = Modifier
                        .padding(top = 8.dp)
                        .clickable { },
                )
            }
        }
    }
}

@Composable
private fun UpcomingBookingCard(
    booking: RentalHomeUpcomingBooking,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(L2BDimens.spacingMd),
        color = L2BColors.White,
        shadowElevation = 2.dp,
    ) {
        Column(modifier = Modifier.padding(L2BDimens.spacingMd)) {
            Row {
                MachineThumbnail(modifier = Modifier.size(HomeLayout.machineThumbSize))
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = HomeLayout.kpiGridGap),
                ) {
                    Text(
                        text = booking.title,
                        style = HomeTypography.cardTitle,
                        color = L2BColors.Neutral1,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = booking.dateRange,
                        style = HomeTypography.cardSubtitle,
                        color = L2BColors.Neutral3,
                        modifier = Modifier.padding(top = 4.dp),
                    )
                    Text(
                        text = booking.assignLabel,
                        style = HomeTypography.cardAction,
                        color = L2BColors.Success1,
                        modifier = Modifier
                            .padding(top = 4.dp)
                            .clickable { },
                    )
                }
            }
            Row(
                modifier = Modifier.padding(top = HomeLayout.kpiGridGap),
                verticalAlignment = Alignment.Top,
            ) {
                Icon(
                    imageVector = Icons.Outlined.LocationOn,
                    contentDescription = null,
                    tint = L2BColors.Neutral3,
                    modifier = Modifier.size(16.dp),
                )
                Text(
                    text = booking.location,
                    style = HomeTypography.location,
                    color = L2BColors.Neutral3,
                    modifier = Modifier.padding(start = 4.dp),
                )
            }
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
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(L2BDimens.spacingMd),
        color = L2BColors.White,
        shadowElevation = 2.dp,
    ) {
        Column(modifier = Modifier.padding(L2BDimens.spacingMd)) {
            Row {
                MachineThumbnail(modifier = Modifier.size(HomeLayout.machineThumbSize))
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = HomeLayout.kpiGridGap),
                ) {
                    Text(
                        text = order.title,
                        style = HomeTypography.cardTitle,
                        color = L2BColors.Neutral1,
                    )
                    Text(
                        text = order.dateRange,
                        style = HomeTypography.cardSubtitle,
                        color = L2BColors.Neutral3,
                        modifier = Modifier.padding(top = 4.dp),
                    )
                    Text(
                        text = order.amountLabel,
                        style = HomeTypography.cardSubtitle,
                        color = L2BColors.Neutral2,
                        modifier = Modifier.padding(top = 4.dp),
                    )
                }
            }
            RouteAddresses(
                pickup = order.pickupAddress,
                drop = order.dropAddress,
                modifier = Modifier.padding(top = HomeLayout.kpiGridGap),
            )
            L2BAcceptDeclineRow(
                onDecline = onDecline,
                onAccept = onAccept,
                modifier = Modifier.padding(top = HomeLayout.kpiGridGap),
            )
        }
    }
}

@Composable
private fun MachineThumbnail(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(L2BColors.Primary5),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = Icons.Default.LocalShipping,
            contentDescription = null,
            tint = L2BColors.Primary1,
            modifier = Modifier.size(32.dp),
        )
    }
}

@Composable
private fun RouteAddresses(
    pickup: String,
    drop: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.height(IntrinsicSize.Min),
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(top = 4.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(HomeLayout.routeDotSize)
                    .clip(CircleShape)
                    .background(L2BColors.Danger1),
            )
            Box(
                modifier = Modifier
                    .width(HomeLayout.routeLineWidth)
                    .weight(1f)
                    .background(L2BColors.Neutral5),
            )
            Box(
                modifier = Modifier
                    .size(HomeLayout.routeDotSize)
                    .clip(CircleShape)
                    .background(L2BColors.Success1),
            )
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = HomeLayout.kpiGridGap),
        ) {
            Text(
                text = pickup,
                style = HomeTypography.location,
                color = L2BColors.Neutral3,
            )
            HorizontalDivider(
                modifier = Modifier.padding(vertical = 8.dp),
                color = Color.Transparent,
            )
            Text(
                text = drop,
                style = HomeTypography.location,
                color = L2BColors.Neutral3,
            )
        }
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun RentalVendorHomeScreenPreview() {
    AppTheme {
        RentalVendorHomeContent(
            uiState = RentalVendorHomeUiState(
                greeting = "Good Morning!",
                notificationCount = 6,
                currentEarning = "₹ 6,00,000",
                kpiCards = listOf(
                    RentalHomeKpiCard("Active Fleet", "10 / 20", actionLabel = "See all"),
                    RentalHomeKpiCard("Total Completed Task", "12", "+14% Last Months", true),
                ),
                upcomingBookings = listOf(
                    RentalHomeUpcomingBooking(
                        id = "1",
                        title = "BullDozer · Dozer · Small",
                        dateRange = "10 Jan - 13 Jan 2025 (3 days)",
                        location = "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094 TS IND",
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
                    ),
                ),
                selectedBottomNavIndex = 1,
            ),
            onBottomNavSelected = {},
            onPeriodFilterSelected = {},
        )
    }
}
