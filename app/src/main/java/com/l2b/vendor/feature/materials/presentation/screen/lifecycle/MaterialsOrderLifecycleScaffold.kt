package com.l2b.vendor.feature.materials.presentation.screen.lifecycle

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import com.l2b.vendor.feature.materials.presentation.screen.shared.MaterialsDisputeStatusLabel
import com.l2b.vendor.feature.materials.presentation.screen.shared.MaterialsOrderLocationRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.components.chip.L2BSegmentedChips
import com.l2b.vendor.core.designsystem.components.navigation.L2BTopBar
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.feature.materials.presentation.screen.home.MaterialsOrderBillSummarySection
import com.l2b.vendor.feature.materials.presentation.screen.home.MaterialsThumbnailStrip
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderLifecycleItem
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderLineItem
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderLifecycleTab
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderLifecycleUiState
import com.l2b.vendor.feature.materials.presentation.state.screenTitle
import com.l2b.vendor.feature.rental.presentation.screen.home.shared.BookingProductCardDivider
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.BookingLifecycleCardShell
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.BookingLifecycleLayout
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.BookingLifecycleTopBar
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.BookingListCardDivider

private val lifecycleTabLabels = listOf("Upcoming", "Active", "Completed")

private val lifecycleTabs = listOf(
    MaterialsOrderLifecycleTab.Upcoming,
    MaterialsOrderLifecycleTab.Active,
    MaterialsOrderLifecycleTab.Completed,
)

@Composable
fun MaterialsOrderLifecycleScaffold(
    uiState: MaterialsOrderLifecycleUiState,
    onBackClick: () -> Unit,
    onHelpClick: () -> Unit,
    onTabSelected: (MaterialsOrderLifecycleTab) -> Unit,
    onCompletedOrderClick: (String) -> Unit,
    onActiveOrderClick: (String) -> Unit = {},
    onEnterOtpClick: (String) -> Unit,
    onGetDirectionClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    showBackButton: Boolean = true,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        topBar = {
            if (showBackButton) {
                BookingLifecycleTopBar(
                    title = uiState.selectedTab.screenTitle(),
                    onBackClick = onBackClick,
                    onHelpClick = onHelpClick,
                )
            } else {
                L2BTopBar(
                    title = uiState.selectedTab.screenTitle(),
                    onHelpClick = onHelpClick,
                    containerColor = L2BColors.White,
                )
            }
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            val selectedIndex = lifecycleTabs.indexOf(uiState.selectedTab).coerceAtLeast(0)
            L2BSegmentedChips(
                labels = lifecycleTabLabels,
                selectedIndex = selectedIndex,
                onSelected = { index -> onTabSelected(lifecycleTabs[index]) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = L2BDimens.screenPadding,
                        vertical = L2BDimens.spacingMd,
                    ),
            )
            if (uiState.filteredOrders.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = "No orders in this tab",
                        style = L2BTheme.typography.subTitle,
                        color = L2BColors.Neutral3,
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = L2BDimens.screenPadding),
                    contentPadding = PaddingValues(bottom = L2BDimens.spacingXl),
                    verticalArrangement = Arrangement.spacedBy(L2BDimens.spacingMd),
                ) {
                    items(uiState.filteredOrders, key = { it.id }) { order ->
                        when (uiState.selectedTab) {
                            MaterialsOrderLifecycleTab.Upcoming -> {
                                MaterialsUpcomingOrderLifecycleCard(
                                    order = order,
                                    onEnterOtpClick = { onEnterOtpClick(order.id) },
                                    onGetDirectionClick = { onGetDirectionClick(order.id) },
                                )
                            }
                            MaterialsOrderLifecycleTab.Active -> {
                                MaterialsActiveOrderLifecycleCard(
                                    order = order,
                                    onClick = { onActiveOrderClick(order.id) },
                                )
                            }
                            MaterialsOrderLifecycleTab.Completed -> {
                                MaterialsCompletedOrderLifecycleCard(
                                    order = order,
                                    onClick = { onCompletedOrderClick(order.id) },
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MaterialsUpcomingOrderLifecycleCard(
    order: MaterialsOrderLifecycleItem,
    onEnterOtpClick: () -> Unit,
    onGetDirectionClick: () -> Unit,
) {
    var expanded by rememberSaveable(order.id) {
        mutableStateOf(order.initiallyExpanded)
    }

    BookingLifecycleCardShell(
        expanded = expanded,
        onToggleExpanded = { expanded = !expanded },
        header = {
            MaterialsOrderLifecycleCardHeader(
                order = order,
                onEnterOtpClick = onEnterOtpClick,
            )
            MaterialsOrderLifecycleThumbnailSection(order = order)
            BookingListCardDivider()
            MaterialsOrderLocationRow(
                address = order.deliveryAddress,
                onGetDirectionClick = onGetDirectionClick,
            )
            MaterialsEwayBillNote(
                modifier = Modifier.padding(top = L2BDimens.spacingSm),
            )
        },
        expandedContent = {
            MaterialsOrderExpandedDetailsSection(order = order)
        },
    )
}

@Composable
fun MaterialsActiveOrderLifecycleCard(
    order: MaterialsOrderLifecycleItem,
    onClick: () -> Unit,
) {
    val cardShape = RoundedCornerShape(L2BDimens.spacingMd)

    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = cardShape,
        color = L2BColors.White,
        border = BorderStroke(L2BDimens.inputFieldBorder, L2BColors.Neutral5),
    ) {
        Column(modifier = Modifier.padding(BookingLifecycleLayout.cardPadding)) {
            Text(
                text = order.statusLabel,
                style = BookingLifecycleLayout.productCardTitle,
                color = L2BColors.Neutral1,
                modifier = Modifier.fillMaxWidth(),
            )
            order.amountLabel?.let { amount ->
                Text(
                    text = amount,
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Neutral2,
                    modifier = Modifier.padding(top = 4.dp),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            MaterialsThumbnailStrip(
                thumbnailRes = order.thumbnailRes,
                overflowCount = order.overflowCount,
                useCircularThumbnails = true,
                showCircularThumbnailBorder = false,
                showCircularThumbnailShadow = true,
                modifier = Modifier.padding(top = L2BDimens.spacingSm),
            )
            if (order.showLiveTrackOrder) {
                Column(modifier = Modifier.padding(top = L2BDimens.spacingMd)) {
                    BookingListCardDivider()
                    Text(
                        text = "live Track order",
                        style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.Medium),
                        color = L2BColors.Success1,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = L2BDimens.spacingMd),
                    )
                }
            }
        }
    }
}

@Composable
private fun MaterialsOrderLifecycleCardHeader(
    order: MaterialsOrderLifecycleItem,
    onEnterOtpClick: () -> Unit,
    showPickupSchedule: Boolean = true,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top,
    ) {
        Text(
            text = order.statusLabel,
            style = BookingLifecycleLayout.productCardTitle,
            color = L2BColors.Neutral1,
            modifier = Modifier.weight(1f),
        )
        if (order.showEnterOtp) {
            Text(
                text = "Enter OTP",
                style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.Medium),
                color = L2BColors.Success1,
                modifier = Modifier
                    .padding(start = L2BDimens.spacingSm)
                    .clickable(onClick = onEnterOtpClick),
            )
        }
    }
    if (showPickupSchedule) {
        Text(
            text = order.pickupScheduledLabel,
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral3,
            modifier = Modifier.padding(top = 4.dp),
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun MaterialsOrderLifecycleThumbnailSection(
    order: MaterialsOrderLifecycleItem,
    modifier: Modifier = Modifier,
) {
    MaterialsThumbnailStrip(
        thumbnailRes = order.thumbnailRes,
        overflowCount = order.overflowCount,
        useCircularThumbnails = true,
        showCircularThumbnailBorder = false,
        showCircularThumbnailShadow = true,
        modifier = modifier.padding(top = L2BDimens.spacingSm),
    )
}

@Composable
private fun MaterialsEwayBillNote(modifier: Modifier = Modifier) {
    Text(
        text = "*Note - You must keep the E-way bill accessible at all times.",
        style = L2BTheme.typography.subHeading,
        color = L2BColors.Neutral3,
        modifier = modifier,
    )
}

@Composable
private fun MaterialsOrderExpandedDetailsSection(
    order: MaterialsOrderLifecycleItem,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        if (order.lineItems.isNotEmpty()) {
            MaterialsOrderLineItemsSection(
                lineItems = order.lineItems,
                modifier = Modifier.padding(top = L2BDimens.spacingSm),
            )
        }
        if (order.billSummary.isNotEmpty() && order.totalBill.isNotBlank()) {
            BookingProductCardDivider()
            MaterialsOrderBillSummarySection(
                items = order.billSummary,
                totalAmount = order.totalBill,
                modifier = Modifier.padding(top = L2BDimens.spacingMd),
            )
        }
    }
}

@Composable
private fun MaterialsOrderLineItemsSection(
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

@Composable
fun MaterialsCompletedOrderLifecycleCard(
    order: MaterialsOrderLifecycleItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val cardShape = RoundedCornerShape(L2BDimens.spacingMd)

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = cardShape,
        color = L2BColors.White,
        border = BorderStroke(L2BDimens.inputFieldBorder, L2BColors.Neutral5),
    ) {
        Column(modifier = Modifier.padding(BookingLifecycleLayout.cardPadding)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top,
            ) {
                Text(
                    text = order.statusLabel,
                    style = BookingLifecycleLayout.productCardTitle,
                    color = L2BColors.Neutral1,
                    modifier = Modifier.weight(1f),
                )
                if (order.disputeOpen) {
                    MaterialsDisputeStatusLabel(
                        modifier = Modifier.padding(start = L2BDimens.spacingSm),
                    )
                }
            }
            order.amountLabel?.let { amount ->
                Text(
                    text = amount,
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Neutral2,
                    modifier = Modifier.padding(top = 4.dp),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            MaterialsThumbnailStrip(
                thumbnailRes = order.thumbnailRes,
                overflowCount = order.overflowCount,
                useCircularThumbnails = true,
                showCircularThumbnailBorder = false,
                showCircularThumbnailShadow = true,
                modifier = Modifier.padding(top = L2BDimens.spacingSm),
            )
        }
    }
}
