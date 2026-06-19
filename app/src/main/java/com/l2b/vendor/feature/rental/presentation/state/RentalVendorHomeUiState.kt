package com.l2b.vendor.feature.rental.presentation.state

data class RentalVendorHomeUiState(
    val greeting: String = "Good Morning!",
    val periodFilter: RentalHomePeriodFilter = RentalHomePeriodFilter.Monthly,
    val notificationCount: Int = 0,
    val currentEarning: String = "₹ 0",
    val kpiCards: List<RentalHomeKpiCard> = emptyList(),
    val upcomingBookings: List<RentalHomeUpcomingBooking> = emptyList(),
    val bookingOrders: List<RentalHomeBookingOrder> = emptyList(),
    val selectedBottomNavIndex: Int = 1,
)

data class RentalHomeKpiCard(
    val label: String,
    val value: String,
    val trendLabel: String? = null,
    val trendPositive: Boolean? = null,
    val actionLabel: String? = null,
    val fleetThumbnails: List<Int> = emptyList(),
)

data class RentalHomeUpcomingBooking(
    val id: String,
    val title: String,
    val dateRange: String,
    val location: String,
    val assignLabel: String = "Assign",
)

data class RentalHomeBookingOrder(
    val id: String,
    val title: String,
    val dateRange: String,
    val amountLabel: String,
    val pickupAddress: String,
    val dropAddress: String,
)
