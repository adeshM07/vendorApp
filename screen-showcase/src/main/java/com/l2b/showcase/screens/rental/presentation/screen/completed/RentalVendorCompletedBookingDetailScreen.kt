package com.l2b.showcase.screens.rental.presentation.screen.completed

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.l2b.showcase.foundation.components.card.L2BElevatedListCard
import com.l2b.showcase.foundation.components.navigation.L2BOrderDetailTopBar
import com.l2b.showcase.foundation.theme.AppTheme
import com.l2b.showcase.foundation.theme.L2BColors
import com.l2b.showcase.foundation.theme.L2BDimens
import com.l2b.showcase.foundation.theme.L2BTheme
import com.l2b.showcase.ui.details.L2BBillSummaryCard
import com.l2b.showcase.ui.details.L2BBookingLocationRow
import com.l2b.showcase.ui.details.L2BCustomerReviewBlock
import com.l2b.showcase.ui.details.L2BDetailRow
import com.l2b.showcase.ui.details.L2BOdometerPhotosSection
import com.l2b.showcase.ui.details.L2BPhotoThumbnailRow
import com.l2b.showcase.ui.sheet.OdometerLogsBottomSheet
import com.l2b.showcase.ui.sheet.OdometerLogSamples
import com.l2b.showcase.screens.rental.presentation.state.RentalCompletedBookingDetailForm

@Composable
fun RentalVendorCompletedBookingDetailScreen(
    onBackClick: () -> Unit = {},
    onHelpClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    RentalVendorCompletedBookingDetailContent(
        uiState = RentalCompletedBookingDetailForm(
                orderId = "#PMNMPB121212",
                machineTitle = "BullDozer · Dozer · Small",
                assignmentLine = "KA-01-MN-4489 | Samadhan",
                startedOn = "10 Jan, 1:58PM",
                endedOn = "13 Feb, 10:21AM",
                purpose = "Dozing",
                soilType = "Dry Soil",
                bookingForAddress = "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094, TS IND",
                odometerLogGroups = OdometerLogSamples.defaultLogGroups(),
                totalAmount = "₹20,000",
                rating = 3f,
                reviewText = "Good service and on-time delivery. Machine was in excellent condition.",
            ),
        onBackClick = onBackClick,
        onHelpClick = onHelpClick,
    )
}


@Composable
private fun RentalVendorCompletedBookingDetailContent(
    uiState: RentalCompletedBookingDetailForm,
    onBackClick: () -> Unit,
    onHelpClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var showOdometerLogs by rememberSaveable { mutableStateOf(false) }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        topBar = {
            L2BOrderDetailTopBar(
                title = "Order ${uiState.orderId}",
                subtitle = uiState.machineTitle,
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
                    text = "Booking Details",
                    style = L2BTheme.typography.title,
                    color = L2BColors.Neutral1,
                )
            }
            item {
                L2BElevatedListCard {
                    Text(
                        text = uiState.assignmentLine,
                        style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.Medium),
                        color = L2BColors.Neutral1,
                    )
                    L2BDetailRow(
                        label = "Started On",
                        value = uiState.startedOn,
                        modifier = Modifier.padding(top = L2BDimens.spacingMd),
                    )
                    L2BDetailRow(
                        label = "Ended On",
                        value = uiState.endedOn,
                        modifier = Modifier.padding(top = L2BDimens.spacingSm),
                    )
                    L2BDetailRow(
                        label = "What is the Purpose?",
                        value = uiState.purpose,
                        modifier = Modifier.padding(top = L2BDimens.spacingSm),
                    )
                    L2BDetailRow(
                        label = "Type of Soil",
                        value = uiState.soilType,
                        modifier = Modifier.padding(top = L2BDimens.spacingSm),
                    )
                    if (uiState.sitePhotoResIds.isNotEmpty()) {
                        L2BPhotoThumbnailRow(
                            label = "Site Photos",
                            photoResIds = uiState.sitePhotoResIds,
                            modifier = Modifier.padding(top = L2BDimens.spacingMd),
                        )
                    }
                }
            }
            item {
                L2BElevatedListCard {
                    L2BBookingLocationRow(address = uiState.bookingForAddress)
                }
            }
            item {
                L2BElevatedListCard {
                    L2BOdometerPhotosSection(
                        photoResIds = uiState.odometerPhotoResIds,
                        onViewLogsClick = { showOdometerLogs = true },
                    )
                }
            }
            item {
                L2BBillSummaryCard(
                    items = uiState.billItems,
                    totalLabel = "Total amount",
                    totalAmount = uiState.totalAmount,
                    onDownloadInvoiceClick = {},
                )
            }
            item {
                L2BElevatedListCard {
                    L2BCustomerReviewBlock(
                        rating = uiState.rating,
                        reviewText = uiState.reviewText,
                    )
                }
            }
        }
    }

    OdometerLogsBottomSheet(
        visible = showOdometerLogs,
        logGroups = uiState.odometerLogGroups,
        onDismiss = { showOdometerLogs = false },
        onDownloadLogsClick = { /* TODO: download logs */ },
    )
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun RentalVendorCompletedBookingDetailPreview() {
    AppTheme {
        RentalVendorCompletedBookingDetailContent(
            uiState = RentalCompletedBookingDetailForm(
                orderId = "#PMNMPB121212",
                machineTitle = "BullDozer · Dozer · Small",
                assignmentLine = "KA-01-MN-4489 | Samadhan",
                startedOn = "10 Jan, 1:58PM",
                endedOn = "13 Feb, 10:21AM",
                purpose = "Dozing",
                soilType = "Dry Soil",
                bookingForAddress = "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094, TS IND",
                odometerLogGroups = OdometerLogSamples.defaultLogGroups(),
                totalAmount = "₹20,000",
                rating = 3f,
                reviewText = "Good service and on-time delivery. Machine was in excellent condition.",
            ),
            onBackClick = {},
            onHelpClick = {},
        )
    }
}
