package com.l2b.vendor.feature.rental.presentation.screen.upcoming

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.ui.sheet.SelectDriverOperatorBottomSheet
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.BookingLifecycleScaffold
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.vendor.VendorActiveBookingCard
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.vendor.VendorUpcomingBookingCard
import com.l2b.vendor.feature.rental.presentation.state.RentalVendorUpcomingBookingListUiState
import com.l2b.vendor.feature.rental.presentation.state.UpcomingBookingLifecycleTab
import com.l2b.vendor.feature.rental.presentation.viewmodel.RentalVendorUpcomingBookingListViewModel

@Composable
fun RentalVendorUpcomingBookingListScreen(
    onBackClick: () -> Unit,
    onHelpClick: () -> Unit = {},
    onCompletedBookingClick: (String) -> Unit = {},
    onMaterialDeliveryActiveOrderClick: (String) -> Unit = {},
    onMaterialDeliveryCompletedOrderClick: (String) -> Unit = {},
    modifier: Modifier = Modifier,
    viewModel: RentalVendorUpcomingBookingListViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    RentalVendorUpcomingBookingListContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onHelpClick = onHelpClick,
        onCompletedBookingClick = onCompletedBookingClick,
        onMaterialDeliveryActiveOrderClick = onMaterialDeliveryActiveOrderClick,
        onMaterialDeliveryCompletedOrderClick = onMaterialDeliveryCompletedOrderClick,
        onTabSelected = viewModel::onTabSelected,
        onChangeOperatorClick = viewModel::onChangeOperatorClick,
        onOperatorSheetDismiss = viewModel::onOperatorSheetDismiss,
        onOperatorSelected = viewModel::onOperatorSelected,
        modifier = modifier,
    )
}

@Composable
private fun RentalVendorUpcomingBookingListContent(
    uiState: RentalVendorUpcomingBookingListUiState,
    onBackClick: () -> Unit,
    onHelpClick: () -> Unit,
    onCompletedBookingClick: (String) -> Unit,
    onMaterialDeliveryActiveOrderClick: (String) -> Unit = {},
    onMaterialDeliveryCompletedOrderClick: (String) -> Unit = {},
    onTabSelected: (UpcomingBookingLifecycleTab) -> Unit = {},
    onChangeOperatorClick: (String) -> Unit = {},
    onOperatorSheetDismiss: () -> Unit = {},
    onOperatorSelected: (String) -> Unit = {},
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier.fillMaxSize()) {
        BookingLifecycleScaffold(
            uiState = uiState,
            onBackClick = onBackClick,
            onHelpClick = onHelpClick,
            onTabSelected = onTabSelected,
            onCompletedBookingClick = onCompletedBookingClick,
            onMaterialDeliveryCompletedOrderClick = onMaterialDeliveryCompletedOrderClick,
            upcomingCard = { booking ->
                VendorUpcomingBookingCard(
                    booking = booking,
                    onChangeOperatorClick = { onChangeOperatorClick(booking.id) },
                )
            },
            activeCard = { booking, onViewLogsClick ->
                VendorActiveBookingCard(
                    booking = booking,
                    onChangeOperatorClick = { onChangeOperatorClick(booking.id) },
                    onViewLogsClick = onViewLogsClick,
                    onMaterialDeliveryClick = { onMaterialDeliveryActiveOrderClick(booking.id) },
                )
            },
        )
        SelectDriverOperatorBottomSheet(
            visible = uiState.operatorSelectionSheet != null,
            sheetState = uiState.operatorSelectionSheet,
            onDismiss = onOperatorSheetDismiss,
            onOperatorSelected = onOperatorSelected,
        )
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun RentalVendorUpcomingBookingListPreview() {
    AppTheme {
        RentalVendorUpcomingBookingListContent(
            uiState = RentalVendorUpcomingBookingListUiState(),
            onBackClick = {},
            onHelpClick = {},
            onCompletedBookingClick = {},
        )
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun RentalVendorCompletedBookingListPreview() {
    AppTheme {
        RentalVendorUpcomingBookingListContent(
            uiState = RentalVendorUpcomingBookingListUiState(
                selectedTab = UpcomingBookingLifecycleTab.Completed,
            ),
            onBackClick = {},
            onHelpClick = {},
            onCompletedBookingClick = {},
        )
    }
}
