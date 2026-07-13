package com.l2b.showcase.screens.rental.presentation.screen.home.operator

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.l2b.showcase.R
import com.l2b.showcase.foundation.components.button.L2BAcceptDeclineRow
import com.l2b.showcase.foundation.theme.L2BColors
import com.l2b.showcase.screens.rental.presentation.screen.home.shared.BookingProductCardDivider
import com.l2b.showcase.screens.rental.presentation.screen.home.shared.BookingProductCardHeader
import com.l2b.showcase.screens.rental.presentation.screen.home.shared.BookingProductCardShell
import com.l2b.showcase.screens.rental.presentation.screen.home.shared.BookingRouteAddresses
import com.l2b.showcase.screens.rental.presentation.screen.home.shared.BookingSingleSiteLocationRow
import com.l2b.showcase.screens.rental.presentation.screen.home.shared.HomeBookingCardTypography
import com.l2b.showcase.screens.rental.presentation.state.RentalHomeBookingOrder
import com.l2b.showcase.screens.rental.presentation.state.RentalHomeUpcomingBooking

@Composable
internal fun OperatorIndependentUpcomingCard(
    booking: RentalHomeUpcomingBooking,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BookingProductCardShell(
        modifier = modifier.clickable(onClick = onClick),
    ) {
        BookingProductCardHeader(
            title = booking.title,
            machineImageRes = booking.machineImageRes ?: R.drawable.ic_upcoming_machine_bulldozer,
            belowTitle = {
                Text(
                    text = booking.dateRange,
                    style = HomeBookingCardTypography.cardSubtitle,
                    color = L2BColors.Neutral3,
                    modifier = Modifier.padding(top = 4.dp),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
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
internal fun OperatorBookingOrderCard(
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
            modifier = Modifier.padding(top = 12.dp),
        )
    }
}
