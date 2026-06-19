package com.l2b.vendor.feature.rental.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.rental.presentation.state.RentalHomeBookingOrder
import com.l2b.vendor.feature.rental.presentation.state.RentalHomeKpiCard
import com.l2b.vendor.feature.rental.presentation.state.RentalHomeUpcomingBooking
import com.l2b.vendor.feature.rental.presentation.state.RentalHomePeriodFilter
import com.l2b.vendor.feature.rental.presentation.state.RentalVendorHomeUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class RentalVendorHomeViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(buildMockState())
    val uiState: StateFlow<RentalVendorHomeUiState> = _uiState.asStateFlow()

    fun onBottomNavSelected(index: Int) {
        _uiState.update { it.copy(selectedBottomNavIndex = index) }
    }

    fun onPeriodFilterSelected(filter: RentalHomePeriodFilter) {
        _uiState.update { it.copy(periodFilter = filter) }
    }

    private fun buildMockState(): RentalVendorHomeUiState = RentalVendorHomeUiState(
        greeting = "Good Morning!",
        periodFilter = RentalHomePeriodFilter.Monthly,
        notificationCount = 6,
        currentEarning = "₹ 6,00,000",
        kpiCards = listOf(
            RentalHomeKpiCard(
                label = "Active Fleet",
                value = "10 / 20",
                actionLabel = "See all",
            ),
            RentalHomeKpiCard(
                label = "Total Completed Task",
                value = "12",
                trendLabel = "+14% Last Months",
                trendPositive = true,
            ),
            RentalHomeKpiCard(
                label = "Upcoming Booking",
                value = "10",
                trendLabel = "-8% Last Months",
                trendPositive = false,
            ),
            RentalHomeKpiCard(
                label = "Earning Projected",
                value = "₹ 1,00,000",
                trendLabel = "-8% Last Months",
                trendPositive = false,
            ),
        ),
        upcomingBookings = listOf(
            RentalHomeUpcomingBooking(
                id = "1",
                title = "BullDozer · Dozer · Small",
                dateRange = "10 Jan - 13 Jan 2025 (3 days)",
                location = "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094 TS IND",
            ),
        ),
        bookingOrders = listOf(
            RentalHomeBookingOrder(
                id = "1",
                title = "Tipper · 6 wheel",
                dateRange = "10 Jan - 13 Jan 2025 (3 days)",
                amountLabel = "Amount · Online Mode ₹20,000",
                pickupAddress = "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094 TS IND",
                dropAddress = "9th Cross Road MG Road Bengaluru 560001 KA IND",
            ),
        ),
        selectedBottomNavIndex = 1,
    )
}
