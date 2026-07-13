package com.l2b.showcase.screens.rental.presentation.screen.upcoming

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.l2b.showcase.foundation.theme.AppTheme
import com.l2b.showcase.ui.sheet.SelectDriverOperatorBottomSheet
import com.l2b.showcase.screens.rental.presentation.screen.bookinglifecycle.shared.BookingLifecycleScaffold
import com.l2b.showcase.screens.rental.presentation.screen.bookinglifecycle.vendor.VendorActiveBookingCard
import com.l2b.showcase.screens.rental.presentation.screen.bookinglifecycle.vendor.VendorUpcomingBookingCard
import com.l2b.showcase.screens.rental.presentation.state.RentalVendorUpcomingBookingListForm
import com.l2b.showcase.screens.rental.presentation.state.UpcomingBookingLifecycleTab

@Composable
fun RentalVendorUpcomingBookingListScreen(
    onBackClick: () -> Unit = {},
    onHelpClick: () -> Unit = {},
    onCompletedBookingClick: (String) -> Unit = {},
    modifier: Modifier = Modifier
) {
    RentalVendorUpcomingBookingListContent(
        uiState = RentalVendorUpcomingBookingListForm(),
        onBackClick = onBackClick,
        onHelpClick = onHelpClick,
        onCompletedBookingClick = onCompletedBookingClick,
        onTabSelected = { _ -> },
        onChangeOperatorClick = { _ -> },
        onOperatorSheetDismiss = {},
        onOperatorSelected = { _ -> },
    )
}


@Composable
private fun RentalVendorUpcomingBookingListContent(
    uiState: RentalVendorUpcomingBookingListForm,
    onBackClick: () -> Unit,
    onHelpClick: () -> Unit,
    onCompletedBookingClick: (String) -> Unit,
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
            upcomingCard = { booking -> VendorUpcomingBookingCard(booking = booking) },
            activeCard = { booking, onViewLogsClick ->
                VendorActiveBookingCard(
                    booking = booking,
                    onChangeOperatorClick = { onChangeOperatorClick(booking.id) },
                    onViewLogsClick = onViewLogsClick,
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
            uiState = RentalVendorUpcomingBookingListForm(),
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
            uiState = RentalVendorUpcomingBookingListForm(
                selectedTab = UpcomingBookingLifecycleTab.Completed,
            ),
            onBackClick = {},
            onHelpClick = {},
            onCompletedBookingClick = {},
        )
    }
}
