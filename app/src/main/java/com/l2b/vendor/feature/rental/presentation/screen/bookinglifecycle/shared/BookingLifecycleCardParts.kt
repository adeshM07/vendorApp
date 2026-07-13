package com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.NearMe
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.animation.animateContentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.l2b.vendor.app.R
import com.l2b.vendor.core.ui.components.button.L2BHelpButton
import com.l2b.vendor.core.ui.components.navigation.L2BTopBarLayout
import com.l2b.vendor.core.designsystem.components.chip.L2BSegmentedChips
import com.l2b.vendor.core.designsystem.components.navigation.L2BTopBarBackButton
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.ui.sheet.OdometerLogsBottomSheet
import com.l2b.vendor.feature.rental.presentation.state.ActiveBookingMapOverlay
import com.l2b.vendor.feature.rental.presentation.state.RentalUpcomingBookingListItem
import com.l2b.vendor.feature.rental.presentation.state.RentalVendorUpcomingBookingListUiState
import com.l2b.vendor.feature.rental.presentation.state.UpcomingBookingLifecycleTab
import com.l2b.vendor.feature.rental.presentation.state.screenTitle

@Composable
fun BookingLifecycleScaffold(
    uiState: RentalVendorUpcomingBookingListUiState,
    onBackClick: () -> Unit,
    onHelpClick: () -> Unit,
    onTabSelected: (UpcomingBookingLifecycleTab) -> Unit,
    onCompletedBookingClick: (String) -> Unit,
    onMaterialDeliveryCompletedOrderClick: (String) -> Unit = onCompletedBookingClick,
    upcomingCard: @Composable (RentalUpcomingBookingListItem) -> Unit,
    activeCard: @Composable (RentalUpcomingBookingListItem, onViewLogsClick: () -> Unit) -> Unit,
    modifier: Modifier = Modifier,
) {
    var odometerLogsBookingId by rememberSaveable { mutableStateOf<String?>(null) }
    val odometerLogGroups = uiState.bookings
        .find { it.id == odometerLogsBookingId }
        ?.odometerLogGroups
        .orEmpty()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        topBar = {
            BookingLifecycleTopBar(
                title = uiState.selectedTab.screenTitle(),
                onBackClick = onBackClick,
                onHelpClick = onHelpClick,
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            BookingLifecycleTabs(
                selectedTab = uiState.selectedTab,
                onTabSelected = onTabSelected,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = L2BDimens.screenPadding,
                        vertical = L2BDimens.spacingMd,
                    ),
            )
            if (uiState.filteredBookings.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = "No bookings in this tab",
                        style = L2BTheme.typography.subTitle,
                        color = L2BColors.Neutral3,
                    )
                }
            } else when (uiState.selectedTab) {
                UpcomingBookingLifecycleTab.Completed -> {
                    BookingLifecycleCompletedList(
                        bookings = uiState.filteredBookings,
                        onBookingClick = onCompletedBookingClick,
                        onMaterialDeliveryCompletedClick = onMaterialDeliveryCompletedOrderClick,
                        modifier = Modifier.weight(1f),
                    )
                }
                else -> {
                    LazyColumn(
                        modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = L2BDimens.screenPadding),
                        contentPadding = PaddingValues(bottom = L2BDimens.spacingXl),
                        verticalArrangement = Arrangement.spacedBy(L2BDimens.spacingMd),
                    ) {
                        items(uiState.filteredBookings, key = { it.id }) { booking ->
                            when (uiState.selectedTab) {
                                UpcomingBookingLifecycleTab.Active -> {
                                    activeCard(booking) {
                                        odometerLogsBookingId = booking.id
                                    }
                                }
                                UpcomingBookingLifecycleTab.Upcoming -> {
                                    upcomingCard(booking)
                                }
                                UpcomingBookingLifecycleTab.Completed -> Unit
                            }
                        }
                    }
                }
            }
        }
    }

    OdometerLogsBottomSheet(
        visible = odometerLogsBookingId != null,
        logGroups = odometerLogGroups,
        onDismiss = { odometerLogsBookingId = null },
        onDownloadLogsClick = { /* TODO: download logs */ },
    )
}

@Composable
fun BookingLifecycleTopBar(
    title: String,
    onBackClick: () -> Unit,
    onHelpClick: () -> Unit,
) {
    L2BTopBarLayout(containerColor = L2BColors.White) {
        L2BTopBarBackButton(onClick = onBackClick)
        Text(
            text = title,
            style = L2BTheme.typography.title.copy(fontSize = 20.sp),
            color = L2BColors.Neutral1,
            modifier = Modifier
                .weight(1f)
                .padding(start = L2BDimens.topBarBackTitleGap),
        )
        L2BHelpButton(
            onClick = onHelpClick,
            compact = true,
        )
    }
}

@Composable
fun BookingLifecycleTabs(
    selectedTab: UpcomingBookingLifecycleTab,
    onTabSelected: (UpcomingBookingLifecycleTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    val selectedIndex = bookingLifecycleTabs.indexOf(selectedTab).coerceAtLeast(0)

    L2BSegmentedChips(
        labels = bookingLifecycleTabs.map { it.name },
        selectedIndex = selectedIndex,
        onSelected = { index -> onTabSelected(bookingLifecycleTabs[index]) },
        modifier = modifier,
    )
}

@Composable
fun BookingLifecycleCardShell(
    expanded: Boolean,
    onToggleExpanded: () -> Unit,
    header: @Composable () -> Unit,
    expandedContent: @Composable () -> Unit,
    footerActions: @Composable () -> Unit = {},
    showToggleRow: Boolean = true,
) {
    val cardShape = RoundedCornerShape(L2BDimens.spacingMd)

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = cardShape,
        color = L2BColors.White,
        shadowElevation = 0.dp,
        border = BorderStroke(L2BDimens.inputFieldBorder, L2BColors.Neutral5),
    ) {
        Column(
            modifier = Modifier.animateContentSize(animationSpec = bookingCardSizeAnimation),
        ) {
            Column(modifier = Modifier.padding(BookingLifecycleLayout.cardPadding)) {
                header()
            }
            androidx.compose.animation.AnimatedVisibility(
                visible = expanded,
                enter = androidx.compose.animation.expandVertically(animationSpec = bookingCardSizeAnimation) +
                    androidx.compose.animation.fadeIn(animationSpec = bookingCardFadeAnimation),
                exit = androidx.compose.animation.shrinkVertically(animationSpec = bookingCardSizeAnimation) +
                    androidx.compose.animation.fadeOut(animationSpec = bookingCardFadeAnimation),
            ) {
                Column(
                    modifier = Modifier.padding(
                        start = BookingLifecycleLayout.cardPadding,
                        end = BookingLifecycleLayout.cardPadding,
                        bottom = BookingLifecycleLayout.cardPadding,
                    ),
                ) {
                    expandedContent()
                    footerActions()
                }
            }
            if (showToggleRow) {
                Text(
                    text = if (expanded) "View Less Details" else "View More Details",
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Neutral3,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = BookingLifecycleLayout.cardPadding,
                            vertical = L2BDimens.spacingMd,
                        )
                        .clickable(onClick = onToggleExpanded),
                )
            }
        }
    }
}

@Composable
fun BookingListCardHeader(booking: RentalUpcomingBookingListItem) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
    ) {
        if (booking.activeProgressFraction != null) {
            BookingMachineThumbWithProgress(
                imageRes = booking.machineImageRes,
                progressFraction = booking.activeProgressFraction,
                modifier = Modifier.size(BookingLifecycleLayout.machineThumbSize),
            )
        } else {
            BookingMachineThumb(
                imageRes = booking.machineImageRes,
                modifier = Modifier.size(BookingLifecycleLayout.machineThumbSize),
            )
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = L2BDimens.spacingMd),
        ) {
            Text(
                text = booking.title,
                style = BookingLifecycleLayout.productCardTitle,
                color = L2BColors.Neutral2,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            if (booking.bookingTypeLabel != null) {
                Row(
                    modifier = Modifier.padding(top = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Bolt,
                        contentDescription = null,
                        tint = L2BColors.Primary1,
                        modifier = Modifier.size(L2BDimens.iconSizeSmall),
                    )
                    Text(
                        text = booking.bookingTypeLabel,
                        style = L2BTheme.typography.subTitle,
                        color = L2BColors.Primary1,
                        modifier = Modifier.padding(start = 4.dp),
                    )
                }
            }
            Text(
                text = booking.dateRange,
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral3,
                modifier = Modifier.padding(top = 4.dp),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = booking.amountLabel,
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral2,
                modifier = Modifier.padding(top = 4.dp),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
fun BookingListCardDivider() {
    HorizontalDivider(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = L2BDimens.spacingSm),
        thickness = L2BDimens.inputFieldBorder,
        color = L2BColors.Neutral5,
    )
}

@Composable
fun BookingMapPreview(
    modifier: Modifier = Modifier,
    overlay: ActiveBookingMapOverlay = ActiveBookingMapOverlay.GetDirection,
    timeRemainingLabel: String? = null,
    distanceLabel: String? = null,
    onGetDirectionClick: () -> Unit = {},
    onTrackClick: () -> Unit = {},
) {
    Box(
        modifier = modifier
            .height(BookingLifecycleLayout.mapHeight)
            .clip(RoundedCornerShape(L2BDimens.spacingSm)),
    ) {
        Image(
            painter = painterResource(R.drawable.ic_booking_map_preview),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
        )
        distanceLabel?.let { label ->
            Surface(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(L2BDimens.spacingSm),
                shape = RoundedCornerShape(L2BDimens.spacingSm),
                color = L2BColors.Success1,
            ) {
                Text(
                    text = label,
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.White,
                    modifier = Modifier.padding(
                        horizontal = L2BDimens.spacingSm,
                        vertical = 6.dp,
                    ),
                )
            }
        }
        when (overlay) {
            ActiveBookingMapOverlay.TimeRemaining -> {
                timeRemainingLabel?.let { label ->
                    Surface(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(L2BDimens.spacingSm),
                        shape = RoundedCornerShape(L2BDimens.spacingSm),
                        color = L2BColors.Success1,
                    ) {
                        Text(
                            text = label,
                            style = L2BTheme.typography.subTitle,
                            color = L2BColors.White,
                            modifier = Modifier.padding(
                                horizontal = L2BDimens.spacingSm,
                                vertical = 6.dp,
                            ),
                        )
                    }
                }
            }
            ActiveBookingMapOverlay.Track -> {
                Surface(
                    onClick = onTrackClick,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(L2BDimens.spacingSm),
                    shape = RoundedCornerShape(L2BDimens.spacingSm),
                    color = L2BColors.White,
                    shadowElevation = 2.dp,
                ) {
                    Text(
                        text = "Track",
                        style = L2BTheme.typography.subTitle,
                        color = L2BColors.Neutral1,
                        modifier = Modifier.padding(
                            horizontal = L2BDimens.spacingMd,
                            vertical = 6.dp,
                        ),
                    )
                }
            }
            ActiveBookingMapOverlay.GetDirection -> {
                Surface(
                    onClick = onGetDirectionClick,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(L2BDimens.spacingSm),
                    shape = RoundedCornerShape(L2BDimens.spacingSm),
                    color = L2BColors.White,
                    shadowElevation = 2.dp,
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = L2BDimens.spacingSm, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = Icons.Default.NearMe,
                            contentDescription = null,
                            tint = L2BColors.Neutral1,
                            modifier = Modifier.size(L2BDimens.iconSizeSmall),
                        )
                        Text(
                            text = "Get Direction",
                            style = L2BTheme.typography.subTitle,
                            color = L2BColors.Neutral1,
                            modifier = Modifier.padding(start = 4.dp),
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun BookingPickupDropSection(
    pickup: String,
    drop: String,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        BookingAddressRow(
            label = "Pick - up from",
            address = pickup,
            dotColor = L2BColors.Danger1,
            showConnectorBelow = true,
        )
        BookingAddressRow(
            label = "Deliver to",
            address = drop,
            dotColor = L2BColors.Success1,
            showConnectorBelow = false,
            modifier = Modifier.padding(top = L2BDimens.spacingSm),
        )
    }
}

@Composable
fun BookingAddressRow(
    label: String,
    address: String,
    dotColor: Color,
    showConnectorBelow: Boolean,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.height(IntrinsicSize.Min),
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(top = 4.dp),
        ) {
            BookingRouteDot(color = dotColor)
            if (showConnectorBelow) {
                BookingDottedLine(
                    modifier = Modifier
                        .weight(1f)
                        .padding(vertical = 2.dp),
                )
            }
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = L2BDimens.spacingMd),
        ) {
            Text(
                text = label,
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral1,
            )
            Text(
                text = address,
                style = L2BTheme.typography.subHeading,
                color = L2BColors.Neutral3,
                modifier = Modifier.padding(top = 2.dp),
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
fun BookingOperatorRow(
    operatorName: String,
    operatorIsSelf: Boolean,
    showChangeOperator: Boolean,
    onChangeOperatorClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = buildString {
                append("Operator Assigned : ")
                append(operatorName)
                if (operatorIsSelf) {
                    append(" (you)")
                }
            },
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral1,
            modifier = Modifier.weight(1f),
        )
        if (showChangeOperator) {
            Text(
                text = "Change",
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Success1,
                modifier = Modifier
                    .padding(start = L2BDimens.spacingSm)
                    .clickable(onClick = onChangeOperatorClick),
            )
        }
    }
}

@Composable
private fun BookingLifecycleCompletedList(
    bookings: List<RentalUpcomingBookingListItem>,
    onBookingClick: (String) -> Unit,
    onMaterialDeliveryCompletedClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val materialDeliveries = bookings.filter { it.isMaterialDelivery }
    val equipmentBookings = bookings.filter { !it.isMaterialDelivery }

    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(bottom = L2BDimens.spacingXl),
    ) {
        if (materialDeliveries.isNotEmpty()) {
            items(
                count = materialDeliveries.size,
                key = { index -> materialDeliveries[index].id },
            ) { index ->
                val booking = materialDeliveries[index]
                MaterialDeliveryCompletedOrderCard(
                    booking = booking,
                    onClick = { onMaterialDeliveryCompletedClick(booking.id) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = L2BDimens.screenPadding)
                        .padding(
                            top = if (index == 0) L2BDimens.spacingMd else L2BDimens.spacingSm,
                            bottom = if (index == materialDeliveries.lastIndex) {
                                if (equipmentBookings.isEmpty()) 0.dp else L2BDimens.spacingMd
                            } else {
                                L2BDimens.spacingSm
                            },
                        ),
                )
            }
        }
        if (materialDeliveries.isNotEmpty() && equipmentBookings.isNotEmpty()) {
            item {
                HorizontalDivider(
                    thickness = L2BDimens.inputFieldBorder,
                    color = L2BColors.Neutral5,
                )
            }
        }
        items(
            count = equipmentBookings.size,
            key = { index -> equipmentBookings[index].id },
        ) { index ->
            val booking = equipmentBookings[index]
            BookingCompletedListRow(
                booking = booking,
                onClick = { onBookingClick(booking.id) },
            )
            if (index < equipmentBookings.lastIndex) {
                HorizontalDivider(
                    thickness = L2BDimens.inputFieldBorder,
                    color = L2BColors.Neutral5,
                )
            }
        }
    }
}

@Composable
private fun BookingCompletedListRow(
    booking: RentalUpcomingBookingListItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(
                horizontal = L2BDimens.screenPadding,
                vertical = BookingLifecycleLayout.completedRowPaddingVertical,
            ),
        verticalAlignment = Alignment.Top,
    ) {
        BookingMachineThumb(
            imageRes = booking.machineImageRes,
            modifier = Modifier.size(BookingLifecycleLayout.machineThumbSize),
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = L2BDimens.spacingMd),
        ) {
            Text(
                text = booking.title,
                style = BookingLifecycleLayout.productCardTitle,
                color = L2BColors.Neutral1,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = booking.dateRange,
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral3,
                modifier = Modifier.padding(top = 4.dp),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = booking.disputeLabel ?: booking.amountLabel,
                style = L2BTheme.typography.subTitle,
                color = if (booking.disputeLabel != null) {
                    L2BColors.Danger1
                } else {
                    L2BColors.Neutral2
                },
                modifier = Modifier.padding(top = 4.dp),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
fun BookingMachineThumbWithProgress(
    @DrawableRes imageRes: Int,
    progressFraction: Float,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center,
    ) {
        CircularProgressIndicator(
            progress = { progressFraction.coerceIn(0f, 1f) },
            modifier = Modifier.fillMaxSize(),
            color = L2BColors.Success1,
            trackColor = L2BColors.Neutral5,
            strokeWidth = 2.dp,
            strokeCap = StrokeCap.Round,
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(3.dp)
                .clip(CircleShape)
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
}

@Composable
fun BookingMachineThumb(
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
private fun BookingRouteDot(color: Color) {
    Box(
        modifier = Modifier
            .size(BookingLifecycleLayout.routeDotSize)
            .clip(CircleShape)
            .background(L2BColors.White)
            .border(1.5.dp, color, CircleShape),
    )
}

@Composable
private fun BookingDottedLine(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.width(2.dp)) {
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
