package com.l2b.showcase.screens.rental.presentation.screen.home.operator

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.l2b.showcase.R
import com.l2b.showcase.foundation.theme.L2BColors
import com.l2b.showcase.screens.rental.presentation.screen.home.shared.BookingProductCardDivider
import com.l2b.showcase.screens.rental.presentation.screen.home.shared.BookingProductCardHeader
import com.l2b.showcase.screens.rental.presentation.screen.home.shared.BookingProductCardShell
import com.l2b.showcase.screens.rental.presentation.screen.home.shared.BookingQuickBookingLabel
import com.l2b.showcase.screens.rental.presentation.screen.home.shared.BookingRouteAddresses
import com.l2b.showcase.screens.rental.presentation.screen.home.shared.BookingSingleSiteLocationRow
import com.l2b.showcase.screens.rental.presentation.screen.home.shared.HomeBookingCardTypography
import com.l2b.showcase.screens.rental.presentation.state.OperatorUpcomingOrder

private object OperatorOrderCardLayout {
    val machineThumbSize = 56.dp
    val machineThumbImagePadding = 5.dp
}

@Composable
internal fun OperatorUpcomingOrderCard(
    order: OperatorUpcomingOrder,
    onViewMoreClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BookingProductCardShell(modifier = modifier.fillMaxWidth()) {
        BookingProductCardHeader(
            title = order.title,
            machineImageRes = order.machineImageRes ?: R.drawable.ic_upcoming_machine_bulldozer,
            machineThumbSize = OperatorOrderCardLayout.machineThumbSize,
            machineThumbImagePadding = OperatorOrderCardLayout.machineThumbImagePadding,
            belowTitle = {
                if (order.isQuickBooking) {
                    BookingQuickBookingLabel()
                }
                order.modelLine?.let { model ->
                    Text(
                        text = model,
                        style = HomeBookingCardTypography.cardSubtitle,
                        color = L2BColors.Neutral3,
                        modifier = Modifier.padding(top = 4.dp),
                        maxLines = 2,
                    )
                }
                order.dateRange?.let { dates ->
                    Text(
                        text = dates,
                        style = HomeBookingCardTypography.cardSubtitle,
                        color = L2BColors.Neutral3,
                        modifier = Modifier.padding(top = 4.dp),
                        maxLines = 2,
                    )
                }
            },
        )
        BookingProductCardDivider()
        if (order.dropAddress != null) {
            OperatorPickupDropSection(
                pickup = order.location,
                drop = order.dropAddress,
                estimateLabel = order.estimateLabel,
            )
        } else {
            BookingSingleSiteLocationRow(
                bookingForLabel = order.bookingForLabel,
                location = order.location,
                locationMaxLines = 1,
                trailing = {
                    order.estimateLabel?.let { estimate ->
                        Text(
                            text = estimate,
                            style = HomeBookingCardTypography.cardSubtitle,
                            color = L2BColors.Neutral3,
                            modifier = Modifier.padding(start = 8.dp),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                },
            )
        }
        order.amountLabel?.let { amount ->
            Text(
                text = amount,
                style = HomeBookingCardTypography.cardSubtitle,
                color = L2BColors.Neutral2,
                modifier = Modifier.padding(top = 4.dp),
                maxLines = 2,
            )
        }
        BookingProductCardDivider()
        Text(
            text = "View More Details",
            style = HomeBookingCardTypography.cardAction.copy(
                textDecoration = TextDecoration.Underline,
            ),
            color = L2BColors.Neutral2,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onViewMoreClick),
        )
    }
}

@Composable
private fun OperatorPickupDropSection(
    pickup: String,
    drop: String,
    estimateLabel: String?,
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        estimateLabel?.let { estimate ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
            ) {
                Text(
                    text = estimate,
                    style = HomeBookingCardTypography.cardSubtitle,
                    color = L2BColors.Neutral3,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
        BookingRouteAddresses(
            pickup = pickup,
            drop = drop,
            modifier = Modifier.padding(top = if (estimateLabel != null) 4.dp else 0.dp),
        )
    }
}
