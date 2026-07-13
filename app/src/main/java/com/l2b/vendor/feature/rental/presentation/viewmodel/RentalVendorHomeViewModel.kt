package com.l2b.vendor.feature.rental.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.l2b.vendor.app.R
import com.l2b.vendor.feature.onboarding.data.session.RentalVendorOnboardingSession
import com.l2b.vendor.feature.rental.presentation.state.RentalHomeBookingOrder
import com.l2b.vendor.feature.rental.presentation.state.RentalHomeFleetItem
import com.l2b.vendor.feature.rental.presentation.state.RentalHomeKpiCard
import com.l2b.vendor.feature.rental.presentation.state.RentalHomeMaterialDelivery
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
class RentalVendorHomeViewModel @Inject constructor(
    private val rentalVendorOnboardingSession: RentalVendorOnboardingSession,
) : ViewModel() {

    private val _uiState = MutableStateFlow(buildMockState())
    val uiState: StateFlow<RentalVendorHomeUiState> = _uiState.asStateFlow()

    fun onBottomNavSelected(index: Int) {
        _uiState.update { it.copy(selectedBottomNavIndex = index) }
    }

    fun onPeriodFilterSelected(filter: RentalHomePeriodFilter) {
        _uiState.update { it.copy(periodFilter = filter) }
    }

    private fun buildMockState(): RentalVendorHomeUiState {
        val isRentalCompany = rentalVendorOnboardingSession.isRentalCompany ?: true
        return RentalVendorHomeUiState(
        greeting = "Good Morning!",
        vendorName = if (isRentalCompany) "Ramesh Reddy" else "Adesh Kumar",
        companyId = "10298",
        isRentalCompany = isRentalCompany,
        periodFilter = RentalHomePeriodFilter.Monthly,
        notificationCount = 6,
        currentEarning = "₹ 6,00,000",
        kpiCards = listOf(
            RentalHomeKpiCard(
                label = "Active Fleet",
                value = "10 / 20",
                actionLabel = "See all",
                fleetItems = listOf(
                    RentalHomeFleetItem(R.drawable.ic_fleet_machine_excavator, progress = 0.85f),
                    RentalHomeFleetItem(R.drawable.ic_fleet_machine_loader, progress = 1f),
                    RentalHomeFleetItem(R.drawable.ic_fleet_machine_backhoe, progress = 0.25f),
                ),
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
        materialDeliveries = materialDeliveryMockItems(),
        upcomingBookings = listOf(
            RentalHomeUpcomingBooking(
                id = "1",
                title = "BullDozer · Dozer · Small",
                dateRange = "10 Jan - 13 Jan 2025 (3 days)",
                location = "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094 TS IND",
                machineImageRes = R.drawable.ic_upcoming_machine_bulldozer,
            ),
            RentalHomeUpcomingBooking(
                id = "2",
                title = "Excavator · 10 Tonnes · 14-16 ft",
                dateRange = "15 Jan - 18 Jan 2025 (3 days)",
                location = "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094 TS IND",
                dropAddress = "9th Cross Road MG Road Bengaluru 560001 KA IND",
                machineImageRes = R.drawable.ic_fleet_machine_excavator,
            ),
            RentalHomeUpcomingBooking(
                id = "3",
                title = "Tipper · 6 wheel",
                dateRange = "20 Jan - 22 Jan 2025 (2 days)",
                location = "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094 TS IND",
                dropAddress = "9th Cross Road MG Road Bengaluru 560001 KA IND",
                machineImageRes = R.drawable.ic_fleet_machine_loader,
            ),
            RentalHomeUpcomingBooking(
                id = "4",
                title = "Wheel Loader · Medium",
                dateRange = "25 Jan - 28 Jan 2025 (3 days)",
                location = "Sector 62 Noida Gautam Buddha Nagar 201309 UP IND",
                machineImageRes = R.drawable.ic_fleet_machine_loader,
            ),
            RentalHomeUpcomingBooking(
                id = "5",
                title = "Backhoe · Standard",
                dateRange = "1 Feb - 4 Feb 2025 (3 days)",
                location = "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094 TS IND",
                dropAddress = "9th Cross Road MG, Secunderabad 500094, TS IND",
                machineImageRes = R.drawable.ic_fleet_machine_backhoe,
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
                machineImageRes = R.drawable.ic_fleet_machine_loader,
            ),
            RentalHomeBookingOrder(
                id = "2",
                title = "Excavator · 10 Tonnes · 14-16 ft",
                dateRange = "14 Jan - 17 Jan 2025 (3 days)",
                amountLabel = "Amount · Cash Mode ₹35,500",
                pickupAddress = "Plot 22 HITEC City Madhapur Hyderabad 500081 TS IND",
                dropAddress = "Sector 62 Noida Gautam Buddha Nagar 201309 UP IND",
                machineImageRes = R.drawable.ic_fleet_machine_excavator,
            ),
            RentalHomeBookingOrder(
                id = "3",
                title = "Backhoe · Standard",
                dateRange = "18 Jan - 20 Jan 2025 (2 days)",
                amountLabel = "Amount · Online Mode ₹18,750",
                pickupAddress = "DLF Cyber City Phase 2 Gurugram 122002 HR IND",
                dropAddress = "NH-48 Manesar Industrial Area Gurugram 122051 HR IND",
                machineImageRes = R.drawable.ic_fleet_machine_backhoe,
            ),
            RentalHomeBookingOrder(
                id = "4",
                title = "Loader · 2 Tonnes",
                dateRange = "22 Jan - 25 Jan 2025 (3 days)",
                amountLabel = "Amount · Online Mode ₹24,000",
                pickupAddress = "Whitefield Main Road Bengaluru 560066 KA IND",
                dropAddress = "Electronic City Phase 1 Bengaluru 560100 KA IND",
                machineImageRes = R.drawable.ic_fleet_machine_loader,
            ),
            RentalHomeBookingOrder(
                id = "5",
                title = "Excavator · 20 Tonnes",
                dateRange = "28 Jan - 1 Feb 2025 (4 days)",
                amountLabel = "Amount · Cash Mode ₹52,000",
                pickupAddress = "Gachibowli Financial District Hyderabad 500032 TS IND",
                dropAddress = "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094 TS IND",
                machineImageRes = R.drawable.ic_fleet_machine_excavator,
            ),
        ),
        selectedBottomNavIndex = 1,
        )
    }

    /** Material Delivery cards are shown for company and individual rental vendors. */
    private fun materialDeliveryMockItems(): List<RentalHomeMaterialDelivery> = listOf(
        RentalHomeMaterialDelivery(
            id = "md-1",
            title = "14 Ft Truck · 10 Items",
            dateTimeLabel = "12 Aug 2026 · 10:30 AM",
            pickupAddress = "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094 TS IND",
            dropAddress = "9th Cross Road MG Road Bengaluru 560001 KA IND",
        ),
        RentalHomeMaterialDelivery(
            id = "md-2",
            title = "Tata Ace · 6 Items",
            dateTimeLabel = "14 Aug 2026 · 2:00 PM",
            pickupAddress = "Plot 22 HITEC City Madhapur Hyderabad 500081 TS IND",
            dropAddress = "Whitefield Main Road Bengaluru 560066 KA IND",
        ),
        RentalHomeMaterialDelivery(
            id = "md-3",
            title = "17 Ft Truck · 18 Items",
            dateTimeLabel = "16 Aug 2026 · 9:15 AM",
            pickupAddress = "DLF Cyber City Phase 2 Gurugram 122002 HR IND",
            dropAddress = "Sector 62 Noida Gautam Buddha Nagar 201309 UP IND",
        ),
    )
}
