package com.l2b.vendor.feature.rental.presentation.screen.deliveryrequest

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.NearMe
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.l2b.vendor.app.R
import com.l2b.vendor.core.designsystem.components.button.L2BAcceptDeclineRow
import com.l2b.vendor.core.designsystem.components.button.L2BIconButton
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.ui.components.navigation.L2BTopBarLayout
import com.l2b.vendor.core.ui.details.L2BDetailRow
import com.l2b.vendor.core.ui.dialog.DeclineBookingDialogHost
import com.l2b.vendor.feature.rental.data.mock.RentalDeliveryRequestMockData
import com.l2b.vendor.feature.rental.presentation.screen.home.shared.BookingRouteAddresses
import com.l2b.vendor.feature.rental.presentation.screen.home.shared.HomeBookingCardTypography
import com.l2b.vendor.feature.rental.presentation.state.RentalDeliveryRequest

private object DeliveryRequestLayout {
    val mapHeight = 140.dp
}

@Composable
fun RentalVendorDeliveryRequestScreen(
    requests: List<RentalDeliveryRequest>,
    onCloseClick: () -> Unit,
    onDeclineConfirmed: (requestId: String, reason: String) -> Unit = { _, _ -> },
    onAccept: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var decliningRequestId by remember { mutableStateOf<String?>(null) }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.Neutral7,
        topBar = {
            DeliveryRequestTopBar(onCloseClick = onCloseClick)
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(
                horizontal = L2BDimens.screenPadding,
                vertical = L2BDimens.spacingMd,
            ),
            verticalArrangement = Arrangement.spacedBy(L2BDimens.spacingMd),
        ) {
            items(requests, key = { it.id }) { request ->
                DeliveryRequestCard(
                    request = request,
                    onDecline = { decliningRequestId = request.id },
                    onAccept = { onAccept(request.id) },
                )
            }
        }
    }

    DeclineBookingDialogHost(
        requestId = decliningRequestId,
        onDismiss = { decliningRequestId = null },
        onDeclineConfirmed = { requestId, reason ->
            onDeclineConfirmed(requestId, reason)
            decliningRequestId = null
        },
    )
}

@Composable
private fun DeliveryRequestTopBar(
    onCloseClick: () -> Unit,
) {
    L2BTopBarLayout(containerColor = L2BColors.White) {
        L2BIconButton(
            icon = Icons.Default.Close,
            onClick = onCloseClick,
            contentDescription = "Close",
        )
        Text(
            text = "Delivery Request",
            style = L2BTheme.typography.title.copy(fontSize = 20.sp),
            color = L2BColors.Neutral1,
            textAlign = TextAlign.Center,
            modifier = Modifier.weight(1f),
        )
        Box(modifier = Modifier.size(L2BDimens.topBarBackIconSize))
    }
}

@Composable
private fun DeliveryRequestCard(
    request: RentalDeliveryRequest,
    onDecline: () -> Unit,
    onAccept: () -> Unit,
) {
    val cardShape = RoundedCornerShape(L2BDimens.spacingMd)

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = cardShape,
        color = L2BColors.White,
        shadowElevation = 2.dp,
    ) {
        Column(
            modifier = Modifier.padding(L2BDimens.spacingMd),
        ) {
            Text(
                text = request.title,
                style = HomeBookingCardTypography.cardTitle,
                color = L2BColors.Neutral1,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            DeliveryRequestScheduledLabel(
                label = request.scheduledLabel,
                modifier = Modifier.padding(top = 4.dp),
            )
            Text(
                text = request.dateTimeLabel,
                style = HomeBookingCardTypography.cardSubtitle,
                color = L2BColors.Neutral3,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            DeliveryRequestMapPreview(
                distanceLabel = request.distanceLabel,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = L2BDimens.spacingMd),
            )
            BookingRouteAddresses(
                pickup = request.pickupAddress,
                drop = request.dropAddress,
                modifier = Modifier.padding(top = L2BDimens.spacingMd),
            )
            HorizontalDivider(
                color = L2BColors.Neutral6,
                modifier = Modifier.padding(vertical = L2BDimens.spacingMd),
            )
            L2BDetailRow(
                label = "Selected Vehicle",
                value = request.selectedVehicleLabel,
            )
            L2BDetailRow(
                label = "Estimated Earnings",
                value = request.estimatedEarnings,
                modifier = Modifier.padding(top = L2BDimens.spacingSm),
            )
            L2BDetailRow(
                label = "Estimated Duration",
                value = request.estimatedDuration,
                modifier = Modifier.padding(top = L2BDimens.spacingSm),
            )
            L2BAcceptDeclineRow(
                onDecline = onDecline,
                onAccept = onAccept,
                modifier = Modifier.padding(top = L2BDimens.spacingMd),
            )
        }
    }
}

@Composable
private fun DeliveryRequestScheduledLabel(
    label: String,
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
            text = label,
            style = HomeBookingCardTypography.cardAction.copy(fontWeight = FontWeight.Medium),
            color = L2BColors.Primary1,
            modifier = Modifier.padding(start = 4.dp),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun DeliveryRequestMapPreview(
    distanceLabel: String,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .height(DeliveryRequestLayout.mapHeight)
            .clip(RoundedCornerShape(L2BDimens.spacingSm)),
    ) {
        Image(
            painter = painterResource(R.drawable.ic_booking_map_preview),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
        )
        Surface(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(L2BDimens.spacingSm),
            shape = RoundedCornerShape(L2BDimens.spacingSm),
            color = L2BColors.Success2,
        ) {
            Text(
                text = distanceLabel,
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Success1,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            )
        }
        Surface(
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

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun RentalVendorDeliveryRequestScreenPreview() {
    AppTheme {
        RentalVendorDeliveryRequestScreen(
            requests = RentalDeliveryRequestMockData.pendingRequests(),
            onCloseClick = {},
            onAccept = {},
        )
    }
}
