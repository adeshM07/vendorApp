package com.l2b.vendor.feature.rental.presentation.state

data class RentalDeliveryRequest(
    val id: String,
    val title: String,
    val dateTimeLabel: String,
    val pickupAddress: String,
    val dropAddress: String,
    val distanceLabel: String,
    val selectedVehicleLabel: String,
    val estimatedEarnings: String,
    val estimatedDuration: String,
    val scheduledLabel: String = "Scheduled Delivery",
)
