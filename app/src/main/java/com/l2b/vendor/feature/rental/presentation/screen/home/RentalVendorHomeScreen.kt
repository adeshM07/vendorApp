package com.l2b.vendor.feature.rental.presentation.screen.home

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
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.DropdownMenuItem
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.zIndex
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.app.R
import com.l2b.vendor.core.designsystem.components.button.L2BAcceptDeclineRow
import com.l2b.vendor.core.designsystem.components.navigation.L2BBottomNavBar
import com.l2b.vendor.core.designsystem.components.navigation.L2BBottomNavEntry
import com.l2b.vendor.core.designsystem.icons.L2BInfoIcon
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.ui.layout.SectionHeader
import com.l2b.vendor.feature.rental.presentation.screen.earning.RentalVendorEarningIncentiveScreen
import com.l2b.vendor.feature.rental.presentation.screen.schedule.RentalVendorScheduleScreen
import com.l2b.vendor.feature.rental.presentation.state.RentalHomeBookingOrder
import com.l2b.vendor.feature.rental.presentation.state.RentalHomeFleetItem
import com.l2b.vendor.feature.rental.presentation.state.RentalHomeKpiCard
import com.l2b.vendor.feature.rental.presentation.state.RentalHomePeriodFilter
import com.l2b.vendor.feature.rental.presentation.state.RentalHomeUpcomingBooking
import com.l2b.vendor.feature.rental.presentation.state.RentalVendorHomeUiState
import com.l2b.vendor.feature.rental.presentation.viewmodel.RentalVendorHomeViewModel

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
    modifier: Modifier = Modifier,
    viewModel: RentalVendorHomeViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    RentalVendorHomeContent(
        uiState = uiState,
        onBottomNavSelected = viewModel::onBottomNavSelected,
        onPeriodFilterSelected = viewModel::onPeriodFilterSelected,
        onSeeAllUpcomingBookings = onSeeAllUpcomingBookings,
        modifier = modifier,
    )
}

@Composable
private fun RentalVendorHomeContent(
    uiState: RentalVendorHomeUiState,
    onBottomNavSelected: (Int) -> Unit,
    onPeriodFilterSelected: (RentalHomePeriodFilter) -> Unit,
    onSeeAllUpcomingBookings: () -> Unit,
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
        when (uiState.selectedBottomNavIndex) {
            0 -> RentalVendorScheduleScreen(
                modifier = Modifier.padding(innerPadding),
                onBackClick = { onBottomNavSelected(1) },
            )
            1 -> RentalVendorHomeDashboard(
                uiState = uiState,
                onPeriodFilterSelected = onPeriodFilterSelected,
                onSeeAllUpcomingBookings = onSeeAllUpcomingBookings,
                modifier = Modifier.padding(innerPadding),
            )
            2 -> RentalVendorEarningIncentiveScreen(
                onBackClick = { onBottomNavSelected(1) },
                modifier = Modifier.padding(innerPadding),
            )
            else -> RentalVendorTabPlaceholder(
                label = bottomNavItems[uiState.selectedBottomNavIndex].label,
                modifier = Modifier.padding(innerPadding),
            )
        }
    }
}

@Composable
private fun RentalVendorTabPlaceholder(
    label: String,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = "$label — coming soon",
            style = HomeTypography.cardSubtitle,
            color = L2BColors.Neutral3,
        )
    }
}

@Composable
private fun RentalVendorHomeDashboard(
    uiState: RentalVendorHomeUiState,
    onPeriodFilterSelected: (RentalHomePeriodFilter) -> Unit,
    onSeeAllUpcomingBookings: () -> Unit,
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
                )
                    Spacer(modifier = Modifier.height(HomeLayout.earningToKpiMinGap))
                    KpiGrid(
                        cards = uiState.kpiCards,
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
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(HomeLayout.headerHeight),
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
    if (card.label == "Active Fleet") {
        ActiveFleetKpiCard(card = card, modifier = modifier)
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
                        modifier = Modifier.clickable { },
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
private fun BookingProductCardShell(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    val cardShape = RoundedCornerShape(L2BDimens.spacingMd)

    Surface(
        modifier = modifier.border(
            width = L2BDimens.inputFieldBorder,
            color = L2BColors.Neutral5,
            shape = cardShape,
        ),
        shape = cardShape,
        color = L2BColors.White,
        shadowElevation = 0.dp,
    ) {
        Column(
            modifier = Modifier.padding(HomeLayout.upcomingCardPadding),
            content = content,
        )
    }
}

@Composable
private fun BookingProductCardDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(vertical = HomeLayout.upcomingSectionGap),
        thickness = L2BDimens.inputFieldBorder,
        color = L2BColors.Neutral5,
    )
}

@Composable
private fun BookingProductCardHeader(
    title: String,
    dateRange: String,
    @DrawableRes machineImageRes: Int,
    trailing: @Composable () -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
    ) {
        UpcomingMachineImage(
            imageRes = machineImageRes,
            modifier = Modifier.size(HomeLayout.upcomingMachineThumbSize),
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = HomeLayout.kpiGridGap),
        ) {
            Text(
                text = title,
                style = HomeTypography.cardTitle,
                color = L2BColors.Neutral1,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = dateRange,
                    style = HomeTypography.cardSubtitle,
                    color = L2BColors.Neutral3,
                    modifier = Modifier.weight(1f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                trailing()
            }
        }
    }
}

@Composable
private fun UpcomingBookingCard(
    booking: RentalHomeUpcomingBooking,
    modifier: Modifier = Modifier,
) {
    BookingProductCardShell(modifier = modifier) {
        BookingProductCardHeader(
            title = booking.title,
            dateRange = booking.dateRange,
            machineImageRes = booking.machineImageRes ?: R.drawable.ic_upcoming_machine_bulldozer,
        ) {
            Text(
                text = booking.assignLabel,
                style = HomeTypography.cardAction,
                color = L2BColors.Success1,
                modifier = Modifier
                    .padding(start = 8.dp)
                    .clickable { },
            )
        }
        BookingProductCardDivider()
        if (booking.dropAddress != null) {
            RouteAddresses(
                pickup = booking.location,
                drop = booking.dropAddress,
            )
        } else {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
            ) {
                Icon(
                    imageVector = Icons.Outlined.LocationOn,
                    contentDescription = null,
                    tint = L2BColors.Neutral3,
                    modifier = Modifier.size(HomeLayout.upcomingLocationIconSize),
                )
                Column(modifier = Modifier.padding(start = 4.dp)) {
                    Text(
                        text = booking.bookingForLabel,
                        style = HomeTypography.upcomingBookingFor,
                        color = L2BColors.Neutral3,
                    )
                    Text(
                        text = booking.location,
                        style = HomeTypography.location,
                        color = L2BColors.Neutral3,
                        modifier = Modifier.padding(top = 2.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun UpcomingMachineImage(
    @DrawableRes imageRes: Int,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .clip(CircleShape)
            .border(L2BDimens.inputFieldBorder, L2BColors.Neutral5, CircleShape)
            .background(L2BColors.White),
        contentAlignment = Alignment.Center,
    ) {
        Image(
            painter = painterResource(imageRes),
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .padding(4.dp),
            contentScale = ContentScale.Fit,
        )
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
            dateRange = order.dateRange,
            machineImageRes = order.machineImageRes ?: R.drawable.ic_fleet_machine_loader,
        ) {
            Text(
                text = order.amountLabel,
                style = HomeTypography.cardSubtitle,
                color = L2BColors.Neutral2,
                modifier = Modifier.padding(start = 8.dp),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        BookingProductCardDivider()
        RouteAddresses(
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
            RouteDot(color = L2BColors.Danger1)
            DottedRouteLine(
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = 2.dp),
            )
            RouteDot(color = L2BColors.Success1)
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
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = drop,
                style = HomeTypography.location,
                color = L2BColors.Neutral3,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun RouteDot(color: Color) {
    Box(
        modifier = Modifier
            .size(HomeLayout.routeDotSize)
            .clip(CircleShape)
            .background(L2BColors.White)
            .border(1.5.dp, color, CircleShape),
    )
}

@Composable
private fun DottedRouteLine(modifier: Modifier = Modifier) {
    Canvas(
        modifier = modifier.width(HomeLayout.routeLineWidth),
    ) {
        drawLine(
            color = L2BColors.Neutral4,
            start = Offset(size.width / 2f, 0f),
            end = Offset(size.width / 2f, size.height),
            strokeWidth = 1.dp.toPx(),
            pathEffect = PathEffect.dashPathEffect(
                floatArrayOf(3.dp.toPx(), 3.dp.toPx()),
                0f,
            ),
        )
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
        )
    }
}
