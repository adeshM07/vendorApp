package com.l2b.vendor.feature.rental.presentation.state

import androidx.annotation.DrawableRes

data class RentalMaterialDeliveryCompletedOrderDetailUiState(
    val orderId: String = "",
    val orderLabel: String = "",
    val customerDateLabel: String = "",
    val vehiclePlateNumber: String = "",
    val driverName: String = "",
    val pickupAddress: String = "",
    val dropAddress: String = "",
    val distanceLabel: String = "",
    val selectedVehicleLabel: String = "",
    val estimatedEarnings: String = "",
    val estimatedDuration: String = "",
    val amountPendingLabel: String? = null,
    @DrawableRes val dispatchDeliveryPhotoResIds: List<Int> = emptyList(),
) {
    val vehicleDriverLabel: String
        get() = "$vehiclePlateNumber | $driverName"

    val topBarTitle: String
        get() = orderLabel.substringBefore(" · ").ifBlank { orderLabel }
}
