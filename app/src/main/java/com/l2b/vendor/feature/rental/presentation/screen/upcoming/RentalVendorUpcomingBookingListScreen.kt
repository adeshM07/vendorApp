package com.l2b.vendor.feature.rental.presentation.screen.upcoming

import androidx.annotation.DrawableRes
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
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowLeft
import androidx.compose.material.icons.filled.NearMe
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.app.R
import com.l2b.vendor.core.designsystem.components.button.L2BIconButton
import com.l2b.vendor.core.designsystem.components.button.L2BOutlinedButton
import com.l2b.vendor.core.designsystem.components.chip.L2BSegmentedChips
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.ui.details.L2BBookingLocationRow
import com.l2b.vendor.core.ui.details.L2BDetailRow
import com.l2b.vendor.core.ui.details.L2BOdometerPhotosSection
import com.l2b.vendor.core.ui.details.L2BPhotoThumbnailRow
import com.l2b.vendor.core.ui.sheet.OdometerLogsBottomSheet
import com.l2b.vendor.feature.rental.presentation.state.ActiveBookingMapOverlay
import com.l2b.vendor.feature.rental.presentation.state.RentalUpcomingBookingListItem
import com.l2b.vendor.feature.rental.presentation.state.RentalVendorUpcomingBookingListUiState
import com.l2b.vendor.feature.rental.presentation.state.UpcomingBookingLifecycleTab
import com.l2b.vendor.feature.rental.presentation.state.screenTitle
import com.l2b.vendor.feature.rental.presentation.viewmodel.RentalVendorUpcomingBookingListViewModel
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Canvas

private val bookingCardSizeAnimation = tween<IntSize>(
    durationMillis = 300,
    easing = FastOutSlowInEasing,
)

private val bookingCardFadeAnimation = tween<Float>(
    durationMillis = 300,
    easing = FastOutSlowInEasing,
)

private val lifecycleTabs = listOf(
    UpcomingBookingLifecycleTab.Completed,
    UpcomingBookingLifecycleTab.Active,
    UpcomingBookingLifecycleTab.Upcoming,
)

private object UpcomingListLayout {
    val machineThumbSize = 56.dp
    val mapHeight = 140.dp
    val sitePhotoSize = 56.dp
    val routeDotSize = 10.dp
    val cardPadding = 12.dp
    val completedRowPaddingVertical = 16.dp
    val productCardTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 18.sp,
    )
}

@Composable
fun RentalVendorUpcomingBookingListScreen(
    onBackClick: () -> Unit,
    onHelpClick: () -> Unit = {},
    onCompletedBookingClick: (String) -> Unit = {},
    modifier: Modifier = Modifier,
    viewModel: RentalVendorUpcomingBookingListViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    RentalVendorUpcomingBookingListContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onHelpClick = onHelpClick,
        onCompletedBookingClick = onCompletedBookingClick,
        onTabSelected = viewModel::onTabSelected,
        modifier = modifier,
    )
}

@Composable
private fun RentalVendorUpcomingBookingListContent(
    uiState: RentalVendorUpcomingBookingListUiState,
    onBackClick: () -> Unit,
    onHelpClick: () -> Unit,
    onCompletedBookingClick: (String) -> Unit,
    onTabSelected: (UpcomingBookingLifecycleTab) -> Unit = {},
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
            UpcomingBookingListTopBar(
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
            UpcomingBookingLifecycleTabs(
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
                    CompletedBookingList(
                        bookings = uiState.filteredBookings,
                        onBookingClick = onCompletedBookingClick,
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
                                    ActiveBookingListCard(
                                        booking = booking,
                                        onChangeOperatorClick = {},
                                        onViewLogsClick = {
                                            odometerLogsBookingId = booking.id
                                        },
                                    )
                                }
                                UpcomingBookingLifecycleTab.Upcoming -> {
                                    LifecycleBookingListCard(booking = booking)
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
private fun UpcomingBookingListTopBar(
    title: String,
    onBackClick: () -> Unit,
    onHelpClick: () -> Unit,
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = L2BColors.White,
    ) {
        Column(modifier = Modifier.statusBarsPadding()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(L2BDimens.topBarHeight)
                    .padding(horizontal = L2BDimens.spacingSm),
                verticalAlignment = Alignment.CenterVertically,
            ) {
            L2BIconButton(
                icon = Icons.AutoMirrored.Outlined.KeyboardArrowLeft,
                onClick = onBackClick,
                contentDescription = "Back",
            )
            Text(
                text = title,
                style = L2BTheme.typography.title.copy(fontSize = 20.sp),
                color = L2BColors.Neutral1,
                modifier = Modifier
                    .weight(1f)
                    .padding(start = L2BDimens.spacingXs),
            )
            L2BOutlinedButton(
                text = "Help",
                onClick = onHelpClick,
                modifier = Modifier.height(L2BDimens.buttonHeightSmall),
            )
            }
        }
    }
}

@Composable
private fun UpcomingBookingLifecycleTabs(
    selectedTab: UpcomingBookingLifecycleTab,
    onTabSelected: (UpcomingBookingLifecycleTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    val selectedIndex = lifecycleTabs.indexOf(selectedTab).coerceAtLeast(0)

    L2BSegmentedChips(
        labels = lifecycleTabs.map { it.name },
        selectedIndex = selectedIndex,
        onSelected = { index -> onTabSelected(lifecycleTabs[index]) },
        modifier = modifier,
    )
}

@Composable
private fun LifecycleBookingListCard(
    booking: RentalUpcomingBookingListItem,
) {
    var expanded by rememberSaveable(booking.id) {
        mutableStateOf(booking.initiallyExpanded)
    }
    val cardShape = RoundedCornerShape(L2BDimens.spacingMd)

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = cardShape,
        color = L2BColors.White,
        shadowElevation = 0.dp,
        border = androidx.compose.foundation.BorderStroke(L2BDimens.inputFieldBorder, L2BColors.Neutral5),
    ) {
        Column(
            modifier = Modifier.animateContentSize(animationSpec = bookingCardSizeAnimation),
        ) {
            Column(modifier = Modifier.padding(UpcomingListLayout.cardPadding)) {
                BookingListCardHeader(booking = booking)
            }
            AnimatedVisibility(
                visible = expanded,
                enter = expandVertically(animationSpec = bookingCardSizeAnimation) +
                    fadeIn(animationSpec = bookingCardFadeAnimation),
                exit = shrinkVertically(animationSpec = bookingCardSizeAnimation) +
                    fadeOut(animationSpec = bookingCardFadeAnimation),
            ) {
                Column(
                    modifier = Modifier.padding(
                        start = UpcomingListLayout.cardPadding,
                        end = UpcomingListLayout.cardPadding,
                        bottom = UpcomingListLayout.cardPadding,
                    ),
                ) {
                    BookingMapPreview(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = L2BDimens.spacingSm),
                    )
                    BookingPickupDropSection(
                        pickup = booking.pickupAddress,
                        drop = booking.dropAddress,
                        modifier = Modifier.padding(top = L2BDimens.spacingMd),
                    )
                    if (booking.purpose != null || booking.soilType != null || booking.sitePhotoResIds.isNotEmpty()) {
                        BookingListCardDivider()
                        booking.purpose?.let { purpose ->
                            L2BDetailRow(label = "What is the Purpose?", value = purpose)
                        }
                        booking.soilType?.let { soil ->
                            L2BDetailRow(
                                label = "Type of Soil",
                                value = soil,
                                modifier = Modifier.padding(top = L2BDimens.spacingSm),
                            )
                        }
                        if (booking.sitePhotoResIds.isNotEmpty()) {
                            L2BPhotoThumbnailRow(
                                label = "Site Photos",
                                photoResIds = booking.sitePhotoResIds,
                                modifier = Modifier.padding(top = L2BDimens.spacingMd),
                            )
                        }
                    }
                }
            }
            Text(
                text = if (expanded) "View Less Details" else "View More Details",
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral3,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = UpcomingListLayout.cardPadding,
                        vertical = L2BDimens.spacingMd,
                    )
                    .clickable { expanded = !expanded },
            )
        }
    }
}

@Composable
private fun ActiveBookingListCard(
    booking: RentalUpcomingBookingListItem,
    onChangeOperatorClick: () -> Unit,
    onViewLogsClick: () -> Unit,
) {
    var expanded by rememberSaveable(booking.id) {
        mutableStateOf(booking.initiallyExpanded)
    }
    val cardShape = RoundedCornerShape(L2BDimens.spacingMd)
    val hasExpandedDetails = booking.purpose != null ||
        booking.soilType != null ||
        booking.sitePhotoResIds.isNotEmpty() ||
        booking.odometerPhotoResIds.isNotEmpty()

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = cardShape,
        color = L2BColors.White,
        shadowElevation = 0.dp,
        border = androidx.compose.foundation.BorderStroke(L2BDimens.inputFieldBorder, L2BColors.Neutral5),
    ) {
        Column(
            modifier = Modifier.animateContentSize(animationSpec = bookingCardSizeAnimation),
        ) {
            Column(modifier = Modifier.padding(UpcomingListLayout.cardPadding)) {
                BookingListCardHeader(booking = booking)
                booking.extendedTimeNote?.let { note ->
                    Text(
                        text = note,
                        style = L2BTheme.typography.subTitle,
                        color = L2BColors.Neutral3,
                        modifier = Modifier.padding(top = L2BDimens.spacingXs),
                    )
                }
            }
            Column(
                modifier = Modifier.padding(
                    start = UpcomingListLayout.cardPadding,
                    end = UpcomingListLayout.cardPadding,
                    bottom = if (hasExpandedDetails) 0.dp else UpcomingListLayout.cardPadding,
                ),
            ) {
                BookingMapPreview(
                    overlay = booking.activeMapOverlay,
                    timeRemainingLabel = booking.timeRemainingLabel,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = L2BDimens.spacingSm),
                )
                booking.operatorName?.let { operator ->
                    BookingOperatorRow(
                        operatorName = operator,
                        operatorIsSelf = booking.operatorIsSelf,
                        showChangeOperator = booking.showChangeOperator,
                        onChangeOperatorClick = onChangeOperatorClick,
                        modifier = Modifier.padding(top = L2BDimens.spacingMd),
                    )
                }
                if (expanded) {
                    booking.bookingForAddress?.let { address ->
                        L2BBookingLocationRow(
                            address = address,
                            modifier = Modifier.padding(top = L2BDimens.spacingMd),
                        )
                    }
                } else {
                    BookingAddressRow(
                        label = "Pick - up from",
                        address = booking.pickupAddress,
                        dotColor = L2BColors.Danger1,
                        showConnectorBelow = false,
                        modifier = Modifier.padding(top = L2BDimens.spacingMd),
                    )
                }
            }
            if (hasExpandedDetails) {
                Text(
                    text = if (expanded) "View Less Details" else "View More Details",
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Neutral3,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = UpcomingListLayout.cardPadding,
                            vertical = L2BDimens.spacingMd,
                        )
                        .clickable { expanded = !expanded },
                )
                AnimatedVisibility(
                    visible = expanded,
                    enter = expandVertically(animationSpec = bookingCardSizeAnimation) +
                        fadeIn(animationSpec = bookingCardFadeAnimation),
                    exit = shrinkVertically(animationSpec = bookingCardSizeAnimation) +
                        fadeOut(animationSpec = bookingCardFadeAnimation),
                ) {
                    Column(
                        modifier = Modifier.padding(
                            start = UpcomingListLayout.cardPadding,
                            end = UpcomingListLayout.cardPadding,
                            bottom = UpcomingListLayout.cardPadding,
                        ),
                    ) {
                        if (booking.purpose != null || booking.soilType != null || booking.sitePhotoResIds.isNotEmpty()) {
                            BookingListCardDivider()
                            booking.purpose?.let { purpose ->
                                L2BDetailRow(label = "What is the Purpose?", value = purpose)
                            }
                            booking.soilType?.let { soil ->
                                L2BDetailRow(
                                    label = "Type of Soil",
                                    value = soil,
                                    modifier = Modifier.padding(top = L2BDimens.spacingSm),
                                )
                            }
                            if (booking.sitePhotoResIds.isNotEmpty()) {
                                L2BPhotoThumbnailRow(
                                    label = "Site Photos",
                                    photoResIds = booking.sitePhotoResIds,
                                    modifier = Modifier.padding(top = L2BDimens.spacingMd),
                                )
                            }
                        }
                        if (booking.odometerPhotoResIds.isNotEmpty()) {
                            L2BOdometerPhotosSection(
                                photoResIds = booking.odometerPhotoResIds,
                                onViewLogsClick = onViewLogsClick,
                                modifier = Modifier.padding(top = L2BDimens.spacingMd),
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CompletedBookingList(
    bookings: List<RentalUpcomingBookingListItem>,
    onBookingClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(bottom = L2BDimens.spacingXl),
    ) {
        items(
            count = bookings.size,
            key = { index -> bookings[index].id },
        ) { index ->
            val booking = bookings[index]
            CompletedBookingListRow(
                booking = booking,
                onClick = { onBookingClick(booking.id) },
            )
            if (index < bookings.lastIndex) {
                HorizontalDivider(
                    thickness = L2BDimens.inputFieldBorder,
                    color = L2BColors.Neutral5,
                )
            }
        }
    }
}

@Composable
private fun CompletedBookingListRow(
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
                vertical = UpcomingListLayout.completedRowPaddingVertical,
            ),
        verticalAlignment = Alignment.Top,
    ) {
        BookingMachineThumb(
            imageRes = booking.machineImageRes,
            modifier = Modifier.size(UpcomingListLayout.machineThumbSize),
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = L2BDimens.spacingMd),
        ) {
            Text(
                text = booking.title,
                style = UpcomingListLayout.productCardTitle,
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
private fun BookingListCardDivider() {
    HorizontalDivider(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = L2BDimens.spacingSm),
        thickness = L2BDimens.inputFieldBorder,
        color = L2BColors.Neutral5,
    )
}

@Composable
private fun BookingListCardHeader(booking: RentalUpcomingBookingListItem) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
    ) {
        if (booking.activeProgressFraction != null) {
            BookingMachineThumbWithProgress(
                imageRes = booking.machineImageRes,
                progressFraction = booking.activeProgressFraction,
                modifier = Modifier.size(UpcomingListLayout.machineThumbSize),
            )
        } else {
            BookingMachineThumb(
                imageRes = booking.machineImageRes,
                modifier = Modifier.size(UpcomingListLayout.machineThumbSize),
            )
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = L2BDimens.spacingMd),
        ) {
            Text(
                text = booking.title,
                style = UpcomingListLayout.productCardTitle,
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
private fun BookingMachineThumbWithProgress(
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
private fun BookingMachineThumb(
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
private fun BookingMapPreview(
    modifier: Modifier = Modifier,
    overlay: ActiveBookingMapOverlay = ActiveBookingMapOverlay.GetDirection,
    timeRemainingLabel: String? = null,
    onGetDirectionClick: () -> Unit = {},
    onTrackClick: () -> Unit = {},
) {
    Box(
        modifier = modifier
            .height(UpcomingListLayout.mapHeight)
            .clip(RoundedCornerShape(L2BDimens.spacingSm)),
    ) {
        Image(
            painter = painterResource(R.drawable.ic_booking_map_preview),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
        )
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
private fun BookingPickupDropSection(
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
private fun BookingAddressRow(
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
private fun BookingRouteDot(color: Color) {
    Box(
        modifier = Modifier
            .size(UpcomingListLayout.routeDotSize)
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

@Composable
private fun BookingOperatorRow(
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

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun RentalVendorUpcomingBookingListPreview() {
    AppTheme {
        RentalVendorUpcomingBookingListContent(
            uiState = RentalVendorUpcomingBookingListUiState(),
            onBackClick = {},
            onHelpClick = {},
            onCompletedBookingClick = {},
        )
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun RentalVendorCompletedBookingListPreview() {
    AppTheme {
        RentalVendorUpcomingBookingListContent(
            uiState = RentalVendorUpcomingBookingListUiState(
                selectedTab = UpcomingBookingLifecycleTab.Completed,
            ),
            onBackClick = {},
            onHelpClick = {},
            onCompletedBookingClick = {},
            onTabSelected = {},
        )
    }
}
