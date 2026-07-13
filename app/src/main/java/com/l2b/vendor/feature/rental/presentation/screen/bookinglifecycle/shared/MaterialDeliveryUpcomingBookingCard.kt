package com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.l2b.vendor.app.R
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.ui.details.L2BDetailRow
import com.l2b.vendor.feature.rental.presentation.screen.home.shared.BookingRouteAddresses
import com.l2b.vendor.feature.rental.presentation.state.RentalUpcomingBookingListItem
import com.l2b.vendor.feature.rental.presentation.state.UpcomingBookingLifecycleTab

@Composable
fun MaterialDeliveryUpcomingBookingCard(
    booking: RentalUpcomingBookingListItem,
    onChangeOperatorClick: () -> Unit = {},
    onGetDirectionClick: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val cardShape = RoundedCornerShape(L2BDimens.spacingMd)

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = cardShape,
        color = L2BColors.White,
        border = BorderStroke(L2BDimens.inputFieldBorder, L2BColors.Neutral5),
    ) {
        Column(modifier = Modifier.padding(BookingLifecycleLayout.cardPadding)) {
            Text(
                text = booking.title,
                style = BookingLifecycleLayout.productCardTitle,
                color = L2BColors.Neutral1,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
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
                    text = booking.bookingTypeLabel ?: "Scheduled Delivery",
                    style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.Medium),
                    color = L2BColors.Primary1,
                    modifier = Modifier.padding(start = 4.dp),
                )
            }
            Text(
                text = booking.dateRange,
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral3,
                modifier = Modifier.padding(top = 4.dp),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            BookingMapPreview(
                distanceLabel = booking.mapDistanceLabel,
                onGetDirectionClick = onGetDirectionClick,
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
            BookingRouteAddresses(
                pickup = booking.pickupAddress,
                drop = booking.dropAddress,
                modifier = Modifier.padding(top = L2BDimens.spacingMd),
            )
            BookingListCardDivider()
            booking.selectedVehicleLabel?.let { vehicle ->
                L2BDetailRow(label = "Selected Vehicle", value = vehicle)
            }
            booking.estimatedEarningsLabel?.let { earnings ->
                L2BDetailRow(
                    label = "Estimated Earnings",
                    value = earnings,
                    modifier = Modifier.padding(top = L2BDimens.spacingSm),
                )
            }
            booking.estimatedDurationLabel?.let { duration ->
                L2BDetailRow(
                    label = "Estimated Duration",
                    value = duration,
                    modifier = Modifier.padding(top = L2BDimens.spacingSm),
                )
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun MaterialDeliveryUpcomingBookingCardPreview() {
    AppTheme {
        MaterialDeliveryUpcomingBookingCard(
            booking = RentalUpcomingBookingListItem(
                id = "md-up-1",
                title = "14 Ft Truck · 10 Items",
                dateRange = "12 Aug 2026 · 10:30 AM",
                amountLabel = "",
                pickupAddress = "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094, TS IND",
                dropAddress = "9th Cross Road MG Road Bengaluru 560001, KA IND",
                machineImageRes = R.drawable.ic_fleet_machine_loader,
                lifecycleTab = UpcomingBookingLifecycleTab.Upcoming,
                isMaterialDelivery = true,
                bookingTypeLabel = "Scheduled Delivery",
                operatorName = "Samadhan",
                showChangeOperator = true,
                mapDistanceLabel = "20 KM",
                selectedVehicleLabel = "14 Ft Truck",
                estimatedEarningsLabel = "₹20,000",
                estimatedDurationLabel = "1 hr 20 min",
            ),
            modifier = Modifier.padding(16.dp),
        )
    }
}
