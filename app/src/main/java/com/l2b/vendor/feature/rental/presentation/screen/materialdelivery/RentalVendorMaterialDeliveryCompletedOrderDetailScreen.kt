package com.l2b.vendor.feature.rental.presentation.screen.materialdelivery

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.core.designsystem.components.card.L2BElevatedListCard
import com.l2b.vendor.core.designsystem.components.navigation.L2BOrderDetailTopBar
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.ui.details.L2BDetailRow
import com.l2b.vendor.core.ui.details.L2BPhotoThumbnailRow
import com.l2b.vendor.feature.materials.presentation.screen.lifecycle.MaterialsActiveOrderStatusCard
import com.l2b.vendor.feature.materials.presentation.state.MaterialsActiveOrderDeliveryStep
import com.l2b.vendor.feature.rental.data.mock.RentalMaterialDeliveryCompletedOrderDetailMockData
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.BookingMapPreview
import com.l2b.vendor.feature.rental.presentation.screen.home.shared.BookingRouteAddresses
import com.l2b.vendor.feature.rental.presentation.state.RentalMaterialDeliveryCompletedOrderDetailUiState
import com.l2b.vendor.feature.rental.presentation.viewmodel.RentalMaterialDeliveryCompletedOrderDetailViewModel

@Composable
fun RentalVendorMaterialDeliveryCompletedOrderDetailScreen(
    onBackClick: () -> Unit,
    onHelpClick: () -> Unit = {},
    modifier: Modifier = Modifier,
    viewModel: RentalMaterialDeliveryCompletedOrderDetailViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    RentalVendorMaterialDeliveryCompletedOrderDetailContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onHelpClick = onHelpClick,
        modifier = modifier,
    )
}

@Composable
private fun RentalVendorMaterialDeliveryCompletedOrderDetailContent(
    uiState: RentalMaterialDeliveryCompletedOrderDetailUiState,
    onBackClick: () -> Unit,
    onHelpClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        topBar = {
            L2BOrderDetailTopBar(
                title = uiState.topBarTitle,
                onBackClick = onBackClick,
                onHelpClick = onHelpClick,
            )
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = L2BDimens.screenPadding),
            contentPadding = PaddingValues(vertical = L2BDimens.spacingMd),
            verticalArrangement = Arrangement.spacedBy(L2BDimens.spacingMd),
        ) {
            item {
                Text(
                    text = "Order Status",
                    style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                    color = L2BColors.Neutral1,
                )
                MaterialsActiveOrderStatusCard(
                    currentStep = MaterialsActiveOrderDeliveryStep.Delivered,
                    statusMessage = uiState.vehicleDriverLabel,
                    headerTitle = "Completed Order",
                    trailingStatusLabel = uiState.amountPendingLabel,
                    modifier = Modifier.padding(top = L2BDimens.spacingSm),
                )
            }
            item {
                RentalMaterialDeliveryCompletedOrderDetailsCard(uiState = uiState)
            }
            if (uiState.dispatchDeliveryPhotoResIds.isNotEmpty()) {
                item {
                    L2BElevatedListCard {
                        L2BPhotoThumbnailRow(
                            label = "Dispatch & Delivery photo",
                            photoResIds = uiState.dispatchDeliveryPhotoResIds,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun RentalMaterialDeliveryCompletedOrderDetailsCard(
    uiState: RentalMaterialDeliveryCompletedOrderDetailUiState,
    modifier: Modifier = Modifier,
) {
    L2BElevatedListCard(modifier = modifier) {
        Text(
            text = uiState.orderLabel,
            style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
            color = L2BColors.Neutral1,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )
        Text(
            text = uiState.customerDateLabel,
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral2,
            modifier = Modifier.padding(top = 4.dp),
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )
        BookingMapPreview(
            distanceLabel = uiState.distanceLabel,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = L2BDimens.spacingSm),
        )
        BookingRouteAddresses(
            pickup = uiState.pickupAddress,
            drop = uiState.dropAddress,
            modifier = Modifier.padding(top = L2BDimens.spacingMd),
        )
        HorizontalDivider(
            color = L2BColors.Neutral6,
            modifier = Modifier.padding(vertical = L2BDimens.spacingMd),
        )
        L2BDetailRow(
            label = "Selected Vehicle",
            value = uiState.selectedVehicleLabel,
        )
        L2BDetailRow(
            label = "Estimated Earnings",
            value = uiState.estimatedEarnings,
            modifier = Modifier.padding(top = L2BDimens.spacingSm),
        )
        L2BDetailRow(
            label = "Estimated Duration",
            value = uiState.estimatedDuration,
            modifier = Modifier.padding(top = L2BDimens.spacingSm),
        )
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun RentalVendorMaterialDeliveryCompletedOrderDetailPreview() {
    AppTheme {
        RentalVendorMaterialDeliveryCompletedOrderDetailContent(
            uiState = RentalMaterialDeliveryCompletedOrderDetailMockData.detail("md-comp-1"),
            onBackClick = {},
            onHelpClick = {},
        )
    }
}
