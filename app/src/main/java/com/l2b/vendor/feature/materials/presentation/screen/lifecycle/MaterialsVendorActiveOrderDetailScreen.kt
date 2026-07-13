package com.l2b.vendor.feature.materials.presentation.screen.lifecycle

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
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
import com.l2b.vendor.core.ui.details.L2BBillSummaryCard
import com.l2b.vendor.feature.materials.data.mock.MaterialsActiveOrderDetailMockData
import com.l2b.vendor.feature.materials.presentation.screen.home.MaterialsOrderBillSummarySection
import com.l2b.vendor.feature.materials.presentation.screen.home.MaterialsThumbnailStrip
import com.l2b.vendor.feature.materials.presentation.screen.shared.MaterialsOrderLocationRow
import com.l2b.vendor.feature.materials.presentation.state.MaterialsActiveOrderDeliveryStep
import com.l2b.vendor.feature.materials.presentation.state.MaterialsActiveOrderDetailUiState
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderLineItem
import com.l2b.vendor.feature.materials.presentation.viewmodel.MaterialsActiveOrderDetailViewModel
import com.l2b.vendor.feature.rental.presentation.screen.home.shared.BookingProductCardDivider

/** Active materials order detail — opened by tapping a card on the Active tab. */
@Composable
fun MaterialsVendorActiveOrderDetailScreen(
    onBackClick: () -> Unit,
    onHelpClick: () -> Unit = {},
    onCancelOrderConfirmed: (orderId: String, reason: String) -> Unit = { _, _ -> },
    onReadyForPickupClick: (orderId: String) -> Unit = {},
    onNavigateToSelectVehicle: (orderId: String) -> Unit = {},
    onNavigateToTrack: (orderId: String) -> Unit = {},
    modifier: Modifier = Modifier,
    viewModel: MaterialsActiveOrderDetailViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    MaterialsVendorActiveOrderDetailContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onHelpClick = onHelpClick,
        onCancelOrderConfirmed = { reason ->
            viewModel.onCancelOrderConfirmed(reason)
            onCancelOrderConfirmed(uiState.orderId, reason)
        },
        onReadyForPickupClick = { viewModel.onReadyForPickupClick() },
        onContactSupportClick = onHelpClick,
        onNavigateToTrack = { onNavigateToTrack(uiState.orderId) },
        onDispatchOrderClick = viewModel::onDispatchOrderClick,
        modifier = modifier,
    )

    if (uiState.showMarkDispatchedDialog) {
        MaterialsMarkOrderDispatchedDialog(
            state = MaterialsMarkOrderDispatchedDialogState.from(uiState),
            onDismiss = viewModel::onDismissMarkDispatchedDialog,
            onCaptureProofClick = viewModel::onDispatchProofCaptured,
            onConfirm = viewModel::onConfirmDispatched,
        )
    }

    if (uiState.showReadyForPickupDialog) {
        MaterialsMarkOrderReadyDialog(
            state = MaterialsReadyForPickupDialogState.from(uiState),
            onDismiss = viewModel::onDismissReadyForPickupDialog,
            onConfirm = {
                viewModel.onConfirmReadyForPickup { orderId ->
                    onNavigateToSelectVehicle(orderId)
                }
            },
        )
    }
}

@Composable
private fun MaterialsVendorActiveOrderDetailContent(
    uiState: MaterialsActiveOrderDetailUiState,
    onBackClick: () -> Unit,
    onHelpClick: () -> Unit,
    onCancelOrderConfirmed: (reason: String) -> Unit,
    onReadyForPickupClick: () -> Unit,
    onContactSupportClick: () -> Unit,
    onNavigateToTrack: () -> Unit = {},
    onDispatchOrderClick: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        topBar = {
            L2BOrderDetailTopBar(
                title = uiState.headerTitle,
                onBackClick = onBackClick,
                onHelpClick = onHelpClick,
            )
        },
        bottomBar = {
            if (!uiState.isCancelled) {
                MaterialsActiveOrderCancellationSection(
                    orderId = uiState.orderId,
                    windowStartedAtEpochMs = uiState.cancellationWindowStartedAtEpochMs,
                    onCancelConfirmed = onCancelOrderConfirmed,
                    onReadyForPickupClick = onReadyForPickupClick,
                    onContactSupportClick = onContactSupportClick,
                    deliveryRequestSent = uiState.isDeliveryRequestSent,
                    orderDispatched = uiState.isOrderDispatched,
                    onDispatchOrderClick = onDispatchOrderClick,
                )
            }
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
                    statusMessage = uiState.deliveryStatusMessage,
                    isTrackEnabled = uiState.isTrackEnabled,
                    onTrackClick = onNavigateToTrack,
                    modifier = Modifier.padding(top = L2BDimens.spacingSm),
                )
            }
            item {
                MaterialsActiveOrderDetailsCard(uiState = uiState)
            }
            item {
                if (uiState.isDeliveryRequestSent) {
                    L2BBillSummaryCard(
                        items = uiState.billSummary,
                        totalLabel = "Total Bill",
                        totalAmount = uiState.totalBill,
                        onDownloadInvoiceClick = { /* TODO: download invoice */ },
                    )
                } else {
                    L2BElevatedListCard {
                        MaterialsOrderBillSummarySection(
                            items = uiState.billSummary,
                            totalAmount = uiState.totalBill,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MaterialsActiveOrderDetailsCard(
    uiState: MaterialsActiveOrderDetailUiState,
    modifier: Modifier = Modifier,
) {
    var detailsExpanded by rememberSaveable(uiState.orderId) { mutableStateOf(false) }

    L2BElevatedListCard(modifier = modifier) {
        Text(
            text = uiState.customerSummary,
            style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
            color = L2BColors.Neutral1,
        )
        Text(
            text = uiState.amountLabel,
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral2,
            modifier = Modifier.padding(top = 4.dp),
        )
        MaterialsThumbnailStrip(
            thumbnailRes = uiState.thumbnailRes,
            overflowCount = uiState.overflowCount,
            useCircularThumbnails = true,
            showCircularThumbnailBorder = false,
            showCircularThumbnailShadow = true,
            modifier = Modifier.padding(top = L2BDimens.spacingSm),
        )
        HorizontalDivider(
            modifier = Modifier.padding(vertical = L2BDimens.spacingMd),
            color = L2BColors.Neutral6,
        )
        MaterialsOrderLocationRow(
            address = uiState.deliveryAddress,
            onGetDirectionClick = { /* TODO: maps intent */ },
        )
        Text(
            text = if (detailsExpanded) "View Less Details" else "View More Details",
            style = L2BTheme.typography.subTitle.copy(
                fontWeight = FontWeight.Normal,
                textDecoration = TextDecoration.Underline,
            ),
            color = L2BColors.Neutral2,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = L2BDimens.spacingMd)
                .clickable { detailsExpanded = !detailsExpanded },
        )
        if (detailsExpanded && uiState.lineItems.isNotEmpty()) {
            BookingProductCardDivider()
            MaterialsActiveOrderLineItemsSection(
                lineItems = uiState.lineItems,
                modifier = Modifier.padding(top = L2BDimens.spacingMd),
            )
        }
    }
}

@Composable
private fun MaterialsActiveOrderLineItemsSection(
    lineItems: List<MaterialsOrderLineItem>,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        lineItems.forEach { item ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top,
            ) {
                Text(
                    text = item.name,
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Neutral1,
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 12.dp),
                )
                Text(
                    text = item.quantityLabel,
                    style = L2BTheme.typography.subHeading,
                    color = L2BColors.Neutral3,
                    textAlign = TextAlign.End,
                )
            }
        }
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun MaterialsVendorActiveOrderDetailPreview() {
    AppTheme {
        MaterialsVendorActiveOrderDetailContent(
            uiState = MaterialsActiveOrderDetailMockData.detail("act-1").copy(
                isDeliveryRequestSent = true,
                currentDeliveryStep = MaterialsActiveOrderDeliveryStep.Ready,
            ),
            onBackClick = {},
            onHelpClick = {},
            onCancelOrderConfirmed = {},
            onReadyForPickupClick = {},
            onContactSupportClick = {},
        )
    }
}
