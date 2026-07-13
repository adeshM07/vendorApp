package com.l2b.vendor.feature.rental.presentation.screen.home

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.feature.rental.presentation.screen.home.shared.BookingProductCardDivider
import com.l2b.vendor.feature.rental.presentation.screen.home.shared.BookingProductCardShell
import com.l2b.vendor.feature.rental.presentation.screen.home.shared.BookingRouteAddresses
import com.l2b.vendor.feature.rental.presentation.screen.home.shared.HomeBookingCardTypography
import com.l2b.vendor.feature.rental.presentation.state.RentalHomeMaterialDelivery

@Composable
fun RentalMaterialDeliveryCard(
    delivery: RentalHomeMaterialDelivery,
    modifier: Modifier = Modifier,
) {
    BookingProductCardShell(modifier = modifier) {
        Text(
            text = delivery.title,
            style = HomeBookingCardTypography.cardTitle,
            color = L2BColors.Neutral1,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )
        RentalScheduledDeliveryLabel(
            modifier = Modifier.padding(top = 4.dp),
        )
        Text(
            text = delivery.dateTimeLabel,
            style = HomeBookingCardTypography.cardSubtitle,
            color = L2BColors.Neutral3,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        BookingProductCardDivider()
        BookingRouteAddresses(
            pickup = delivery.pickupAddress,
            drop = delivery.dropAddress,
        )
    }
}

@Composable
private fun RentalScheduledDeliveryLabel(
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = Icons.Outlined.Bolt,
            contentDescription = null,
            tint = L2BColors.Primary1,
            modifier = Modifier.size(14.dp),
        )
        Text(
            text = "Scheduled Delivery",
            style = HomeBookingCardTypography.cardAction.copy(fontWeight = FontWeight.Medium),
            color = L2BColors.Primary1,
            modifier = Modifier.padding(start = 4.dp),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Preview(showBackground = true, widthDp = 320)
@Composable
private fun RentalMaterialDeliveryCardPreview() {
    AppTheme {
        RentalMaterialDeliveryCard(
            delivery = RentalHomeMaterialDelivery(
                id = "md-1",
                title = "14 Ft Truck · 10 Items",
                dateTimeLabel = "12 Aug 2026 · 10:30 AM",
                pickupAddress = "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094 TS IND",
                dropAddress = "9th Cross Road MG Road Bengaluru 560001 KA IND",
            ),
            modifier = Modifier.padding(16.dp),
        )
    }
}
