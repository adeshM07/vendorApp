package com.l2b.vendor.feature.rental.data.mock

import com.l2b.vendor.app.R
import com.l2b.vendor.feature.rental.presentation.state.RentalUpcomingBookingListItem
import com.l2b.vendor.feature.rental.presentation.state.UpcomingBookingLifecycleTab

object RentalMaterialDeliveryBookingMockData {
    private const val pickupAddress =
        "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094, TS IND"
    private const val dropAddress =
        "9th Cross Road MG Road Bengaluru 560001, KA IND"

    fun upcomingDelivery(
        id: String,
        operatorName: String = "Samadhan",
        operatorIsSelf: Boolean = false,
        showChangeOperator: Boolean = true,
    ): RentalUpcomingBookingListItem = RentalUpcomingBookingListItem(
        id = id,
        title = "14 Ft Truck · 10 Items",
        dateRange = "12 Aug 2026 · 10:30 AM",
        amountLabel = "",
        pickupAddress = pickupAddress,
        dropAddress = dropAddress,
        machineImageRes = R.drawable.ic_fleet_machine_loader,
        lifecycleTab = UpcomingBookingLifecycleTab.Upcoming,
        isMaterialDelivery = true,
        bookingTypeLabel = "Scheduled Delivery",
        operatorName = operatorName,
        operatorIsSelf = operatorIsSelf,
        showChangeOperator = showChangeOperator,
        mapDistanceLabel = "20 KM",
        selectedVehicleLabel = "14 Ft Truck",
        estimatedEarningsLabel = "₹20,000",
        estimatedDurationLabel = "1 hr 20 min",
    )

    fun activeDelivery(
        id: String,
        orderLabel: String,
        amountLabel: String,
        vehiclePlate: String,
        driverName: String,
    ): RentalUpcomingBookingListItem = RentalUpcomingBookingListItem(
        id = id,
        title = orderLabel,
        dateRange = "",
        amountLabel = amountLabel,
        pickupAddress = pickupAddress,
        dropAddress = dropAddress,
        machineImageRes = R.drawable.ic_fleet_machine_loader,
        lifecycleTab = UpcomingBookingLifecycleTab.Active,
        isMaterialDelivery = true,
        vehiclePlateNumber = vehiclePlate,
        operatorName = driverName,
    )

    fun completedDelivery(
        id: String,
        orderLabel: String,
        amountLabel: String,
        vehiclePlate: String,
        driverName: String,
        materialDeliveryStatusLabel: String? = null,
    ): RentalUpcomingBookingListItem = RentalUpcomingBookingListItem(
        id = id,
        title = orderLabel,
        dateRange = "",
        amountLabel = amountLabel,
        pickupAddress = pickupAddress,
        dropAddress = dropAddress,
        machineImageRes = R.drawable.ic_fleet_machine_loader,
        lifecycleTab = UpcomingBookingLifecycleTab.Completed,
        isMaterialDelivery = true,
        vehiclePlateNumber = vehiclePlate,
        operatorName = driverName,
        materialDeliveryStatusLabel = materialDeliveryStatusLabel,
    )
}
