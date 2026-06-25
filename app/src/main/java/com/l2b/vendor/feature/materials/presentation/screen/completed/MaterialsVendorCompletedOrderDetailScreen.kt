package com.l2b.vendor.feature.materials.presentation.screen.completed

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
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
import com.l2b.vendor.core.ui.details.L2BCustomerReviewBlock
import com.l2b.vendor.feature.materials.data.mock.MaterialsCompletedOrderDetailMockData
import com.l2b.vendor.feature.materials.presentation.screen.shared.MaterialsDisputeStatusLabel
import com.l2b.vendor.feature.materials.presentation.screen.shared.MaterialsOrderLocationRow
import com.l2b.vendor.feature.materials.presentation.state.MaterialsCompletedOrderDetailUiState
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderLineItem
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderTicketConcern
import com.l2b.vendor.feature.materials.presentation.viewmodel.MaterialsCompletedOrderDetailViewModel

/** FR-MAT-014 — Materials Vendor Completed Order Detail. */
@Composable
fun MaterialsVendorCompletedOrderDetailScreen(
    onBackClick: () -> Unit,
    onHelpClick: () -> Unit = {},
    modifier: Modifier = Modifier,
    viewModel: MaterialsCompletedOrderDetailViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    MaterialsVendorCompletedOrderDetailContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onHelpClick = onHelpClick,
        modifier = modifier,
    )
}

@Composable
private fun MaterialsVendorCompletedOrderDetailContent(
    uiState: MaterialsCompletedOrderDetailUiState,
    onBackClick: () -> Unit,
    onHelpClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        topBar = {
            L2BOrderDetailTopBar(
                title = "Order ${uiState.orderId}",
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
            uiState.ticketConcern?.let { concern ->
                item {
                    MaterialsOrderTicketConcernCard(concern = concern)
                }
            }
            item {
                Text(
                    text = "Order Details",
                    style = L2BTheme.typography.title,
                    color = L2BColors.Neutral1,
                )
            }
            item {
                L2BElevatedListCard {
                    MaterialsOrderLineItemsBlock(lineItems = uiState.lineItems)
                }
            }
            item {
                L2BElevatedListCard {
                    MaterialsOrderLocationRow(
                        address = uiState.deliveryAddress,
                        onGetDirectionClick = { /* TODO: maps intent */ },
                    )
                }
            }
            item {
                L2BBillSummaryCard(
                    items = uiState.billItems,
                    totalLabel = "Total amount",
                    totalAmount = uiState.totalAmount,
                    onDownloadInvoiceClick = { /* TODO: download invoice */ },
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
}

@Composable
private fun MaterialsOrderTicketConcernCard(
    concern: MaterialsOrderTicketConcern,
    modifier: Modifier = Modifier,
) {
    L2BElevatedListCard(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top,
        ) {
            Text(
                text = "Ticket Concern :",
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral1,
                modifier = Modifier.weight(1f),
            )
            MaterialsDisputeStatusLabel()
        }
        Text(
            text = concern.category,
            style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.Medium),
            color = L2BColors.Neutral1,
            modifier = Modifier.padding(top = L2BDimens.spacingSm),
        )
        Text(
            text = concern.issueDescription,
            style = L2BTheme.typography.subHeading,
            color = L2BColors.Neutral3,
            modifier = Modifier.padding(top = L2BDimens.spacingSm),
        )
    }
}

@Composable
private fun MaterialsOrderLineItemsBlock(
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
private fun MaterialsVendorCompletedOrderDetailPreview() {
    AppTheme {
        MaterialsVendorCompletedOrderDetailContent(
            uiState = MaterialsCompletedOrderDetailMockData.detail("cmp-1"),
            onBackClick = {},
            onHelpClick = {},
        )
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun MaterialsVendorCompletedOrderDetailDisputedPreview() {
    AppTheme {
        MaterialsVendorCompletedOrderDetailContent(
            uiState = MaterialsCompletedOrderDetailMockData.detail("cmp-2"),
            onBackClick = {},
            onHelpClick = {},
        )
    }
}
