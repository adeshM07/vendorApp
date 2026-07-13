package com.l2b.vendor.feature.rental.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.l2b.vendor.app.R
import com.l2b.vendor.feature.onboarding.data.session.OperatorOnboardingSession
import com.l2b.vendor.feature.onboarding.domain.model.OperatorAffiliationMode
import com.l2b.vendor.feature.rental.data.session.OperatorBookingIntakeEvent
import com.l2b.vendor.feature.rental.data.session.OperatorBookingIntakeSession
import com.l2b.vendor.feature.rental.presentation.state.OperatorHomeUiState
import com.l2b.vendor.feature.rental.presentation.state.OperatorUpcomingOrder
import com.l2b.vendor.feature.rental.presentation.state.RentalHomeBookingOrder
import com.l2b.vendor.feature.rental.presentation.state.RentalHomeKpiCard
import com.l2b.vendor.feature.rental.presentation.state.RentalHomeMaterialDelivery
import com.l2b.vendor.feature.rental.presentation.state.RentalHomePeriodFilter
import com.l2b.vendor.feature.rental.presentation.state.RentalHomeUpcomingBooking
import com.l2b.vendor.feature.rental.presentation.state.QuickBookingRequest
import com.l2b.vendor.feature.rental.presentation.state.toUpcomingBooking
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OperatorHomeViewModel @Inject constructor(
    private val operatorOnboardingSession: OperatorOnboardingSession,
    private val operatorBookingIntakeSession: OperatorBookingIntakeSession,
) : ViewModel() {

    private val _uiState = MutableStateFlow(buildMockState())
    val uiState: StateFlow<OperatorHomeUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            operatorBookingIntakeSession.events.collect { event ->
                when (event) {
                    is OperatorBookingIntakeEvent.QuickBookingAccepted ->
                        onQuickBookingAcceptedFromShell(event.request)
                    is OperatorBookingIntakeEvent.BookingOrderAccepted ->
                        onBookingOrderAccept(event.orderId)
                    is OperatorBookingIntakeEvent.BookingOrderDeclined ->
                        onBookingOrderDecline(event.orderId)
                }
            }
        }
    }

    fun onBottomNavSelected(index: Int) {
        _uiState.update { it.copy(selectedBottomNavIndex = index) }
    }

    fun onPeriodFilterSelected(filter: RentalHomePeriodFilter) {
        _uiState.update { it.copy(periodFilter = filter) }
    }

    fun onBookingOrderAccept(orderId: String) {
        val order = _uiState.value.bookingOrders.find { it.id == orderId } ?: return
        _uiState.update { state ->
            state.copy(
                bookingOrders = state.bookingOrders.filterNot { it.id == orderId },
                upcomingBookings = listOf(order.toUpcomingBooking()) + state.upcomingBookings,
            )
        }
    }

    fun onBookingOrderDecline(orderId: String) {
        _uiState.update { state ->
            state.copy(bookingOrders = state.bookingOrders.filterNot { it.id == orderId })
        }
    }

    private fun onQuickBookingAcceptedFromShell(request: QuickBookingRequest) {
        if (!isIndependentOperator()) return
        _uiState.update { state ->
            state.copy(
                upcomingBookings = listOf(request.toUpcomingBooking()) + state.upcomingBookings,
            )
        }
    }

    private fun isIndependentOperator(): Boolean =
        operatorOnboardingSession.isIndependentOperator()

    private fun resolveAffiliationMode(): OperatorAffiliationMode =
        operatorOnboardingSession.resolvedAffiliationMode()

    private fun buildMockState(): OperatorHomeUiState {
        val companyId = operatorOnboardingSession.companyId ?: "10298"
        val affiliationMode = resolveAffiliationMode()
        val pickupAddress =
            "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094, TS IND"
        val dropAddress =
            "9th Cross Road MG, Secunderabad 500094, TS IND"

        return when (affiliationMode) {
            OperatorAffiliationMode.Independent -> buildIndependentMockState(
                l2bId = companyId,
                pickupAddress = pickupAddress,
                dropAddress = dropAddress,
            )
            OperatorAffiliationMode.UnderVendor -> buildUnderVendorMockState(
                l2bId = companyId,
                pickupAddress = pickupAddress,
                dropAddress = dropAddress,
            )
        }
    }

    private fun buildUnderVendorMockState(
        l2bId: String,
        pickupAddress: String,
        dropAddress: String,
    ): OperatorHomeUiState {
        return OperatorHomeUiState(
            greeting = "Good Morning!",
            operatorName = "Samadhan",
            l2bId = l2bId,
            affiliationMode = OperatorAffiliationMode.UnderVendor,
            periodFilter = RentalHomePeriodFilter.Monthly,
            notificationCount = 6,
            kpiCards = listOf(
                RentalHomeKpiCard(
                    label = "Total Completed Task",
                    value = "1223 (1090 hrs)",
                    trendLabel = "+14% Last Months",
                    trendPositive = true,
                ),
                RentalHomeKpiCard(
                    label = "Upcoming Booking",
                    value = "0",
                    trendLabel = "-8% Last Months",
                    trendPositive = false,
                ),
            ),
            upcomingOrders = listOf(
                OperatorUpcomingOrder(
                    id = "up-2",
                    title = "Excavators · 10 Tonnes · 14-16 ft",
                    modelLine = "L&T - PC 200 · Online Mode",
                    isQuickBooking = true,
                    bookingForLabel = "Booking for",
                    location = pickupAddress,
                    estimateLabel = "EST: 20km, 1hr 12m",
                    machineImageRes = R.drawable.ic_fleet_machine_excavator,
                ),
                OperatorUpcomingOrder(
                    id = "up-1",
                    title = "Tipper · 6 wheel",
                    modelLine = "L&T - PC 200 · Online Mode",
                    dateRange = "10 Jan - 13 Jan 2025 (3 days)",
                    location = pickupAddress,
                    dropAddress = dropAddress,
                    estimateLabel = "EST: 20km, 1hr 12m",
                    machineImageRes = R.drawable.ic_fleet_machine_loader,
                ),
                OperatorUpcomingOrder(
                    id = "up-3",
                    title = "Truck · 6 - 10 FT",
                    modelLine = "L&T - PC 200 · Online Mode",
                    dateRange = "10 Jan 2025 (8hrs)",
                    location = pickupAddress,
                    dropAddress = dropAddress,
                    amountLabel = "Amount · Online · ₹10,00,000",
                    machineImageRes = R.drawable.ic_upcoming_machine_bulldozer,
                ),
            ),
            materialDeliveries = materialDeliveryMockItems(),
            selectedBottomNavIndex = 1,
        )
    }

    /** Material Delivery cards for company-associated operators (FR-DRV-006). */
    private fun materialDeliveryMockItems(): List<RentalHomeMaterialDelivery> = listOf(
        RentalHomeMaterialDelivery(
            id = "md-1",
            title = "14 Ft Truck · 10 Items",
            dateTimeLabel = "12 Aug 2026 · 10:30 AM",
            pickupAddress = "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094 TS IND",
            dropAddress = "9th Cross Road MG, Secunderabad 500094, TS IND",
        ),
        RentalHomeMaterialDelivery(
            id = "md-2",
            title = "Tata Ace · 6 Items",
            dateTimeLabel = "14 Aug 2026 · 2:00 PM",
            pickupAddress = "Plot 22 HITEC City Madhapur Hyderabad 500081 TS IND",
            dropAddress = "Whitefield Main Road Bengaluru 560066 KA IND",
        ),
    )

    private fun buildIndependentMockState(
        l2bId: String,
        pickupAddress: String,
        dropAddress: String,
    ): OperatorHomeUiState {
        return OperatorHomeUiState(
            greeting = "Good Morning!",
            operatorName = "Samadhan",
            l2bId = l2bId,
            affiliationMode = OperatorAffiliationMode.Independent,
            periodFilter = RentalHomePeriodFilter.Monthly,
            notificationCount = 6,
            currentEarning = "₹ 6,00,000",
            kpiCards = listOf(
                RentalHomeKpiCard(
                    label = "Total Completed Task",
                    value = "1223 (1090 hrs)",
                    trendLabel = "+14% Last Months",
                    trendPositive = true,
                ),
                RentalHomeKpiCard(
                    label = "Incentive",
                    value = "₹ 1,000",
                    trendLabel = "-12% Last Months",
                    trendPositive = false,
                ),
                RentalHomeKpiCard(
                    label = "Upcoming Booking",
                    value = "0",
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
                    id = "up-1",
                    title = "Tipper · 6 wheel",
                    dateRange = "10 Jan - 13 Jan 2025 (3 days)",
                    location = pickupAddress,
                    dropAddress = dropAddress,
                    machineImageRes = R.drawable.ic_fleet_machine_loader,
                ),
                RentalHomeUpcomingBooking(
                    id = "up-2",
                    title = "Excavators · 10 Tonnes · 14-16 ft",
                    dateRange = "15 Jan - 18 Jan 2025 (3 days)",
                    location = pickupAddress,
                    dropAddress = dropAddress,
                    machineImageRes = R.drawable.ic_fleet_machine_excavator,
                ),
            ),
            bookingOrders = listOf(
                RentalHomeBookingOrder(
                    id = "bo-1",
                    title = "Tipper · 6 wheel",
                    dateRange = "10 Jan - 13 Jan 2025 (3 days)",
                    amountLabel = "Amount · Online Mode ₹20,000",
                    pickupAddress = pickupAddress,
                    dropAddress = dropAddress,
                    machineImageRes = R.drawable.ic_fleet_machine_loader,
                ),
            ),
            selectedBottomNavIndex = 1,
        )
    }
}
