package com.l2b.vendor.feature.rental.presentation.state

import androidx.annotation.DrawableRes
import com.l2b.vendor.feature.rental.domain.model.VendorBookingIntakeType

data class RentalVendorHomeUiState(
    val greeting: String = "Good Morning!",
    val vendorName: String = "",
    val companyId: String = "",
    /** `true` = company rental vendor; `false` = individual rental vendor. */
    val isRentalCompany: Boolean = true,
    val periodFilter: RentalHomePeriodFilter = RentalHomePeriodFilter.Monthly,
    val notificationCount: Int = 0,
    val currentEarning: String = "₹ 0",
    val kpiCards: List<RentalHomeKpiCard> = emptyList(),
    val materialDeliveries: List<RentalHomeMaterialDelivery> = emptyList(),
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
    val fleetItems: List<RentalHomeFleetItem> = emptyList(),
)

data class RentalHomeFleetItem(
    @DrawableRes val imageRes: Int,
    val progress: Float,
)

data class RentalHomeMaterialDelivery(
    val id: String,
    val title: String,
    val dateTimeLabel: String,
    val pickupAddress: String,
    val dropAddress: String,
    val scheduledLabel: String = "Scheduled Delivery",
)

data class RentalHomeUpcomingBooking(
    val id: String,
    val title: String,
    val dateRange: String,
    /** Single-site address, or pickup when [dropAddress] is set. */
    val location: String,
    val dropAddress: String? = null,
    val assignLabel: String = "Assign",
    val bookingForLabel: String = "Booking for",
    @DrawableRes val machineImageRes: Int? = null,
)

data class RentalHomeBookingOrder(
    val id: String,
    val title: String,
    val dateRange: String,
    val amountLabel: String,
    val pickupAddress: String,
    val dropAddress: String,
    @DrawableRes val machineImageRes: Int? = null,
    /** Schedule bookings only — Quick (Book now) uses the global takeover overlay (FR-VENDOR-012). */
    val intakeType: VendorBookingIntakeType = VendorBookingIntakeType.Schedule,
)
