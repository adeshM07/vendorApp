package com.l2b.vendor.feature.rental.presentation.screen.materialdelivery

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
import com.l2b.vendor.core.designsystem.theme.L2BShapes
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.ui.details.L2BDetailRow
import com.l2b.vendor.feature.materials.presentation.screen.lifecycle.MaterialsActiveOrderStatusCard
import com.l2b.vendor.feature.rental.data.mock.RentalMaterialDeliveryActiveOrderDetailMockData
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.BookingMapPreview
import com.l2b.vendor.feature.rental.presentation.screen.home.shared.BookingRouteAddresses
import com.l2b.vendor.feature.rental.presentation.state.RentalMaterialDeliveryActiveOrderDetailUiState
import com.l2b.vendor.feature.rental.presentation.state.RentalMaterialDeliveryFooterAction
import com.l2b.vendor.feature.rental.presentation.viewmodel.RentalMaterialDeliveryActiveOrderDetailViewModel

@Composable
fun RentalVendorMaterialDeliveryActiveOrderDetailScreen(
    onBackClick: () -> Unit,
    onHelpClick: () -> Unit = {},
    onDeliveryCompleted: () -> Unit = {},
    modifier: Modifier = Modifier,
    viewModel: RentalMaterialDeliveryActiveOrderDetailViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    RentalVendorMaterialDeliveryActiveOrderDetailContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onHelpClick = onHelpClick,
        onFooterActionClick = viewModel::onFooterActionClick,
        onContactSupportClick = onHelpClick,
        modifier = modifier,
    )

    if (uiState.showPickupOtpDialog) {
        RentalMaterialDeliveryPickupOtpDialog(
            otpDigits = uiState.pickupOtpDigits,
            onDigitChange = viewModel::onPickupOtpDigitChange,
            onConfirmPickupClick = viewModel::onConfirmPickupOtp,
            onDismiss = viewModel::onDismissPickupOtpDialog,
            confirmEnabled = uiState.isPickupOtpComplete,
            isLoading = uiState.isVerifyingPickupOtp,
            errorMessage = uiState.pickupOtpError,
        )
    }

    if (uiState.showCompleteDeliveryDialog) {
        RentalMaterialDeliveryCompleteDeliveryDialog(
            uiState = uiState,
            onDismiss = viewModel::onDismissCompleteDeliveryDialog,
            onCustomerOtpDigitChange = viewModel::onCustomerOtpDigitChange,
            onDeliveryPhotoClick = viewModel::onDeliveryPhotoClick,
            onCashCollectionModeSelected = viewModel::onCashCollectionModeSelected,
            onCashCollectedAmountChange = viewModel::onCashCollectedAmountChange,
            onCashNotCollectedReasonSelected = viewModel::onCashNotCollectedReasonSelected,
            onCashNotCollectedOtherNoteChange = viewModel::onCashNotCollectedOtherNoteChange,
            onCompleteOrderClick = { viewModel.onConfirmCompleteDelivery(onDeliveryCompleted) },
        )
    }
}

@Composable
private fun RentalVendorMaterialDeliveryActiveOrderDetailContent(
    uiState: RentalMaterialDeliveryActiveOrderDetailUiState,
    onBackClick: () -> Unit,
    onHelpClick: () -> Unit,
    onFooterActionClick: () -> Unit,
    onContactSupportClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        topBar = {
            L2BOrderDetailTopBar(
                title = "Active Order",
                onBackClick = onBackClick,
                onHelpClick = onHelpClick,
            )
        },
        bottomBar = {
            RentalMaterialDeliveryIndividualFooter(
                footerAction = uiState.footerAction,
                onFooterActionClick = onFooterActionClick,
                onContactSupportClick = onContactSupportClick,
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
                    currentStep = uiState.currentDeliveryStep,
                    statusMessage = uiState.vehicleDriverLabel,
                    modifier = Modifier.padding(top = L2BDimens.spacingSm),
                )
            }
            item {
                RentalMaterialDeliveryActiveOrderDetailsCard(uiState = uiState)
            }
        }
    }
}

@Composable
private fun RentalMaterialDeliveryActiveOrderDetailsCard(
    uiState: RentalMaterialDeliveryActiveOrderDetailUiState,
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

@Composable
private fun RentalMaterialDeliveryIndividualFooter(
    footerAction: RentalMaterialDeliveryFooterAction?,
    onFooterActionClick: () -> Unit,
    onContactSupportClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(L2BColors.White)
            .navigationBarsPadding()
            .padding(
                horizontal = L2BDimens.screenPadding,
                vertical = L2BDimens.spacingMd,
            ),
        verticalArrangement = Arrangement.spacedBy(L2BDimens.spacingMd),
    ) {
        footerAction?.let { action ->
            val buttonLabel = when (action) {
                RentalMaterialDeliveryFooterAction.PickupOrder -> "Pickup Order"
                RentalMaterialDeliveryFooterAction.CompleteOrder -> "Complete Order"
            }
            Surface(
                onClick = onFooterActionClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(L2BDimens.buttonHeight),
                shape = L2BShapes.button,
                color = L2BColors.White,
                border = androidx.compose.foundation.BorderStroke(
                    width = L2BDimens.inputFieldBorder,
                    color = L2BColors.Primary2,
                ),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = buttonLabel,
                        style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                        color = L2BColors.Neutral1,
                    )
                }
            }
        }
        RentalMaterialDeliverySupportNotice(onContactSupportClick = onContactSupportClick)
    }
}

@Composable
private fun RentalMaterialDeliverySupportNotice(
    onContactSupportClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onContactSupportClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(L2BDimens.spacingSm),
        color = L2BColors.Primary5,
    ) {
        Row(
            modifier = Modifier.padding(
                horizontal = L2BDimens.spacingMd,
                vertical = L2BDimens.spacingSm,
            ),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(20.dp)
                    .clip(CircleShape)
                    .background(L2BColors.Primary2),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "i",
                    style = L2BTheme.typography.subHeading.copy(fontWeight = FontWeight.Bold),
                    color = L2BColors.White,
                )
            }
            Text(
                text = "Cancellation is no longer available. Need help? Contact Support.",
                style = L2BTheme.typography.subHeading,
                color = L2BColors.Neutral2,
                modifier = Modifier.padding(start = L2BDimens.spacingSm),
            )
        }
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun RentalVendorMaterialDeliveryActiveOrderDetailPreview() {
    AppTheme {
        RentalVendorMaterialDeliveryActiveOrderDetailContent(
            uiState = RentalMaterialDeliveryActiveOrderDetailMockData.detail("md-act-1").copy(
                isIndividualVendor = true,
            ),
            onBackClick = {},
            onHelpClick = {},
            onFooterActionClick = {},
            onContactSupportClick = {},
        )
    }
}
