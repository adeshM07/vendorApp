package com.l2b.vendor.feature.rental.presentation.state

import androidx.annotation.DrawableRes
import com.l2b.vendor.core.ui.sheet.OdometerLogDateGroup

enum class UpcomingBookingLifecycleTab {
    Upcoming,
    Active,
    Completed,
}

enum class ActiveBookingMapOverlay {
    GetDirection,
    Track,
    TimeRemaining,
}

data class RentalUpcomingBookingListItem(
    val id: String,
    val title: String,
    val dateRange: String,
    val amountLabel: String,
    val pickupAddress: String,
    val dropAddress: String,
    @DrawableRes val machineImageRes: Int,
    val lifecycleTab: UpcomingBookingLifecycleTab,
    val bookingTypeLabel: String? = null,
    val purpose: String? = null,
    val soilType: String? = null,
    @DrawableRes val sitePhotoResIds: List<Int> = emptyList(),
    @DrawableRes val odometerPhotoResIds: List<Int> = emptyList(),
    val disputeLabel: String? = null,
    val initiallyExpanded: Boolean = false,
    val extendedTimeNote: String? = null,
    val operatorName: String? = null,
    val operatorIsSelf: Boolean = false,
    val showChangeOperator: Boolean = false,
    val bookingForAddress: String? = null,
    val timeRemainingLabel: String? = null,
    val activeMapOverlay: ActiveBookingMapOverlay = ActiveBookingMapOverlay.GetDirection,
    val activeProgressFraction: Float? = null,
    val odometerLogGroups: List<OdometerLogDateGroup> = emptyList(),
    val isTaskPaused: Boolean = false,
    val isMaterialDelivery: Boolean = false,
    val vehiclePlateNumber: String? = null,
    val selectedVehicleLabel: String? = null,
    val estimatedEarningsLabel: String? = null,
    val estimatedDurationLabel: String? = null,
    val mapDistanceLabel: String? = null,
    val materialDeliveryStatusLabel: String? = null,
)

fun UpcomingBookingLifecycleTab.screenTitle(): String = when (this) {
    UpcomingBookingLifecycleTab.Upcoming -> "Upcoming Booking"
    UpcomingBookingLifecycleTab.Active -> "Active Order"
    UpcomingBookingLifecycleTab.Completed -> "Completed Order"
}

data class RentalVendorUpcomingBookingListUiState(
    val selectedTab: UpcomingBookingLifecycleTab = UpcomingBookingLifecycleTab.Upcoming,
    val bookings: List<RentalUpcomingBookingListItem> = emptyList(),
    val operatorSelectionSheet: FleetOperatorSelectionSheetState? = null,
    val showStartTaskSuccessDialog: Boolean = false,
    val showResumeTaskSuccessDialog: Boolean = false,
    val showEndTaskSuccessDialog: Boolean = false,
) {
    val filteredBookings: List<RentalUpcomingBookingListItem>
        get() = bookings.filter { it.lifecycleTab == selectedTab }
}
