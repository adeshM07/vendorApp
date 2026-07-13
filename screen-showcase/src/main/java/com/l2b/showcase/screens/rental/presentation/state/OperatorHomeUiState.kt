package com.l2b.showcase.screens.rental.presentation.state

import androidx.annotation.DrawableRes
import com.l2b.showcase.screens.onboarding.domain.model.OperatorAffiliationMode
import com.l2b.showcase.screens.rental.presentation.state.RentalHomePeriodFilter

data class OperatorHomeForm(
    val greeting: String = "Good Morning!",
    val operatorName: String = "",
    val l2bId: String = "",
    val affiliationMode: OperatorAffiliationMode = OperatorAffiliationMode.UnderVendor,
    val periodFilter: RentalHomePeriodFilter = RentalHomePeriodFilter.Monthly,
    val notificationCount: Int = 0,
    val currentEarning: String = "",
    val kpiCards: List<RentalHomeKpiCard> = emptyList(),
    val upcomingOrders: List<OperatorUpcomingOrder> = emptyList(),
    val upcomingBookings: List<RentalHomeUpcomingBooking> = emptyList(),
    val bookingOrders: List<RentalHomeBookingOrder> = emptyList(),
    val selectedBottomNavIndex: Int = 1,
)

data class OperatorUpcomingOrder(
    val id: String,
    val title: String,
    val modelLine: String? = null,
    val isQuickBooking: Boolean = false,
    val dateRange: String? = null,
    val bookingForLabel: String = "Booking for",
    /** Single-site address, or pickup when [dropAddress] is set. */
    val location: String,
    val dropAddress: String? = null,
    val estimateLabel: String? = null,
    val amountLabel: String? = null,
    @DrawableRes val machineImageRes: Int? = null,
)
