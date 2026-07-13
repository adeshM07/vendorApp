package com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.operator

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes
import com.l2b.vendor.core.designsystem.theme.L2BSemantic
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.ui.details.L2BDetailRow
import com.l2b.vendor.core.ui.details.L2BOdometerPhotosSection
import com.l2b.vendor.core.ui.details.L2BPhotoThumbnailRow
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.BookingAddressRow
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.BookingLifecycleCardShell
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.BookingLifecycleLayout
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.BookingListCardDivider
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.BookingListCardHeader
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.BookingMapPreview
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.BookingPickupDropSection
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.MaterialDeliveryActiveOrderCard
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.MaterialDeliveryUpcomingBookingCard
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.bookingCardFadeAnimation
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.bookingCardSizeAnimation
import com.l2b.vendor.feature.rental.presentation.state.RentalUpcomingBookingListItem
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.ui.unit.dp

@Composable
fun OperatorUpcomingBookingCard(
    booking: RentalUpcomingBookingListItem,
    onStartTaskClick: () -> Unit,
    onGetDirectionClick: () -> Unit = {},
) {
    if (booking.isMaterialDelivery) {
        MaterialDeliveryUpcomingBookingCard(
            booking = booking,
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
        footerActions = {
            OperatorStartTaskButton(
                onClick = onStartTaskClick,
                modifier = Modifier.padding(top = L2BDimens.spacingMd),
            )
        },
    )
}

@Composable
fun OperatorActiveBookingCard(
    booking: RentalUpcomingBookingListItem,
    onPauseClick: () -> Unit,
    onResumeClick: () -> Unit,
    onEndTaskClick: () -> Unit,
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
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(BookingLifecycleLayout.cardPadding),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 44.dp),
                ) {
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
                OperatorPauseResumeControl(
                    isPaused = booking.isTaskPaused,
                    onPauseClick = onPauseClick,
                    onResumeClick = onResumeClick,
                    modifier = Modifier.align(Alignment.TopEnd),
                )
            }
            Column(
                modifier = Modifier.padding(
                    start = BookingLifecycleLayout.cardPadding,
                    end = BookingLifecycleLayout.cardPadding,
                    bottom = if (hasExpandedDetails && expanded) 0.dp else BookingLifecycleLayout.cardPadding,
                ),
            ) {
                BookingMapPreview(
                    overlay = booking.activeMapOverlay,
                    timeRemainingLabel = booking.timeRemainingLabel,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = L2BDimens.spacingSm),
                )
                if (expanded) {
                    BookingPickupDropSection(
                        pickup = booking.pickupAddress,
                        drop = booking.dropAddress,
                        modifier = Modifier.padding(top = L2BDimens.spacingMd),
                    )
                    OperatorEndTaskButton(
                        onClick = onEndTaskClick,
                        modifier = Modifier.padding(top = L2BDimens.spacingMd),
                    )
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
            } else if (expanded) {
                Column(
                    modifier = Modifier.padding(
                        start = BookingLifecycleLayout.cardPadding,
                        end = BookingLifecycleLayout.cardPadding,
                        bottom = BookingLifecycleLayout.cardPadding,
                    ),
                ) {
                    OperatorEndTaskButton(onClick = onEndTaskClick)
                }
            }
        }
    }
}

@Composable
private fun OperatorPauseResumeControl(
    isPaused: Boolean,
    onPauseClick: () -> Unit,
    onResumeClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val label = if (isPaused) "Resume" else "Pause"
    val icon = if (isPaused) Icons.Default.PlayArrow else Icons.Default.Pause
    val circleColor = if (isPaused) L2BColors.Success1 else L2BColors.Danger1
    val labelColor = circleColor

    Column(
        modifier = modifier.clickable(onClick = if (isPaused) onResumeClick else onPauseClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Surface(
            modifier = Modifier.size(26.dp),
            shape = CircleShape,
            color = circleColor,
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = L2BColors.White,
                    modifier = Modifier.size(16.dp),
                )
            }
        }
        Text(
            text = label,
            style = L2BTheme.typography.subTitle,
            color = labelColor,
            modifier = Modifier.padding(top = 4.dp),
        )
    }
}

@Composable
private fun OperatorStartTaskButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(L2BDimens.buttonHeightSmall),
        shape = L2BShapes.button,
        colors = ButtonDefaults.buttonColors(
            containerColor = L2BColors.Success4,
            contentColor = L2BSemantic.success,
        ),
    ) {
        Text(text = "Start Task", style = L2BTheme.typography.subTitle)
    }
}

@Composable
private fun OperatorEndTaskButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(L2BDimens.buttonHeightSmall),
        shape = L2BShapes.button,
        colors = ButtonDefaults.buttonColors(
            containerColor = L2BColors.Danger4,
            contentColor = L2BSemantic.danger,
        ),
    ) {
        Text(text = "End Task", style = L2BTheme.typography.subTitle)
    }
}
