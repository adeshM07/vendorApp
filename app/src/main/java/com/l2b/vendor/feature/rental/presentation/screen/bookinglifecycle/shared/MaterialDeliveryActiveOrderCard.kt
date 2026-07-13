package com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.l2b.vendor.app.R
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.feature.rental.presentation.state.RentalUpcomingBookingListItem
import com.l2b.vendor.feature.rental.presentation.state.UpcomingBookingLifecycleTab

@Composable
fun MaterialDeliveryActiveOrderCard(
    booking: RentalUpcomingBookingListItem,
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val cardShape = RoundedCornerShape(L2BDimens.spacingMd)

    Surface(
        onClick = onClick,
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
            if (booking.amountLabel.isNotBlank()) {
                Text(
                    text = booking.amountLabel,
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Neutral2,
                    modifier = Modifier.padding(top = 4.dp),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            BookingListCardDivider()
            val vehiclePlate = booking.vehiclePlateNumber
            val driverName = booking.operatorName
            if (!vehiclePlate.isNullOrBlank() && !driverName.isNullOrBlank()) {
                Text(
                    text = "$vehiclePlate | $driverName",
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Neutral2,
                    modifier = Modifier.padding(top = L2BDimens.spacingMd),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun MaterialDeliveryActiveOrderCardPreview() {
    AppTheme {
        MaterialDeliveryActiveOrderCard(
            booking = RentalUpcomingBookingListItem(
                id = "md-act-1",
                title = "#ORD-877543 · 11 items",
                dateRange = "",
                amountLabel = "Amount: Online Mode · ₹2,00,000 · 12 Aug 2026",
                pickupAddress = "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094, TS IND",
                dropAddress = "9th Cross Road MG Road Bengaluru 560001, KA IND",
                machineImageRes = R.drawable.ic_fleet_machine_loader,
                lifecycleTab = UpcomingBookingLifecycleTab.Active,
                isMaterialDelivery = true,
                vehiclePlateNumber = "KA24A3344",
                operatorName = "Suresh.K.N",
            ),
            modifier = Modifier.padding(16.dp),
        )
    }
}
