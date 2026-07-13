package com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.vendor

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.ui.details.L2BBookingLocationRow
import com.l2b.vendor.core.ui.details.L2BDetailRow
import com.l2b.vendor.core.ui.details.L2BOdometerPhotosSection
import com.l2b.vendor.core.ui.details.L2BPhotoThumbnailRow
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.BookingAddressRow
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.BookingLifecycleCardShell
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.BookingListCardDivider
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.BookingListCardHeader
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.BookingMapPreview
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.BookingOperatorRow
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.BookingPickupDropSection
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.MaterialDeliveryActiveOrderCard
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.MaterialDeliveryUpcomingBookingCard
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.bookingCardFadeAnimation
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.bookingCardSizeAnimation
import com.l2b.vendor.feature.rental.presentation.state.RentalUpcomingBookingListItem
import com.l2b.vendor.core.designsystem.theme.L2BColors
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.clickable
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Text
import androidx.compose.ui.text.style.TextAlign
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.BookingLifecycleLayout

@Composable
fun VendorUpcomingBookingCard(
    booking: RentalUpcomingBookingListItem,
    onChangeOperatorClick: () -> Unit = {},
    onGetDirectionClick: () -> Unit = {},
) {
    if (booking.isMaterialDelivery) {
        MaterialDeliveryUpcomingBookingCard(
            booking = booking,
            onChangeOperatorClick = onChangeOperatorClick,
            onGetDirectionClick = onGetDirectionClick,
        )
        return
    }

    var expanded by rememberSaveable(booking.id) {
        mutableStateOf(booking.initiallyExpanded)
    }

    BookingLifecycleCardShell(
        expanded = expanded,
        onToggleExpanded = { expanded = !expanded },
        header = { BookingListCardHeader(booking = booking) },
        expandedContent = {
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
        },
    )
}

@Composable
fun VendorActiveBookingCard(
    booking: RentalUpcomingBookingListItem,
    onChangeOperatorClick: () -> Unit,
    onViewLogsClick: () -> Unit,
    onMaterialDeliveryClick: () -> Unit = {},
) {
    if (booking.isMaterialDelivery) {
        MaterialDeliveryActiveOrderCard(
            booking = booking,
            onClick = onMaterialDeliveryClick,
        )
        return
    }

    var expanded by rememberSaveable(booking.id) {
        mutableStateOf(booking.initiallyExpanded)
    }
    val hasExpandedDetails = booking.purpose != null ||
        booking.soilType != null ||
        booking.sitePhotoResIds.isNotEmpty() ||
        booking.odometerPhotoResIds.isNotEmpty()

    VendorActiveBookingCardContent(
        booking = booking,
        expanded = expanded,
        hasExpandedDetails = hasExpandedDetails,
        onToggleExpanded = { expanded = !expanded },
        onChangeOperatorClick = onChangeOperatorClick,
        onViewLogsClick = onViewLogsClick,
    )
}

@Composable
private fun VendorActiveBookingCardContent(
    booking: RentalUpcomingBookingListItem,
    expanded: Boolean,
    hasExpandedDetails: Boolean,
    onToggleExpanded: () -> Unit,
    onChangeOperatorClick: () -> Unit,
    onViewLogsClick: () -> Unit,
) {
    val cardShape = androidx.compose.foundation.shape.RoundedCornerShape(L2BDimens.spacingMd)

    androidx.compose.material3.Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = cardShape,
        color = L2BColors.White,
        shadowElevation = 0.dp,
        border = androidx.compose.foundation.BorderStroke(L2BDimens.inputFieldBorder, L2BColors.Neutral5),
    ) {
        Column(
            modifier = Modifier.animateContentSize(animationSpec = bookingCardSizeAnimation),
        ) {
            Column(modifier = Modifier.padding(BookingLifecycleLayout.cardPadding)) {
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
                    start = BookingLifecycleLayout.cardPadding,
                    end = BookingLifecycleLayout.cardPadding,
                    bottom = if (hasExpandedDetails) 0.dp else BookingLifecycleLayout.cardPadding,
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
                            horizontal = BookingLifecycleLayout.cardPadding,
                            vertical = L2BDimens.spacingMd,
                        )
                        .clickable(onClick = onToggleExpanded),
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
                            start = BookingLifecycleLayout.cardPadding,
                            end = BookingLifecycleLayout.cardPadding,
                            bottom = BookingLifecycleLayout.cardPadding,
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
