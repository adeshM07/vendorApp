package com.l2b.vendor.feature.rental.presentation.screen.upcoming

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.core.designsystem.theme.AppTheme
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
    modifier: Modifier = Modifier,
    viewModel: RentalVendorUpcomingBookingListViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    RentalVendorUpcomingBookingListContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onHelpClick = onHelpClick,
        onCompletedBookingClick = onCompletedBookingClick,
        onTabSelected = viewModel::onTabSelected,
        modifier = modifier,
    )
}

@Composable
private fun RentalVendorUpcomingBookingListContent(
    uiState: RentalVendorUpcomingBookingListUiState,
    onBackClick: () -> Unit,
    onHelpClick: () -> Unit,
    onCompletedBookingClick: (String) -> Unit,
    onTabSelected: (UpcomingBookingLifecycleTab) -> Unit = {},
    modifier: Modifier = Modifier,
) {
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
                onChangeOperatorClick = {},
                onViewLogsClick = onViewLogsClick,
            )
        },
        modifier = modifier,
    )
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
